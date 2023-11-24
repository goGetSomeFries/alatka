package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.util.BytesUtil;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.Temporal;

/**
 * {@link java.time.LocalDate}类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class LocalDateFieldBuilder extends AbstractFieldBuilder {

    @Override
    protected Object toObject(byte[] bytes, FieldDefinition fieldDefinition) {
        String pattern = fieldDefinition.getPattern();
        String datetime = null;
        if (fieldDefinition.getDomainType() == FieldDefinition.DomainType.ASCII) {
            datetime = new String(bytes);
        } else if (fieldDefinition.getDomainType() == FieldDefinition.DomainType.BCD) {
            datetime = BytesUtil.fromBCD(bytes);
        } else {
            throw new IllegalArgumentException("illegal domainType: " + fieldDefinition.getDomainType()
                    + " with class " + fieldDefinition.getClazz());
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return LocalDate.parse(datetime, formatter);
    }

    @Override
    protected byte[] fromObject(Object value, FieldDefinition fieldDefinition) {
        if (value == null) {
            return new byte[0];
        }
        String pattern = fieldDefinition.getPattern();
        String datetime = DateTimeFormatter.ofPattern(pattern).format((Temporal) value);

        if (fieldDefinition.getDomainType() == FieldDefinition.DomainType.ASCII) {
            return datetime.getBytes();
        }
        if (fieldDefinition.getDomainType() == FieldDefinition.DomainType.BCD) {
            return BytesUtil.toBCD(datetime.getBytes());
        }
        throw new IllegalArgumentException("illegal domainType: " + fieldDefinition.getDomainType()
                + " with class " + fieldDefinition.getClazz());
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 80;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return definition.getClazz() == LocalDate.class;
    }
}
