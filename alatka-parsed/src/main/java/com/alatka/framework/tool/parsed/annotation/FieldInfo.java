package com.alatka.framework.tool.parsed.annotation;

import com.alatka.framework.tool.parsed.context.FieldMeta;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @author ybliu
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD})
public @interface FieldInfo {

    /**
     * 字段位置，正序排序
     */
    int index() default -1;

    /**
     * 字段长度
     */
    int length();

    /**
     * 字段位置偏移量
     */
    int offset() default -1;

    /**
     * 是否变长域
     */
    boolean unfixed() default false;

    /**
     * 集合数量字段名称
     */
    String listSizeField() default "";

    /**
     * 数据类型
     */
    FieldMeta.FieldType fieldType() default FieldMeta.FieldType.NONE;

    /**
     * 日期格式（若为日期类型）
     */
    String datePattern() default "";

    /**
     * 数据非空
     */
    boolean required() default false;

    /**
     * 是否抛出异常
     */
    boolean thrown() default true;

    /**
     * 字段描述
     */
    String desc() default "";

    /**
     * 字段备注
     */
    String memo() default "";
}
