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
public class TLVDomainParsed extends AbstractDomainParsed<IsoFieldDefinition> {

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
        byte[] tagBytes = BytesUtil.toBytes(Integer.parseInt(fieldDefinition.getTag(), 16));
        int valueLength = bytes.length;
        byte[] tempLenBytes = BytesUtil.toBytes(valueLength);
        byte[] lenBytes = valueLength < 128 ? tempLenBytes :
                BytesUtil.concat(new byte[]{(byte) (tempLenBytes.length | 128)}, tempLenBytes);
        return BytesUtil.concat(tagBytes, lenBytes, bytes);
    }

    @Override
    public byte[] unpack(byte[] bytes, IsoFieldDefinition fieldDefinition, AtomicInteger counter) {
        // tag
        int tagLength = (bytes[counter.get()] & 0xF) == 0xF ? 2 : 1;
        byte[] tagBytes = Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(tagLength));
        String tag = Integer.toHexString(Integer.parseInt(BytesUtil.toString(tagBytes), 2));

        byte[] flagBytes = Arrays.copyOfRange(bytes, counter.get(), counter.get() + 1);
        int lenLength = (flagBytes[0] & 128) == 0 ? 1 : (flagBytes[0] & 127) + 1;

        int valueLength = BytesUtil.toInt(Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(lenLength)));
        return valueLength == 0 ? new byte[0] : Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(valueLength));
    }

}
