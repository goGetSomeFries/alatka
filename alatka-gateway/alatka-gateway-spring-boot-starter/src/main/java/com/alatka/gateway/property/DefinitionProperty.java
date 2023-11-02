package com.alatka.gateway.property;

import javax.validation.Valid;
import java.util.List;

public class DefinitionProperty {

    @Valid
    private List<TaskExecutorProperty> taskExecutors;

    @Valid
    private List<PollerMetadataProperty> pollerMetadatas;

    @Valid
    private List<TaskSchedulerProperty> taskSchedulers;

    public List<TaskExecutorProperty> getTaskExecutors() {
        return taskExecutors;
    }

    public void setTaskExecutors(List<TaskExecutorProperty> taskExecutors) {
        this.taskExecutors = taskExecutors;
    }

    public List<PollerMetadataProperty> getPollerMetadatas() {
        return pollerMetadatas;
    }

    public void setPollerMetadatas(List<PollerMetadataProperty> pollerMetadatas) {
        this.pollerMetadatas = pollerMetadatas;
    }

    public List<TaskSchedulerProperty> getTaskSchedulers() {
        return taskSchedulers;
    }

    public void setTaskSchedulers(List<TaskSchedulerProperty> taskSchedulers) {
        this.taskSchedulers = taskSchedulers;
    }
}
