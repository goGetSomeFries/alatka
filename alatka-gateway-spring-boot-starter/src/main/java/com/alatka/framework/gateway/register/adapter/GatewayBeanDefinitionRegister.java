package com.alatka.framework.gateway.register.adapter;

import com.alatka.framework.gateway.model.ChannelAdapterModel;
import com.alatka.framework.gateway.register.BeanDefinitionRegister;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;

public abstract class GatewayBeanDefinitionRegister<T extends ChannelAdapterModel> extends BeanDefinitionRegister<T> {

    private static final String REQUEST_CHANNEL = "requestChannelName";
    private static final String REPLY_CHANNEL = "replyChannelName";

    @Override
    protected void postRegister(BeanDefinitionBuilder builder, ChannelAdapterModel param) {
        builder.addPropertyValue(REQUEST_CHANNEL, param.getOutputChannel());
        builder.addPropertyValue(REPLY_CHANNEL, param.getInputChannel());
    }

}
