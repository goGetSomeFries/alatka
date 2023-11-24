package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.util.BytesUtil;

/**
 * 字符串类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class StringFieldBuilder extends AbstractFieldBuilder {

    @Override
    protected Object toObject(byte[] bytes, FieldDefinition fieldDefinition) {
        if (fieldDefinition.getDomainType() == FieldDefinition.DomainType.ASCII) {
            String result = new String(bytes, messageDefinition.getCharset()).trim();
            return result.isEmpty() ? null : result;
        }
        if (fieldDefinition.getDomainType() == FieldDefinition.DomainType.BINARY) {
            return BytesUtil.toString(bytes);
        }
        throw new IllegalArgumentException("illegal domainType: " + fieldDefinition.getDomainType() + " with class " + fieldDefinition.getClazz());
    }

    @Override
    protected byte[] fromObject(Object value, FieldDefinition fieldDefinition) {
        if (value == null) {
            return new byte[0];
        }

        String str = value.toString();
        if (fieldDefinition.getDomainType() == FieldDefinition.DomainType.ASCII) {
            return str.getBytes(messageDefinition.getCharset());
        }
        if (fieldDefinition.getDomainType() == FieldDefinition.DomainType.BINARY) {
            return BytesUtil.toBytes(str);
        }
        throw new IllegalArgumentException("illegal domainType: " + fieldDefinition.getDomainType() + " with class " + fieldDefinition.getClazz());
    }

    @Override
    public int getOrder() {
        return super.getOrder();
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return definition.getClazz() == String.class;
    }
}
