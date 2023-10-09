package com.alatka.framework.gateway.register.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.Message;

public class LoggerEndpointBeanDefinitionRegister extends ServiceActivatorEndpointBeanDefinitionRegister {

    private final Logger logger = LoggerFactory.getLogger(getClass());

    private static final String ALIAS_NAME = "logger";

    @Override
    protected Message<?> processMessage(Message<?> message) {
        logger.info((String) message.getPayload());
        return message;
    }

    @Override
    protected String aliasName() {
        return ALIAS_PREFIX + ALIAS_NAME;
    }
}
