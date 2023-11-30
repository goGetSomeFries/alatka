package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.FixedFieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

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
            MessageDefinition pageMessageDefinition = new MessageDefinition();
            pageMessageDefinition.setType(messageDefinition.getType());
            pageMessageDefinition.setGroup(messageDefinition.getGroup());
            pageMessageDefinition.setCode(messageDefinition.getCode());
            pageMessageDefinition.setKind(MessageDefinition.Kind.page);
            definition.setPageMessageDefinition(pageMessageDefinition);
        }
    }

    @Override
    protected Class<FixedFieldDefinition> fieldDefinitionClass(MessageDefinition.Kind kind) {
        return FixedFieldDefinition.class;
    }

    @Override
    protected String fileSuffix() {
        return ".fixed.yml";
    }
}
