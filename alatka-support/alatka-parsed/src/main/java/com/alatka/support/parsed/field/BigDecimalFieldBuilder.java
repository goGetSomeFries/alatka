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
public class BigDecimalFieldBuilder extends NumberFieldBuilder<BigDecimal> {


    @Override
    protected byte[] fromObjectToAscii(BigDecimal value, FieldDefinition fieldDefinition) {
        return new byte[0];
    }

    @Override
    protected byte[] fromObjectToBinary(BigDecimal value, FieldDefinition fieldDefinition) {
        return new byte[0];
    }

    @Override
    protected byte[] fromObjectToBcd(BigDecimal value, FieldDefinition fieldDefinition) {
        return new byte[0];
    }

    @Override
    protected BigDecimal toObjectWithAscii(byte[] bytes, FieldDefinition fieldDefinition) {
        return new BigDecimal(new String(bytes));
    }

    @Override
    protected BigDecimal toObjectWithBinary(byte[] bytes, FieldDefinition fieldDefinition) {
        return null;
    }

    @Override
    protected BigDecimal toObjectWithBcd(byte[] bytes, FieldDefinition fieldDefinition) {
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
