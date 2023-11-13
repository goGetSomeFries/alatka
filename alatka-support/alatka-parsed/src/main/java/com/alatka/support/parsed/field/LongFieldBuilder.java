package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;

import java.nio.charset.Charset;

/**
 * Long类型报文域解析器
 *
 * @author ybliu
 * @see NumberFieldBuilder
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class LongFieldBuilder extends NumberFieldBuilder {

    @Override
    protected Object toObject(byte[] bytes, FieldDefinition fieldDefinition) {
        if (bytes == null || bytes.length == 0) {
            return fieldDefinition.getClazz() == long.class ? 0L : null;
        }
        return Long.parseLong(new String(bytes, Charset.forName(messageDefinition.getCharset())));
    }

    @Override
    public int getOrder() {
        return ORDER + 1;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return definition.getClazz() == Long.class || definition.getClazz() == long.class;
    }
}
