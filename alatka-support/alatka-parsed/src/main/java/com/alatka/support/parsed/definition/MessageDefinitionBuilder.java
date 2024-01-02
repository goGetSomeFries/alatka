package com.alatka.support.parsed.definition;

/**
 * 报文定义解析器<br>
 * 解析报文/报文域配置信息<br>
 *
 * @author ybliu
 * @see com.alatka.support.parsed.message.MessageBuilder
 */
public interface MessageDefinitionBuilder {

    /**
     * 构建报文配置信息到{@link com.alatka.support.parsed.context.MessageDefinitionContext}中
     */
    void build();

    /**
     * 动态刷新报文配置信息
     */
    void refresh();

}
