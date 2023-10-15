package com.alatka.framework.gateway.register.channel;

import com.alatka.framework.gateway.property.ChannelProperty;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.channel.DirectChannel;

public class DirectChannelBeanDefinitionRegister extends SubscribableChannelBeanDefinitionRegister<ChannelProperty> {

    public static final String ALIAS_NAME = ALIAS_PREFIX + "direct";

    @Override
    protected BeanDefinitionBuilder doRegister(ChannelProperty param) {
        return BeanDefinitionBuilder.genericBeanDefinition(beanClass(), DirectChannel::new);
        // TODO
//                .addPropertyValue("maxSubscribers", null);
    }

    @Override
    protected Class<DirectChannel> beanClass() {
        return DirectChannel.class;
    }

}
