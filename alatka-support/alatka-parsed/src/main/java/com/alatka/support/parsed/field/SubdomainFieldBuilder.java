package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

import java.util.Map;

/**
 * 子域类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public abstract class SubdomainFieldBuilder<T> extends AbstractFieldBuilder<T> {

    protected abstract byte[] pack(T value, IsoFieldDefinition fieldDefinition, Map<String, MessageDefinition> usageMap);

    protected abstract T unpack(byte[] bytes, IsoFieldDefinition fieldDefinition, Map<String, MessageDefinition> usageMap);

    @Override
    protected byte[] fromObjectToNone(T value, FieldDefinition fieldDefinition) {
        IsoFieldDefinition definition = (IsoFieldDefinition) fieldDefinition;
        return this.pack(value, definition, definition.getMessageDefinitionMap());
    }

    @Override
    protected T toObjectWithNone(byte[] bytes, FieldDefinition fieldDefinition) {
        IsoFieldDefinition definition = (IsoFieldDefinition) fieldDefinition;
        return this.unpack(bytes, definition, definition.getMessageDefinitionMap());
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 100;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return messageDefinition.getType() == MessageDefinition.Type.iso
                && ((IsoFieldDefinition) definition).getExistSubdomain();
    }
}
