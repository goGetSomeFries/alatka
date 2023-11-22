package com.alatka.support.parsed.context;

import com.alatka.support.parsed.annotation.MessageMeta;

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
        return generateIdentity(definition);
    }

    /**
     * {@link MessageDefinition}
     *
     * @param definition
     * @return
     */
    public static String generateIdentity(MessageDefinition definition) {
        return definition.getType().name().concat(":")
                .concat(definition.getGroup()).concat(":")
                .concat(definition.getCode()).concat(":")
                .concat(definition.getKind().name());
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
        return definition;
    }

}
