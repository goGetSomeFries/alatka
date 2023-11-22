package com.alatka.support.parsed;

import com.alatka.support.parsed.definition.IsoAnnotationMessageDefinitionBuilder;
import com.alatka.support.parsed.definition.MessageDefinitionBuilder;
import com.alatka.support.parsed.template.CupsHeader;
import org.junit.jupiter.api.Test;

public class MessageBuilderTest {

    @Test
    public void test01() {
        MessageDefinitionBuilder builder = new IsoAnnotationMessageDefinitionBuilder("com.alatka.support");
        builder.build();
        CupsHeader header = new CupsHeader();
        header.setHeaderLength(46);
        header.setVersion("10000001");
        header.setMessageLength(1024);
        header.setDestinationId("wroieqruei");
        header.setSourceId("dajfkdlsja");
        header.setReserved(null);
        header.setBatchNum("0");
        header.setTransInfo("qazwsxed");
        header.setUserInfo("0");
        header.setRejectCode("00000");

        MessageBuilder.pack(header, CupsHeader.class);
    }
}
