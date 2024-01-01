package com.alatka.support.parsed.domain;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinition;
import com.alatka.support.parsed.holder.MessageHolderAware;
import com.alatka.support.parsed.util.ClassUtil;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * @author ybliu
 */
public class DomainParsedFactory {

    private static final List<DomainParsed> LIST = new ArrayList<>();

    static {
        init(new UnfixedDomainParsed());
        init(new LVDomainParsed());
        init(new TLVDomainParsed());
        init(new TVDomainParsed());
        init(new FixedDomainParsed());
        init(new PageDomainParsed());
    }

    public static void init(DomainParsed domainParsed) {
        LIST.add(domainParsed);
    }

    public static DomainParsed getInstance(Object instance,
                                           MessageDefinition messageDefinition,
                                           FieldDefinition fieldDefinition) {
        DomainParsed domainParsed = LIST.stream()
                .filter(parsed -> parsed.matched(messageDefinition, fieldDefinition))
                .max(Comparator.comparingInt(DomainParsed::getOrder))
                .orElseThrow(() -> new RuntimeException("do not found matched 'DomainParsed' instance"));

        DomainParsed result = (DomainParsed) ClassUtil.newInstance(domainParsed.getClass());
        result.setMessageDefinition(messageDefinition);
        if (result instanceof MessageHolderAware) {
            ((MessageHolderAware) result).setMessageHolder(instance);
        }
        return result;
    }
}
