package com.alatka.framework.gateway.register.handler;

import com.alatka.framework.gateway.model.MessageHandlerModel;
import com.alatka.framework.gateway.register.BeanDefinitionRegister;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;

/**
 * 构建 {@link org.springframework.messaging.MessageHandler MessageHandler}
 *
 * @param <T>
 * @author ybliu
 */
public abstract class MessageHandlerBeanDefinitionRegister<T extends MessageHandlerModel> extends BeanDefinitionRegister<T> {

    protected static final String ALIAS_PREFIX = "handler.";

    private static final String OUTPUT_CHANNEL = "outputChannelName";

    @Override
    protected void postRegister(BeanDefinitionBuilder builder, MessageHandlerModel param) {
        builder.addPropertyValue(OUTPUT_CHANNEL, param.getOutputChannel());
    }

    @Override
    protected String beanNameSuffix() {
        return "handler";
    }
}
