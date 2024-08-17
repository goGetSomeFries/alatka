package com.alatka.framework.tool.gateway;

import org.springframework.integration.annotation.Gateway;
import org.springframework.integration.annotation.MessagingGateway;

@MessagingGateway
public interface TestGateway {

    @Gateway(requestChannel = "tcpOutboundRequestChannel", replyChannel = "tcpOutboundReplyChannel")
    String execute(String payload);
}
