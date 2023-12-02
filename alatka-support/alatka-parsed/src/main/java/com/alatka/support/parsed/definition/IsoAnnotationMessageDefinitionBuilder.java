package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.annotation.IsoFieldMeta;
import com.alatka.support.parsed.context.IsoFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;
import com.alatka.support.parsed.context.MessageDefinitionUtil;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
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
        fieldDefinition.setExistSubdomain(annotation.existSubDomain());
        if (fieldDefinition.getExistSubdomain()) {
            MessageDefinitionContext context = MessageDefinitionContext.getInstance();
            Class<?>[] classes = annotation.subDomain();
            Map<String, MessageDefinition> map = Stream.of(classes)
                    .map(MessageDefinitionUtil::generateIdentity)
                    .map(context::messageDefinition)
                    .collect(Collectors.toMap(d -> {
                        String domain = d.getDomain();
                        return domain.contains(".") ? domain.substring(domain.indexOf(".")) : IsoFieldDefinition.SUBFIELD_KEY_DEFAULT;
                    }, Function.identity()));
            fieldDefinition.setSubdomainMap(map);
        }
        fieldDefinition.setTag(annotation.tag());
        return fieldDefinition;
    }
}
