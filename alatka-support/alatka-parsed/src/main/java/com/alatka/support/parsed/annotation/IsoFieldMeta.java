package com.alatka.support.parsed.annotation;

import java.lang.annotation.*;

/**
 * @author ybliu
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.METHOD})
public @interface IsoFieldMeta {

    int index();

    int domainNo();

    String name();

    String pattern() default "";

    boolean fixed();

    int length();

    int maxLength();

    String remark() default "";

    int status() default 1;
}
