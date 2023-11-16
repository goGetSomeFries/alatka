package com.alatka.support.parsed.domain;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.util.BytesUtil;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * LV（length-value）域解析器
 *
 * @author ybliu
 * @see com.alatka.support.parsed.domain.AbstractDomainParsed
 * @see com.alatka.support.parsed.domain.DomainParsed
 */
public class LVDomainParsed extends AbstractDomainParsed<IsoFieldDefinition> {

    @Override
    public int getOrder() {
        return 80;
    }

    @Override
    public boolean matched(FieldDefinition fieldDefinition) {
        return !fieldDefinition.getFixed() && MessageDefinition.TYPE_8583.equals(messageDefinition.getType());
    }

    @Override
    public byte[] pack(byte[] bytes, IsoFieldDefinition fieldDefinition) {
        byte[] lengthBytes =
                this.padding(String.valueOf(bytes.length).getBytes(), fieldDefinition.getLength(), FieldDefinition.FieldType.NUMBER);
        return BytesUtil.concat(fieldDefinition.getLength() + bytes.length, lengthBytes, bytes);
    }

    @Override
    public byte[] unpack(byte[] bytes, IsoFieldDefinition fieldDefinition, AtomicInteger counter) {
        Integer length = fieldDefinition.getLength();
        byte[] lengthBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(length));
        byte[] valueBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(Integer.parseInt(new String(lengthBytes))));
        if (valueBytes.length > fieldDefinition.getMaxLength()) {
            throw new RuntimeException("fieldDefinition: " + fieldDefinition + ", actually length: " + valueBytes.length);
        }
        return valueBytes;
    }
}
