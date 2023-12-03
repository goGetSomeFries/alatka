package com.alatka.support.parsed.field;

import com.alatka.support.parsed.MessageBuilder;
import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

import java.util.Map;

/**
 * TLV子域类型报文域解析器<br>
 * 参考F55域
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class SubdomainType4FieldBuilder extends SubdomainFieldBuilder<Object> {

    @Override
    protected byte[] pack(Object value, IsoFieldDefinition fieldDefinition, Map<String, MessageDefinition> map) {
        MessageDefinition definition = map.get(IsoFieldDefinition.SUBFIELD_KEY_DEFAULT);
        return MessageBuilder.pack(value, definition);
    }

    @Override
    protected Object unpack(byte[] bytes, IsoFieldDefinition fieldDefinition, Map<String, MessageDefinition> map) {
        MessageDefinition definition = map.get(IsoFieldDefinition.SUBFIELD_KEY_DEFAULT);
        return MessageBuilder.unpackTVL(bytes, definition);
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 4;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        // TODO
        return super.matched(definition);
    }
}
