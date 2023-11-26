package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.util.BytesUtil;

import java.time.LocalDate;

/**
 * {@link java.time.LocalDate}类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see TimeFieldBuilder
 * @see FieldBuilder
 */
public class LocalDateFieldBuilder extends TimeFieldBuilder<LocalDate> {


    @Override
    protected LocalDate toObjectWithAscii(byte[] bytes, FieldDefinition fieldDefinition) {
        String datetime = new String(bytes);
        return LocalDate.parse(datetime, this.formatter(fieldDefinition));
    }

    @Override
    protected LocalDate toObjectWithBcd(byte[] bytes, FieldDefinition fieldDefinition) {
        String datetime = BytesUtil.fromBCD(bytes);
        return LocalDate.parse(datetime, this.formatter(fieldDefinition));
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
