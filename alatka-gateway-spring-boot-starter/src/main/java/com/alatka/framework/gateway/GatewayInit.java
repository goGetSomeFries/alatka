package com.alatka.framework.gateway;

import com.alatka.framework.gateway.model.*;
import com.alatka.framework.gateway.register.BeanDefinitionRegister;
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
        }

        GatewayModel gateway = this.getGatewayModel();
        for (RouteModel route : gateway.getRoutes()) {
            List<ProcessorModel> processors = route.getProcessors();
            if (processors == null || processors.size() == 0) {
                ProcessorModel processor = new ProcessorModel();
//                PassThroughEndpointBeanDefinitionRegister.IDENTITY
                processors = Collections.singletonList(processor);
            }
            List<String> channelNames = processors.stream().map(processor -> {
                return "";
            }).collect(Collectors.toList());

            this.buildUpstream(route);
            for (ProcessorModel processor : processors) {
                this.registerBean(processor.getName(), route.getId().concat("."), processor, false);
            }

            this.buildDownstream(route);
        }

    }

    private String buildChannel() {
        return "";
    }

    private void buildUpstream(RouteModel model) {
        UpstreamModel upstreamModel = model.getUpstream();
        SocketModel socketModel = upstreamModel.getSocket();
        if (socketModel != null && socketModel.getEnabled()) {
            String prefix = model.getId().concat(".")
                    .concat(StringUtils.hasText(upstreamModel.getId()) ? upstreamModel.getId() : "upstream");
            socketModel.setServer(true);
            String beanName = this.registerBean(TcpConnectionFactoryFactoryBeanBeanDefinitionRegister.class,
                    prefix, socketModel, false);

            TcpChannelAdapterModel channelAdapterModel = new TcpChannelAdapterModel();
            channelAdapterModel.setRequestChannel("");
            channelAdapterModel.setSource(beanName);
            channelAdapterModel.setClientMode(false);

            String id = socketModel.getId();
            if (socketModel.getSocketType() == SocketModel.SocketType.ONE_WAY) {
                this.registerBean(TcpReceivingChannelAdapterBeanDefinitionRegister.class,
                        StringUtils.hasText(id) ? id : prefix, channelAdapterModel, StringUtils.hasText(id));
            } else {
                channelAdapterModel.setResponseChannel("");
                this.registerBean(TcpInboundGatewayBeanDefinitionRegister.class,
                        StringUtils.hasText(id) ? id : prefix, channelAdapterModel, StringUtils.hasText(id));
            }
        }

        HttpModel httpModel = model.getDownstream().getHttp();
        if (httpModel != null && httpModel.getEnabled()) {
        }
    }

    private void buildDownstream(RouteModel model) {
        DownstreamModel downstreamModel = model.getDownstream();
        String prefix = model.getId().concat(".downstream.");

    }

    private <C extends BeanDefinitionRegister, T> String registerBean(Class<C> registerClass, String prefix, T model, boolean custom) {
        return beanFactory.getBean(registerClass).register(prefix, model, custom);
    }

    private <T> String registerBean(String aliasName, String prefix, T model, boolean custom) {
        String[] aliases = beanFactory.getAliases(aliasName);
        if (aliases.length == 0) {
            throw new RuntimeException("aliasName: '" + aliasName + "' size: " + aliases.length);
        }
        return beanFactory.getBean(aliases[0], BeanDefinitionRegister.class).register(prefix, model, custom);
    }

    /**
     * 解析网关流程yml配置文件为对应实体对象
     *
     * @return 网关流程yml配置文件对应实体对象
     */
    private GatewayModel getGatewayModel() {
        try {
            File file = this.getConfigFile().getFile();
            return YamlUtil.getObject(file, GatewayModel.PREFIX, GatewayModel.class);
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
