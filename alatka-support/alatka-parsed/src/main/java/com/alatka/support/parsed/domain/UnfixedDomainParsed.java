package com.alatka.support.parsed.domain;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 不定长域解析器<br>
 * e.g.F122.2域
 *
 * @author ybliu
 * @see AbstractDomainParsed
 * @see DomainParsed
 */
public class UnfixedDomainParsed extends AbstractDomainParsed<IsoFieldDefinition> {

    @Override
    public int getOrder() {
        return 30;
    }

    @Override
    public boolean matched(MessageDefinition messageDefinition, FieldDefinition fieldDefinition) {
        return !fieldDefinition.getFixed()
                && MessageDefinition.Type.iso == messageDefinition.getType()
                && fieldDefinition.getLength() == -1;
    }

    @Override
    public byte[] pack(byte[] bytes, IsoFieldDefinition fieldDefinition) {
        return bytes;
    }

    @Override
    public byte[] unpack(byte[] bytes, IsoFieldDefinition fieldDefinition, AtomicInteger counter) {
        int length = bytes.length - counter.get();
        return Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(length));
    }
}
