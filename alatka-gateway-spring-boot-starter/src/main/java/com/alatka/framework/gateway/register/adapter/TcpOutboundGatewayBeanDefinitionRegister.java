package com.alatka.framework.gateway.register.adapter;

import com.alatka.framework.gateway.model.TcpChannelAdapterModel;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.ip.tcp.TcpOutboundGateway;

public class TcpOutboundGatewayBeanDefinitionRegister extends ChannelAdapterBeanDefinitionRegister<TcpChannelAdapterModel> {

    @Override
    protected BeanDefinitionBuilder doRegister(TcpChannelAdapterModel param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), TcpOutboundGateway::new)
                .addPropertyReference("connectionFactory", param.getSource())
                .addPropertyValue("replyChannelName", param.getResponseChannel());
        return builder;
    }

    @Override
    protected Class<TcpOutboundGateway> beanClass() {
        return TcpOutboundGateway.class;
    }
}