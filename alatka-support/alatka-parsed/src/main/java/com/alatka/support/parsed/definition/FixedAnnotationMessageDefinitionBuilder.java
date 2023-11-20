package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.annotation.FixedFieldMeta;
import com.alatka.support.parsed.context.FixedFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;
import com.alatka.support.parsed.context.MessageDefinitionUtil;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author ybliu
 */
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

        if (!fieldDefinition.getFixed()) {
            Class<?> pageClass = this.getGenericType(field);
            MessageDefinition definition = MessageDefinitionContext.getInstance()
                    .messageDefinition(MessageDefinitionUtil.generateIdentity(pageClass));
            fieldDefinition.setPageMessageDefinition(definition);
        }
        return fieldDefinition;
    }

    private Class<?> getGenericType(Field field) {
        ParameterizedType type = (ParameterizedType) field.getGenericType();
        return (Class<?>) type.getActualTypeArguments()[0];
    }
}
