package com.alatka.support.parsed.annotation;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

import java.lang.annotation.*;

/**
 * @author ybliu
 * @see MessageMeta
 * @see com.alatka.support.parsed.context.IsoFieldDefinition
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.METHOD})
public @interface IsoFieldMeta {

    /**
     * {@link com.alatka.support.parsed.context.IsoFieldDefinition#setIndex(Integer)}
     */
    int index() default -1;

    /**
     * {@link com.alatka.support.parsed.context.IsoFieldDefinition#setDomainNo(Integer)}
     */
    int domainNo();

    /**
     * {@link com.alatka.support.parsed.context.IsoFieldDefinition#setPattern(String)}
     */
    String pattern() default "";

    /**
     * {@link com.alatka.support.parsed.context.IsoFieldDefinition#setFixed(Boolean)}
     */
    boolean fixed();

    /**
     * {@link com.alatka.support.parsed.context.IsoFieldDefinition#setLength(Integer)}
     */
    int length() default Integer.MIN_VALUE;

    /**
     * {@link com.alatka.support.parsed.context.IsoFieldDefinition#setMaxLength(Integer)}
     */
    int maxLength() default -1;

    /**
     * {@link com.alatka.support.parsed.context.IsoFieldDefinition#setExistSubdomain(Boolean)}
     */
    boolean existSubdomain() default false;

    /**
     * {@link com.alatka.support.parsed.context.IsoFieldDefinition#setSubdomainType(MessageDefinition.DomainType)}
     * {@link MessageDefinition.DomainType}
     */
    MessageDefinition.DomainType subdomainType() default MessageDefinition.DomainType.NONE;

    /**
     * {@link com.alatka.support.parsed.context.IsoFieldDefinition#setParseType(FieldDefinition.ParseType)}
     */
    FieldDefinition.ParseType parseType() default FieldDefinition.ParseType.ASCII;

    /**
     * {@link com.alatka.support.parsed.context.IsoFieldDefinition#setPageSizeName(String)}
     */
    String pageSizeName() default "";

    /**
     * TODO
     */
    Class[] subDomain() default {};

    /**
     * {@link com.alatka.support.parsed.context.IsoFieldDefinition#setAliasName(String)}
     */
    String aliasName() default "";

    /**
     * {@link com.alatka.support.parsed.context.IsoFieldDefinition#setRemark(String)}
     */
    String remark() default "";

    /**
     * {@link com.alatka.support.parsed.context.IsoFieldDefinition#setStatus(Integer)}
     */
    int status() default 1;
}
