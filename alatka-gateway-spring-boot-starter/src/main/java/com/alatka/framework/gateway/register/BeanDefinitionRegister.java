package com.alatka.framework.gateway.register;

import com.alatka.framework.tool.Validator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.util.Assert;

public abstract class BeanDefinitionRegister<T> implements BeanFactoryAware, InitializingBean {

    protected final Logger logger = LoggerFactory.getLogger(getClass());

    private BeanDefinitionRegistry registry;
    private BeanFactory beanFactory;

    public BeanDefinitionRegister() {
    }

    public BeanDefinitionRegister(BeanDefinitionRegistry registry) {
        this.registry = registry;
    }

    public String register(T param, String beanName) {
        return this.register(param, beanName, true);
    }

    public String register(T param, String beanNamePrefix, boolean custom) {
        Validator.validateByException(param);
        BeanDefinitionBuilder builder = doRegister(param);
        postRegister(builder, param);
        String beanName = resolveBeanName(beanNamePrefix, custom);
        this.registry.registerBeanDefinition(beanName, builder.getBeanDefinition());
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
        Assert.notNull(this.beanFactory, "beanFactory must not be null");
    }

    protected void postRegister(BeanDefinitionBuilder builder, T param) {
    }

    protected abstract BeanDefinitionBuilder doRegister(T param);

    protected abstract Class<?> beanClass();

    protected final BeanFactory getBeanFactory() {
        return this.beanFactory;
    }

    protected String resolveBeanName(String beanNamePrefix, boolean custom) {
        return custom ? beanNamePrefix :
                beanNamePrefix == null ? beanNameSuffix() : beanNamePrefix.concat(".").concat(beanNameSuffix());
    }

    protected String beanNameSuffix() {
        return this.beanClass().getSimpleName();
    }

}
