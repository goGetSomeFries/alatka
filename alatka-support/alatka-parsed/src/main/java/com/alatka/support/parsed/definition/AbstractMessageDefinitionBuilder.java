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
        Map<String, List<FieldDefinition>> templates = sources.stream()
                .filter(source -> isTemplate(mapping.get(source)))
                .collect(Collectors.toMap(source -> buildTemplateKey(mapping.get(source)), this::buildFieldDefinitions));

        Map<String, List<FieldDefinition>> fieldDefinitionsMap = sources.stream()
                .filter(source -> !isTemplate(mapping.get(source)))
                .collect(Collectors.toMap(source -> buildKey(mapping.get(source)),
                        source -> buildFieldDefinitions(mapping.get(source), source, templates)));

        Map<String, MessageDefinition> messageDefinitionMap = sources.stream()
                .filter(source -> !isTemplate(mapping.get(source)))
                .collect(Collectors.toMap(source -> buildKey(mapping.get(source)), mapping::get));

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
        Map<S, S> map = templates.get(this.buildTemplateKey(definition))
                .stream().collect(Collectors.toMap(Function.identity(), Function.identity()));

        // 如果模板对象存在，使用该对象，减少FieldDefinition对象创建
        return this.buildFieldDefinitions(source).stream()
                .map(fieldDefinition -> map.getOrDefault(fieldDefinition, (S) fieldDefinition))
                .collect(Collectors.toList());
    }

    /**
     * @param definition
     * @return
     */
    private String buildKey(MessageDefinition definition) {
        return definition.getType().concat(":")
                .concat(definition.getGroup()).concat(":")
                .concat(definition.getCode());
    }

    private String buildTemplateKey(MessageDefinition definition) {
        return definition.getType().concat(":").concat(definition.getGroup());
    }

    /**
     * 是否为模板
     *
     * @param definition
     * @return
     */
    private boolean isTemplate(MessageDefinition definition) {
        return "template".equals(definition.getCode());
    }

    /**
     * 构建{@link MessageDefinition}
     *
     * @param source
     * @return
     */
    protected abstract MessageDefinition buildMessageDefinition(T source);

    /**
     * 构造{@link FieldDefinition}集合
     *
     * @param source
     * @param <S>
     * @return
     */
    protected abstract <S extends FieldDefinition> List<S> buildFieldDefinitions(T source);

    /**
     * 获取报文配置信息数据源
     *
     * @return 配置源集合
     */
    protected abstract List<T> getSources();

}
