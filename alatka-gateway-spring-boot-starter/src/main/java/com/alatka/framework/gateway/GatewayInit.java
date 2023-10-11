package com.alatka.framework.gateway;

import com.alatka.framework.gateway.model.TcpChannelAdapterModel;
import com.alatka.framework.gateway.property.*;
import com.alatka.framework.gateway.register.BeanDefinitionRegister;
import com.alatka.framework.gateway.register.BeanDefinitionRegisterUtil;
import com.alatka.framework.gateway.register.adapter.TcpInboundGatewayBeanDefinitionRegister;
import com.alatka.framework.gateway.register.adapter.TcpReceivingChannelAdapterBeanDefinitionRegister;
import com.alatka.framework.gateway.register.support.TcpConnectionFactoryFactoryBeanBeanDefinitionRegister;
import com.alatka.framework.tool.YamlUtil;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.core.io.ClassPathResource;
import org.springframework.util.StringUtils;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystemNotFoundException;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class GatewayInit implements BeanDefinitionRegistryPostProcessor, ApplicationContextAware {

    private static final String CONFIG_FILE_NAME_PREFIX = "gateway";
    private static final String[] CONFIG_FILE_NAME_SUFFIX = {".yml", ".yaml"};

    private ApplicationContext applicationContext;
    private ConfigurableListableBeanFactory beanFactory;

    @Override
    public void postProcessBeanDefinitionRegistry(BeanDefinitionRegistry beanDefinitionRegistry) throws BeansException {
        if (beanDefinitionRegistry instanceof ConfigurableListableBeanFactory) {
            this.beanFactory = (ConfigurableListableBeanFactory) beanDefinitionRegistry;
            BeanDefinitionRegisterUtil.init(this.beanFactory);
        }

        GatewayProperty gateway = this.buildGatewayProperty();
        this.buildDefinition(gateway.getDefinition());
        this.buildRoutes(gateway.getRoutes());
    }

    private void buildDefinition(DefinitionProperty property) {

    }

    private void buildRoutes(List<RouteProperty> routes) {
        for (RouteProperty route : routes) {
            String routeId = route.getId();
            List<ProcessorProperty> processors = route.getProcessors();
            if (processors == null || processors.size() == 0) {
                ProcessorProperty processor = new ProcessorProperty();
                processor.setChannel(ChannelProperty.DEFAULT);
                processor.setHandler(HandlerProperty.DEFAULT);
                processors = Collections.singletonList(processor);
            }

            List<String> requestChannelNames = this.buildChannels(ProcessorProperty.Type.request, processors, routeId);
            List<String> replyChannelNames = this.buildChannels(ProcessorProperty.Type.reply, processors, routeId);

            this.buildUpstream(route);
            for (ProcessorProperty processor : processors) {
                this.registerBean(processor.getName(), route.getId().concat("."), processor, false);
            }

            this.buildDownstream(route);
        }
    }

    private List<String> buildChannels(ProcessorProperty.Type type, List<ProcessorProperty> processors, String routeId) {
        Stream<ChannelProperty> stream = processors.stream()
                .filter(processor -> ProcessorProperty.Type.all == processor.getType() || type == processor.getType())
                .map(ProcessorProperty::getChannel)
                .peek(channel -> Optional.ofNullable(channel).orElse(ChannelProperty.DEFAULT));

        AtomicInteger index = new AtomicInteger(0);
        return Stream.concat(stream, Stream.of(ChannelProperty.DEFAULT))
                .map(channel -> BeanDefinitionRegisterUtil.registerChannel(channel.getName(), channel,
                        this.generateChannelPrefix(routeId, type, channel, index.getAndIncrement())))
                .collect(Collectors.toList());
    }

    private void buildProcessors(List<ProcessorProperty> processors, String routeId) {

    }

    private String generateChannelPrefix(String routeId, ProcessorProperty.Type type, ChannelProperty channel, int index) {
        return routeId.concat(".").concat(type.name()).concat(channel.getName()).concat(String.valueOf(index));
    }

    private void buildUpstream(RouteProperty model) {
        UpstreamProperty upstreamModel = model.getUpstream();
        SocketProperty socketProperty = upstreamModel.getSocket();
        if (socketProperty != null && socketProperty.getEnabled()) {
            String prefix = model.getId().concat(".")
                    .concat(StringUtils.hasText(upstreamModel.getId()) ? upstreamModel.getId() : "upstream");
            socketProperty.setServer(true);
            String beanName = this.registerBean(TcpConnectionFactoryFactoryBeanBeanDefinitionRegister.class,
                    prefix, socketProperty, false);

            TcpChannelAdapterModel channelAdapterModel = new TcpChannelAdapterModel();
            channelAdapterModel.setRequestChannel("");
            channelAdapterModel.setSource(beanName);
            channelAdapterModel.setClientMode(false);

            String id = socketProperty.getId();
            if (socketProperty.getSocketType() == SocketProperty.SocketType.ONE_WAY) {
                this.registerBean(TcpReceivingChannelAdapterBeanDefinitionRegister.class,
                        StringUtils.hasText(id) ? id : prefix, channelAdapterModel, StringUtils.hasText(id));
            } else {
                channelAdapterModel.setResponseChannel("");
                this.registerBean(TcpInboundGatewayBeanDefinitionRegister.class,
                        StringUtils.hasText(id) ? id : prefix, channelAdapterModel, StringUtils.hasText(id));
            }
        }

        HttpProperty httpProperty = upstreamModel.getHttp();
        if (httpProperty != null && httpProperty.getEnabled()) {
        }
    }

    private void buildDownstream(RouteProperty route) {
        DownstreamProperty downstream = route.getDownstream();
        HttpProperty http = downstream.getHttp();
        if (http != null && http.getEnabled()) {
        }
    }

    @Deprecated
    private <C extends BeanDefinitionRegister, T> String registerBean(Class<C> registerClass, String prefix, T model, boolean custom) {
        return beanFactory.getBean(registerClass).register(model, prefix, custom);
    }

    /**
     * 解析网关流程yml配置文件为对应实体对象
     *
     * @return 网关流程yml配置文件对应实体对象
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
