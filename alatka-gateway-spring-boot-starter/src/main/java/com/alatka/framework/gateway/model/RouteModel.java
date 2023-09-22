package com.alatka.framework.gateway.model;

public class RouteModel {

    private UpstreamModel upstream;
    private DownstreamModel downstream;
    private ProcessorModel processor;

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

    public ProcessorModel getProcessor() {
        return processor;
    }

    public void setProcessor(ProcessorModel processor) {
        this.processor = processor;
    }
}
