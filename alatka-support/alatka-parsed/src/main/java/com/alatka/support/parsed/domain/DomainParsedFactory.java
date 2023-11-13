package com.alatka.support.parsed.domain;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class DomainParsedFactory {

    private List<DomainParsed> list;

    private static DomainParsedFactory FACTORY = new DomainParsedFactory();

    private DomainParsedFactory() {
        list = Arrays.asList(
                new FixedDomainParsed(),
                new LVDomainParsed(),
                new TLVDomainParsed(),
                new PageDomainParsed()
        );
    }

    public static <T extends FieldDefinition> DomainParsed<T>
    getInstance(MessageDefinition messageDefinition, FieldDefinition fieldDefinition) {
        DomainParsed<T> domainParsed = FACTORY.list.stream()
                .filter(parsed -> parsed.matched(fieldDefinition))
                .sorted(Comparator.comparing(i -> 1).reversed())
                .findFirst()
                .orElseThrow(() -> new RuntimeException("do not found matched 'DomainParsed' instance"));
        domainParsed.setMessageDefinition(messageDefinition);
        return domainParsed;
    }
}
