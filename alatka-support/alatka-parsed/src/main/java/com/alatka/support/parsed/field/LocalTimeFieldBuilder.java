package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.util.BytesUtil;

import java.time.LocalTime;

/**
 * {@link LocalTime}类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 * @see TimeFieldBuilder
 */
public class LocalTimeFieldBuilder extends TimeFieldBuilder<LocalTime> {

    @Override
    protected LocalTime toObjectWithAscii(byte[] bytes, FieldDefinition fieldDefinition) {
        String datetime = new String(bytes);
        return LocalTime.parse(datetime, this.formatter(fieldDefinition));
    }

    @Override
    protected LocalTime toObjectWithBcd(byte[] bytes, FieldDefinition fieldDefinition) {
        String datetime = BytesUtil.fromBCD(bytes);
        return LocalTime.parse(datetime, this.formatter(fieldDefinition));
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 81;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return definition.getClazz() == LocalTime.class;
    }
}
