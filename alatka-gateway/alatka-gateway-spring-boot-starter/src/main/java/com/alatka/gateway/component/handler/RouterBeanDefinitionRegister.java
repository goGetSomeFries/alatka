package com.alatka.gateway.component.handler;

import com.alatka.gateway.model.MessageHandlerModel;
import com.alatka.gateway.property.HandlerProperty;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.integration.router.RecipientListRouter;

import java.util.HashMap;
import java.util.Map;

public class RouterBeanDefinitionRegister extends MessageHandlerBeanDefinitionRegister<HandlerProperty> {

    public static final String ALIAS_NAME = ALIAS_PREFIX + "router";

    @Override
    protected BeanDefinitionBuilder doRegister(HandlerProperty param) {
        Map<String, String> map = new HashMap<>();
        map.put(param.getOutputChannel(), null);
        map.putAll(param.getParams());
        BeanDefinitionBuilder builder = BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), RecipientListRouter::new)
                .addPropertyValue("recipientMappings", map);
        return builder;
    }

    @Override
    protected void postRegister(BeanDefinitionBuilder builder, MessageHandlerModel param) {
        // 覆盖父类实现
        // do nothing
    }

    @Override
    protected Class<RecipientListRouter> beanClass() {
        return RecipientListRouter.class;
    }

}
