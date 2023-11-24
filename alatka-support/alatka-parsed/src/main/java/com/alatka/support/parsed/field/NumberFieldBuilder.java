package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;

/**
 * 数值类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public abstract class NumberFieldBuilder<T> extends AbstractFieldBuilder {

    protected abstract Object toNumberWithAscii(byte[] bytes);

    protected abstract Object toNumberWithBinary(byte[] bytes);

    protected abstract Object toNumberWithBcd(byte[] bytes);

    protected abstract byte[] fromNumberWithAscii(T value);

    protected abstract byte[] fromNumberWithBinary(T value);

    protected abstract byte[] fromNumberWithBcd(T value);

    protected abstract T convertType(Object value);

    @Override
    protected Object toObject(byte[] bytes, FieldDefinition fieldDefinition) {
        if (fieldDefinition.getDomainType() == FieldDefinition.DomainType.ASCII) {
            return this.toNumberWithAscii(bytes);
        }
        if (fieldDefinition.getDomainType() == FieldDefinition.DomainType.BINARY) {
            return this.toNumberWithBinary(bytes);
        }
        if (fieldDefinition.getDomainType() == FieldDefinition.DomainType.BCD) {
            return this.toNumberWithBcd(bytes);
        }
        throw new IllegalArgumentException("illegal domainType: " + fieldDefinition.getDomainType()
                + " with class " + fieldDefinition.getClazz());
    }

    @Override
    protected byte[] fromObject(Object value, FieldDefinition fieldDefinition) {
        if (value == null) {
            return new byte[0];
        }

        T result = this.convertType(value);
        if (fieldDefinition.getDomainType() == FieldDefinition.DomainType.ASCII) {
            return this.fromNumberWithAscii(result);
        }
        if (fieldDefinition.getDomainType() == FieldDefinition.DomainType.BINARY) {
            return this.fromNumberWithBinary(result);
        }
        if (fieldDefinition.getDomainType() == FieldDefinition.DomainType.BCD) {
            return this.fromNumberWithBcd(result);
        }
        throw new IllegalArgumentException("illegal domainType: " + fieldDefinition.getDomainType()
                + " with class " + fieldDefinition.getClazz());
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 20;
    }
}
