package com.alatka.support.parsed;

import com.alatka.support.parsed.context.MessageDefinitionContext;
import com.alatka.support.parsed.definition.*;
import com.alatka.support.parsed.holder.MessageHolder;
import com.alatka.support.parsed.message.MessageBuilder;
import com.alatka.support.parsed.template.Fixed3006Page;
import com.alatka.support.parsed.template.Fixed3006Res;
import com.alatka.support.parsed.template.Fixed4118Req;
import com.alatka.support.parsed.template.IsoCupsHeader;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MessageBuilderTest {

    @Test
    public void test01() {
        MessageDefinitionBuilder builder = new IsoAnnotationMessageDefinitionBuilder("com.alatka.support");
        builder.build();
        IsoCupsHeader header = new IsoCupsHeader();
        header.setHeaderLength(46);
        header.setVersion("10000001");
        header.setMessageLength(1024);
        header.setDestinationId("wroieqruei");
        header.setSourceId("dajfkdlsja");
        header.setReserved(null);
        header.setBatchNum("00000000");
        header.setTransInfo("qazwsxed");
        header.setUserInfo("00000000");
        header.setRejectCode("00000");

        byte[] bytes = MessageBuilder.init(IsoCupsHeader.class).pack(header);
        IsoCupsHeader instance = MessageBuilder.init(IsoCupsHeader.class).unpack(bytes);
    }

    @Test
    public void test02() {
        MessageDefinitionBuilder builder = new IsoYamlMessageDefinitionBuilder();
        builder.build();
        byte[] expected = {46, -127, 49, 48, 50, 52, 119, 114, 111, 105, 101, 113, 114, 117, 101, 105, 32, 100, 97, 106, 102, 107, 100, 108, 115, 106, 97, 32, 32, 32, 32, 0, 113, 97, 122, 119, 115, 120, 101, 100, 0, 48, 48, 48, 48, 48};
        MessageHolder instance = com.alatka.support.parsed.message.MessageBuilder.init("iso:cups:test:header").unpack(expected);
        byte[] actual = com.alatka.support.parsed.message.MessageBuilder.init("iso:cups:test:header").pack(instance);

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void test03() {
        MessageDefinitionBuilder builder = new IsoYamlMessageDefinitionBuilder();
        builder.build();

        MessageHolder instance = MessageHolder.newInstance("iso:cups:test:payload");
        instance.put(0, "0100");
        instance.put(2, "6225880155238798");
        instance.put(3, "000000");

        byte[] actual = com.alatka.support.parsed.message.MessageBuilder.init("iso:cups:test:payload").pack(instance);

    }

    @Test
    public void test04() {
        MessageDefinitionBuilder builder = new IsoYamlMessageDefinitionBuilder();
        builder.build();
        byte[] bytes = {48, 49, 48, 48, -32, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 49, 54, 54, 50, 50, 53, 56, 56, 48, 49, 53, 53, 50, 51, 56, 55, 57, 56, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 48, 48, 48, 48, 48, 48, 48, 48};
        MessageHolder instance = com.alatka.support.parsed.message.MessageBuilder.init("iso:cups:test:payload").unpack(bytes);
    }

    @Test
    public void test05() {
        MessageDefinitionBuilder builder = new IsoYamlMessageDefinitionBuilder();
        builder.build();

        MessageHolder subInstance1 = MessageHolder.newInstance("iso:cups:test:subPayload:F63:TK");
        subInstance1.put(0, "1");
        subInstance1.put(1, "AB8C6DD");
        subInstance1.put(2, YearMonth.now());
        subInstance1.put(3, "87");
        subInstance1.put(4, 2);
        subInstance1.put(5, "qwerrr");
        subInstance1.put(6, null);
        subInstance1.put(7, "1ABC".getBytes());

        MessageHolder subInstance2 = MessageHolder.newInstance("iso:cups:test:subPayload:F63:SM");
        subInstance2.put(0, new byte[16]);


        MessageHolder instance = MessageHolder.newInstance("iso:cups:test:payload");
        instance.put(0, "0100");
        instance.put(2, "6225880155238798");
        instance.put(3, "000000");
        Map<String, Object> map = new HashMap<>();
        map.put("TK", subInstance1);
        map.put("SM", subInstance2);
        instance.put(14, map);

        byte[] bytes = com.alatka.support.parsed.message.MessageBuilder.init("iso:cups:test:payload").pack(instance);
    }

    @Test
    public void test06() {
        MessageDefinitionBuilder builder = new IsoYamlMessageDefinitionBuilder();
        builder.build();

        MessageHolder subInstance11 = MessageHolder.newInstance("iso:cups:test:subPayload:F61_F10:AR");
        subInstance11.put(0, 3498);
        subInstance11.put(1, LocalDateTime.now());
        subInstance11.put(2, 2);

        MessageHolder subInstance1 = MessageHolder.newInstance("iso:cups:test:subPayload:F61");
        subInstance1.put(0, "01");
        subInstance1.put(1, "220881199710342398");
        subInstance1.put(2, "1");
        subInstance1.put(3, "2");
        subInstance1.put(4, "3");
        subInstance1.put(5, 3);
        subInstance1.put(6, "298");
        subInstance1.put(7, "1");
        subInstance1.put(8, "1");
        Map<String, Object> usage1 = new HashMap<>();
        usage1.put("AR", subInstance11);
        subInstance1.put(9, usage1);


        MessageHolder instance = MessageHolder.newInstance("iso:cups:test:payload");
        instance.put(0, "0100");
        instance.put(2, "6225880155238798");
        instance.put(3, "000000");
        instance.put(13, subInstance1);

        byte[] bytes = com.alatka.support.parsed.message.MessageBuilder.init("iso:cups:test:payload").pack(instance);
    }

    @Test
    public void test07() {
        MessageDefinitionBuilder builder = new FixedYamlMessageDefinitionBuilder();
        builder.build();

        MessageDefinitionContext context = MessageDefinitionContext.getInstance();
        MessageHolder instance = MessageHolder.newInstance("fixed:0305:4118:request");
        instance.put(1, "4118");
        instance.put(2, null);
        instance.put(3, "0305");
        instance.put(4, "PR");
        instance.put(5, "999990");
        instance.put(6, "000000");
        instance.put(7, 423817);
        instance.put(8, "C1");
        instance.put(9, "220881199438273288");
        instance.put(10, null);
        instance.put(11, "CUTAG");
        instance.put(12, "");
        instance.put(13, null);
        instance.put(14, null);

        byte[] bytes = com.alatka.support.parsed.message.MessageBuilder.init("fixed:0305:4118:request").pack(instance);
        MessageHolder object = com.alatka.support.parsed.message.MessageBuilder.init("fixed:0305:4118:request").unpack(bytes);
    }

    @Test
    public void test08() {
        MessageDefinitionBuilder builder = new FixedYamlMessageDefinitionBuilder();
        builder.build();

        List<MessageHolder> elements = new ArrayList<>();
        MessageHolder instance1 = MessageHolder.newInstance("fixed:0305:3006:page");
        instance1.put(1, 1);
        instance1.put(2, LocalDate.now());
        instance1.put(3, LocalDate.now());
        instance1.put(4, LocalTime.now());
        instance1.put(5, 39392);
        instance1.put(6, "DDAC");
        MessageHolder instance2 = MessageHolder.newInstance("fixed:0305:3006:page");
        instance2.put(1, 2);
        instance2.put(2, LocalDate.now());
        instance2.put(3, LocalDate.now());
        instance2.put(4, LocalTime.now());
        instance2.put(5, 39392);
        instance2.put(6, "DDAC");
        elements.add(instance1);
        elements.add(instance2);

        MessageHolder instance = MessageHolder.newInstance("fixed:0305:3006:response");
        instance.put(1, "3006");
        instance.put(2, null);
        instance.put(3, "0305");
        instance.put(4, "PR");
        instance.put(5, "999990");
        instance.put(6, "000000");
        instance.put(7, 423817);
        instance.put(8, "622544495959234");
        instance.put(9, YearMonth.now());
        instance.put(10, "1");
        instance.put(11, 2);
        instance.put(12, "1");
        instance.put(13, elements);

        byte[] bytes = com.alatka.support.parsed.message.MessageBuilder.init("fixed:0305:3006:response").pack(instance);
        MessageHolder object = com.alatka.support.parsed.message.MessageBuilder.init("fixed:0305:3006:response").unpack(bytes);
    }

    @Test
    public void test09() {
        MessageDefinitionBuilder builder = new FixedAnnotationMessageDefinitionBuilder("com.alatka.support.parsed.template");
        builder.build();

        Fixed4118Req req = new Fixed4118Req();
        req.setTrxType("3006");
        req.setRetCode(null);
        req.setBnkNbr("0305");
        req.setSource("PR");
        req.setBrnNo("999990");
        req.setOpeNo("000000");
        req.setSeqNo(324321);
        byte[] bytes = com.alatka.support.parsed.message.MessageBuilder.init(Fixed4118Req.class).pack(req);
        Fixed4118Req instance = com.alatka.support.parsed.message.MessageBuilder.init(Fixed4118Req.class).unpack(bytes);
    }

    @Test
    public void test10() {
        MessageDefinitionBuilder builder = new FixedAnnotationMessageDefinitionBuilder("com.alatka.support.parsed.template");
        builder.build();

        Fixed4118Req req = new Fixed4118Req();
        req.setTrxType("3006");
        req.setRetCode(null);
        req.setBnkNbr("0305");
        req.setSource("PR");
        req.setBrnNo("999990");
        req.setOpeNo("000000");
        req.setSeqNo(324321);
        byte[] bytes = com.alatka.support.parsed.message.MessageBuilder.init(Fixed4118Req.class).pack(req);
        Fixed4118Req instance = com.alatka.support.parsed.message.MessageBuilder.init(Fixed4118Req.class).unpack(bytes);
    }


    @Test
    public void test11() {
        MessageDefinitionBuilder builder = new FixedAnnotationMessageDefinitionBuilder("com.alatka.support.parsed.template");
        builder.build();

        List<Fixed3006Page> elements = new ArrayList<>();
        Fixed3006Page instance1 = new Fixed3006Page();
        instance1.setMonthNbr(1);
        instance1.setValDate(LocalDate.now());
        instance1.setPurDate(LocalDate.now());
        instance1.setPurTime(LocalTime.now());
        instance1.setTranNo(39392);
        instance1.setTranType("DDAC");
        Fixed3006Page instance2 = new Fixed3006Page();
        instance2.setMonthNbr(1);
        instance2.setValDate(LocalDate.now());
        instance2.setPurDate(LocalDate.now());
        instance2.setPurTime(LocalTime.now());
        instance2.setTranNo(39392);
        instance2.setTranType("DDAC");
        elements.add(instance1);
        elements.add(instance2);

        Fixed3006Res res = new Fixed3006Res();
        res.setTrxType("3006");
        res.setRetCode(null);
        res.setBnkNbr("0305");
        res.setSource("PR");
        res.setBrnNo("999990");
        res.setOpeNo("000000");
        res.setSeqNo(324321);
        res.setCardNbr("622544495959234");
        res.setTranYM(YearMonth.now());
        res.setOption("1");
        res.setCounts(2);
        res.setRtnInd("1");
        res.setElements(elements);
        byte[] bytes = com.alatka.support.parsed.message.MessageBuilder.init(Fixed3006Res.class).pack(res);
        Fixed3006Res instance = com.alatka.support.parsed.message.MessageBuilder.init(Fixed3006Res.class).unpack(bytes);
    }

    @Test
    public void test12() {
        MessageDefinitionBuilder builder = new IsoYamlMessageDefinitionBuilder();
        builder.build();

        MessageHolder subInstance1 = MessageHolder.newInstance("iso:cups:test:subPayload:F48:AA");
        subInstance1.put(1, "EIKALEJI22432");
        MessageHolder subInstance2 = MessageHolder.newInstance("iso:cups:test:subPayload:F48:CB");
        subInstance2.put(1, 2);
        subInstance2.put(2, "TEST11");
        subInstance2.put(3, "33333");
        Map<String, Object> usage = new HashMap<>();
        usage.put("AA", subInstance1);
        usage.put("CB", subInstance2);


        MessageHolder instance = MessageHolder.newInstance("iso:cups:test:payload");
        instance.put(0, "0100");
        instance.put(2, "6225880155238798");
        instance.put(3, "000000");
        instance.put(48, usage);

        byte[] bytes = com.alatka.support.parsed.message.MessageBuilder.init("iso:cups:test:payload").pack(instance);
        MessageHolder result = com.alatka.support.parsed.message.MessageBuilder.init("iso:cups:test:payload").unpack(bytes);
    }

    @Test
    public void test13() {
        int a = 0xFFFF;
        System.out.println(a);
    }
}
