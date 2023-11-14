package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.annotation.FixedFieldMeta;
import com.alatka.support.parsed.context.FixedFieldDefinition;

import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicInteger;

public class FixedAnnotationMessageDefinitionBuilder extends AnnotationMessageDefinitionBuilder {

    public FixedAnnotationMessageDefinitionBuilder(String packageName) {
        super(packageName);
    }

    @Override
    protected FixedFieldDefinition buildFieldDefinition(Field field, AtomicInteger counter) {
        FixedFieldDefinition fieldDefinition = new FixedFieldDefinition();
        FixedFieldMeta annotation = field.getAnnotation(FixedFieldMeta.class);
        fieldDefinition.setIndex(annotation.index());
        fieldDefinition.setName(annotation.name());
        fieldDefinition.setOriginClass(field.getDeclaringClass());
        fieldDefinition.setPattern(annotation.pattern());
        fieldDefinition.setFixed(annotation.fixed());
        fieldDefinition.setLength(annotation.length());
        fieldDefinition.setRemark(annotation.remark());
        fieldDefinition.setStatus(annotation.status());

        fieldDefinition.setOffset(annotation.offset());
        if (fieldDefinition.getOffset() == -1) {
            fieldDefinition.setOffset(counter.getAndAdd(fieldDefinition.getLength()));
        } else {
            counter.set(fieldDefinition.getOffset() + fieldDefinition.getLength());
        }
        fieldDefinition.setPageSizeName(annotation.pageSizeName());
        return fieldDefinition;
    }
}
