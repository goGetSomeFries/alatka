package com.alatka.support.parsed.domain;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.util.ClassUtil;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class AbstractDomainParsedTest {

    @Test
    void padding() {
        byte[] bytes = ClassUtil.invoke(AbstractDomainParsed.class,
                "padding",
                new Class[]{byte[].class, int.class, FieldDefinition.FieldType.class, FieldDefinition.class},
                new Object[]{});
    }


}