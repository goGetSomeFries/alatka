package com.alatka.gateway.module;

import com.alatka.gateway.component.support.TaskExecutorBeanDefinitionRegister;
import com.alatka.gateway.property.TaskExecutorProperty;

public class TaskExecutorBuilder extends DefinitionBuilder<TaskExecutorProperty> {

    public static TaskExecutorBuilder INSTANCE = new TaskExecutorBuilder();

    @Override
    protected Class<TaskExecutorBeanDefinitionRegister> registerClass() {
        return TaskExecutorBeanDefinitionRegister.class;
    }
}
