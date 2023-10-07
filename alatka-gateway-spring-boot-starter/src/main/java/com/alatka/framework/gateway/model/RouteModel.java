package com.alatka.framework.gateway.model;

import java.util.List;

public class RouteModel {

    private String id;
    private UpstreamModel upstream;
    private DownstreamModel downstream;
    private List<ProcessorModel> processors;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public UpstreamModel getUpstream() {
        return upstream;
    }

    public void setUpstream(UpstreamModel upstream) {
        this.upstream = upstream;
    }

    public DownstreamModel getDownstream() {
        return downstream;
    }

    public void setDownstream(DownstreamModel downstream) {
        this.downstream = downstream;
    }

    public List<ProcessorModel> getProcessors() {
        return processors;
    }

    public void setProcessors(List<ProcessorModel> processors) {
        this.processors = processors;
    }
}
