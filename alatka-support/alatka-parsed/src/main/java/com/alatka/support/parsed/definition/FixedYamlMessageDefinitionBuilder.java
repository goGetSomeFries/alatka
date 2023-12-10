package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.FixedFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;

/**
 * 固定格式yaml文件报文定义解析器
 *
 * @author ybliu
 * @see YamlMessageDefinitionBuilder
 * @see AbstractMessageDefinitionBuilder
 */
public class FixedYamlMessageDefinitionBuilder extends YamlMessageDefinitionBuilder {

    public FixedYamlMessageDefinitionBuilder() {
        this("");
    }

    public FixedYamlMessageDefinitionBuilder(String classpath) {
        super(classpath);
    }

    @Override
    protected void postBuildFieldDefinition(MessageDefinition messageDefinition, FieldDefinition fieldDefinition) {
        FixedFieldDefinition definition = (FixedFieldDefinition) fieldDefinition;
        if (definition.getDomainNo() == null) {
            definition.setDomainNo(definition.getIndex());
        }
        if (definition.getFixed() == null) {
            definition.setFixed(Boolean.TRUE);
        }
        if (!definition.getFixed()) {
            MessageDefinition pageKey = messageDefinition.copy();
            pageKey.setKind(MessageDefinition.Kind.page);
            MessageDefinition pageMessageDefinition = MessageDefinitionContext.getInstance()
                    .messageDefinition(pageKey);
            definition.setPageMessageDefinition(pageMessageDefinition);
        }
    }

    @Override
    protected Class<FixedFieldDefinition> fieldDefinitionClass() {
        return FixedFieldDefinition.class;
    }

    @Override
    protected MessageDefinition.Type type() {
        return MessageDefinition.Type.fixed;
    }
}
