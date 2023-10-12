package com.alatka.framework.gateway.register.handler.adapter;

import com.alatka.framework.gateway.model.TcpMessageHandlerModel;
import com.alatka.framework.gateway.register.handler.MessageHandlerBeanDefinitionRegister;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.ip.tcp.TcpSendingMessageHandler;

public class TcpSendingMessageHandlerBeanDefinitionRegister extends MessageHandlerBeanDefinitionRegister<TcpMessageHandlerModel> {

    @Override
    protected BeanDefinitionBuilder doRegister(TcpMessageHandlerModel param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), TcpSendingMessageHandler::new)
                .addPropertyValue("clientMode", param.getClientMode())
                .addPropertyReference("connectionFactory", param.getSource());
        return builder;
    }

    @Override
    protected Class<TcpSendingMessageHandler> beanClass() {
        return TcpSendingMessageHandler.class;
    }
}