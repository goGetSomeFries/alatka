package com.alatka.framework.gateway.register;

import com.alatka.framework.gateway.model.SocketModel;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.ip.config.TcpConnectionFactoryFactoryBean;

public class TcpConnectionFactoryFactoryBeanBeanDefinitionRegister extends BeanDefinitionRegister<SocketModel> {
    @Override
    protected BeanDefinition doRegister(SocketModel param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(TcpConnectionFactoryFactoryBean.class, TcpConnectionFactoryFactoryBean::new)
                .addPropertyValue("type", "server")
                .addPropertyValue("port", param.getPort())
                .addPropertyValue("connectTimeout", param.getConnectTimeout() / 1000)
                .addPropertyValue("soTimeout", param.getReadTimeout())
                .addPropertyValue("usingNio", param.getUsingNio())
                .addPropertyValue("soKeepAlive", null)
                .addPropertyValue("singleUse", null)
                .addPropertyReference("taskExecutor", null);
        return builder.getBeanDefinition();
    }

    @Override
    protected String beanName() {
        return "tcpConnectionFactoryFactoryBean";
    }
}
