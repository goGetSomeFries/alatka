package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.annotation.FixedFieldMeta;
import com.alatka.support.parsed.context.FixedFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;

/**
 * 固定格式注解报文定义解析器
 *
 * @author ybliu
 * @see AnnotationMessageDefinitionBuilder
 * @see AbstractMessageDefinitionBuilder
 */
public class FixedAnnotationMessageDefinitionBuilder extends AnnotationMessageDefinitionBuilder {

    public FixedAnnotationMessageDefinitionBuilder(String packageName) {
        super(packageName);
    }

    @Override
    protected MessageDefinition.Type type() {
        return MessageDefinition.Type.fixed;
    }

    @Override
    protected FixedFieldDefinition buildFieldDefinition(Field field) {
        FixedFieldDefinition fieldDefinition = new FixedFieldDefinition();
        FixedFieldMeta annotation = field.getAnnotation(FixedFieldMeta.class);
        fieldDefinition.setIndex(annotation.domainNo());
        fieldDefinition.setDomainNo(annotation.domainNo());
        fieldDefinition.setName(field.getName());
        fieldDefinition.setOriginClass(field.getType());
        fieldDefinition.setPattern(annotation.pattern());
        fieldDefinition.setFixed(annotation.fixed());
        fieldDefinition.setLength(annotation.length());
        fieldDefinition.setRemark(annotation.remark());
        fieldDefinition.setStatus(annotation.status());
        fieldDefinition.setParseType(annotation.parseType());

        fieldDefinition.setPageSizeName(annotation.pageSizeName());

        if (!fieldDefinition.getFixed()) {
            Class<?> pageClass = this.getGenericType(field);
            MessageDefinition definition = MessageDefinitionContext.getInstance().messageDefinition(pageClass);
            fieldDefinition.setPageMessageDefinition(definition);
        }
        return fieldDefinition;
    }

    /**
     * 获取集合泛型类型
     *
     * @param field {@link Field}
     * @return 集合泛型类型
     */
    private Class<?> getGenericType(Field field) {
        ParameterizedType type = (ParameterizedType) field.getGenericType();
        return (Class<?>) type.getActualTypeArguments()[0];
    }
}
