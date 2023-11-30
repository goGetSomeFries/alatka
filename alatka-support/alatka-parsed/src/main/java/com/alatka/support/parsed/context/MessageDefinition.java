package com.alatka.support.parsed.context;

import java.nio.charset.Charset;
import java.util.Objects;

/**
 * 报文定义类
 *
 * @author ybliu
 */
public class MessageDefinition {

    private Type type;
    private String group;
    private String code;
    private Kind kind;
    private String domain;
    private MessageDefinition header;
    private Class<?> holder;
    private String charset;
    private String remark;

    public enum Type {
        iso, fixed
    }

    public enum Kind {
        header, payload, request, response, subPayload, page, none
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

    @Override
    public String toString() {
        return "MessageDefinition{" + MessageDefinitionUtil.generateIdentity(this) + ":" + this.remark + "}";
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
