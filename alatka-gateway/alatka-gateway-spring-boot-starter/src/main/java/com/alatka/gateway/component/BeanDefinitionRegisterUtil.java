package com.alatka.gateway.component;

import com.alatka.gateway.component.adapter.ChannelAdapterBeanDefinitionRegister;
import com.alatka.gateway.component.channel.ChannelBeanDefinitionRegister;
import com.alatka.gateway.component.consumer.ConsumerEndpointBeanDefinitionRegister;
import com.alatka.gateway.component.handler.MessageHandlerBeanDefinitionRegister;
import com.alatka.gateway.model.ChannelAdapterModel;
import com.alatka.gateway.model.ConsumerEndpointModel;
import com.alatka.gateway.model.MessageHandlerModel;
import com.alatka.gateway.property.ChannelProperty;
import org.springframework.beans.factory.BeanFactory;

public class BeanDefinitionRegisterUtil {

    private static BeanFactory beanFactory;

    public static void init(BeanFactory beanFactory) {
        BeanDefinitionRegisterUtil.beanFactory = beanFactory;
    }

    public static String registerChannel(String aliasName, ChannelProperty model, String prefix) {
        return registerByAlias(aliasName, ChannelBeanDefinitionRegister.class, model, prefix, true);
    }

    public static void registerConsumerEndpoint(ConsumerEndpointModel model, String prefix) {
        registerByType(ConsumerEndpointBeanDefinitionRegister.class, model, prefix, false);
    }

    public static <C extends ChannelAdapterBeanDefinitionRegister<T>, T extends ChannelAdapterModel>
    void registerChannelAdapter(Class<C> registerClass, T model, String prefix) {
        registerByType(registerClass, model, prefix, true);
    }

    public static <C extends MessageHandlerBeanDefinitionRegister<T>, T extends MessageHandlerModel>
    String registerMessageHandler(Class<C> registerClass, T model, String prefix) {
        return registerByType(registerClass, model, prefix, false);
    }

    public static String registerMessageHandler(String aliasName, MessageHandlerModel model, String prefix) {
        return registerByAlias(aliasName, MessageHandlerBeanDefinitionRegister.class, model, prefix, true);
    }

    public static <C extends BeanDefinitionRegister<T>, T>
    String registerSupport(Class<C> registerClass, T model, String prefix, boolean custom) {
        return registerByType(registerClass, model, prefix, custom);
    }

    private static <C extends BeanDefinitionRegister<T>, T>
    String registerByType(Class<C> registerClass, T model, String prefix, boolean custom) {
        return beanFactory.getBean(registerClass).register(model, prefix, custom);
    }

    private static <C extends BeanDefinitionRegister<T>, T>
    String registerByAlias(String aliasName, Class<C> registerClass, T model, String prefix, boolean custom) {
        String[] aliases = beanFactory.getAliases(aliasName);
        if (aliases.length == 0) {
            throw new RuntimeException("aliasName: '" + aliasName + "' size: " + aliases.length);
        }
        return beanFactory.getBean(aliases[0], registerClass).register(model, prefix, custom);
    }
}
