package com.alatka.gateway;

import com.alatka.gateway.component.BeanDefinitionRegisterUtil;
import com.alatka.gateway.component.channel.DirectChannelBeanDefinitionRegister;
import com.alatka.gateway.component.channel.QueueChannelBeanDefinitionRegister;
import com.alatka.gateway.component.handler.RouterBeanDefinitionRegister;
import com.alatka.gateway.model.ConsumerEndpointModel;
import com.alatka.gateway.module.*;
import com.alatka.gateway.property.*;
import com.alatka.support.tool.YamlUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.core.io.ClassPathResource;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystemNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author ybliu
 */
public class GatewayInitialization implements BeanDefinitionRegistryPostProcessor, ApplicationContextAware {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    private static final String CONFIG_FILE_NAME_PREFIX = "gateway";
    private static final String[] CONFIG_FILE_NAME_SUFFIX = {".yml", ".yaml"};

    private ApplicationContext applicationContext;

    @Override
    public void postProcessBeanDefinitionRegistry(BeanDefinitionRegistry beanDefinitionRegistry) throws BeansException {
        if (beanDefinitionRegistry instanceof ConfigurableListableBeanFactory) {
            // init BeanDefinitionRegisterUtil
            BeanDefinitionRegisterUtil.init((ConfigurableListableBeanFactory) beanDefinitionRegistry);
        }

        // TODO validate
        GatewayProperty gateway = this.buildGatewayProperty();
        this.buildDefinition(gateway.getDefinition());
        this.buildRoutes(gateway.getRoutes());
    }

    private void buildDefinition(DefinitionProperty definition) {
        if (definition == null) {
            logger.warn("未配置definition模块");
            return;
        }
        // init taskExecutor
        TaskExecutorBuilder.INSTANCE.build(definition.getTaskExecutors());
        // init pollerMetadata
        PollerMetadataBuilder.INSTANCE.build(definition.getPollerMetadatas());
        // init taskScheduler
        TaskSchedulerBuilder.INSTANCE.build(definition.getTaskSchedulers());
        // TODO init other definition
    }

    private void buildRoutes(List<RouteProperty> routes) {
        for (RouteProperty route : routes) {
            // 初始化processors配置
            List<ProcessorProperty> processors =
                    this.initProcessors(route.getProcessors(), route.getType());

            // init bypass if exists
            this.initBypass(processors, route.getBypass(), route.getType());

            // 构建请求channel
            List<String> requestChannels =
                    this.buildChannels(route.getId(), processors, ProcessorProperty.Type.request, route.getDownstream().getSync());
            // 构建应答channel
            List<String> replyChannels =
                    this.buildChannels(route.getId(), processors, ProcessorProperty.Type.reply, true);

            // 构建 bypass channel
            String bypassChannel = this.buildBypassChannel(route.getId(), route.getBypass());
            // 构建 bypass
            this.buildBypass(route.getId(), route.getBypass(), bypassChannel);

            // 构建请求processors
            this.buildProcessors(route.getId(), processors, ProcessorProperty.Type.request, requestChannels, bypassChannel);
            // 构建应答processors
            this.buildProcessors(route.getId(), processors, ProcessorProperty.Type.reply, replyChannels, bypassChannel);

            // 构建上游
            this.buildUpstream(route.getId(), route.getUpstream(),
                    requestChannels.get(0),
                    replyChannels.isEmpty() ? null : replyChannels.get(replyChannels.size() - 1));
            // 构建下游
            this.buildDownstream(route.getId(), "downstream", route.getDownstream(),
                    requestChannels.get(requestChannels.size() - 1),
                    replyChannels.isEmpty() ? null : replyChannels.get(0));
        }
    }

    /**
     * 初始化processors，补齐配置中的默认值
     *
     * @param processors 初始化前的processors
     * @param routeType  参考 {@link RouteProperty.Type}
     * @return 初始化后的processors
     */
    private List<ProcessorProperty> initProcessors(List<ProcessorProperty> processors, RouteProperty.Type routeType) {
        if (processors == null || processors.isEmpty()) {
            ProcessorProperty processor = new ProcessorProperty();
            processor.setType(ProcessorProperty.defaultType(routeType));
            processor.setChannel(ChannelProperty.DEFAULT);
            processor.setHandler(HandlerProperty.DEFAULT);
            processors = Collections.singletonList(processor);
        }

        // init processors by default
        return processors.stream()
                .filter(ProcessorProperty::getEnabled)
                .peek(processor -> {
                    if (processor.getType() == null) {
                        processor.setType(ProcessorProperty.defaultType(routeType));
                    }
                    if (processor.getChannel() == null) {
                        processor.setChannel(ChannelProperty.DEFAULT);
                    }
                    if (processor.getPollerMetadata() == null
                            && processor.getChannel().type() == ChannelProperty.ChannelType.POLLABLE) {
                        processor.setPollerMetadata(GatewayConstant.DEFAULT_POLLER_METADATA);
                    }
                    if (processor.getTaskScheduler() == null
                            && processor.getChannel().type() == ChannelProperty.ChannelType.POLLABLE) {
                        processor.setTaskScheduler(GatewayConstant.DEFAULT_TASK_SCHEDULER);
                    }
                }).collect(Collectors.toList());
    }

    /**
     * 初始化旁路配置
     *
     * @param processors processor集合
     * @param bypass     旁路配置对象
     * @param routeType  参考 {@link RouteProperty.Type}
     */
    private void initBypass(List<ProcessorProperty> processors, BypassProperty bypass, RouteProperty.Type routeType) {
        if (bypass != null && bypass.getEnabled()) {
            HandlerProperty handler = new HandlerProperty();
            handler.setName(RouterBeanDefinitionRegister.ALIAS_NAME);
            handler.setType(HandlerProperty.Type.BYPASS);

            ProcessorProperty processor = new ProcessorProperty();
            processor.setHandler(handler);
            processor.setType(bypass.getType() == null ? ProcessorProperty.defaultType(routeType) : bypass.getType());
            processor.setChannel(ChannelProperty.DEFAULT);

            if (bypass.getIndex() == null || bypass.getIndex() >= processors.size()) {
                processors.add(processor);
            } else {
                processors.add(bypass.getIndex(), processor);
            }
        }
    }

    private String buildBypassChannel(String routeId, BypassProperty bypass) {
        if (bypass != null && bypass.getEnabled()) {
            ChannelProperty channel = new ChannelProperty();
            channel.setName(bypass.getSync() ?
                    DirectChannelBeanDefinitionRegister.ALIAS_NAME : QueueChannelBeanDefinitionRegister.ALIAS_NAME);
            return BeanDefinitionRegisterUtil.registerChannel(channel.getName(), channel,
                    this.generatePrefix(routeId, "bypass", channel.getName()));
        }
        return null;
    }

    private void buildBypass(String routeId, BypassProperty bypass, String inputChannel) {
        this.buildDownstream(routeId, "bypass", bypass, inputChannel,
                bypass.getLogReply() ? GatewayConstant.DEFAULT_LOGGER_INFO_CHANNEL : GatewayConstant.DEFAULT_NULL_CHANNEL);
    }

    /**
     * 构建channel bean list
     *
     * @param routeId    routeId
     * @param processors processor list
     * @param type       {@link ProcessorProperty.Type}
     * @return list of channel bean name
     */
    private List<String> buildChannels(String routeId, List<ProcessorProperty> processors, ProcessorProperty.Type type, boolean sync) {
        List<ChannelProperty> list = processors.stream()
                .filter(processor -> processor.getType() == type || processor.getType() == ProcessorProperty.Type.all)
                .map(ProcessorProperty::getChannel)
                .collect(Collectors.toList());
        if (list.isEmpty()) {
            return new ArrayList<>();
        }
        if (type == ProcessorProperty.Type.reply) {
            Collections.reverse(list);
        }

        if (!sync && type == ProcessorProperty.Type.request) {
            ChannelProperty channel = new ChannelProperty();
            channel.setName(QueueChannelBeanDefinitionRegister.ALIAS_NAME);
            list.add(channel);
        } else {
            list.add(ChannelProperty.DEFAULT);
        }
        AtomicInteger index = new AtomicInteger(0);
        return list.stream()
                .map(channel -> BeanDefinitionRegisterUtil.registerChannel(channel.getName(), channel,
                        this.generatePrefix(routeId, type.name(), channel.getName(), String.valueOf(index.getAndIncrement()))))
                .collect(Collectors.toList());
    }

    /**
     * @param routeId           routeId
     * @param processors        processor list
     * @param type              {@link ProcessorProperty.Type}
     * @param channelNames      list of channel bean name
     * @param bypassChannelName bypass channel name
     */
    private void buildProcessors(String routeId,
                                 List<ProcessorProperty> processors,
                                 ProcessorProperty.Type type,
                                 List<String> channelNames,
                                 String bypassChannelName) {
        AtomicInteger index = new AtomicInteger(0);
        List<ProcessorProperty> list = new ArrayList<>(processors);
        if (type == ProcessorProperty.Type.reply) {
            Collections.reverse(list);
        }
        list.stream()
                .filter(processor -> processor.getType() == type || processor.getType() == ProcessorProperty.Type.all)
                .map(processor -> {
                    HandlerProperty handler = processor.getHandler();
                    if (handler.getType() == HandlerProperty.Type.BYPASS && bypassChannelName != null) {
                        // 配置bypass旁路channel name
                        handler.setParams(Collections.singletonMap(bypassChannelName, null));
                    }
                    handler.setOutputChannel(channelNames.get(index.incrementAndGet()));
                    String handlerName = BeanDefinitionRegisterUtil.registerMessageHandler(handler.getName(), handler,
                            this.generatePrefix(routeId, type.name(), handler.getName(), String.valueOf(index.get() - 1)));

                    ConsumerEndpointModel model = new ConsumerEndpointModel();
                    model.setInputChannel(channelNames.get(index.get() - 1));
                    model.setMessageHandler(handlerName);
                    model.setPollerMetadata(processor.getPollerMetadata());
                    model.setTaskScheduler(processor.getTaskScheduler());
                    return model;
                }).forEach(model -> BeanDefinitionRegisterUtil.registerConsumerEndpoint(model, model.getMessageHandler()));
    }

    private void buildUpstream(String routeId, UpstreamProperty upstream, String outputChannel, String inputChannel) {
        TcpInboundGatewayBuilder.INSTANCE.build(routeId, upstream.getSocket(), outputChannel, inputChannel);
        TcpReceivingBuilder.INSTANCE.build(routeId, upstream.getSocketR(), outputChannel, null);
        HttpInboundGatewayBuilder.INSTANCE.build(routeId, upstream.getHttp(), outputChannel, inputChannel);
    }

    private void buildDownstream(String routeId, String identity, DownstreamProperty downstream, String inputChannel, String outputChannel) {
        if (!downstream.getSync()) {
            if (downstream.getPollerMetadata() == null) {
                downstream.setPollerMetadata(GatewayConstant.DEFAULT_POLLER_METADATA);
            }
            if (downstream.getTaskScheduler() == null) {
                downstream.setTaskScheduler(GatewayConstant.DEFAULT_TASK_SCHEDULER);
            }
        }
        TcpOutboundGatewayBuilder.INSTANCE.build(routeId, identity, downstream.getSocket(),
                outputChannel, inputChannel,
                downstream.getPollerMetadata(), downstream.getTaskScheduler());

        TcpSendingBuilder.INSTANCE.build(routeId, identity, downstream.getSocketS(),
                null, inputChannel,
                downstream.getPollerMetadata(), downstream.getTaskScheduler());

        HttpOutboundGatewayBuilder.INSTANCE.build(routeId, identity, downstream.getHttp(),
                outputChannel == null ? GatewayConstant.DEFAULT_LOGGER_INFO_CHANNEL : outputChannel, inputChannel,
                downstream.getPollerMetadata(), downstream.getTaskScheduler());
    }

    private String generatePrefix(String... params) {
        return String.join(".", params);
    }

    /**
     * 解析网关yml配置文件为对应实体对象
     *
     * @return 网关yml配置文件对应实体对象
     */
    private GatewayProperty buildGatewayProperty() {
        try {
            File file = this.getConfigFile().getFile();
            return YamlUtil.getObject(file, GatewayProperty.PREFIX, GatewayProperty.class);
        } catch (IOException e) {
            throw new RuntimeException("解析gateway配置文件出错", e);
        }
    }

    /**
     * classpath路径下寻找网关流程配置文件<br>
     * 文件优先级：gateway-${profile}.yml > gateway-${profile}.yaml > gateway.yml > gateway.yaml
     *
     * @return 网关流程配置文件名称
     */
    private ClassPathResource getConfigFile() {
        return Stream
                .concat(Stream.of(this.getProfiles()), Stream.of(""))
                .flatMap(profile -> Stream.of(CONFIG_FILE_NAME_SUFFIX).map(
                        suffix -> CONFIG_FILE_NAME_PREFIX.concat("".equals(profile) ? "" : "-" + profile).concat(suffix)))
                .map(ClassPathResource::new)
                .filter(ClassPathResource::exists)
                .findFirst()
                .orElseThrow(() -> new FileSystemNotFoundException(CONFIG_FILE_NAME_PREFIX + "配置文件未找到"));
    }

    private String[] getProfiles() {
        return this.applicationContext.getEnvironment().getActiveProfiles();
    }

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory configurableListableBeanFactory) throws BeansException {
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        this.applicationContext = applicationContext;
    }

}
