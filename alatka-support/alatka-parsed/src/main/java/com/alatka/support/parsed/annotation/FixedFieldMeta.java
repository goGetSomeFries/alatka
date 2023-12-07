package com.alatka.support.parsed.annotation;

import com.alatka.support.parsed.context.FieldDefinition;

import java.lang.annotation.*;

/**
 * @author ybliu
 * @see MessageMeta
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.METHOD})
public @interface FixedFieldMeta {

    int index();

    String name();

    String pattern() default "";

    boolean fixed() default true;

    String pageSizeName() default "";

    int length();

    FieldDefinition.ParseType domainType() default FieldDefinition.ParseType.ASCII;

    int offset() default -1;

    String remark() default "";

    int status() default 1;
}
