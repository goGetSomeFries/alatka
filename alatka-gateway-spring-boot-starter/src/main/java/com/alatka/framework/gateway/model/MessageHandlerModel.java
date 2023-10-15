package com.alatka.framework.gateway.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class MessageHandlerModel {

    @JsonIgnore
    private String outputChannel;

    public String getOutputChannel() {
        return outputChannel;
    }

    public void setOutputChannel(String outputChannel) {
        this.outputChannel = outputChannel;
    }
}