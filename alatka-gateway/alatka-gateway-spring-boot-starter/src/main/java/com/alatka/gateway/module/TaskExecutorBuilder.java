package com.alatka.gateway.module;

import com.alatka.gateway.property.TaskExecutorProperty;
import com.alatka.gateway.component.BeanDefinitionRegisterUtil;
import com.alatka.gateway.component.support.TaskExecutorBeanDefinitionRegister;

public class TaskExecutorBuilder implements DefinitionBuilder<TaskExecutorProperty> {

    public static DefinitionBuilder INSTANCE = new TaskExecutorBuilder();

    @Override
    public void build(TaskExecutorProperty property) {
        BeanDefinitionRegisterUtil.registerSupport(
                TaskExecutorBeanDefinitionRegister.class, property, property.getId(), true);
    }

}
