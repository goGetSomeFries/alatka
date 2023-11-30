package com.alatka.support.parsed.context;

import com.alatka.support.parsed.annotation.MessageMeta;

import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 报文定义工具类
 *
 * @author ybliu
 */
public class MessageDefinitionUtil {

    public static String generateIdentity(Class<?> clazz) {
        if (!clazz.isAnnotationPresent(MessageMeta.class)) {
            throw new RuntimeException("class: '" + clazz + "' is not annotation by 'MessageMeta'");
        }
        MessageMeta annotation = clazz.getAnnotation(MessageMeta.class);
        MessageDefinition definition = new MessageDefinition();
        definition.setType(annotation.type());
        definition.setGroup(annotation.group());
        definition.setCode(annotation.code());
        definition.setKind(annotation.kind());
        definition.setDomain(annotation.domain());
        return generateIdentity(definition);
    }

    /**
     * {@link MessageDefinition}
     *
     * @param definition
     * @return
     */
    public static String generateIdentity(MessageDefinition definition) {
        return Stream.of(definition.getType().name(),
                        definition.getGroup(),
                        definition.getCode(),
                        definition.getKind().name(),
                        definition.getDomain())
                .filter(s -> !s.isEmpty())
                .collect(Collectors.joining(":"));
    }

    public static MessageDefinition parsingIdentity(Class<?> clazz) {
        String identity = generateIdentity(clazz);
        return parsingIdentity(identity);
    }

    public static MessageDefinition parsingIdentity(String identity) {
        String[] array = identity.split(":");
        MessageDefinition definition = new MessageDefinition();
        definition.setType(MessageDefinition.Type.valueOf(array[0]));
        definition.setGroup(array[1]);
        definition.setCode(array[2]);
        definition.setKind(MessageDefinition.Kind.valueOf(array[3]));
        if (array.length == 5) {
            definition.setDomain(array[4]);
        }
        return definition;
    }

}
