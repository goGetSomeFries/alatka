package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.annotation.IsoFieldMeta;
import com.alatka.support.parsed.context.IsoFieldDefinition;

import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicInteger;

public class IsoAnnotationMessageDefinitionBuilder extends AnnotationMessageDefinitionBuilder {

    public IsoAnnotationMessageDefinitionBuilder(String packageName) {
        super(packageName);
    }

    @Override
    protected IsoFieldDefinition doBuildFieldDefinitions(Field field, AtomicInteger counter) {
        IsoFieldDefinition fieldDefinition = new IsoFieldDefinition();
        IsoFieldMeta annotation = field.getAnnotation(IsoFieldMeta.class);
        fieldDefinition.setIndex(annotation.index());
        fieldDefinition.setName(annotation.name());
        fieldDefinition.setOriginClass(field.getDeclaringClass());
        fieldDefinition.setPattern(annotation.pattern());
        fieldDefinition.setFixed(annotation.fixed());
        fieldDefinition.setLength(annotation.length());
        fieldDefinition.setRemark(annotation.remark());
        fieldDefinition.setStatus(annotation.status());

        fieldDefinition.setDomainNo(annotation.domainNo());
        fieldDefinition.setMaxLength(annotation.maxLength());
        return fieldDefinition;
    }
}
