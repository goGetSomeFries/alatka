package com.alatka.gateway.property;

import javax.validation.Valid;

public class DownstreamProperty extends GenericStreamProperty {

    private Boolean sync = true;

    @Valid
    private HttpClientProperty http;

    private String pollerMetadata;

    private String taskScheduler;

    public Boolean getSync() {
        return sync;
    }

    public void setSync(Boolean sync) {
        this.sync = sync;
    }

    public HttpClientProperty getHttp() {
        return http;
    }

    public void setHttp(HttpClientProperty http) {
        this.http = http;
    }

    public String getPollerMetadata() {
        return pollerMetadata;
    }

    public void setPollerMetadata(String pollerMetadata) {
        this.pollerMetadata = pollerMetadata;
    }

    public String getTaskScheduler() {
        return taskScheduler;
    }

    public void setTaskScheduler(String taskScheduler) {
        this.taskScheduler = taskScheduler;
    }
}
