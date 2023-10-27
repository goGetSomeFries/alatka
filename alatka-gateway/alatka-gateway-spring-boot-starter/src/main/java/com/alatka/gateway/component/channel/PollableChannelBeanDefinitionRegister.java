package com.alatka.gateway.component.channel;

import com.alatka.gateway.property.ChannelProperty;

public abstract class PollableChannelBeanDefinitionRegister<T extends ChannelProperty> extends ChannelBeanDefinitionRegister<T> {

    public static final String ALIAS_PREFIX = "pollableChannel.";

    @Override
    ChannelProperty.ChannelType type() {
        return ChannelProperty.ChannelType.POLLABLE;
    }
}
