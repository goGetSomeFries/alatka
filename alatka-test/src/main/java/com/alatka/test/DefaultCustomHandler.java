package com.alatka.test;

import com.alatka.connection.core.support.CustomHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.Message;

public class DefaultCustomHandler implements CustomHandler<Object, Object> {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Object doExecute(Message<Object> message) {
        logger.info("===============================================================");
        return message.getPayload();
    }
}
