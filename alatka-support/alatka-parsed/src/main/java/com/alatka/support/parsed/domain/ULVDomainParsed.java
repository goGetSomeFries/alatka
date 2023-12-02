package com.alatka.support.parsed.domain;

import com.alatka.support.parsed.context.IsoFieldDefinition;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * ULV（usage-length-value）域解析器
 *
 * @author ybliu
 * @see AbstractDomainParsed
 * @see DomainParsed
 */
public class ULVDomainParsed extends AbstractDomainParsed<IsoFieldDefinition> {

    @Override
    public int getOrder() {
        return 70;
    }

    @Override
    public boolean matched(IsoFieldDefinition fieldDefinition) {
        // TODO
        return false;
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
