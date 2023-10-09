package com.alatka.framework.gateway.register.consumer;

import com.alatka.framework.gateway.model.ConsumerEndpointModel;
import org.springframework.integration.handler.ServiceActivatingHandler;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHandler;

public abstract class ServiceActivatorEndpointBeanDefinitionRegister extends ConsumerEndpointBeanDefinitionRegister {

    @Override
    protected MessageHandler buildMessageHandler(ConsumerEndpointModel param) {
        ServiceActivatingHandler handler = new ServiceActivatingHandler(message -> {
            message.getHeaders().put("param", param);
            return processMessage(message);
        });
        handler.setOutputChannelName(param.getOutputChannel());
        return handler;
    }

    protected abstract Message<?> processMessage(Message<?> message);

}