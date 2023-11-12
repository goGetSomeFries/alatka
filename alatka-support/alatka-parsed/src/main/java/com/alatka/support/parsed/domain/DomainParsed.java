package com.alatka.support.parsed.domain;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

import java.util.concurrent.atomic.AtomicInteger;

public interface DomainParsed<T extends FieldDefinition> {

    int getOrder();

    boolean matched(FieldDefinition fieldDefinition);

    byte[] pack(byte[] bytes, T fieldDefinition);

    byte[] unpack(byte[] bytes, T fieldDefinition, AtomicInteger counter);

    /**
     * 设置 {@link MessageDefinition}
     *
     * @param messageDefinition {@link MessageDefinition}
     */
    void setMessageDefinition(MessageDefinition messageDefinition);
}
