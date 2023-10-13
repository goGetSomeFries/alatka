package com.alatka.framework.gateway.register.channel;

import com.alatka.framework.gateway.register.BeanDefinitionRegister;

public abstract class PollableChannelBeanDefinitionRegister<T> extends BeanDefinitionRegister<T> {

    public static final String ALIAS_PREFIX = "pollableChannel.";

}
