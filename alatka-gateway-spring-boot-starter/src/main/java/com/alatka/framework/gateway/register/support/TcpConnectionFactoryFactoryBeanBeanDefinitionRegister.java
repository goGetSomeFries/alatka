package com.alatka.framework.gateway.register.support;

import com.alatka.framework.gateway.property.SocketProperty;
import com.alatka.framework.gateway.register.BeanDefinitionRegister;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.integration.ip.config.TcpConnectionFactoryFactoryBean;
import org.springframework.util.StringUtils;

public class TcpConnectionFactoryFactoryBeanBeanDefinitionRegister extends BeanDefinitionRegister<SocketProperty> {

    public TcpConnectionFactoryFactoryBeanBeanDefinitionRegister() {
        super();
    }

    public TcpConnectionFactoryFactoryBeanBeanDefinitionRegister(BeanDefinitionRegistry registry) {
        super(registry);
    }

    @Override
    protected BeanDefinitionBuilder doRegister(SocketProperty param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), TcpConnectionFactoryFactoryBean::new)
                .addPropertyValue("type", param.getServer() ? "server" : "client")
                .addPropertyValue("port", param.getPort())
                .addPropertyValue("connectTimeout", param.getConnectTimeout() / 1000)
                .addPropertyValue("soTimeout", param.getReadTimeout())
                .addPropertyValue("singleUse", param.getSingleUse())
                .addPropertyValue("usingNio", param.getUsingNio())
                .addPropertyValue("usingDirectBuffers", param.getUsingDirectBuffers())
                .addPropertyValue("soKeepAlive", param.getSoKeepAlive())
                .addPropertyValue("backlog", param.getBacklog())
                .addPropertyValue("soTcpNoDelay", param.getSoTcpNoDelay())
                .addPropertyValue("soLinger", param.getSoLinger());
        if (StringUtils.hasText(param.getHost())) {
            builder.addPropertyValue("host", param.getHost());
        }
        if (param.getSoSendBufferSize() != null) {
            builder.addPropertyValue("soSendBufferSize", param.getSoSendBufferSize());
        }
        if (param.getSoReceiveBufferSize() != null) {
            builder.addPropertyValue("soReceiveBufferSize", param.getSoReceiveBufferSize());
        }
        builder.addPropertyReference("serializer", param.getSerializer());
        builder.addPropertyReference("deserializer", param.getDeserializer());
        builder.addPropertyReference("tcpMessageMapper", param.getTcpMessageMapper());
        if (param.getTaskExecutor() != null) {
            builder.addPropertyReference("taskExecutor", param.getTaskExecutor());
        }
        return builder;
    }

    @Override
    protected Class<TcpConnectionFactoryFactoryBean> beanClass() {
        return TcpConnectionFactoryFactoryBean.class;
    }
}
