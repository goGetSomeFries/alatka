package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.message.MessageBuilder;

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
        return MessageBuilder.init(definition).pack(value);
    }

    @Override
    protected T unpack(byte[] bytes, IsoFieldDefinition fieldDefinition, Map<String, MessageDefinition> usageMap) {
        MessageDefinition definition = usageMap.get(IsoFieldDefinition.SUBFIELD_KEY_DEFAULT);
        return MessageBuilder.init(definition).unpack(bytes);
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
