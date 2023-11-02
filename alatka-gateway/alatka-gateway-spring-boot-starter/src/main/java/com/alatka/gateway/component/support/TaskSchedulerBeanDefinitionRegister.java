package com.alatka.gateway.component.support;

import com.alatka.gateway.component.BeanDefinitionRegister;
import com.alatka.gateway.property.TaskSchedulerProperty;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;

/**
 * @author ybliu
 */
public class TaskSchedulerBeanDefinitionRegister extends BeanDefinitionRegister<TaskSchedulerProperty> {

    public TaskSchedulerBeanDefinitionRegister() {
        super();
    }

    public TaskSchedulerBeanDefinitionRegister(BeanDefinitionRegistry registry) {
        super(registry);
    }

    @Override
    protected BeanDefinitionBuilder doRegister(TaskSchedulerProperty param) {
        return BeanDefinitionBuilder
                .genericBeanDefinition(beanClass(), TaskSchedulerProperty::new)
                .addPropertyValue("poolSize", param.getPoolSize())
                .addPropertyValue("threadNamePrefix", param.getThreadNamePrefix());
    }

    @Override
    protected Class<TaskSchedulerProperty> beanClass() {
        return TaskSchedulerProperty.class;
    }
}
