package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;

/**
 * 字符串类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class StringFieldBuilder extends AbstractFieldBuilder {

    @Override
    protected Object toObject(byte[] bytes, FieldDefinition fieldDefinition) {
        return new String(bytes, messageDefinition.getCharset());
    }

    @Override
    protected String fromObject(Object value, FieldDefinition fieldDefinition) {
        return value == null ? "" : value.toString();
    }

    @Override
    public int getOrder() {
        return super.getOrder();
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return definition.getClazz() == String.class;
    }
}
