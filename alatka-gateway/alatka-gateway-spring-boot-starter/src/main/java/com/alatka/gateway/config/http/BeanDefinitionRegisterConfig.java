package com.alatka.gateway.config.http;

import com.alatka.gateway.component.adapter.HttpRequestHandlingMessagingGatewayBeanDefinitionRegister;
import com.alatka.gateway.component.handler.adapter.HttpRequestExecutingMessageHandlerBeanDefinitionRegister;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.http.inbound.HttpRequestHandlingMessagingGateway;
import org.springframework.integration.http.outbound.HttpRequestExecutingMessageHandler;

/**
 * @author ybliu
 */
@Configuration
public class BeanDefinitionRegisterConfig {

    @Bean
    @ConditionalOnClass(HttpRequestHandlingMessagingGateway.class)
    public static HttpRequestHandlingMessagingGatewayBeanDefinitionRegister
    httpRequestHandlingMessagingGatewayBeanDefinitionRegister() {
        return new HttpRequestHandlingMessagingGatewayBeanDefinitionRegister();
    }

    @Bean
    @ConditionalOnClass(HttpRequestExecutingMessageHandler.class)
    public static HttpRequestExecutingMessageHandlerBeanDefinitionRegister
    httpRequestExecutingMessageHandlerBeanDefinitionRegister() {
        return new HttpRequestExecutingMessageHandlerBeanDefinitionRegister();
    }
}
