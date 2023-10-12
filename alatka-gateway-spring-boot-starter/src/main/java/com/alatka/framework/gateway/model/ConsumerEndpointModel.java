package com.alatka.framework.gateway.model;

public class ConsumerEndpointModel {

    /**
     * bean name of inputChannel
     */
    private String inputChannel;

    /**
     * bean name of messageHandler
     */
    private String messageHandler;

    /**
     * bean name of pollerMetadata
     */
    private String pollerMetadata;

    /**
     * bean name of taskExecutor
     */
    private String taskExecutor;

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

    public String getTaskExecutor() {
        return taskExecutor;
    }

    public void setTaskExecutor(String taskExecutor) {
        this.taskExecutor = taskExecutor;
    }
}
