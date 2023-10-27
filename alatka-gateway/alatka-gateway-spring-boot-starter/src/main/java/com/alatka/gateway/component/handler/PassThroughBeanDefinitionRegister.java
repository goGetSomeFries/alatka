package com.alatka.gateway.component.handler;

import com.alatka.gateway.property.HandlerProperty;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.handler.BridgeHandler;

public class PassThroughBeanDefinitionRegister extends MessageHandlerBeanDefinitionRegister<HandlerProperty> {

    public static final String ALIAS_NAME = ALIAS_PREFIX + "passThrough";

    @Override
    protected BeanDefinitionBuilder doRegister(HandlerProperty param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), BridgeHandler::new);
        return builder;
    }

    @Override
    protected Class<BridgeHandler> beanClass() {
        return BridgeHandler.class;
    }

}
