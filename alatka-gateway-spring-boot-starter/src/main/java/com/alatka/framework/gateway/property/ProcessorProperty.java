package com.alatka.framework.gateway.property;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

public class ProcessorProperty {

    private Boolean enabled = true;

    private Type type;

    @Valid
    private ChannelProperty channel;

    @NotNull
    @Valid
    private HandlerProperty handler;

    private String pollerMetadata;

    private String taskScheduler;

    public enum Type {
        all, request, reply
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public static Type defaultType(RouteProperty.Type type) {
        return type == RouteProperty.Type.SYNC_S ? Type.request : Type.all;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public ChannelProperty getChannel() {
        return channel;
    }

    public void setChannel(ChannelProperty channel) {
        this.channel = channel;
    }

    public HandlerProperty getHandler() {
        return handler;
    }

    public void setHandler(HandlerProperty handler) {
        this.handler = handler;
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
