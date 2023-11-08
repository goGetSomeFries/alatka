package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;

import java.util.concurrent.atomic.AtomicInteger;

public interface FieldBuilder {

    String serialize(Object instance, FieldDefinition fieldDefinition);

    void deserialize(byte[] bytes, FieldDefinition fieldDefinition, Object instance, AtomicInteger counter);
}
