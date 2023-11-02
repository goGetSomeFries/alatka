package com.alatka.gateway.module;

import com.alatka.gateway.component.support.TaskSchedulerBeanDefinitionRegister;
import com.alatka.gateway.property.TaskSchedulerProperty;

public class TaskSchedulerBuilder extends DefinitionBuilder<TaskSchedulerProperty> {

    public static TaskSchedulerBuilder INSTANCE = new TaskSchedulerBuilder();

    @Override
    protected Class<TaskSchedulerBeanDefinitionRegister> registerClass() {
        return TaskSchedulerBeanDefinitionRegister.class;
    }
}
