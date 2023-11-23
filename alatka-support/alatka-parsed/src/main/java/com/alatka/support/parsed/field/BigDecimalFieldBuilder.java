package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;

import java.math.BigDecimal;

/**
 * BigDecimal类型报文域解析器
 * TODO
 *
 * @author ybliu
 * @see NumberFieldBuilder
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class BigDecimalFieldBuilder extends NumberFieldBuilder {

    @Override
    protected Object toNumberWithAscii(byte[] bytes) {
        return null;
    }

    @Override
    protected Object toNumberWithBinary(byte[] bytes) {
        return null;
    }

    @Override
    protected Object toNumberWithBcd(byte[] bytes) {
        return null;
    }

    @Override
    protected byte[] fromNumberWithAscii(Object value) {
        return new byte[0];
    }

    @Override
    protected byte[] fromNumberWithBinary(Object value) {
        return new byte[0];
    }

    @Override
    protected byte[] fromNumberWithBcd(Object value) {
        return new byte[0];
    }

    @Override
    protected Object convertType(Object value) {
        return null;
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 3;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return definition.getClazz() == BigDecimal.class;
    }
}
