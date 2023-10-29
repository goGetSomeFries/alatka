package com.alatka.gateway.component.channel;

import com.alatka.gateway.property.ChannelProperty;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.channel.QueueChannel;

import java.util.Map;

public class QueueChannelBeanDefinitionRegister extends PollableChannelBeanDefinitionRegister<ChannelProperty> {

    public static final String ALIAS_NAME = ALIAS_PREFIX + "queue";

    private static final String KEY_CAPACITY = "capacity";

    @Override
    protected BeanDefinitionBuilder doRegister(ChannelProperty param) {
        Map<String, String> params = param.getParams();
        int capacity = params.get(KEY_CAPACITY) == null ? Integer.MAX_VALUE : Integer.parseInt(params.get(KEY_CAPACITY));
        return BeanDefinitionBuilder.genericBeanDefinition(beanClass(), () -> new QueueChannel(capacity))
                .addConstructorArgValue(capacity);
    }

    @Override
    protected Class<QueueChannel> beanClass() {
        return QueueChannel.class;
    }

}
