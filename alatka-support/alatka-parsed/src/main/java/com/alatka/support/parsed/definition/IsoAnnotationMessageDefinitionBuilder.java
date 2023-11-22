package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.annotation.IsoFieldMeta;
import com.alatka.support.parsed.context.IsoFieldDefinition;

import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 8583注解报文定义解析器
 *
 * @author ybliu
 * @see AnnotationMessageDefinitionBuilder
 * @see AbstractMessageDefinitionBuilder
 */
public class IsoAnnotationMessageDefinitionBuilder extends AnnotationMessageDefinitionBuilder {

    public IsoAnnotationMessageDefinitionBuilder(String packageName) {
        super(packageName);
    }

    @Override
    protected IsoFieldDefinition buildFieldDefinition(Field field, AtomicInteger counter) {
        IsoFieldDefinition fieldDefinition = new IsoFieldDefinition();
        IsoFieldMeta annotation = field.getAnnotation(IsoFieldMeta.class);
        fieldDefinition.setIndex(annotation.index());
        fieldDefinition.setName(field.getName());
        fieldDefinition.setOriginClass(field.getType());
        fieldDefinition.setPattern(annotation.pattern());
        fieldDefinition.setFixed(annotation.fixed());
        fieldDefinition.setLength(annotation.length());
        fieldDefinition.setRemark(annotation.remark());
        fieldDefinition.setStatus(annotation.status());
        fieldDefinition.setDomainType(annotation.domainType());

        fieldDefinition.setDomainNo(annotation.domainNo());
        fieldDefinition.setMaxLength(fieldDefinition.getFixed() && annotation.maxLength() == -1 ?
                fieldDefinition.getLength() : annotation.maxLength());
        return fieldDefinition;
    }
}
