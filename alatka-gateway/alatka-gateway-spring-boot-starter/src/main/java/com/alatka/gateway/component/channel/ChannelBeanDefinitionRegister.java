package com.alatka.gateway.component.channel;

import com.alatka.gateway.property.ChannelProperty;
import com.alatka.gateway.component.BeanDefinitionRegister;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;

public abstract class ChannelBeanDefinitionRegister<T extends ChannelProperty> extends BeanDefinitionRegister<T> {

    @Override
    protected void postRegister(BeanDefinitionBuilder builder, T param) {
        if (param.getClasses() != null && !param.getClasses().isEmpty()) {
            builder.addPropertyValue("dataTypes", param.getClasses().toArray(new Class[0]));
        }
    }

    abstract ChannelProperty.ChannelType type();
}
