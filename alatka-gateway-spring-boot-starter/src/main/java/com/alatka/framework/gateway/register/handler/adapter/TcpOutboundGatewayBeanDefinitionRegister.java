package com.alatka.framework.gateway.register.handler.adapter;

import com.alatka.framework.gateway.model.TcpMessageHandlerModel;
import com.alatka.framework.gateway.register.handler.MessageHandlerBeanDefinitionRegister;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.ip.tcp.TcpOutboundGateway;

public class TcpOutboundGatewayBeanDefinitionRegister extends MessageHandlerBeanDefinitionRegister<TcpMessageHandlerModel> {

    @Override
    protected BeanDefinitionBuilder doRegister(TcpMessageHandlerModel param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), TcpOutboundGateway::new)
                .addPropertyReference("connectionFactory", param.getSource());
        return builder;
    }

    @Override
    protected Class<TcpOutboundGateway> beanClass() {
        return TcpOutboundGateway.class;
    }
}