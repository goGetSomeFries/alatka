package com.alatka.support.parsed.domain;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.util.BytesUtil;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * TLV（tag-length-value）域解析器
 *
 * @author ybliu
 * @see com.alatka.support.parsed.domain.AbstractDomainParsed
 * @see com.alatka.support.parsed.domain.DomainParsed
 */
public class TLV1DomainParsed extends AbstractDomainParsed<IsoFieldDefinition> {

    @Override
    public int getOrder() {
        return 80;
    }

    @Override
    public boolean matched(FieldDefinition fieldDefinition) {
        // TODO
        return false;
    }

    @Override
    public byte[] pack(byte[] bytes, IsoFieldDefinition fieldDefinition) {
        return null;
    }

    @Override
    public byte[] unpack(byte[] bytes, IsoFieldDefinition fieldDefinition, AtomicInteger counter) {
        // tag
        int tagLength = (bytes[0] & 0xF) == 0xF ? 2 : 1;
        byte[] tagBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(tagLength));
        String tag = Integer.toHexString(Integer.parseInt(BytesUtil.toString(tagBytes), 2));
        // length
        int lenLength = (Arrays.copyOfRange(bytes, counter.get(), 1)[0] & 128) == 0 ? 1 :
                Arrays.copyOfRange(bytes, counter.getAndAdd(1), 1)[0] & 127;
        // value
        int valueLength = Integer.parseInt(BytesUtil.toString(Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(lenLength))), 2);
        if (valueLength == 0) {
            return new byte[0];
        }
        byte[] valueBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(valueLength));

        return BytesUtil.concat(BytesUtil.toBytes(tag.getBytes().length), tag.getBytes(), valueBytes);
    }

}
