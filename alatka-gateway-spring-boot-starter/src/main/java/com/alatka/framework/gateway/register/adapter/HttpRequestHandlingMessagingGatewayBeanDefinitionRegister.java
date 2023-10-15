package com.alatka.framework.gateway.register.adapter;

import com.alatka.framework.gateway.property.HttpServerProperty;
import com.alatka.framework.tool.Validator;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.http.HttpMethod;
import org.springframework.integration.http.inbound.HttpRequestHandlingMessagingGateway;
import org.springframework.integration.http.inbound.RequestMapping;
import org.springframework.validation.beanvalidation.SpringValidatorAdapter;

public class HttpRequestHandlingMessagingGatewayBeanDefinitionRegister extends GatewayBeanDefinitionRegister<HttpServerProperty> {

    @Override
    protected BeanDefinitionBuilder doRegister(HttpServerProperty param) {
        RequestMapping requestMapping = new RequestMapping();
        requestMapping.setPathPatterns(param.getPaths().toArray(new String[0]));
        requestMapping.setMethods(param.getMethods().toArray(new HttpMethod[0]));

        return BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), HttpRequestHandlingMessagingGateway::new)
                .addPropertyValue("validator", new SpringValidatorAdapter(Validator.VALIDATOR))
                .addPropertyValue("requestMapping", requestMapping)
                .addPropertyValue("requestPayloadTypeClass", param.getBodyType());
    }

    @Override
    protected Class<HttpRequestHandlingMessagingGateway> beanClass() {
        return HttpRequestHandlingMessagingGateway.class;
    }
}
