package com.alatka.support.parsed.annotation;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

import java.lang.annotation.*;

/**
 * 固定格式报文域元配置
 *
 * @author ybliu
 * @see MessageMeta
 * @see com.alatka.support.parsed.context.FixedFieldDefinition
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.METHOD})
public @interface FixedFieldMeta {

    /**
     * {@link com.alatka.support.parsed.context.FixedFieldDefinition#setIndex(Integer)}
     */
    int domainNo();

    /**
     * {@link com.alatka.support.parsed.context.FixedFieldDefinition#setPattern(String)}
     */
    String pattern() default "";

    /**
     * {@link com.alatka.support.parsed.context.FixedFieldDefinition#setFixed(Boolean)}
     */
    boolean fixed() default true;

    /**
     * {@link com.alatka.support.parsed.context.FixedFieldDefinition#setLength(Integer)}
     */
    int length();

    /**
     * {@link com.alatka.support.parsed.context.FixedFieldDefinition#setExistSubdomain(Boolean)}
     */
    boolean existSubdomain() default false;

    /**
     * {@link com.alatka.support.parsed.context.FixedFieldDefinition#setSubdomainType(MessageDefinition.DomainType)}
     * {@link MessageDefinition.DomainType}
     */
    MessageDefinition.DomainType subdomainType() default MessageDefinition.DomainType.NONE;

    /**
     * {@link com.alatka.support.parsed.context.FixedFieldDefinition#setParseType(FieldDefinition.ParseType)}
     */
    FieldDefinition.ParseType parseType() default FieldDefinition.ParseType.ASCII;

    /**
     * {@link com.alatka.support.parsed.context.FixedFieldDefinition#setPageSizeName(String)}
     */
    String pageSizeName() default "";

    /**
     * {@link com.alatka.support.parsed.context.FixedFieldDefinition#setRemark(String)}
     */
    String remark() default "";

    /**
     * {@link com.alatka.support.parsed.context.FixedFieldDefinition#setStatus(Integer)}
     */
    int status() default 1;
}
