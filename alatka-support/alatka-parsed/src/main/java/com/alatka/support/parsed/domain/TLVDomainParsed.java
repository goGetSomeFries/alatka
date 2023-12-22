package com.alatka.support.parsed.domain;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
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
    public boolean matched(MessageDefinition messageDefinition, FieldDefinition fieldDefinition) {
        return MessageDefinition.Type.iso == messageDefinition.getType() &&
                messageDefinition.getDomainType() == MessageDefinition.DomainType.TLV;
    }

    @Override
    public byte[] pack(byte[] bytes, IsoFieldDefinition fieldDefinition) {
        // TODO
        byte[] tagBytes = BytesUtil.toBytes(fieldDefinition.getDomainNo());
        int valueLength = bytes.length;
        byte[] tempLenBytes = BytesUtil.toBytes(valueLength);
        byte[] lenBytes = valueLength < 128 ? tempLenBytes :
                BytesUtil.concat(new byte[]{(byte) (tempLenBytes.length | 128)}, tempLenBytes);
        return BytesUtil.concat(tagBytes, lenBytes, bytes);
    }

    @Override
    public byte[] unpack(byte[] bytes, IsoFieldDefinition fieldDefinition, AtomicInteger counter) {
        // tag
        int tagLength = (bytes[counter.get()] & 0x1F) == 0x1F ? 2 : 1;

        byte flagByte = bytes[counter.addAndGet(tagLength)];
        byte[] lenBytes = (flagByte & 128) == 0 ?
                Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(1)) :
                Arrays.copyOfRange(bytes, counter.addAndGet(1), counter.addAndGet(flagByte & 127));

        int valueLength = BytesUtil.toInt(lenBytes);
        return valueLength == 0 ? new byte[0] : Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(valueLength));
    }

}
