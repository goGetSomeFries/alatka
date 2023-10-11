package com.alatka.framework.gateway.register.handler.adapter;

import com.alatka.framework.gateway.property.HttpProperty;
import com.alatka.framework.gateway.register.handler.MessageHandlerBeanDefinitionRegister;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.http.outbound.HttpRequestExecutingMessageHandler;

public class HttpRequestExecutingMessageHandlerBeanDefinitionRegister extends MessageHandlerBeanDefinitionRegister<HttpProperty> {

    @Override
    protected BeanDefinitionBuilder doRegister(HttpProperty param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), () -> new HttpRequestExecutingMessageHandler(param.getUri()))
                .addConstructorArgValue(param.getUri())
                .addPropertyValue("expectedResponseType", param.getBodyType())
                .addPropertyValue("httpMethod", param.getHttpMethod());
        return builder;
    }

    @Override
    protected Class<HttpRequestExecutingMessageHandler> beanClass() {
        return HttpRequestExecutingMessageHandler.class;
    }
}
