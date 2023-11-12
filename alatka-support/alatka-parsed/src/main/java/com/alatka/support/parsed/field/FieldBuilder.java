package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * 报文域解析器
 */
public interface FieldBuilder {

    /**
     * 序列化
     *
     * @param instance
     * @param fieldDefinition
     * @return
     */
    String serialize(Object instance, FieldDefinition fieldDefinition);

    /**
     * 反序列化
     *
     * @param bytes
     * @param fieldDefinition
     * @param instance
     * @param counter
     */
    void deserialize(byte[] bytes, FieldDefinition fieldDefinition, Object instance, AtomicInteger counter);

    /**
     * 优先级
     *
     * @return
     */
    int getOrder();

    boolean matched(FieldDefinition definition);

    /**
     * 设置 {@link MessageDefinition}
     *
     * @param messageDefinition
     */
    void setMessageDefinition(MessageDefinition messageDefinition);
}
