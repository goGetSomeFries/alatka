package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;
import com.alatka.support.parsed.context.MessageDefinitionUtil;

import java.time.temporal.Temporal;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * {@link MessageDefinitionBuilder}抽象类
 *
 * @param <T> source
 * @author ybliu
 * @see MessageDefinitionBuilder
 */
public abstract class AbstractMessageDefinitionBuilder<T> implements MessageDefinitionBuilder {

    @Override
    public void build() {
        MessageDefinitionContext context = MessageDefinitionContext.getInstance();

        List<T> sources = this.getSources();

        // source -> List<MessageDefinition> 映射
        Map<T, List<MessageDefinition>> mapping = sources.stream()
                .collect(Collectors.toMap(Function.identity(), this::buildMessageDefinitions));

        // 模板对象，默认值
        Map<String, MessageDefinition> messageDefinitionTemplate = sources.stream()
                .flatMap(source -> mapping.get(source).stream())
                .filter(this::isTemplate)
                .collect(Collectors.toMap(this::buildTemplateKey, Function.identity()));

        // context 设置 MessageDefinition
        sources.stream()
                .flatMap(source -> mapping.get(source).stream())
                .filter(definition -> !isTemplate(definition))
                .sorted()
                .forEach(definition -> context.messageDefinition(
                        MessageDefinitionUtil.generateIdentity(definition),
                        buildMessageDefinition(definition, messageDefinitionTemplate))
                );

        // 模板对象，减少FieldDefinition对象创建，节省内存开销
        Map<String, List<FieldDefinition>> fieldDefinitionsTemplate = sources.stream()
                .flatMap(source -> mapping.get(source).stream().map(definition -> new Wrapper(definition, source)))
                .filter(wrapper -> isTemplate(wrapper.definition))
                .collect(Collectors.toMap(
                        wrapper -> buildTemplateKey(wrapper.definition),
                        wrapper -> {
                            List<FieldDefinition> list = this.buildFieldDefinitions(wrapper.definition, wrapper.source);
                            list.forEach(this::postBuildFieldDefinition);
                            return list;
                        }));

        // context 设置 List<FieldDefinition>
        sources.stream()
                .flatMap(source -> mapping.get(source).stream().map(definition -> new Wrapper(definition, source)))
                .filter(wrapper -> !isTemplate(wrapper.definition))
                .sorted()
                .forEach(wrapper -> context.fieldDefinitions(
                        wrapper.definition,
                        buildFieldDefinitions(wrapper.definition, wrapper.source, fieldDefinitionsTemplate)));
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
    private <S extends FieldDefinition> List<S> buildFieldDefinitions(
            MessageDefinition definition, T source, Map<String, List<S>> templates) {
        List<S> list = templates.get(buildTemplateKey(definition));
        Map<S, S> map = list == null ? Collections.emptyMap()
                : list.stream().collect(Collectors.toMap(Function.identity(), Function.identity()));

        // 如果模板对象存在，使用该对象，减少FieldDefinition对象创建
        return this.buildFieldDefinitions(definition, source).stream()
                .peek(this::postBuildFieldDefinition)
                .map(fieldDefinition -> map.getOrDefault(fieldDefinition, (S) fieldDefinition))
                .collect(Collectors.toList());
    }

    /**
     * 构造{@link MessageDefinition}集合
     *
     * @param definition {@link MessageDefinition}
     * @param templates  {@link MessageDefinition}模板
     * @return {@link MessageDefinition}
     */
    private MessageDefinition buildMessageDefinition(MessageDefinition definition, Map<String, MessageDefinition> templates) {
        MessageDefinition template = templates.get(buildTemplateKey(definition));
        if (template == null) {
            return definition;
        }
        if (definition.getHolder() == null) {
            definition.setHolder(template.getHolder());
        }
        if (definition.getCharset() == null) {
            definition.setCharset(template.getCharset().name());
        }
        if (definition.getRemark() == null) {
            definition.setRemark(template.getRemark());
        }
        return definition;
    }

    /**
     * 是否为模板配置
     *
     * @param definition {@link MessageDefinition}
     * @return 是否为模板配置
     */
    private boolean isTemplate(MessageDefinition definition) {
        return "template".equals(definition.getCode());
    }

    /**
     * 构建模板key
     *
     * @param definition {@link MessageDefinition}
     * @return 模板key
     */
    private String buildTemplateKey(MessageDefinition definition) {
        return Stream.of(definition.getType().name(),
                definition.getGroup(),
                definition.getKind().name(),
                definition.getDomain())
                .filter(s -> !s.isEmpty())
                .collect(Collectors.joining(":"));
    }

    /**
     * {@link FieldDefinition} 后处理器
     *
     * @param definition {@link FieldDefinition}
     */
    protected void postBuildFieldDefinition(FieldDefinition definition) {
        if (definition.getClazz().isPrimitive()) {
            throw new IllegalArgumentException("fieldDefinition: " + definition + "不支持原始类型");
        }

        if (definition.getStatus() == null) {
            definition.setStatus(1);
        }
        if (definition.getFieldType() == null) {
            FieldDefinition.FieldType fieldType = null;
            // TODO
            if (this.isNumberType(definition.getClazz())) {
                fieldType = FieldDefinition.FieldType.NUMBER;
            } else if (String.class == definition.getClazz()) {
                fieldType = FieldDefinition.FieldType.STRING;
            } else {
                fieldType = FieldDefinition.FieldType.NONE;
            }
            definition.setFieldType(fieldType);
        }
        if (definition.getDomainType() == null) {
            FieldDefinition.DomainType domainType = definition.getFieldType() == FieldDefinition.FieldType.NUMBER
                    || definition.getFieldType() == FieldDefinition.FieldType.STRING ?
                    FieldDefinition.DomainType.ASCII : FieldDefinition.DomainType.NONE;
            definition.setDomainType(domainType);
        }
    }

    /**
     * 数值类型
     *
     * @param clazz {@link FieldDefinition#getClazz()}
     * @return 是否数值类型
     */
    private boolean isNumberType(Class<?> clazz) {
        return Number.class.isAssignableFrom(clazz)
                || Date.class.isAssignableFrom(clazz)
                || Temporal.class.isAssignableFrom(clazz);
    }

    /**
     * 根据数据源构建{@link MessageDefinition}集合<br>
     * source:messageDefinition 可为 1:1 或 1:N
     *
     * @param source 数据源
     * @return {@link MessageDefinition}集合
     */
    protected abstract List<MessageDefinition> buildMessageDefinitions(T source);

    /**
     * 根据数据源构造{@link FieldDefinition}集合
     *
     * @param <S>        {@link FieldDefinition}
     * @param definition {@link MessageDefinition}
     * @param source     数据源
     * @return {@link FieldDefinition}集合
     */
    protected abstract <S extends FieldDefinition> List<S> buildFieldDefinitions(MessageDefinition definition, T source);

    /**
     * 获取报文配置信息数据源：注解、数据库表、配置文件...
     *
     * @return 配置源集合
     */
    protected abstract List<T> getSources();

    /**
     * source & {@link MessageDefinition} container
     */
    private class Wrapper implements Comparable<Wrapper> {

        private final MessageDefinition definition;
        private final T source;

        public Wrapper(MessageDefinition definition, T source) {
            this.definition = definition;
            this.source = source;
        }

        @Override
        public int compareTo(Wrapper o) {
            return this.definition.compareTo(o.definition);
        }
    }

}
