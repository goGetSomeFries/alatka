package com.alatka.support.parsed.domain;

import com.alatka.support.parsed.context.FieldDefinition;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

public class FixedDomainParsed extends AbstractDomainParsed<FieldDefinition> {

    @Override
    public int getOrder() {
        return 100;
    }

    @Override
    public boolean matched(FieldDefinition fieldDefinition) {
        return fieldDefinition.getFixed();
    }

    @Override
    public byte[] pack(byte[] bytes, FieldDefinition fieldDefinition) {
        return this.padding(bytes, fieldDefinition.getLength(), fieldDefinition.getClazz());
    }

    @Override
    public byte[] unpack(byte[] bytes, FieldDefinition fieldDefinition, AtomicInteger counter) {
        Integer length = fieldDefinition.getLength();
        return Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(length));
    }
}
