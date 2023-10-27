package com.alatka.gateway.component.channel;

import com.alatka.gateway.property.ChannelProperty;

public abstract class SubscribableChannelBeanDefinitionRegister<T extends ChannelProperty> extends ChannelBeanDefinitionRegister<T> {

    public static final String ALIAS_PREFIX = "subscribableChannel.";

    @Override
    ChannelProperty.ChannelType type() {
        return ChannelProperty.ChannelType.SUBSCRIBABLE;
    }
}
