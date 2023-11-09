package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.FixedFieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class AbstractFieldBuilder implements FieldBuilder {

    private MessageDefinition messageDefinition;

    @Override
    public String serialize(Object instance, FieldDefinition fieldDefinition) {
        Object value = this.getValue();
        String str = this.fromObject();
        return this.padding();
    }

    @Override
    public void deserialize(byte[] bytes, FieldDefinition fieldDefinition, Object instance, AtomicInteger counter) {
//        String str = this.trim(bytes, fieldDefinition, counter);
//        Object value = this.toObject(str, fieldDefinition);
        this.setValue();
    }

    private byte[] trim(byte[] bytes, IsoFieldDefinition fieldDefinition, AtomicInteger counter) {
        Integer length = fieldDefinition.getLength();
        byte[] fieldBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(length));
        if (fieldDefinition.getFixed()) {
            return fieldBytes;
        }
        byte[] resultBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(Integer.valueOf(new String(fieldBytes))));
        if (resultBytes.length > fieldDefinition.getMaxLength()) {
            throw new RuntimeException("");
        }
        return resultBytes;
    }

    private byte[] trim(byte[] bytes, FixedFieldDefinition fieldDefinition, AtomicInteger counter) {
        int length = 0;
        if (fieldDefinition.getFixed()) {
            length = fieldDefinition.getLength();
        } else {
            length = fieldDefinition.getLength() * fieldDefinition.getListSize();
        }
        return Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(length));
    }

    private String padding() {
        return null;
    }

    protected abstract Object toObject(String value, FieldDefinition fieldDefinition);

    protected abstract String fromObject();

    private Object getValue() {
        return null;
    }

    private void setValue() {

    }
}
