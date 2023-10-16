package com.alatka.framework.gateway.property;

import javax.validation.Valid;
import java.util.List;

public class DefinitionProperty {

    @Valid
    List<TaskExecutorProperty> taskExecutors;

    @Valid
    List<PollerMetadataProperty> pollerMetadatas;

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
}
