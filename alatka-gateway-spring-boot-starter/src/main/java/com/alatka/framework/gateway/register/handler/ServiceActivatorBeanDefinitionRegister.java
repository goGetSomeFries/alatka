package com.alatka.framework.gateway.register.handler;

import com.alatka.framework.gateway.model.MessageHandlerModel;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.handler.ServiceActivatingHandler;
import org.springframework.messaging.Message;

public abstract class ServiceActivatorBeanDefinitionRegister<T extends MessageHandlerModel> extends MessageHandlerBeanDefinitionRegister<T> {

    @Override
    protected BeanDefinitionBuilder doRegister(T param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(),
                        () -> new ServiceActivatingHandler(message -> processMessage(message, param)))
                .addPropertyValue("outputChannelName", param.getOutputChannel());
        return builder;
    }

    @Override
    protected Class<ServiceActivatingHandler> beanClass() {
        return ServiceActivatingHandler.class;
    }

    protected abstract Message<?> processMessage(Message<?> message, T param);

}