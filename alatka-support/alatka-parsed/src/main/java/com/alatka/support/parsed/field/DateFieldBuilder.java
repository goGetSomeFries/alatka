package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.util.BytesUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * {@link Date}类型报文域解析器
 *
 * @author ybliu
 * @see AbstractFieldBuilder
 * @see FieldBuilder
 */
public class DateFieldBuilder extends AbstractFieldBuilder {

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
        try {
            return new SimpleDateFormat(pattern).parse(datetime);
        } catch (ParseException e) {
            throw new IllegalArgumentException("fieldDefinition: " + fieldDefinition, e);
        }
    }

    @Override
    protected byte[] fromObject(Object value, FieldDefinition fieldDefinition) {
        if (value == null) {
            return new byte[0];
        }
        String pattern = fieldDefinition.getPattern();
        String datetime = new SimpleDateFormat(pattern).format((Date) value);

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
        return definition.getClazz() == Date.class;
    }
}
