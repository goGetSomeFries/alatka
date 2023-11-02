package com.alatka.gateway.property;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

public class RouteProperty {

    @NotBlank
    private String id;

    private Type type = Type.SYNC_D;
    @NotNull
    @Valid
    private UpstreamProperty upstream;
    @NotNull
    @Valid
    private DownstreamProperty downstream;
    @Valid
    private List<ProcessorProperty> processors;
    @Valid
    private BypassProperty bypass;

    public enum Type {
        /**
         * 同步双工
         */
        SYNC_D,
        /**
         * 同步单工
         */
        SYNC_S,
        /**
         * 异步单工
         */
        ASYNC_S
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

    public BypassProperty getBypass() {
        return bypass;
    }

    public void setBypass(BypassProperty bypass) {
        this.bypass = bypass;
    }
}
