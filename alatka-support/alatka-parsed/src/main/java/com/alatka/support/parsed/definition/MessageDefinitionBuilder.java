package com.alatka.support.parsed.definition;

/**
 * 报文配置builder
 *
 * @author ybliu
 */
public interface MessageDefinitionBuilder {

    /**
     * 构建报文配置信息到{@link com.alatka.support.parsed.context.MessageDefinitionContext}
     */
    void build();

    /**
     * 动态刷新配置
     */
    void refresh();
}
