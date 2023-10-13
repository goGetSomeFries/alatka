package com.alatka.framework.gateway.register;

import com.alatka.framework.gateway.model.ChannelAdapterModel;
import com.alatka.framework.gateway.model.ConsumerEndpointModel;
import com.alatka.framework.gateway.model.MessageHandlerModel;
import com.alatka.framework.gateway.property.ChannelProperty;
import com.alatka.framework.gateway.register.adapter.ChannelAdapterBeanDefinitionRegister;
import com.alatka.framework.gateway.register.channel.SubscribableChannelBeanDefinitionRegister;
import com.alatka.framework.gateway.register.consumer.ConsumerEndpointBeanDefinitionRegister;
import com.alatka.framework.gateway.register.handler.MessageHandlerBeanDefinitionRegister;
import org.springframework.beans.factory.BeanFactory;

public class BeanDefinitionRegisterUtil {

    private static BeanFactory beanFactory;

    public static void init(BeanFactory beanFactory) {
        BeanDefinitionRegisterUtil.beanFactory = beanFactory;
    }

    public static String registerChannel(String aliasName, ChannelProperty model, String prefix) {
        return registerByAlias(aliasName, SubscribableChannelBeanDefinitionRegister.class, model, prefix, true);
    }

    public static void registerConsumerEndpoint(ConsumerEndpointModel model, String prefix) {
        registerByType(ConsumerEndpointBeanDefinitionRegister.class, model, prefix, false);
    }

    public static <C extends ChannelAdapterBeanDefinitionRegister>
    String registerChannelAdapter(Class<C> registerClass, ChannelAdapterModel model, String prefix, boolean custom) {
        return registerByType(registerClass, model, prefix, custom);
    }

    public static <C extends MessageHandlerBeanDefinitionRegister>
    String registerMessageHandler(Class<C> registerClass, MessageHandlerModel model, String prefix) {
        return registerByType(registerClass, model, prefix, false);
    }

    public static String registerMessageHandler(String aliasName, MessageHandlerModel model, String prefix) {
        return registerByAlias(aliasName, MessageHandlerBeanDefinitionRegister.class, model, prefix, true);
    }

    public static <C extends BeanDefinitionRegister, T>
    String registerSupport(Class<C> registerClass, T model, String prefix, boolean custom) {
        return registerByType(registerClass, model, prefix, custom);
    }

    private static <C extends BeanDefinitionRegister, T>
    String registerByType(Class<C> registerClass, T model, String prefix, boolean custom) {
        return beanFactory.getBean(registerClass).register(model, prefix, custom);
    }

    private static <C extends BeanDefinitionRegister, T>
    String registerByAlias(String aliasName, Class<C> registerClass, T model, String prefix, boolean custom) {
        String[] aliases = beanFactory.getAliases(aliasName);
        if (aliases.length == 0) {
            throw new RuntimeException("aliasName: '" + aliasName + "' size: " + aliases.length);
        }
        return beanFactory.getBean(aliases[0], registerClass).register(model, prefix, custom);
    }
}
