package com.alatka.gateway.property;

import com.alatka.gateway.model.SupportModel;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class TaskSchedulerProperty extends SupportModel {

    @NotNull
    private Integer poolSize;
    @NotBlank
    private String threadNamePrefix;

    public Integer getPoolSize() {
        return poolSize;
    }

    public void setPoolSize(Integer poolSize) {
        this.poolSize = poolSize;
    }

    public String getThreadNamePrefix() {
        return threadNamePrefix;
    }

    public void setThreadNamePrefix(String threadNamePrefix) {
        this.threadNamePrefix = threadNamePrefix;
    }
}
