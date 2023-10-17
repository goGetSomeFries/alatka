package com.alatka.framework.gateway.config;

import com.alatka.framework.gateway.register.adapter.HttpRequestHandlingMessagingGatewayBeanDefinitionRegister;
import com.alatka.framework.gateway.register.channel.DirectChannelBeanDefinitionRegister;
import com.alatka.framework.gateway.register.consumer.ConsumerEndpointBeanDefinitionRegister;
import com.alatka.framework.gateway.register.handler.LoggerBeanDefinitionRegister;
import com.alatka.framework.gateway.register.handler.PassThroughBeanDefinitionRegister;
import com.alatka.framework.gateway.register.handler.TransformerBeanDefinitionRegister;
import com.alatka.framework.gateway.register.handler.adapter.TcpOutboundGatewayBeanDefinitionRegister;
import com.alatka.framework.gateway.register.support.PollerMetadataBeanDefinitionRegister;
import com.alatka.framework.gateway.register.support.TaskExecutorBeanDefinitionRegister;
import com.alatka.framework.gateway.register.support.TcpConnectionFactoryFactoryBeanBeanDefinitionRegister;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author ybliu
 */
@Configuration
public class BeanDefinitionRegisterConfig {

    // support
    @Bean
    public TaskExecutorBeanDefinitionRegister taskExecutorBeanDefinitionRegister() {
        return new TaskExecutorBeanDefinitionRegister();
    }

    @Bean
    public PollerMetadataBeanDefinitionRegister pollerMetadataBeanDefinitionRegister() {
        return new PollerMetadataBeanDefinitionRegister();
    }

    @Bean
    public TcpConnectionFactoryFactoryBeanBeanDefinitionRegister tcpConnectionFactoryFactoryBeanBeanDefinitionRegister() {
        return new TcpConnectionFactoryFactoryBeanBeanDefinitionRegister();
    }
    // =====================================

    // channel
    @Bean({"directChannelBeanDefinitionRegister", DirectChannelBeanDefinitionRegister.ALIAS_NAME})
    public DirectChannelBeanDefinitionRegister directChannelBeanDefinitionRegister() {
        return new DirectChannelBeanDefinitionRegister();
    }
    // =====================================

    // channel adapter
    @Bean
    public HttpRequestHandlingMessagingGatewayBeanDefinitionRegister httpRequestHandlingMessagingGatewayBeanDefinitionRegister() {
        return new HttpRequestHandlingMessagingGatewayBeanDefinitionRegister();
    }

    @Bean
    public TcpOutboundGatewayBeanDefinitionRegister tcpOutboundGatewayBeanDefinitionRegister() {
        return new TcpOutboundGatewayBeanDefinitionRegister();
    }
    // =====================================

    // handler
    @Bean({"passThroughBeanDefinitionRegister", PassThroughBeanDefinitionRegister.ALIAS_NAME})
    public PassThroughBeanDefinitionRegister passThroughBeanDefinitionRegister() {
        return new PassThroughBeanDefinitionRegister();
    }

    @Bean({"loggerBeanDefinitionRegister", LoggerBeanDefinitionRegister.ALIAS_NAME})
    public LoggerBeanDefinitionRegister loggerBeanDefinitionRegister() {
        return new LoggerBeanDefinitionRegister();
    }

    @Bean({"transformerBeanDefinitionRegister", TransformerBeanDefinitionRegister.ALIAS_NAME})
    public TransformerBeanDefinitionRegister transformerBeanDefinitionRegister() {
        return new TransformerBeanDefinitionRegister();
    }
    // =====================================

    // consumer endpoint
    @Bean
    public ConsumerEndpointBeanDefinitionRegister consumerEndpointBeanDefinitionRegister() {
        return new ConsumerEndpointBeanDefinitionRegister();

    }
}
