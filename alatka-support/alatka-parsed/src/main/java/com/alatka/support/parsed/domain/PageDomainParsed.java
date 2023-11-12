package com.alatka.support.parsed.domain;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.FixedFieldDefinition;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

public class PageDomainParsed extends AbstractDomainParsed<FixedFieldDefinition> {

    @Override
    public int getOrder() {
        return 70;
    }

    @Override
    public boolean matched(FieldDefinition fieldDefinition) {
        return !fieldDefinition.getFixed() && fieldDefinition instanceof FixedFieldDefinition;
    }

    @Override
    public byte[] pack(byte[] bytes, FixedFieldDefinition fieldDefinition) {
        return null;
    }

    @Override
    public byte[] unpack(byte[] bytes, FixedFieldDefinition fieldDefinition, AtomicInteger counter) {
        Integer length = fieldDefinition.getLength();
        byte[] lengthBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(length));
        byte[] valueBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(Integer.parseInt(new String(lengthBytes))));
        if (valueBytes.length > fieldDefinition.getMaxLength()) {
            throw new RuntimeException("fieldDefinition: " + fieldDefinition + ", actually length: " + valueBytes.length);
        }
        return valueBytes;
    }
}
