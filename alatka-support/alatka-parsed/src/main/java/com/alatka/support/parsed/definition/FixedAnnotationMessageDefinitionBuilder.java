package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.annotation.FixedFieldMeta;
import com.alatka.support.parsed.context.FixedFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;
import com.alatka.support.parsed.util.ClassUtil;

import java.lang.reflect.Field;
import java.util.List;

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

        if (!fieldDefinition.getFixed() &&
                !fieldDefinition.getPageSizeName().isEmpty() &&
                List.class.isAssignableFrom(fieldDefinition.getClazz())) {
            Class<?> pageClass = ClassUtil.getGenericType(field);
            MessageDefinition definition = MessageDefinitionContext.getInstance().messageDefinition(pageClass);
            fieldDefinition.setPageMessageDefinition(definition);
        }
        return fieldDefinition;
    }
}
