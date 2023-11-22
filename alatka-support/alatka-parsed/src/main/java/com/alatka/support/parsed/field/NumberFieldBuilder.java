package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;

/**
 * 数值类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public abstract class NumberFieldBuilder extends AbstractFieldBuilder {

    @Override
    protected byte[] fromObject(Object value, FieldDefinition fieldDefinition) {
        return null; // value == null ? "" : String.valueOf(value);
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 20;
    }
}
