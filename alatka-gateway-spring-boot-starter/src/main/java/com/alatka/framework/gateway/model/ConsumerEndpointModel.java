package com.alatka.framework.gateway.model;

import javax.validation.constraints.NotBlank;

public class ConsumerEndpointModel {

    /**
     * bean name of inputChannel
     */
    @NotBlank
    private String inputChannel;

    /**
     * bean name of messageHandler
     */
    @NotBlank
    private String messageHandler;

    /**
     * bean name of pollerMetadata
     */
    private String pollerMetadata;

    /**
     * bean name of taskScheduler
     */
    private String taskScheduler;

    public String getInputChannel() {
        return inputChannel;
    }

    public void setInputChannel(String inputChannel) {
        this.inputChannel = inputChannel;
    }

    public String getMessageHandler() {
        return messageHandler;
    }

    public void setMessageHandler(String messageHandler) {
        this.messageHandler = messageHandler;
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
