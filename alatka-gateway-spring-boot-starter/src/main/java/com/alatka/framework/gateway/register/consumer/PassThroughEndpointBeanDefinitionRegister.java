package com.alatka.framework.gateway.register.consumer;

import com.alatka.framework.gateway.model.ConsumerEndpointModel;
import org.springframework.integration.handler.BridgeHandler;
import org.springframework.messaging.MessageHandler;

public class PassThroughEndpointBeanDefinitionRegister extends ConsumerEndpointBeanDefinitionRegister {

    private static final String ALIAS_NAME = "passThrough";

    @Override
    protected MessageHandler buildMessageHandler(ConsumerEndpointModel param) {
        BridgeHandler handler = new BridgeHandler();
        handler.setOutputChannelName(param.getOutputChannel());
        return handler;
    }

    @Override
    protected String aliasName() {
        return ALIAS_PREFIX + ALIAS_NAME;
    }
}
