package com.alatka.framework.gateway.property;

import java.util.List;

public class DefinitionProperty {

    List<TaskExecutorProperty> taskExecutors;

    public List<TaskExecutorProperty> getTaskExecutors() {
        return taskExecutors;
    }

    public void setTaskExecutors(List<TaskExecutorProperty> taskExecutors) {
        this.taskExecutors = taskExecutors;
    }
}
