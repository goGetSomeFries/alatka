package com.alatka.framework.gateway.register.adapter;

import com.alatka.framework.gateway.model.ChannelAdapterModel;
import com.alatka.framework.gateway.register.BeanDefinitionRegister;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;

public abstract class ChannelAdapterBeanDefinitionRegister<T extends ChannelAdapterModel> extends BeanDefinitionRegister<T> {

    private static final String OUTPUT_CHANNEL_NAME = "outputChannelName";

    @Override
    protected void postRegister(BeanDefinitionBuilder builder, ChannelAdapterModel param) {
        builder.addPropertyValue(OUTPUT_CHANNEL_NAME, param.getOutputChannel());
    }

}
