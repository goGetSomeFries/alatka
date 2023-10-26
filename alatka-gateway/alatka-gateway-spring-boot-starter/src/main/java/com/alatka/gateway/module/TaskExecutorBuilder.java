package com.alatka.gateway.module;

import com.alatka.gateway.property.TaskExecutorProperty;
import com.alatka.gateway.register.BeanDefinitionRegisterUtil;
import com.alatka.gateway.register.support.TaskExecutorBeanDefinitionRegister;

public class TaskExecutorBuilder implements DefinitionBuilder<TaskExecutorProperty> {

    public static DefinitionBuilder INSTANCE = new TaskExecutorBuilder();

    @Override
    public void build(TaskExecutorProperty property) {
        BeanDefinitionRegisterUtil
                .registerSupport(TaskExecutorBeanDefinitionRegister.class, property, property.getId(), true);
    }

}
