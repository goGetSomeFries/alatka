package com.alatka.support.parsed.field;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.holder.MessageHolderAware;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * {@link FieldBuilder} 工厂，维护{@link FieldBuilder}所有实例
 *
 * @author ybliu
 */
public class FieldBuilderFactory {

    private final List<FieldBuilder> list;

    private static final FieldBuilderFactory FACTORY = new FieldBuilderFactory();

    private FieldBuilderFactory() {
        list = Arrays.asList(
                // subdomain
                new DefaultSubdomainFieldBuilder<>(),
                new ULVSubdomainFieldBuilder(),
                new UVSubdomainFieldBuilder(),
                new TLVSubdomainFieldBuilder(),
                // collection
                new ListFieldBuilder(),
                // datetime
                new LocalDateTimeFieldBuilder(),
                new CustomDateTimeFieldBuilder(),
                new LocalDateFieldBuilder(),
                new LocalTimeFieldBuilder(),
                new DateFieldBuilder(),
                new YearMonthFieldBuilder(),
                new MonthDayFieldBuilder(),
                // byte[]
                new BytesFieldBuilder(),
                // string
                new StringFieldBuilder(),
                // number
                new IntegerFieldBuilder(),
                new BigDecimalFieldBuilder(),
                new LongFieldBuilder(),
                // map
                new BitmapFieldBuilder()
        );
    }

    public static FieldBuilder getInstance(Object instance,
                                           MessageDefinition messageDefinition,
                                           FieldDefinition fieldDefinition) {
        FieldBuilder builder = FACTORY.list.stream()
                .filter(fieldBuilder -> fieldBuilder.matched(messageDefinition, fieldDefinition))
                .max(Comparator.comparing(FieldBuilder::getOrder))
                .orElseThrow(() -> new RuntimeException("FieldDefinition: " + fieldDefinition + " do not found matched 'FieldBuilder' instance"));

        builder.setMessageDefinition(messageDefinition);
        if (builder instanceof MessageHolderAware) {
            ((MessageHolderAware) builder).setMessageHolder(instance);
        }
        return builder;
    }
}
