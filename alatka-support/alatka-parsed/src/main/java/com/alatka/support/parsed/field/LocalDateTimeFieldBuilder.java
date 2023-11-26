package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.util.BytesUtil;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * {@link LocalDateTime}类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 * @see TimeFieldBuilder
 */
public class LocalDateTimeFieldBuilder extends TimeFieldBuilder<LocalDateTime> {

    @Override
    protected LocalDateTime toObjectWithAscii(byte[] bytes, FieldDefinition fieldDefinition) {
        String datetime = new String(bytes);
        // TODO
        if (fieldDefinition.getPattern().matches("^(?!y|u)+.*")) {

        }
        DateTimeFormatter formatter = this.formatter(fieldDefinition);
        return LocalDateTime.parse(datetime, formatter);
    }

    public static void main(String[] args) {
        System.out.println("yyMMdd".matches("^(?!y|u)+.*"));
    }

    @Override
    protected LocalDateTime toObjectWithBcd(byte[] bytes, FieldDefinition fieldDefinition) {
        String datetime = BytesUtil.fromBCD(bytes);
        return LocalDateTime.parse(datetime, this.formatter(fieldDefinition));
    }

    @Override
    public int getOrder() {
        return super.getOrder() + 82;
    }

    @Override
    public boolean matched(FieldDefinition definition) {
        return definition.getClazz() == LocalDateTime.class;
    }
}
