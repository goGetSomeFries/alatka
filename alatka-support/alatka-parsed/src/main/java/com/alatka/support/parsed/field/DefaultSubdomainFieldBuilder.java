package com.alatka.support.parsed.field;

import com.alatka.support.parsed.MessageBuilder;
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
public class DefaultSubdomainFieldBuilder<T> extends SubdomainFieldBuilder<T> {

    @Override
    protected byte[] pack(T value, IsoFieldDefinition fieldDefinition, Map<String, MessageDefinition> usageMap) {
        MessageDefinition definition = usageMap.get(IsoFieldDefinition.SUBFIELD_KEY_DEFAULT);
        return MessageBuilder.pack(value, definition);
    }

    @Override
    protected T unpack(byte[] bytes, IsoFieldDefinition fieldDefinition, Map<String, MessageDefinition> usageMap) {
        MessageDefinition definition = usageMap.get(IsoFieldDefinition.SUBFIELD_KEY_DEFAULT);
        return MessageBuilder.unpack(bytes, definition);
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 1;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return super.matched(definition)
                && ((IsoFieldDefinition) definition).getSubdomainType() == MessageDefinition.DomainType.DEFAULT;
    }
}
