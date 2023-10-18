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
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.http.inbound.HttpRequestHandlingMessagingGateway;
import org.springframework.integration.ip.config.TcpConnectionFactoryFactoryBean;
import org.springframework.integration.ip.tcp.TcpOutboundGateway;

/**
 * @author ybliu
 */
@Configuration
public class BeanDefinitionRegisterConfig {

    // support
    @Bean
    public static TaskExecutorBeanDefinitionRegister taskExecutorBeanDefinitionRegister() {
        return new TaskExecutorBeanDefinitionRegister();
    }

    @Bean
    public static PollerMetadataBeanDefinitionRegister pollerMetadataBeanDefinitionRegister() {
        return new PollerMetadataBeanDefinitionRegister();
    }

    @Bean
    @ConditionalOnClass(TcpConnectionFactoryFactoryBean.class)
    public static TcpConnectionFactoryFactoryBeanBeanDefinitionRegister tcpConnectionFactoryFactoryBeanBeanDefinitionRegister() {
        return new TcpConnectionFactoryFactoryBeanBeanDefinitionRegister();
    }
    // =====================================

    // channel
    @Bean({"directChannelBeanDefinitionRegister", DirectChannelBeanDefinitionRegister.ALIAS_NAME})
    public static DirectChannelBeanDefinitionRegister directChannelBeanDefinitionRegister() {
        return new DirectChannelBeanDefinitionRegister();
    }
    // =====================================

    // channel adapter
    @Bean
    @ConditionalOnClass(HttpRequestHandlingMessagingGateway.class)
    public static HttpRequestHandlingMessagingGatewayBeanDefinitionRegister httpRequestHandlingMessagingGatewayBeanDefinitionRegister() {
        return new HttpRequestHandlingMessagingGatewayBeanDefinitionRegister();
    }

    @Bean
    @ConditionalOnClass(TcpOutboundGateway.class)
    public static TcpOutboundGatewayBeanDefinitionRegister tcpOutboundGatewayBeanDefinitionRegister() {
        return new TcpOutboundGatewayBeanDefinitionRegister();
    }
    // =====================================

    // handler
    @Bean({"passThroughBeanDefinitionRegister", PassThroughBeanDefinitionRegister.ALIAS_NAME})
    public static PassThroughBeanDefinitionRegister passThroughBeanDefinitionRegister() {
        return new PassThroughBeanDefinitionRegister();
    }

    @Bean({"loggerBeanDefinitionRegister", LoggerBeanDefinitionRegister.ALIAS_NAME})
    public static LoggerBeanDefinitionRegister loggerBeanDefinitionRegister() {
        return new LoggerBeanDefinitionRegister();
    }

    @Bean({"transformerBeanDefinitionRegister", TransformerBeanDefinitionRegister.ALIAS_NAME})
    public static TransformerBeanDefinitionRegister transformerBeanDefinitionRegister() {
        return new TransformerBeanDefinitionRegister();
    }
    // =====================================

    // consumer endpoint
    @Bean
    public static ConsumerEndpointBeanDefinitionRegister consumerEndpointBeanDefinitionRegister() {
        return new ConsumerEndpointBeanDefinitionRegister();

    }
}
