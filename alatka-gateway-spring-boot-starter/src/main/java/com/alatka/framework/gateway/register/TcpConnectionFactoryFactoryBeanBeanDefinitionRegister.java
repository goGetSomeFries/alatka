package com.alatka.framework.gateway.register;

import com.alatka.framework.gateway.model.SocketModel;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.ip.config.TcpConnectionFactoryFactoryBean;
import org.springframework.util.StringUtils;

public class TcpConnectionFactoryFactoryBeanBeanDefinitionRegister extends BeanDefinitionRegister<SocketModel> {
    @Override
    protected BeanDefinition doRegister(SocketModel param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(TcpConnectionFactoryFactoryBean.class, TcpConnectionFactoryFactoryBean::new)
                .addPropertyValue("port", param.getPort())
                .addPropertyValue("connectTimeout", param.getConnectTimeout() / 1000)
                .addPropertyValue("soTimeout", param.getReadTimeout())
                .addPropertyValue("type", param.getServer() ? "server" : "client");
        if (StringUtils.hasText(param.getHost())) {
            builder.addPropertyValue("host", param.getHost());
        }
        if (param.getUsingNio() != null) {
            builder.addPropertyValue("usingNio", param.getUsingNio());
        }
        if (param.getSoKeepAlive() != null) {
            builder.addPropertyValue("soKeepAlive", param.getSoKeepAlive());
        }
        if (param.getSingleUse() != null) {
            builder.addPropertyValue("singleUse", param.getSingleUse());
        }
        builder.addPropertyReference("taskExecutor", null);
        return builder.getBeanDefinition();
    }

    @Override
    protected String beanName() {
        return "tcpConnectionFactoryFactoryBean";
    }
}
