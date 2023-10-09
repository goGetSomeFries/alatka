package com.alatka.framework.gateway.register.consumer;

import com.alatka.framework.gateway.model.ConsumerEndpointModel;
import com.alatka.framework.gateway.register.BeanDefinitionRegister;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.config.ConsumerEndpointFactoryBean;
import org.springframework.messaging.MessageHandler;

public abstract class ConsumerEndpointBeanDefinitionRegister<T extends ConsumerEndpointModel> extends BeanDefinitionRegister<T> {

    protected static final String ALIAS_PREFIX = "processor.";

    protected abstract MessageHandler buildMessageHandler(ConsumerEndpointModel param);

    @Override
    protected BeanDefinitionBuilder doRegister(ConsumerEndpointModel param) {
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), ConsumerEndpointFactoryBean::new)
                .addPropertyValue("handler", this.buildMessageHandler(param))
                .addPropertyValue("inputChannelName", param.getInputChannel());
        return builder;
    }

    @Override
    protected Class<ConsumerEndpointFactoryBean> beanClass() {
        return ConsumerEndpointFactoryBean.class;
    }

}
