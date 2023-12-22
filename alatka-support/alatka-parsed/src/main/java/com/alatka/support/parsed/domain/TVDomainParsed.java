package com.alatka.support.parsed.domain;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.util.BytesUtil;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * TV域解析器
 * 参考F62域usage=IO
 *
 * @author ybliu
 * @see AbstractDomainParsed
 * @see DomainParsed
 */
public class TVDomainParsed extends AbstractDomainParsed<IsoFieldDefinition> {

    private static final int TAG_LENGTH = 3;

    @Override
    public int getOrder() {
        return 90;
    }

    @Override
    public boolean matched(MessageDefinition messageDefinition, FieldDefinition fieldDefinition) {
        return MessageDefinition.Type.iso == messageDefinition.getType() &&
                messageDefinition.getDomainType() == MessageDefinition.DomainType.TV;
    }

    @Override
    public byte[] pack(byte[] bytes, IsoFieldDefinition fieldDefinition) {
        byte[] tagBytes = fieldDefinition.getAliasName().getBytes();
        byte[] valueBytes = this.padding(bytes, fieldDefinition.getLength(), fieldDefinition.getFieldType(), fieldDefinition);
        return BytesUtil.concat(tagBytes, valueBytes);
    }

    @Override
    public byte[] unpack(byte[] bytes, IsoFieldDefinition fieldDefinition, AtomicInteger counter) {
        return Arrays.copyOfRange(bytes, counter.addAndGet(TAG_LENGTH), counter.addAndGet(fieldDefinition.getLength()));
    }

}
