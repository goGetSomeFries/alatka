package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

import java.util.List;

/**
 * TVL类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class TLVFieldBuilder extends AbstractFieldBuilder<List<?>> {

    @Override
    protected List<?> toObjectWithNone(byte[] bytes, FieldDefinition fieldDefinition) {
        return null;
    }

    @Override
    protected byte[] fromObjectToNone(List<?> value, FieldDefinition fieldDefinition) {
        return null;
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 40;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return MessageDefinition.Type.iso == messageDefinition.getType()
                && List.class.isAssignableFrom(definition.getClazz());
    }
}
