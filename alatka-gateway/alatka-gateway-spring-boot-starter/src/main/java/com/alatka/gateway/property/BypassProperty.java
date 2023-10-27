package com.alatka.gateway.property;

public class BypassProperty extends DownstreamProperty {

    private Boolean enabled = true;

    private Integer index;

    private Boolean sync = false;

    private Boolean logReply = true;

    private ProcessorProperty.Type type;

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public Integer getIndex() {
        return index;
    }

    public void setIndex(Integer index) {
        this.index = index;
    }

    public Boolean getSync() {
        return sync;
    }

    public void setSync(Boolean sync) {
        this.sync = sync;
    }

    public Boolean getLogReply() {
        return logReply;
    }

    public void setLogReply(Boolean logReply) {
        this.logReply = logReply;
    }

    public ProcessorProperty.Type getType() {
        return type;
    }

    public void setType(ProcessorProperty.Type type) {
        this.type = type;
    }
}
