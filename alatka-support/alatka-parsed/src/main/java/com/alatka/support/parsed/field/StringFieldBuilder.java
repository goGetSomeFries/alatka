package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;

import java.nio.charset.Charset;

/**
 * 字符串类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class StringFieldBuilder extends AbstractFieldBuilder {

    protected static final int ORDER = 0;

    @Override
    protected Object toObject(byte[] bytes, FieldDefinition fieldDefinition) {
        return new String(bytes, Charset.forName(messageDefinition.getCharset()));
    }

    @Override
    protected String fromObject(Object value, FieldDefinition fieldDefinition) {
        return value == null ? "" : value.toString();
    }

    @Override
    public int getOrder() {
        return ORDER;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return definition.getClazz() == String.class;
    }
}
