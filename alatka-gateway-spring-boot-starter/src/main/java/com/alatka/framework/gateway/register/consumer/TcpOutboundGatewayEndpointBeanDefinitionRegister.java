package com.alatka.framework.gateway.register.consumer;

import com.alatka.framework.gateway.model.ConsumerEndpointModel;
import org.springframework.messaging.MessageHandler;

public class TcpOutboundGatewayEndpointBeanDefinitionRegister extends ConsumerEndpointBeanDefinitionRegister {

    @Override
    protected MessageHandler buildMessageHandler(ConsumerEndpointModel param) {
//        handler.setOutputChannelName(param.getOutputChannel());
//        return handler;
        return null;
    }
}
