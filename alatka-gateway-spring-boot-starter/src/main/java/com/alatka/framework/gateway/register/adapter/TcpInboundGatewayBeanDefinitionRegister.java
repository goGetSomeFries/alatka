package com.alatka.framework.gateway.register.adapter;

import com.alatka.framework.gateway.model.TcpChannelAdapterModel;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.ip.tcp.TcpInboundGateway;

public class TcpInboundGatewayBeanDefinitionRegister extends GatewayBeanDefinitionRegister<TcpChannelAdapterModel> {

    @Override
    protected BeanDefinitionBuilder doRegister(TcpChannelAdapterModel param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), TcpInboundGateway::new)
                .addPropertyValue("clientMode", param.getClientMode())
                .addPropertyReference("connectionFactory", param.getSource());
        return builder;
    }

    @Override
    protected Class<TcpInboundGateway> beanClass() {
        return TcpInboundGateway.class;
    }
}