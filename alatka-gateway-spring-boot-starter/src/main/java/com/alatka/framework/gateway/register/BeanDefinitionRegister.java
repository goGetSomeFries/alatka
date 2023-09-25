package com.alatka.framework.gateway.register;

import com.alatka.framework.tool.Validator;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;

public abstract class BeanDefinitionRegister<T> {

    private BeanDefinitionRegistry registry;

    public String register(String beanName, T param) {
        return this.register(beanName, param, true);
    }

    public String register(String beanNamePrefix, T param, boolean custom) {
        Validator.validateByException(param);

        BeanDefinition beanDefinition = doRegister(param);
        String beanName = custom ? beanNamePrefix :
                beanNamePrefix == null ? beanName() : beanNamePrefix.concat(beanName());

        registry.registerBeanDefinition(beanName, beanDefinition);
        return beanName;
    }

    protected abstract BeanDefinition doRegister(T param);

    protected abstract String beanName();
}
