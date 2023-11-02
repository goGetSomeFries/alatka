package com.alatka.gateway.config;

import com.alatka.gateway.component.channel.DirectChannelBeanDefinitionRegister;
import com.alatka.gateway.component.channel.QueueChannelBeanDefinitionRegister;
import com.alatka.gateway.component.consumer.ConsumerEndpointBeanDefinitionRegister;
import com.alatka.gateway.component.handler.LoggerBeanDefinitionRegister;
import com.alatka.gateway.component.handler.PassThroughBeanDefinitionRegister;
import com.alatka.gateway.component.handler.RouterBeanDefinitionRegister;
import com.alatka.gateway.component.handler.TransformerBeanDefinitionRegister;
import com.alatka.gateway.component.support.PollerMetadataBeanDefinitionRegister;
import com.alatka.gateway.component.support.TaskExecutorBeanDefinitionRegister;
import com.alatka.gateway.component.support.TaskSchedulerBeanDefinitionRegister;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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
    public static TaskSchedulerBeanDefinitionRegister taskSchedulerBeanDefinitionRegister() {
        return new TaskSchedulerBeanDefinitionRegister();
    }

    // =====================================
    // channel
    @Bean({"directChannelBeanDefinitionRegister", DirectChannelBeanDefinitionRegister.ALIAS_NAME})
    public static DirectChannelBeanDefinitionRegister directChannelBeanDefinitionRegister() {
        return new DirectChannelBeanDefinitionRegister();
    }

    @Bean({"queueChannelBeanDefinitionRegister", QueueChannelBeanDefinitionRegister.ALIAS_NAME})
    public static QueueChannelBeanDefinitionRegister queueChannelBeanDefinitionRegister() {
        return new QueueChannelBeanDefinitionRegister();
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

    @Bean({"routerBeanDefinitionRegister", RouterBeanDefinitionRegister.ALIAS_NAME})
    public static RouterBeanDefinitionRegister routerBeanDefinitionRegister() {
        return new RouterBeanDefinitionRegister();
    }

    // =====================================
    // consumer endpoint
    @Bean
    public static ConsumerEndpointBeanDefinitionRegister consumerEndpointBeanDefinitionRegister() {
        return new ConsumerEndpointBeanDefinitionRegister();

    }
}
