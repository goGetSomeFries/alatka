package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.util.BytesUtil;

import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.time.temporal.Temporal;

/**
 * 时间类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public abstract class TimeFieldBuilder<T> extends AbstractFieldBuilder<T> {

    @Override
    protected byte[] fromObjectToAscii(T value, FieldDefinition fieldDefinition) {
        String datetime = this.formatter(fieldDefinition).format((Temporal) value);
        return datetime.getBytes();
    }

    @Override
    protected byte[] fromObjectToBcd(T value, FieldDefinition fieldDefinition) {
        String datetime = this.formatter(fieldDefinition).format((Temporal) value);
        return BytesUtil.toBCD(datetime.getBytes());
    }

    protected final DateTimeFormatter formatter(FieldDefinition fieldDefinition) {
        String pattern = fieldDefinition.getPattern();
        return "yyyyMMddHHmmssSSS".equals(pattern) ?
                new DateTimeFormatterBuilder().appendPattern("yyyyMMddHHmmss").appendValue(ChronoField.MILLI_OF_SECOND, 3).toFormatter() :
                DateTimeFormatter.ofPattern(pattern);
    }
}
