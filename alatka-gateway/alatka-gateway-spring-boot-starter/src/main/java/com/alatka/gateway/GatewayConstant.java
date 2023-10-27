package com.alatka.gateway;

import org.springframework.integration.context.IntegrationContextUtils;

public final class GatewayConstant {

    public static final String DEFAULT_POLLER_METADATA = "defaultPollerMetadata";

    public static final String DEFAULT_TASK_EXECUTOR = "defaultTaskExecutor";

    public static final String DEFAULT_TASK_SCHEDULER = "defaultTaskScheduler";

    public static final String DEFAULT_LOGGER_INFO = "defaultLoggerInfo";

    public static final String DEFAULT_LOGGER_INFO_CHANNEL = "defaultLoggerInfoChannel";

    public static final String DEFAULT_NULL_CHANNEL = IntegrationContextUtils.NULL_CHANNEL_BEAN_NAME;
}
