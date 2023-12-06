package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.annotation.MessageMeta;
import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;
import com.alatka.support.parsed.holder.MessageHolder;
import org.reflections.Reflections;

import java.lang.reflect.Field;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 注解报文定义解析器
 *
 * @author ybliu
 * @see AbstractMessageDefinitionBuilder
 */
public abstract class AnnotationMessageDefinitionBuilder extends AbstractMessageDefinitionBuilder<Class<?>> {

    private final String packageName;

    public AnnotationMessageDefinitionBuilder(String packageName) {
        this.packageName = packageName;
    }

    @Override
    protected <S extends FieldDefinition> List<S> buildFieldDefinitions(MessageDefinition definition, Class<?> source) {
        List<Field> list = new ArrayList<>();
        this.buildDeclaredFields(source, list);

        return list.stream()
                .map(this::buildFieldDefinition)
                .map(obj -> (S) obj)
                .sorted(Comparator.comparing(FieldDefinition::getIndex))
                .collect(Collectors.toList());
    }

    /**
     * 获取（父）类字段
     *
     * @param clazz 配置类
     * @param list  {@link Field}集合
     */
    private void buildDeclaredFields(Class<?> clazz, List<Field> list) {
        list.addAll(Arrays.asList(clazz.getDeclaredFields()));
        Class<?> superclass = clazz.getSuperclass();
        if (superclass != null && superclass.isAnnotationPresent(MessageMeta.class)) {
            this.buildDeclaredFields(superclass, list);
        }
    }

    /**
     * 构建{@link FieldDefinition}对象
     *
     * @param <S>   {@link FieldDefinition}
     * @param field {@link Field}
     * @return {@link FieldDefinition}
     */
    protected abstract <S extends FieldDefinition> S buildFieldDefinition(Field field);

    @Override
    protected List<MessageDefinition> buildMessageDefinitions(Class<?> source) {
        MessageDefinition definition = this.buildMessageDefinition(source);
        return Collections.singletonList(definition);
    }

    private MessageDefinition buildMessageDefinition(Class<?> clazz) {
        MessageMeta annotation = clazz.getAnnotation(MessageMeta.class);
        MessageDefinition definition = new MessageDefinition();
        definition.setType(annotation.type());
        definition.setGroup(annotation.group());
        definition.setCode(annotation.code());
        definition.setKind(annotation.kind());
        definition.setDomain(annotation.domain());
        definition.setUsage(annotation.usage());
        definition.setDomainType(annotation.domainType());
        definition.setHolder(annotation.customize() ? MessageHolder.class : clazz);
        definition.setCharset(annotation.charset().isEmpty() ? "GBK" : annotation.charset());
        definition.setRemark(annotation.remark().isEmpty() ? null : annotation.remark());
        if (annotation.header() != Class.class) {
            MessageDefinition header = MessageDefinitionContext.getInstance().messageDefinition(annotation.header());
            definition.setHeader(header);
        }
        return definition;
    }

    @Override
    protected List<Class<?>> getSources() {
        Reflections reflections = new Reflections(this.packageName);
        Set<Class<?>> set = reflections.getTypesAnnotatedWith(MessageMeta.class, true);
        ArrayList<Class<?>> list = new ArrayList<>(set);
        list.sort(Comparator.comparing(this::buildMessageDefinition));
        return list;
    }

    @Override
    public void refresh() {
        throw new UnsupportedOperationException("注解不支持动态加载");
    }
}
