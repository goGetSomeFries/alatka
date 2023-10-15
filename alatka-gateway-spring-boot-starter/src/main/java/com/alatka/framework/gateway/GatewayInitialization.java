package com.alatka.framework.gateway;

import com.alatka.framework.gateway.model.ConsumerEndpointModel;
import com.alatka.framework.gateway.model.TcpChannelAdapterModel;
import com.alatka.framework.gateway.model.TcpMessageHandlerModel;
import com.alatka.framework.gateway.property.*;
import com.alatka.framework.gateway.register.BeanDefinitionRegisterUtil;
import com.alatka.framework.gateway.register.adapter.HttpRequestHandlingMessagingGatewayBeanDefinitionRegister;
import com.alatka.framework.gateway.register.adapter.TcpInboundGatewayBeanDefinitionRegister;
import com.alatka.framework.gateway.register.handler.adapter.HttpRequestExecutingMessageHandlerBeanDefinitionRegister;
import com.alatka.framework.gateway.register.handler.adapter.TcpOutboundGatewayBeanDefinitionRegister;
import com.alatka.framework.gateway.register.support.PollerMetadataBeanDefinitionRegister;
import com.alatka.framework.gateway.register.support.TaskExecutorBeanDefinitionRegister;
import com.alatka.framework.gateway.register.support.TcpConnectionFactoryFactoryBeanBeanDefinitionRegister;
import com.alatka.framework.tool.YamlUtil;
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
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 *
 */
public class GatewayInitialization implements BeanDefinitionRegistryPostProcessor, ApplicationContextAware {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    private static final String CONFIG_FILE_NAME_PREFIX = "gateway";
    private static final String[] CONFIG_FILE_NAME_SUFFIX = {".yml", ".yaml"};

    private ApplicationContext applicationContext;

    @Override
    public void postProcessBeanDefinitionRegistry(BeanDefinitionRegistry beanDefinitionRegistry) throws BeansException {
        if (beanDefinitionRegistry instanceof ConfigurableListableBeanFactory) {
            ConfigurableListableBeanFactory beanFactory = (ConfigurableListableBeanFactory) beanDefinitionRegistry;
            BeanDefinitionRegisterUtil.init(beanFactory);
        }

        GatewayProperty gateway = this.buildGatewayProperty();
//        Validator.validateByException(gateway);

        this.buildDefinition(gateway.getDefinition());
        this.buildRoutes(gateway.getRoutes());
    }

    private void buildDefinition(DefinitionProperty definition) {
        if (definition == null) {
            logger.warn("未配置definition模块");
            return;
        }
        // init taskExecutor
        Optional.ofNullable(definition.getTaskExecutors())
                .ifPresent(list -> list.forEach(property -> BeanDefinitionRegisterUtil.registerSupport(
                        TaskExecutorBeanDefinitionRegister.class, property, property.getId(), true)));
        // init pollerMetadata
        Optional.ofNullable(definition.getPollerMetadatas())
                .ifPresent(list -> list.forEach(property -> BeanDefinitionRegisterUtil.registerSupport(
                        PollerMetadataBeanDefinitionRegister.class, property, property.getId(), true)));
        // TODO

    }

    private void buildRoutes(List<RouteProperty> routes) {
        for (RouteProperty route : routes) {
            // 初始化processors配置
            List<ProcessorProperty> processors = this.initProcessors(route.getProcessors(), route.getType());
            // 构建请求channel
            List<String> requestChannelNames =
                    this.buildChannels(route.getId(), processors, ProcessorProperty.Type.request);
            // 构建应答channel
            List<String> replyChannelNames =
                    this.buildChannels(route.getId(), processors, ProcessorProperty.Type.reply);
            // 构建请求processors
            this.buildProcessors(route.getId(), processors, ProcessorProperty.Type.request, requestChannelNames);
            // 构建应答processors
            this.buildProcessors(route.getId(), processors, ProcessorProperty.Type.reply, replyChannelNames);
            // 构建上游
            this.buildUpstream(route.getId(), route.getUpstream(),
                    requestChannelNames.get(0),
                    replyChannelNames.isEmpty() ? null : replyChannelNames.get(replyChannelNames.size() - 1));
            // 构建下游
            this.buildDownstream(route.getId(), route.getDownstream(),
                    requestChannelNames.get(requestChannelNames.size() - 1),
                    replyChannelNames.isEmpty() ? null : replyChannelNames.get(0));

        }
    }

    /**
     * 初始化processors，补齐配置中的默认值
     *
     * @param processors 初始化前的processors
     * @param routeType  TODO
     * @return 初始化后的processors
     */
    private List<ProcessorProperty> initProcessors(List<ProcessorProperty> processors, RouteProperty.Type routeType) {
        if (processors == null || processors.isEmpty()) {
            ProcessorProperty processor = new ProcessorProperty();
            processor.setType(ProcessorProperty.defaultType(routeType));
            processor.setChannel(ChannelProperty.DEFAULT);
            processor.setHandler(HandlerProperty.DEFAULT);
            processor.setTaskScheduler(null); // TODO
            processors = Collections.singletonList(processor);
        }
        return processors.stream()
                .filter(ProcessorProperty::getEnabled)
                .peek(processor -> {
                    if (processor.getType() == null) {
                        processor.setType(ProcessorProperty.defaultType(routeType));
                    }
                    if (processor.getChannel() == null) {
                        processor.setChannel(ChannelProperty.DEFAULT);
                    }
/*
            if (processor.getPollerMetadata() == null) {
                String name = processor.getChannel().getName();
                if (PollableChannelBeanDefinitionRegister.ALIAS_PREFIX.equals(name.split(".")[0])) {
                    processor.setPollerMetadata(null); // TODO default pollerMetadata
                }
            }
*/
                }).collect(Collectors.toList());
    }

    /**
     * 构建channel bean
     *
     * @param routeId    routeId
     * @param processors process list
     * @param type
     * @return list of channel bean name
     */
    private List<String> buildChannels(String routeId, List<ProcessorProperty> processors, ProcessorProperty.Type type) {
        List<ChannelProperty> list = processors.stream()
                .filter(processor -> processor.getType() == type || processor.getType() == ProcessorProperty.Type.all)
                .map(ProcessorProperty::getChannel)
                .collect(Collectors.toList());
        if (list.isEmpty()) {
            return new ArrayList<>();
        }

        list.add(ChannelProperty.DEFAULT);
        AtomicInteger index = new AtomicInteger(0);
        return list.stream()
                .map(channel -> BeanDefinitionRegisterUtil.registerChannel(channel.getName(), channel,
                        this.generatePrefix(routeId, type.name(), channel.getName(), String.valueOf(index.getAndIncrement()))))
                .collect(Collectors.toList());
    }

    private void buildProcessors(String routeId, List<ProcessorProperty> processors, ProcessorProperty.Type type, List<String> channelNames) {
        AtomicInteger index = new AtomicInteger(0);
        processors.stream()
                .filter(processor -> processor.getType() == type || processor.getType() == ProcessorProperty.Type.all)
                .map(processor -> {
                    HandlerProperty handler = processor.getHandler();
                    handler.setOutputChannel(channelNames.get(index.incrementAndGet()));
                    String handlerName = BeanDefinitionRegisterUtil.registerMessageHandler(handler.getName(), handler,
                            this.generatePrefix(routeId, type.name(), handler.getName(), String.valueOf(index.get() - 1)));
                    ConsumerEndpointModel model = new ConsumerEndpointModel();
                    model.setInputChannel(channelNames.get(index.get() - 1));
                    model.setMessageHandler(handlerName);
                    model.setPollerMetadata(processor.getPollerMetadata());
                    model.setTaskScheduler(processor.getTaskScheduler());
                    return model;
                }).forEach(model -> BeanDefinitionRegisterUtil
                        .registerConsumerEndpoint(model, this.generatePrefix(model.getMessageHandler())));
    }

    private void buildUpstream(String routeId, UpstreamProperty upstream, String outputChannel, String inputChannel) {
        SocketProperty socket = upstream.getSocket();
        if (socket != null && socket.getEnabled()) {
            socket.setServer(true);
            String prefix = this.generatePrefix(routeId, "upstream", "socket");
            String sourceName = BeanDefinitionRegisterUtil.registerSupport(
                    TcpConnectionFactoryFactoryBeanBeanDefinitionRegister.class, socket, prefix, false);

            TcpChannelAdapterModel model = new TcpChannelAdapterModel();
            model.setClientMode(true);
            model.setOutputChannel(outputChannel);
            model.setInputChannel(inputChannel);
            model.setSource(sourceName);
            BeanDefinitionRegisterUtil.registerChannelAdapter(
                    TcpInboundGatewayBeanDefinitionRegister.class, model, prefix, false);
        }
        HttpServerProperty http = upstream.getHttp();
        if (http != null && http.getEnabled()) {
            String prefix = this.generatePrefix(routeId, "upstream", "http");
            http.setOutputChannel(outputChannel);
            http.setInputChannel(inputChannel);
            BeanDefinitionRegisterUtil.registerChannelAdapter(
                    HttpRequestHandlingMessagingGatewayBeanDefinitionRegister.class, http, prefix, false);
        }

    }

    private void buildDownstream(String routeId, DownstreamProperty downstream, String inputChannel, String outputChannel) {
        SocketProperty socket = downstream.getSocket();
        if (socket != null && socket.getEnabled()) {
            socket.setServer(false);
            String prefix = this.generatePrefix(routeId, "downstream", "socket");
            String sourceName = BeanDefinitionRegisterUtil.registerSupport(
                    TcpConnectionFactoryFactoryBeanBeanDefinitionRegister.class, socket, prefix, false);

            TcpMessageHandlerModel messageHandlerModel = new TcpMessageHandlerModel();
            messageHandlerModel.setClientMode(true);
            messageHandlerModel.setOutputChannel(outputChannel);
            messageHandlerModel.setSource(sourceName);
            String handlerName = BeanDefinitionRegisterUtil.registerMessageHandler(
                    TcpOutboundGatewayBeanDefinitionRegister.class, messageHandlerModel, prefix);

            ConsumerEndpointModel model = new ConsumerEndpointModel();
            model.setInputChannel(inputChannel);
            model.setMessageHandler(handlerName);
            model.setPollerMetadata(null);// TODO
            model.setTaskScheduler(null); // TODO
            BeanDefinitionRegisterUtil.registerConsumerEndpoint(model, prefix);
        }

        HttpClientProperty http = downstream.getHttp();
        if (http != null && http.getEnabled()) {
            http.setOutputChannel(outputChannel);
            String prefix = this.generatePrefix(routeId, "downstream", "http");
            String handlerName = BeanDefinitionRegisterUtil.registerMessageHandler(
                    HttpRequestExecutingMessageHandlerBeanDefinitionRegister.class, http, prefix);
            ConsumerEndpointModel model = new ConsumerEndpointModel();
            model.setInputChannel(inputChannel);
            model.setMessageHandler(handlerName);
            model.setPollerMetadata(null);// TODO
            model.setTaskScheduler(null); // TODO
            BeanDefinitionRegisterUtil.registerConsumerEndpoint(model, prefix);
        }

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
