package com.alatka.support.parsed.util;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author ybliu
 */
public class ClassUtil {

    public static Object newInstance(Class<?> clazz) {
        try {
            Constructor<?> constructor = clazz.getDeclaredConstructor();
            constructor.setAccessible(true);
            return constructor.newInstance();
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    public static Class<?> forName(String className) {
        try {
            return Class.forName(className);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static <T> T mapToObject(Map<String, Object> map, Class<T> clazz) {
        List<Field> list = new ArrayList<>();
        buildDeclaredFields(clazz, list);
        try {
            T instance = clazz.newInstance();
            for (Field field : list) {
                if (map.containsKey(field.getName())) {
                    field.setAccessible(true);
                    field.set(instance, map.get(field.getName()));
                }
            }
            return instance;
        } catch (InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public static void buildDeclaredFields(Class<?> clazz, List<Field> list) {
        list.addAll(Arrays.asList(clazz.getDeclaredFields()));
        Class<?> superclass = clazz.getSuperclass();
        if (superclass != null && superclass != Object.class) {
            buildDeclaredFields(superclass, list);
        }
    }

    public static void setFieldValue(Object instance, String fieldName, Object value) {
        try {
            List<Field> list = new ArrayList<>();
            buildDeclaredFields(instance.getClass(), list);
            Map<String, Field> map = list.stream().collect(Collectors.toMap(Field::getName, Function.identity()));
            Field field = map.get(fieldName);
            field.setAccessible(true);
            field.set(instance, value);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public static Object getFieldValue(Object instance, String fieldName) {
        try {
            List<Field> list = new ArrayList<>();
            buildDeclaredFields(instance.getClass(), list);
            Map<String, Field> map = list.stream().collect(Collectors.toMap(Field::getName, Function.identity()));
            Field field = map.get(fieldName);
            field.setAccessible(true);
            return field.get(instance);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 获取集合泛型类型
     *
     * @param field {@link Field}
     * @return 集合泛型类型
     */
    public static Class<?> getGenericType(Field field) {
        ParameterizedType type = (ParameterizedType) field.getGenericType();
        return (Class<?>) type.getActualTypeArguments()[0];
    }

}
