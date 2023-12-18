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

    private final List<DomainParsed> list;

    private static final DomainParsedFactory FACTORY = new DomainParsedFactory();

    private DomainParsedFactory() {
        list = Arrays.asList(
                new UnfixedDomainParsed(),
                new LVDomainParsed(),
                new TLVDomainParsed(),
                new TVDomainParsed(),
                new FixedDomainParsed(),
                new PageDomainParsed()
        );
    }

    public static <T extends FieldDefinition> DomainParsed<T> getInstance(Object instance,
                                                                          MessageDefinition messageDefinition,
                                                                          FieldDefinition fieldDefinition) {
        DomainParsed<T> domainParsed = FACTORY.list.stream()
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
