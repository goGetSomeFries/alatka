package com.alatka.support.parsed.annotation;

import java.lang.annotation.*;

/**
 * @author ybliu
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
public @interface MessageMeta {

    String type();

    String group();

    String code();

    boolean customize() default false;

    String charset() default "GBK";

    String remark() default "";
}
