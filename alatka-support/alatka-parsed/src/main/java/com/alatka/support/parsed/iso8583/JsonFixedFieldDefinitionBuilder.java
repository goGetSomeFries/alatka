package com.alatka.support.parsed.iso8583;

import com.alatka.support.parsed.definition.FixedFieldDefinition;

public class JsonFixedFieldDefinitionBuilder extends JsonFieldDefinitionBuilder {

    @Override
    protected Class<FixedFieldDefinition> type() {
        return FixedFieldDefinition.class;
    }

    @Override
    protected String suffix() {
        return ".fixed";
    }
}
