package com.alatka.support.parsed.field;

import com.alatka.support.parsed.MessageHolder;
import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.FixedFieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.util.ClassUtil;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class AbstractFieldBuilder implements FieldBuilder {

    private MessageDefinition messageDefinition;

    protected abstract Object toObject(byte[] bytes, FieldDefinition fieldDefinition);

    protected abstract String fromObject(Object value, FieldDefinition fieldDefinition);

    @Override
    public String serialize(Object instance, FieldDefinition fieldDefinition) {
        Object value = this.getValue(instance, fieldDefinition);
        String str = this.fromObject(value, fieldDefinition);
        return this.padding();
    }

    @Override
    public void deserialize(byte[] bytes, FieldDefinition fieldDefinition, Object instance, AtomicInteger counter) {
//        String str = this.trim(bytes, fieldDefinition, counter);
//        Object value = this.toObject(str, fieldDefinition);
//        this.setValue(instance, fieldDefinition, value);
    }

    @Override
    public void setMessageDefinition(MessageDefinition messageDefinition) {
        this.messageDefinition = messageDefinition;
    }

    private byte[] trim(byte[] bytes, IsoFieldDefinition fieldDefinition, AtomicInteger counter) {
        Integer length = fieldDefinition.getLength();
        byte[] fieldBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(length));
        if (fieldDefinition.getFixed()) {
            return fieldBytes;
        }
        byte[] resultBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(Integer.parseInt(new String(fieldBytes))));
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

    /**
     * 获取值
     *
     * @param instance   取值对象
     * @param definition {@link FieldDefinition}
     * @return 值
     */
    private Object getValue(Object instance, FieldDefinition definition) {
        if (instance instanceof MessageHolder) {
            return ((MessageHolder) instance).getByName(definition.getName());
        }
        return ClassUtil.getFieldValue(instance, definition.getName());
    }

    /**
     * 赋值
     *
     * @param instance   被赋值对象
     * @param definition {@link FieldDefinition}
     * @param value      值
     */
    private void setValue(Object instance, FieldDefinition definition, Object value) {
        if (instance instanceof MessageHolder) {
            ((MessageHolder) instance).put(definition, value);
        } else {
            ClassUtil.setFieldValue(instance, definition.getName(), value);
        }
    }
}
