package com.alatka.framework.gateway.register;

import com.alatka.framework.tool.Validator;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;

public abstract class BeanDefinitionRegister<T> implements BeanFactoryAware, InitializingBean {

    private BeanDefinitionRegistry registry;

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

        String beanName = custom ? beanNamePrefix :
                beanNamePrefix == null ? beanName() : beanNamePrefix.concat(beanName());

        this.registry.registerBeanDefinition(beanName, builder.getBeanDefinition());
        return beanName;
    }

    @Override
    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
        this.registry = (BeanDefinitionRegistry) beanFactory;
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        if (this.registry == null) {
            throw new NullPointerException("registry is null");
        }
    }

    protected void postRegister(BeanDefinitionBuilder builder) {
    }

    protected abstract BeanDefinitionBuilder doRegister(T param);

    protected abstract String beanName();
}
