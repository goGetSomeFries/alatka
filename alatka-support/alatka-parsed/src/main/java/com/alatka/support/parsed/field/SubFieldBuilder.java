package com.alatka.support.parsed.field;

import com.alatka.support.parsed.MessageBuilder;
import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

/**
 * 子域类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class SubFieldBuilder<T> extends AbstractFieldBuilder<T> {

    @Override
    protected T toObjectWithNone(byte[] bytes, FieldDefinition fieldDefinition) {
        MessageDefinition definition = null; // TODO
        return MessageBuilder.unpack(bytes, definition);
    }

    @Override
    protected byte[] fromObjectToNone(T value, FieldDefinition fieldDefinition) {
        MessageDefinition definition = null; // TODO
        return MessageBuilder.pack(value, definition);
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 100;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return false;
    }
}
