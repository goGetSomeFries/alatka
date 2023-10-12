package com.alatka.framework.gateway.property;

import javax.validation.constraints.NotNull;
import java.util.List;

public class RouteProperty {

    private String id;
    private Type type = Type.SYNC_D;
    @NotNull
    private UpstreamProperty upstream;
    private DownstreamProperty downstream;
    private List<ProcessorProperty> processors;

    public enum Type {
        SYNC_D, SYNC_S, ASYNC_S
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public UpstreamProperty getUpstream() {
        return upstream;
    }

    public void setUpstream(UpstreamProperty upstream) {
        this.upstream = upstream;
    }

    public DownstreamProperty getDownstream() {
        return downstream;
    }

    public void setDownstream(DownstreamProperty downstream) {
        this.downstream = downstream;
    }

    public List<ProcessorProperty> getProcessors() {
        return processors;
    }

    public void setProcessors(List<ProcessorProperty> processors) {
        this.processors = processors;
    }
}
