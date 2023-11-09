package com.alatka.support.parsed.definition;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

import java.util.List;

/**
 * TODO
 */
public class FixedDatabaseMessageDefinitionBuilder extends DatabaseMessageDefinitionBuilder {

    @Override
    protected MessageDefinition buildMessageDefinition(Object source) {
        return null;
    }

    @Override
    protected <S extends FieldDefinition> List<S> buildFieldDefinitions(Object source) {
        return null;
    }

    @Override
    protected List<Object> getSources() {
        return null;
    }
}
