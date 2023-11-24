package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.util.BytesUtil;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.time.temporal.Temporal;

/**
 * {@link LocalDateTime}类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class LocalDateTimeFieldBuilder extends AbstractFieldBuilder {

    @Override
    protected Object toObject(byte[] bytes, FieldDefinition fieldDefinition) {
        String datetime = null;
        if (fieldDefinition.getDomainType() == FieldDefinition.DomainType.ASCII) {
            datetime = new String(bytes);
        } else if (fieldDefinition.getDomainType() == FieldDefinition.DomainType.BCD) {
            datetime = BytesUtil.fromBCD(bytes);
        } else {
            throw new IllegalArgumentException("illegal domainType: " + fieldDefinition.getDomainType()
                    + " with class " + fieldDefinition.getClazz());
        }
        String pattern = fieldDefinition.getPattern();
        DateTimeFormatter formatter = "yyyyMMddHHmmssSSS".equals(pattern) ?
                new DateTimeFormatterBuilder().appendPattern("yyyyMMddHHmmss")
                        .appendValue(ChronoField.MILLI_OF_SECOND, 3).toFormatter() :
                DateTimeFormatter.ofPattern(pattern);
        return LocalDateTime.parse(datetime, formatter);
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
        return definition.getClazz() == LocalDateTime.class;
    }
}
