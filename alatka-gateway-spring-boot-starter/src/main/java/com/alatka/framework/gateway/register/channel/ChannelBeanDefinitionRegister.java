package com.alatka.framework.gateway.register.channel;

import com.alatka.framework.gateway.model.ChannelModel;
import com.alatka.framework.gateway.register.BeanDefinitionRegister;

public abstract class ChannelBeanDefinitionRegister<T extends ChannelModel> extends BeanDefinitionRegister<T> {

    protected static final String ALIAS_PREFIX = "channel.";

}
