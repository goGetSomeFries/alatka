package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.*;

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
        if (!fieldDefinition.getFixed()) {
            MessageDefinition pageKey = new MessageDefinition();
            pageKey.setType(messageDefinition.getType());
            pageKey.setGroup(messageDefinition.getGroup());
            pageKey.setCode(messageDefinition.getCode());
            pageKey.setKind(MessageDefinition.Kind.page);
            MessageDefinition pageMessageDefinition = MessageDefinitionContext.getInstance()
                    .messageDefinition(MessageDefinitionUtil.generateIdentity(pageKey));
            definition.setPageMessageDefinition(pageMessageDefinition);
        }
    }

    @Override
    protected Class<FixedFieldDefinition> fieldDefinitionClass() {
        return FixedFieldDefinition.class;
    }

    @Override
    protected String fileSuffix() {
        return ".fixed.yml";
    }
}
