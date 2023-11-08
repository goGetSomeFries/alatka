package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.annotation.MessageMeta;
import com.alatka.support.parsed.context.FieldDefinition;
import org.reflections.Reflections;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public abstract class AnnotationFieldDefinitionBuilder extends AbstractFieldDefinitionBuilder<Class<?>> {

    private String packageName;

    public AnnotationFieldDefinitionBuilder(String packageName) {
        this.packageName = packageName;
    }

    @Override
    protected <S extends FieldDefinition> List<S> doBuild(Class<?> source) {
        List<Field> list = new ArrayList<>();
        this.buildDeclaredFields(source, list);

        AtomicInteger counter = new AtomicInteger(0);
        return list.stream()
                .map(field -> (S) this.doBuild(field, counter))
                .collect(Collectors.toList());
    }

    private void buildDeclaredFields(Class<?> clazz, List<Field> list) {
        list.addAll(Arrays.asList(clazz.getDeclaredFields()));
        Class<?> superclass = clazz.getSuperclass();
        if (superclass != null && superclass.isAnnotationPresent(MessageMeta.class)) {
            this.buildDeclaredFields(superclass, list);
        }
    }

    protected abstract <S extends FieldDefinition> S doBuild(Field field, AtomicInteger counter);

    @Override
    protected Factors buildFactors(Class<?> source) {
        MessageMeta annotation = source.getAnnotation(MessageMeta.class);
        return new Factors(annotation.type(), annotation.group(), annotation.code());
    }

    @Override
    protected List<Class<?>> getSources() {
        Reflections reflections = new Reflections(this.packageName);
        Set<Class<?>> set = reflections.getTypesAnnotatedWith(MessageMeta.class, true);
        return new ArrayList<>(set);
    }

    @Override
    public void refresh() {
        throw new UnsupportedOperationException("注解不支持动态加载");
    }
}
