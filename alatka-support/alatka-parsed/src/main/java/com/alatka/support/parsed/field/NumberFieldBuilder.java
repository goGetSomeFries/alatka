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

    protected static final int ORDER = StringFieldBuilder.ORDER + 10;

    @Override
    protected String fromObject(Object value, FieldDefinition fieldDefinition) {
        return value == null ? "" : String.valueOf(value);
    }

}
