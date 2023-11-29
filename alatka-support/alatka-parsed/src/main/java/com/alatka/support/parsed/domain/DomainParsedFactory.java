package com.alatka.support.parsed.domain;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.holder.MessageHolderAware;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * @author ybliu
 */
public class DomainParsedFactory {

    private List<DomainParsed> list;

    private static DomainParsedFactory FACTORY = new DomainParsedFactory();

    private DomainParsedFactory() {
        list = Arrays.asList(
                new FixedDomainParsed(),
                new UnfixedDomainParsed(),
                new TLV1DomainParsed(),
                new PageDomainParsed()
        );
    }

    public static <T extends FieldDefinition> DomainParsed<T>
    getInstance(Object instance, MessageDefinition messageDefinition, FieldDefinition fieldDefinition) {
        DomainParsed domainParsed = FACTORY.list.stream()
                .peek(parsed -> parsed.setMessageDefinition(messageDefinition))
                .filter(parsed -> parsed.matched(fieldDefinition))
                .max(Comparator.comparingInt(DomainParsed::getOrder))
                .orElseThrow(() -> new RuntimeException("do not found matched 'DomainParsed' instance"));
        if (domainParsed instanceof MessageHolderAware) {
            ((MessageHolderAware) domainParsed).setMessageHolder(instance);
        }
        return domainParsed;
    }
}
