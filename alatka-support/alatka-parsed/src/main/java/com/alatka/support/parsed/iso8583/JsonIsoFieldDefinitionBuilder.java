package com.alatka.support.parsed.iso8583;

import com.alatka.support.parsed.definition.IsoFieldDefinition;

public class JsonIsoFieldDefinitionBuilder extends JsonFieldDefinitionBuilder {

    @Override
    protected Class<IsoFieldDefinition> type() {
        return IsoFieldDefinition.class;
    }

    @Override
    protected String suffix() {
        return ".8583";
    }

}
