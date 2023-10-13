package com.alatka.framework.gateway.register.consumer;

import com.alatka.framework.gateway.model.ConsumerEndpointModel;
import com.alatka.framework.gateway.register.BeanDefinitionRegister;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.config.ConsumerEndpointFactoryBean;

public abstract class ConsumerEndpointBeanDefinitionRegister<T extends ConsumerEndpointModel> extends BeanDefinitionRegister<T> {

    @Override
    protected BeanDefinitionBuilder doRegister(ConsumerEndpointModel param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), ConsumerEndpointFactoryBean::new)
                .addPropertyReference("handler", param.getMessageHandler())
                .addPropertyReference("pollerMetadata", param.getPollerMetadata())
                .addPropertyReference("taskScheduler", param.getTaskScheduler())
                .addPropertyValue("inputChannelName", param.getInputChannel());
        return builder;
    }

    @Override
    protected Class<ConsumerEndpointFactoryBean> beanClass() {
        return ConsumerEndpointFactoryBean.class;
    }

    @Override
    protected String beanClassName() {
        return "ConsumerEndpoint";
    }
}
