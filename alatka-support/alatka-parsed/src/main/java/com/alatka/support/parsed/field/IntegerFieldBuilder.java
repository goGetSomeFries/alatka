package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;

import java.nio.charset.Charset;

/**
 * int类型报文域解析器
 *
 * @author ybliu
 * @see NumberFieldBuilder
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class IntegerFieldBuilder extends NumberFieldBuilder {

    @Override
    protected Object toObject(byte[] bytes, FieldDefinition fieldDefinition) {
        if (bytes == null || bytes.length == 0) {
            return fieldDefinition.getClazz() == int.class ? 0 : null;
        }
        return Integer.parseInt(new String(bytes, Charset.forName(messageDefinition.getCharset())));
    }

    @Override
    public int getOrder() {
        return ORDER + 2;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return definition.getClazz() == Integer.class || definition.getClazz() == int.class;
    }
}
