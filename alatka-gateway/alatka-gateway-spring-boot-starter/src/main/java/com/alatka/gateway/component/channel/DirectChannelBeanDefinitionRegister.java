package com.alatka.gateway.component.channel;

import com.alatka.gateway.property.ChannelProperty;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.channel.DirectChannel;

public class DirectChannelBeanDefinitionRegister extends SubscribableChannelBeanDefinitionRegister<ChannelProperty> {

    public static final String ALIAS_NAME = ALIAS_PREFIX + "direct";

    @Override
    protected BeanDefinitionBuilder doRegister(ChannelProperty param) {
        return BeanDefinitionBuilder.genericBeanDefinition(beanClass(), DirectChannel::new);
    }

    @Override
    protected Class<DirectChannel> beanClass() {
        return DirectChannel.class;
    }

}
