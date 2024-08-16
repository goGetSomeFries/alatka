package com.alatka.framework.temp.gateway;

import org.springframework.integration.annotation.Gateway;
import org.springframework.integration.annotation.MessagingGateway;

@MessagingGateway
public interface Test1Gateway {

    @Gateway(requestChannel = "tcpOutboundRequestChannel", replyChannel = "tcpOutboundReplyChannel")
    String execute(String payload);
}
