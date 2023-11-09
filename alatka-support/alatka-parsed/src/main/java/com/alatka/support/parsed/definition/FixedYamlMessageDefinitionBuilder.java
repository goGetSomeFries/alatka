package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.FixedFieldDefinition;

public class FixedYamlMessageDefinitionBuilder extends YamlMessageDefinitionBuilder {

    public FixedYamlMessageDefinitionBuilder() {
        super("/");
    }

    public FixedYamlMessageDefinitionBuilder(String classpath) {
        super(classpath);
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
