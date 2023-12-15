package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.annotation.IsoFieldMeta;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;
import com.alatka.support.parsed.util.ClassUtil;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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
    protected MessageDefinition.Type type() {
        return MessageDefinition.Type.iso;
    }

    @Override
    protected IsoFieldDefinition buildFieldDefinition(Field field) {
        IsoFieldDefinition fieldDefinition = new IsoFieldDefinition();
        IsoFieldMeta annotation = field.getAnnotation(IsoFieldMeta.class);
        fieldDefinition.setIndex(annotation.index() == -1 ? annotation.domainNo() : annotation.index());
        fieldDefinition.setDomainNo(annotation.domainNo());
        fieldDefinition.setName(field.getName());
        fieldDefinition.setOriginClass(field.getType());
        fieldDefinition.setPattern(annotation.pattern());
        fieldDefinition.setFixed(annotation.fixed());
        fieldDefinition.setLength(annotation.length());
        fieldDefinition.setRemark(annotation.remark());
        fieldDefinition.setStatus(annotation.status());
        fieldDefinition.setParseType(annotation.parseType());

        fieldDefinition.setMaxLength(fieldDefinition.getFixed() && annotation.maxLength() == -1 ?
                fieldDefinition.getLength() : annotation.maxLength());
        fieldDefinition.setExistSubdomain(annotation.existSubdomain());
        if (fieldDefinition.getExistSubdomain()) {
            Class<?>[] classes = annotation.subDomain();
            Map<String, MessageDefinition> map = Stream.of(classes)
                    .map(MessageDefinitionContext.getInstance()::messageDefinition)
                    .collect(Collectors.toMap(definition ->
                            definition.getUsage().isEmpty() ? IsoFieldDefinition.SUBFIELD_KEY_DEFAULT : definition.getUsage(), Function.identity()));
            fieldDefinition.setUsageMap(map);
        }
        fieldDefinition.setSubdomainType(annotation.subdomainType());

        fieldDefinition.setPageSizeName(annotation.pageSizeName());
        if (!fieldDefinition.getPageSizeName().isEmpty() && List.class.isAssignableFrom(fieldDefinition.getClazz())) {
            Class<?> pageClass = ClassUtil.getGenericType(field);
            MessageDefinition definition = MessageDefinitionContext.getInstance().messageDefinition(pageClass);
            fieldDefinition.setPageMessageDefinition(definition);
        }
        return fieldDefinition;
    }
}
