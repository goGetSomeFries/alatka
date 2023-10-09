package com.alatka.framework.gateway.register;

import com.alatka.framework.tool.Validator;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.util.Assert;

public abstract class BeanDefinitionRegister<T> implements BeanFactoryAware, InitializingBean {

    private BeanDefinitionRegistry registry;
    private BeanFactory beanFactory;

    public BeanDefinitionRegister() {
    }

    public BeanDefinitionRegister(BeanDefinitionRegistry registry) {
        this.registry = registry;
    }

    public String register(String beanName, T param) {
        return this.register(beanName, param, true);
    }

    public String register(String beanNamePrefix, T param, boolean custom) {
        Validator.validateByException(param);
        BeanDefinitionBuilder builder = doRegister(param);
        postRegister(builder);
        String beanName = resolveBeanName(beanNamePrefix, custom);
        this.registry.registerBeanDefinition(beanName, builder.getBeanDefinition());
        if (this.aliasName() != null) {
            this.registry.registerAlias(beanName, this.aliasName());
        }
        return beanName;
    }

    @Override
    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
        this.registry = (BeanDefinitionRegistry) beanFactory;
        this.beanFactory = beanFactory;
    }

    @Override
    public void afterPropertiesSet() {
        Assert.notNull(this.registry, "registry must not be null");
    }

    protected void postRegister(BeanDefinitionBuilder builder) {
    }

    protected String aliasName() {
        return null;
    }

    protected abstract BeanDefinitionBuilder doRegister(T param);

    protected final BeanFactory getBeanFactory() {
        return this.beanFactory;
    }

    protected String resolveBeanName(String beanNamePrefix, boolean custom) {
        return custom ? beanNamePrefix :
                beanNamePrefix == null ? beanClassName() : beanNamePrefix.concat(".").concat(beanClassName());
    }

    protected String beanClassName() {
        return this.beanClass().getSimpleName();
    }

    protected abstract <C> Class<C> beanClass();
}
