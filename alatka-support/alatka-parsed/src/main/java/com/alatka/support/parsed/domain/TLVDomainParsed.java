package com.alatka.support.parsed.domain;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.FixedFieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;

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
        return 90;
    }

    @Override
    public boolean matched(FieldDefinition fieldDefinition) {
        // TODO
        return !fieldDefinition.getFixed() && fieldDefinition instanceof FixedFieldDefinition;
    }

    @Override
    public byte[] pack(byte[] bytes, IsoFieldDefinition fieldDefinition) {
        return null;
    }

    @Override
    public byte[] unpack(byte[] bytes, IsoFieldDefinition fieldDefinition, AtomicInteger counter) {
        return null;
    }
}
