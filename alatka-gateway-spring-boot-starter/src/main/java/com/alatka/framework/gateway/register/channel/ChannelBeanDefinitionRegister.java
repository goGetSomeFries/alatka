package com.alatka.framework.gateway.register.channel;

import com.alatka.framework.gateway.property.ChannelProperty;
import com.alatka.framework.gateway.register.BeanDefinitionRegister;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;

public abstract class ChannelBeanDefinitionRegister<T extends ChannelProperty> extends BeanDefinitionRegister<T> {

    protected static final String ALIAS_PREFIX = "channel.";

    @Override
    protected void postRegister(BeanDefinitionBuilder builder, T param) {
        if (param.getTypes() != null && !param.getTypes().isEmpty()) {
            builder.addPropertyValue("dataTypes", param.getTypes().toArray(new Class[0]));
        }
    }
}
