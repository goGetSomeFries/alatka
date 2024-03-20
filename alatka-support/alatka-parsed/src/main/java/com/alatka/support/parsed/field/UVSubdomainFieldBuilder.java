package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.holder.UsageSubdomain;
import com.alatka.support.parsed.message.MessageBuilder;
import com.alatka.support.parsed.util.BytesUtil;

import java.util.Arrays;
import java.util.Map;

/**
 * 子域类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class UVSubdomainFieldBuilder extends SubdomainFieldBuilder<UsageSubdomain<Object>> {

    private static final int USAGE_ID_LENGTH = 2;
    private static final String USAGE_COMBINE_KEY = "AS";

    private final ULVSubdomainFieldBuilder fieldBuilder = new ULVSubdomainFieldBuilder();

    @Override
    protected byte[] pack(UsageSubdomain<Object> value, FieldDefinition fieldDefinition, Map<String, MessageDefinition> usageMap) {
        Map<String, Object> holder = value.getHolder();
        if (holder.size() == 1) {
            return holder.entrySet().stream()
                    .map(entry -> {
                        byte[] usageBytes = entry.getKey().getBytes();
                        byte[] valueBytes = MessageBuilder.init(usageMap.get(entry.getKey())).pack(entry.getValue());
                        return BytesUtil.concat(usageBytes, valueBytes);
                    }).reduce(new byte[0], BytesUtil::concat);
        }
        byte[] valueBytes = fieldBuilder.pack(value, fieldDefinition, usageMap);
        return BytesUtil.concat(USAGE_COMBINE_KEY.getBytes(), valueBytes);
    }

    @Override
    protected UsageSubdomain<Object> unpack(byte[] bytes, FieldDefinition fieldDefinition, Map<String, MessageDefinition> usageMap) {
        byte[] usageIdBytes = Arrays.copyOfRange(bytes, 0, USAGE_ID_LENGTH);
        String usageId = new String(usageIdBytes);
        byte[] usageValueBytes = Arrays.copyOfRange(bytes, USAGE_ID_LENGTH, bytes.length);

        if (USAGE_COMBINE_KEY.equals(usageId)) {
            return fieldBuilder.unpack(usageValueBytes, fieldDefinition, usageMap);
        } else {
            super.validate(fieldDefinition, usageId);

            MessageDefinition definition = usageMap.get(usageId);
            Object value = MessageBuilder.init(definition).unpack(usageValueBytes);
            UsageSubdomain<Object> usageSubdomain = new UsageSubdomain<>();
            usageSubdomain.put(usageId, value);
            return usageSubdomain;
        }
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 3;
    }

    @Override
    public boolean matched(MessageDefinition messageDefinition, FieldDefinition definition) {
        return super.matched(messageDefinition, definition) && definition.getSubdomainType() == MessageDefinition.DomainType.UV;
    }
}
