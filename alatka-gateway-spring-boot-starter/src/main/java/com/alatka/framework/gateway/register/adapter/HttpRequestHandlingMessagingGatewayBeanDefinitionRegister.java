package com.alatka.framework.gateway.register.adapter;

import com.alatka.framework.gateway.property.HttpServerProperty;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.http.inbound.HttpRequestHandlingMessagingGateway;

public class HttpRequestHandlingMessagingGatewayBeanDefinitionRegister extends GatewayBeanDefinitionRegister<HttpServerProperty> {

    @Override
    protected BeanDefinitionBuilder doRegister(HttpServerProperty param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), HttpRequestHandlingMessagingGateway::new)
                .addPropertyValue("", ""); // TODO
        return builder;
    }

    @Override
    protected Class<HttpRequestHandlingMessagingGateway> beanClass() {
        return HttpRequestHandlingMessagingGateway.class;
    }
}
