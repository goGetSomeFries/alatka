package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.annotation.IsoFieldMeta;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;

import java.lang.reflect.Field;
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
    protected IsoFieldDefinition buildFieldDefinition(Field field) {
        IsoFieldDefinition fieldDefinition = new IsoFieldDefinition();
        IsoFieldMeta annotation = field.getAnnotation(IsoFieldMeta.class);
        fieldDefinition.setIndex(annotation.index());
        fieldDefinition.setDomainNo(annotation.domainNo());
        fieldDefinition.setName(field.getName());
        fieldDefinition.setOriginClass(field.getType());
        fieldDefinition.setPattern(annotation.pattern());
        fieldDefinition.setFixed(annotation.fixed());
        fieldDefinition.setLength(annotation.length());
        fieldDefinition.setRemark(annotation.remark());
        fieldDefinition.setStatus(annotation.status());
        fieldDefinition.setDomainType(annotation.domainType());

        fieldDefinition.setMaxLength(fieldDefinition.getFixed() && annotation.maxLength() == -1 ?
                fieldDefinition.getLength() : annotation.maxLength());
        fieldDefinition.setExistSubdomain(annotation.existSubDomain());
        if (fieldDefinition.getExistSubdomain()) {
            Class<?>[] classes = annotation.subDomain();
            Map<String, MessageDefinition> map = Stream.of(classes)
                    .map(MessageDefinitionContext.getInstance()::messageDefinition)
                    .collect(Collectors.toMap(definition -> {
                        String domain = definition.getDomain();
                        return domain.contains(".") ? domain.substring(domain.indexOf(".") + 1) : IsoFieldDefinition.SUBFIELD_KEY_DEFAULT;
                    }, Function.identity()));
            fieldDefinition.setUsageMap(map);
        }
        fieldDefinition.setSubdomainType(annotation.subdomainType());
        return fieldDefinition;
    }
}
