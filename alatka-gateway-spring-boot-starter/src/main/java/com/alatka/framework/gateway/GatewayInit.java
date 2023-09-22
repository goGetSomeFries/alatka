package com.alatka.framework.gateway;

import com.alatka.framework.gateway.model.*;
import com.alatka.framework.tool.YamlUtil;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.core.io.ClassPathResource;
import org.springframework.integration.ip.config.TcpConnectionFactoryFactoryBean;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystemNotFoundException;
import java.util.stream.Stream;

public class GatewayInit implements BeanDefinitionRegistryPostProcessor, ApplicationContextAware {

    private static final String CONFIG_FILE_NAME_PREFIX = "gateway";
    private static final String[] CONFIG_FILE_NAME_SUFFIX = {".yml", ".yaml"};

    private ApplicationContext applicationContext;
    private ConfigurableListableBeanFactory beanFactory;
    private BeanDefinitionRegistry registry;

    @Override
    public void postProcessBeanDefinitionRegistry(BeanDefinitionRegistry beanDefinitionRegistry) throws BeansException {
        if (beanDefinitionRegistry instanceof ConfigurableListableBeanFactory) {
            this.beanFactory = (ConfigurableListableBeanFactory) beanDefinitionRegistry;
        }
        this.registry = beanDefinitionRegistry;

        GatewayModel model = this.getGatewayModel();
        for (RouteModel route : model.getRoutes()) {
            this.registerUpstream(route.getUpstream());
            this.registerDownstream(route.getDownstream());
        }

    }

    private void registerUpstream(UpstreamModel model) {
        SocketModel socketModel = model.getSocket();
        if (socketModel.getEnabled()) {
            if (socketModel.getType() == SocketModel.Type.TWO_WAY) {
            } else if (socketModel.getType() == SocketModel.Type.ONE_WAY) {

            }
        }
    }

    private void registerDownstream(DownstreamModel model) {

    }

    private void registerTcpConnectionFactoryFactoryBean(String id, SocketModel model) {
        BeanDefinitionBuilder beanDefinitionBuilder = BeanDefinitionBuilder
                .genericBeanDefinition(TcpConnectionFactoryFactoryBean.class, TcpConnectionFactoryFactoryBean::new)
                .addPropertyValue("type", "server")
                .addPropertyValue("port", model.getPort())
                .addPropertyValue("connectTimeout", model.getConnectTimeout() / 1000)
                .addPropertyValue("soTimeout", model.getReadTimeout())
                .addPropertyValue("usingNio", model.getUsingNio())
                .addPropertyValue("soKeepAlive", null)
                .addPropertyValue("singleUse", null);
        this.registry.registerBeanDefinition("", beanDefinitionBuilder.getBeanDefinition());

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
                .orElseThrow(() -> new FileSystemNotFoundException(CONFIG_FILE_NAME_SUFFIX + "配置文件未找到"));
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
