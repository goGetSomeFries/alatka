package com.alatka.gateway.component.consumer;

import com.alatka.gateway.model.ConsumerEndpointModel;
import com.alatka.gateway.component.BeanDefinitionRegister;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.config.ConsumerEndpointFactoryBean;

public class ConsumerEndpointBeanDefinitionRegister extends BeanDefinitionRegister<ConsumerEndpointModel> {

    @Override
    protected BeanDefinitionBuilder doRegister(ConsumerEndpointModel param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), ConsumerEndpointFactoryBean::new)
                .addPropertyReference("handler", param.getMessageHandler())
                .addPropertyValue("inputChannelName", param.getInputChannel());
        if (param.getPollerMetadata() != null) {
            builder.addPropertyReference("pollerMetadata", param.getPollerMetadata());
        }
        if (param.getTaskScheduler() != null) {
            builder.addPropertyReference("taskScheduler", param.getTaskScheduler());
        }
        return builder;
    }

    @Override
    protected Class<ConsumerEndpointFactoryBean> beanClass() {
        return ConsumerEndpointFactoryBean.class;
    }

    @Override
    protected String beanNameSuffix() {
        return "ConsumerEndpoint";
    }
}
