package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.FixedFieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class AbstractFieldBuilder implements FieldBuilder {

    @Override
    public String serialize(Object instance, FieldDefinition fieldDefinition) {
        Object value = this.getValue();
        String str = this.fromObject();
        return this.padding();
    }

    @Override
    public void deserialize(byte[] bytes, FieldDefinition fieldDefinition, Object instance, AtomicInteger counter) {
        String str = this.trim(bytes, fieldDefinition, counter);
        Object value = this.toObject(str, fieldDefinition);
        this.setValue();
    }

    private String trim(byte[] bytes, IsoFieldDefinition fieldDefinition, AtomicInteger counter) {
        String result = null;
        Integer length = fieldDefinition.getLength();
        byte[] fieldBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(length));
        String field = new String(fieldBytes, Charset.defaultCharset());

        if (fieldDefinition.getFixed()) {
            result = field;
        } else {
            byte[] resultBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(Integer.valueOf(field)));
            if (resultBytes.length > fieldDefinition.getMaxLength()) {
                throw new RuntimeException("");
            }
            result = new String(resultBytes, Charset.defaultCharset());
        }
        return result.isEmpty() ? null : result.trim();
    }

    private String trim(byte[] bytes, FixedFieldDefinition fieldDefinition, AtomicInteger counter) {
        if (fieldDefinition.getFixed()) {
            Integer length = fieldDefinition.getLength();
            byte[] fieldBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(length));
            String field = new String(fieldBytes, Charset.defaultCharset());
            return field.isEmpty() ? null : field.trim();
        } else {
            Integer length = fieldDefinition.getLength();
            Integer count = 0;
            byte[] fieldBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(length * count));
            String field = new String(fieldBytes, Charset.defaultCharset());
            return field.isEmpty() ? null : field.trim();
        }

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
