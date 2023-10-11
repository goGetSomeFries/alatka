package com.alatka.framework.gateway.register.handler;

import com.alatka.framework.gateway.model.MessageHandlerModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.Message;

public class LoggerBeanDefinitionRegister extends ServiceActivatorBeanDefinitionRegister<MessageHandlerModel> {

    private static final String ALIAS_NAME = ALIAS_PREFIX + "logger";

    private final Logger logger = LoggerFactory.getLogger(getClass());

    @Override
    protected Message<?> processMessage(Message<?> message, MessageHandlerModel param) {
        logger.info((String) message.getPayload());
        return message;
    }

    @Override
    protected String aliasName() {
        return ALIAS_NAME;
    }
}
