package com.alatka.framework.gateway.register.handler;

import com.alatka.framework.gateway.property.HandlerProperty;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.handler.ServiceActivatingHandler;
import org.springframework.messaging.Message;

public abstract class ServiceActivatorBeanDefinitionRegister<T extends HandlerProperty> extends MessageHandlerBeanDefinitionRegister<T> {

    @Override
    protected BeanDefinitionBuilder doRegister(T param) {
        return BeanDefinitionBuilder.genericBeanDefinition(beanClass(),
                () -> new ServiceActivatingHandler(message -> processMessage(message, param)));
    }

    @Override
    protected Class<ServiceActivatingHandler> beanClass() {
        return ServiceActivatingHandler.class;
    }

    protected abstract Message<?> processMessage(Message<?> message, T param);

}