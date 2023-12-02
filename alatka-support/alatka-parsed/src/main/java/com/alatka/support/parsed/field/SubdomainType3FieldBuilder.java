package com.alatka.support.parsed.field;

import com.alatka.support.parsed.MessageBuilder;
import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.util.BytesUtil;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * 子域类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class SubdomainType3FieldBuilder extends SubdomainFieldBuilder<Map<String, Object>> {

    private static final int USAGE_ID_LENGTH = 2;
    private static final String USAGE_COMBINE_KEY = "AS";

    private final SubdomainType2FieldBuilder fieldBuilder = new SubdomainType2FieldBuilder();

    @Override
    protected byte[] pack(Map<String, Object> value, IsoFieldDefinition fieldDefinition, Map<String, MessageDefinition> map) {
        if (value.size() == 1) {
            return value.entrySet().stream()
                    .map(entry -> {
                        byte[] usageBytes = entry.getKey().getBytes();
                        byte[] valueBytes = MessageBuilder.pack(entry.getValue(), map.get(entry.getKey()));
                        return BytesUtil.concat(usageBytes, valueBytes);
                    }).reduce(new byte[0], BytesUtil::concat);
        }
        byte[] valueBytes = fieldBuilder.pack(value, fieldDefinition, map);
        return BytesUtil.concat(USAGE_COMBINE_KEY.getBytes(), valueBytes);
    }

    @Override
    protected Map<String, Object> unpack(byte[] bytes, IsoFieldDefinition fieldDefinition, Map<String, MessageDefinition> map) {
        byte[] usageIdBytes = Arrays.copyOfRange(bytes, 0, USAGE_ID_LENGTH);
        String usageId = new String(usageIdBytes);
        byte[] usageValueBytes = Arrays.copyOfRange(bytes, USAGE_ID_LENGTH, bytes.length);

        if (USAGE_COMBINE_KEY.equals(usageId)) {
            return fieldBuilder.unpack(usageValueBytes, fieldDefinition, map);
        } else {
            Map<String, Object> result = new HashMap<>();
            MessageDefinition definition = map.get(usageId);
            Object value = MessageBuilder.unpack(usageValueBytes, definition);
            result.put(usageId, value);
            return result;
        }
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 3;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        // TODO
        return super.matched(definition);
    }
}
