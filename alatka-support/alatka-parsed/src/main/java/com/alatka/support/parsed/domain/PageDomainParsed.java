package com.alatka.support.parsed.domain;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.FixedFieldDefinition;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 分页域解析器
 *
 * @author ybliu
 * @see com.alatka.support.parsed.domain.AbstractDomainParsed
 * @see com.alatka.support.parsed.domain.DomainParsed
 */
public class PageDomainParsed extends AbstractDomainParsed<FixedFieldDefinition> {

    @Override
    public int getOrder() {
        return 30;
    }

    @Override
    public boolean matched(FieldDefinition fieldDefinition) {
        return !fieldDefinition.getFixed()
                && fieldDefinition instanceof FixedFieldDefinition
                && fieldDefinition.getClazz().isAssignableFrom(List.class);
    }

    @Override
    public byte[] pack(byte[] bytes, FixedFieldDefinition fieldDefinition) {
        return bytes;
    }

    @Override
    public byte[] unpack(byte[] bytes, FixedFieldDefinition fieldDefinition, AtomicInteger counter) {
        int elementLength = fieldDefinition.getLength();
        int pageSize = 0;//fieldDefinition.getPageSizeName();
        return Arrays.copyOfRange(bytes, counter.get(), counter.addAndGet(elementLength * pageSize));
    }
}
