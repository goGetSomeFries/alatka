package com.alatka.support.parsed.annotation;

import java.lang.annotation.*;

/**
 * @author ybliu
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.METHOD})
public @interface FixedFieldMeta {

    int index();

    String name();

    String pattern() default "";

    boolean fixed() default true;

    String listSizeField() default "";

    int length();

    int offset() default -1;

    String remark() default "";

    int status() default 1;
}
