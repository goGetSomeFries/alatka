package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;

import java.math.BigDecimal;
import java.nio.charset.Charset;

/**
 * BigDecimal类型报文域解析器
 *
 * @author ybliu
 * @see NumberFieldBuilder
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class BigDecimalFieldBuilder extends NumberFieldBuilder {

    @Override
    protected Object toObject(byte[] bytes, FieldDefinition fieldDefinition) {
        return bytes == null || bytes.length == 0 ?
                null : new BigDecimal(new String(bytes, Charset.forName(messageDefinition.getCharset())));
    }

    @Override
    public int getOrder() {
        return ORDER + 3;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return definition.getClazz() == BigDecimal.class;
    }
}
