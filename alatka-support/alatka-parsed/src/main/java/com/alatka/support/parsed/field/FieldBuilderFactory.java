package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * {@link FieldBuilder} 工厂，维护{@link FieldBuilder}所有实例
 *
 * @author ybliu
 */
public class FieldBuilderFactory {

    private List<FieldBuilder> list;

    private static FieldBuilderFactory FACTORY = new FieldBuilderFactory();

    private FieldBuilderFactory() {
        list = Arrays.asList(
                // datetime
                // string
                new StringFieldBuilder(),
                // number
                new IntegerFieldBuilder(),
                new BigDecimalFieldBuilder(),
                new LongFieldBuilder(),
                // collection
                new ListFieldBuilder(),
                // map
                new BitmapFieldBuilder()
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
