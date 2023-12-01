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
public @interface IsoFieldMeta {

    int index();

    int domainNo();

    String pattern() default "";

    boolean fixed();

    int length();

    int maxLength() default -1;

    boolean existSubDomain() default false;

    Class[] subDomain() default {};

    FieldDefinition.DomainType domainType() default FieldDefinition.DomainType.ASCII;

    String tag() default "";

    String remark() default "";

    int status() default 1;
}
