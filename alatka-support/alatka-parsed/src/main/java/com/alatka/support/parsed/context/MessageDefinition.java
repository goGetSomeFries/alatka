package com.alatka.support.parsed.context;

import java.nio.charset.Charset;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 报文定义类
 *
 * @author ybliu
 */
public class MessageDefinition implements Comparable<MessageDefinition> {

    private Type type;
    private String group;
    private String code;
    private Kind kind;
    private String domain;
    private String usage;
    private DomainType domainType;
    private MessageDefinition header;
    private Class<?> holder;
    private String charset;
    private String remark;

    public enum Type {
        iso, fixed
    }

    public enum Kind {
        header, subPayload, page,
        payload, request, response, none
    }

    public enum DomainType {
        TLV, ULV, UV, DEFAULT, NONE
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDomain() {
        return domain;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public Kind getKind() {
        return kind;
    }

    public void setKind(Kind kind) {
        this.kind = kind;
    }

    public DomainType getDomainType() {
        return domainType;
    }

    public String getUsage() {
        return usage;
    }

    public void setUsage(String usage) {
        this.usage = usage;
    }

    public void setDomainType(DomainType domainType) {
        this.domainType = domainType;
    }

    public MessageDefinition getHeader() {
        return header;
    }

    public void setHeader(MessageDefinition header) {
        this.header = header;
    }

    public Class<?> getHolder() {
        return holder;
    }

    public void setHolder(Class<?> holder) {
        this.holder = holder;
    }

    public Charset getCharset() {
        return Charset.forName(charset);
    }

    public void setCharset(String charset) {
        this.charset = charset;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public MessageDefinition copy() {
        MessageDefinition definition = new MessageDefinition();
        definition.setType(this.type);
        definition.setGroup(this.group);
        definition.setCode(this.code);
        definition.setKind(this.kind);
        definition.setDomain(this.domain);
        return definition;
    }

    public String identity() {
        return Stream.of(this.type.name(),
                this.group,
                this.code,
                this.kind.name(),
                this.domain)
                .filter(s -> s != null && !s.isEmpty())
                .collect(Collectors.joining(":"));
    }

    @Override
    public int compareTo(MessageDefinition definition) {
        int typeOrder = this.type.compareTo(definition.type);
        int groupOrder = this.group.compareTo(definition.group);
        int codeOrder = this.code.compareTo(definition.code);
        int kindOrder = this.kind.compareTo(definition.kind);
        int domainOrder = this.domain.compareTo(definition.domain);
        return typeOrder != 0 ? typeOrder
                : groupOrder != 0 ? groupOrder
                : codeOrder != 0 ? codeOrder
                : kindOrder != 0 ? kindOrder : domainOrder;
    }

    @Override
    public String toString() {
        return "MessageDefinition{" + this.identity() + ":" + this.remark + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MessageDefinition that = (MessageDefinition) o;
        return Objects.equals(type, that.type)
                && Objects.equals(group, that.group)
                && Objects.equals(code, that.code)
                && Objects.equals(kind, that.kind)
                && Objects.equals(domain, that.domain);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, group, code, kind, domain);
    }
}
