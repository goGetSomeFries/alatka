package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FieldBuilderFactory {

    private List<FieldBuilder> list;

    private static FieldBuilderFactory FACTORY = new FieldBuilderFactory();

    private FieldBuilderFactory() {
        list = Arrays.asList(

        );
    }

    public static FieldBuilder getInstance(MessageDefinition messageDefinition, FieldDefinition fieldDefinition) {
        FieldBuilder builder = FACTORY.list.stream()
                .filter(fieldBuilder -> fieldBuilder.matched(fieldDefinition))
                .sorted(Comparator.comparing(FieldBuilder::getOrder).reversed())
                .findFirst()
                .orElseThrow(() -> new RuntimeException("do not found matched 'FieldBuilder' instance"));
        builder.setMessageDefinition(messageDefinition);
        return builder;
    }
}
