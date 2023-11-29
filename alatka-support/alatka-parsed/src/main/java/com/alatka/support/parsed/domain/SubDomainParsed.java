package com.alatka.support.parsed.domain;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.util.BytesUtil;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * length-usageFlag-value域解析器
 *
 * @author ybliu
 * @see AbstractDomainParsed
 * @see DomainParsed
 */
public class SubDomainParsed extends AbstractDomainParsed<IsoFieldDefinition> {

    private DomainParsed<IsoFieldDefinition> domainParsed = new UnfixedDomainParsed();

    @Override
    public int getOrder() {
        return 80;
    }

    @Override
    public boolean matched(FieldDefinition fieldDefinition) {
        // TODO
        return !fieldDefinition.getFixed() && MessageDefinition.Type.iso == messageDefinition.getType();
    }

    @Override
    public byte[] pack(byte[] bytes, IsoFieldDefinition fieldDefinition) {
        byte[] lengthBytes =
                this.padding(String.valueOf(bytes.length).getBytes(), fieldDefinition.getLength(), FieldDefinition.FieldType.NUMBER);
        return BytesUtil.concat(lengthBytes, bytes);
    }

    @Override
    public byte[] unpack(byte[] bytes, IsoFieldDefinition fieldDefinition, AtomicInteger counter) {
        byte[] result = this.domainParsed.unpack(bytes, fieldDefinition, counter);
        String usageFlag = new String(Arrays.copyOfRange(result, 0, 2));
        return result;
    }
}
