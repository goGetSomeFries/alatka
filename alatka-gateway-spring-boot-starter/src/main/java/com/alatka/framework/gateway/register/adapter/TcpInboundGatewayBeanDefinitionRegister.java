package com.alatka.framework.gateway.register.adapter;

import com.alatka.framework.gateway.model.TcpChannelAdapterModel;
import com.alatka.framework.gateway.register.adapter.ChannelAdapterBeanDefinitionRegister;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.ip.tcp.TcpInboundGateway;

public class TcpInboundGatewayBeanDefinitionRegister extends ChannelAdapterBeanDefinitionRegister<TcpChannelAdapterModel> {

    @Override
    protected BeanDefinitionBuilder doRegister(TcpChannelAdapterModel param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), TcpInboundGateway::new)
                .addPropertyValue("clientMode", param.getClientMode())
                .addPropertyReference("connectionFactory", param.getSource())
                .addPropertyValue("requestChannelName", param.getRequestChannel())
                .addPropertyValue("replyChannelName", param.getResponseChannel());
        return builder;
    }

    @Override
    protected Class<TcpInboundGateway> beanClass() {
        return TcpInboundGateway.class;
    }
}