package com.alatka.support.parsed.field;

import com.alatka.support.parsed.MessageBuilder;
import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.util.BytesUtil;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 子域类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class ULVSubdomainFieldBuilder extends SubdomainFieldBuilder<Map<String, Object>> {

    private static final int USAGE_ID_LENGTH = 2;
    private static final int USAGE_LEN_LENGTH = 3;

    @Override
    protected byte[] pack(Map<String, Object> value, IsoFieldDefinition fieldDefinition, Map<String, MessageDefinition> usageMap) {
        return value.entrySet().stream()
                .map(entry -> {
                    byte[] usageBytes = entry.getKey().getBytes();
                    byte[] valueBytes = MessageBuilder.pack(entry.getValue(), usageMap.get(entry.getKey()));
                    byte[] lenBytes = String.format("%" + USAGE_LEN_LENGTH + "0d", valueBytes.length).getBytes();
                    return BytesUtil.concat(usageBytes, lenBytes, valueBytes);
                }).reduce(new byte[0], BytesUtil::concat);
    }

    @Override
    protected Map<String, Object> unpack(byte[] bytes, IsoFieldDefinition fieldDefinition, Map<String, MessageDefinition> usageMap) {
        Map<String, Object> result = new HashMap<>();
        AtomicInteger counter = new AtomicInteger(0);
        while (counter.get() < bytes.length) {
            byte[] usageIdBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(USAGE_ID_LENGTH));
            byte[] usageLenBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(USAGE_LEN_LENGTH));
            byte[] usageValueBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(Integer.parseInt(new String(usageLenBytes))));

            String usageId = new String(usageIdBytes);
            MessageDefinition definition = usageMap.get(usageId);
            Object value = definition.getDomainType() == MessageDefinition.DomainType.TLV ?
                    MessageBuilder.unpackTVL(bytes, definition) :
                    MessageBuilder.unpack(usageValueBytes, definition);
            result.put(usageId, value);
        }
        return result;
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 2;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return super.matched(definition)
                && ((IsoFieldDefinition) definition).getSubdomainType() == MessageDefinition.DomainType.ULV;
    }
}
