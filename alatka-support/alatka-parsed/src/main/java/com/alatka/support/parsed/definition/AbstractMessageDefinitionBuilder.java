package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author ybliu
 */
public abstract class AbstractMessageDefinitionBuilder<T> implements MessageDefinitionBuilder {

    @Override
    public void build() {
        List<T> sources = this.getSources();

        // source -> messageDefinition 映射
        Map<T, MessageDefinition> mapping = sources.stream()
                .collect(Collectors.toMap(Function.identity(), this::buildMessageDefinition));

        // 模板对象，减少FieldDefinition对象创建，节省内存开销
        Map<String, List<FieldDefinition>> fieldDefinitionsTemplate = sources.stream()
                .filter(source -> isTemplate(mapping.get(source)))
                .collect(Collectors.toMap(source -> buildTemplateKey(mapping.get(source)),
                        source -> {
                            List<FieldDefinition> list = this.buildFieldDefinitions(source);
                            list.forEach(this::postBuildFieldDefinition);
                            return list;
                        }));

        Map<String, List<FieldDefinition>> fieldDefinitionsMap = sources.stream()
                .filter(source -> !isTemplate(mapping.get(source)))
                .collect(Collectors.toMap(source -> buildKey(mapping.get(source)),
                        source -> buildFieldDefinitions(mapping.get(source), source, fieldDefinitionsTemplate)));

        // 模板对象，默认值
        Map<String, MessageDefinition> messageDefinitionTemplate = sources.stream()
                .filter(source -> isTemplate(mapping.get(source)))
                .collect(Collectors.toMap(source -> buildTemplateKey(mapping.get(source)), mapping::get));

        Map<String, MessageDefinition> messageDefinitionMap = sources.stream()
                .filter(source -> !isTemplate(mapping.get(source)))
                .collect(Collectors.toMap(source -> buildKey(mapping.get(source)),
                        source -> buildMessageDefinition(mapping.get(source), messageDefinitionTemplate)));

        MessageDefinitionContext context = MessageDefinitionContext.getInstance();
        context.setFieldDefinitionsMap(fieldDefinitionsMap);
        context.setMessageDefinitionMap(messageDefinitionMap);
    }

    @Override
    public void refresh() {
        this.build();
    }


    /**
     * 构造{@link FieldDefinition}集合
     *
     * @param definition {@link MessageDefinition}
     * @param source     数据源
     * @param templates  {@link MessageDefinition}模板对象
     * @return {@link FieldDefinition}集合
     */
    private <S extends FieldDefinition> List<S>
    buildFieldDefinitions(MessageDefinition definition, T source, Map<String, List<S>> templates) {
        Map<S, S> map = templates.get(buildTemplateKey(definition))
                .stream().collect(Collectors.toMap(Function.identity(), Function.identity()));

        // 如果模板对象存在，使用该对象，减少FieldDefinition对象创建
        return this.buildFieldDefinitions(source).stream()
                .peek(this::postBuildFieldDefinition)
                .map(fieldDefinition -> map.getOrDefault(fieldDefinition, (S) fieldDefinition))
                .collect(Collectors.toList());
    }

    private MessageDefinition buildMessageDefinition(MessageDefinition definition, Map<String, MessageDefinition> templates) {
        MessageDefinition template = templates.get(buildTemplateKey(definition));
        if (definition.getCharset() == null && template != null) {
            definition.setCharset(template.getCharset().name());
        }
        return definition;
    }

    /**
     * @param definition {@link MessageDefinition}
     * @return
     */
    private String buildKey(MessageDefinition definition) {
        return definition.getType().concat(":")
                .concat(definition.getGroup()).concat(":")
                .concat(definition.getCode());
    }

    /**
     * 构建模板key
     *
     * @param definition {@link MessageDefinition}
     * @return
     */
    private String buildTemplateKey(MessageDefinition definition) {
        return definition.getType().concat(":").concat(definition.getGroup());
    }

    protected void postBuildFieldDefinition(FieldDefinition definition) {
        if (definition.getFieldType() == null) {
            FieldDefinition.FieldType fieldType = null;
            if (this.isNumberType(definition.getClazz())) {
                fieldType = FieldDefinition.FieldType.NUMBER;
            } else {
                fieldType = FieldDefinition.FieldType.STRING;
            }
            definition.setFieldType(fieldType);
        }
    }

    private boolean isNumberType(Class<?> clazz) {
        return clazz == byte.class || clazz == short.class || clazz == int.class || clazz == long.class
                || clazz == float.class || clazz == double.class || clazz.isAssignableFrom(Number.class);
    }

    /**
     * 是否为模板配置
     *
     * @param definition {@link MessageDefinition}
     * @return
     */
    private boolean isTemplate(MessageDefinition definition) {
        return "template".equals(definition.getCode());
    }

    /**
     * 根据数据源构建{@link MessageDefinition}
     *
     * @param source 数据源
     * @return {@link MessageDefinition}
     */
    protected abstract MessageDefinition buildMessageDefinition(T source);

    /**
     * 根据数据源构造{@link FieldDefinition}集合
     *
     * @param source 数据源
     * @param <S>    {@link FieldDefinition}
     * @return {@link FieldDefinition}集合
     */
    protected abstract <S extends FieldDefinition> List<S> buildFieldDefinitions(T source);

    /**
     * 获取报文配置信息数据源：文件、数据库表、配置文件...
     *
     * @return 配置源集合
     */
    protected abstract List<T> getSources();

}
