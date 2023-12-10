package com.alatka.support.parsed;

import com.alatka.support.parsed.context.FieldDefinition;
import com.alatka.support.parsed.context.MessageDefinitionContext;
import com.alatka.support.parsed.definition.*;
import com.alatka.support.parsed.holder.MessageHolder;
import com.alatka.support.parsed.template.IsoCupsHeader;
import com.alatka.support.parsed.template.Fixed3006Page;
import com.alatka.support.parsed.template.Fixed3006Res;
import com.alatka.support.parsed.template.Fixed4118Req;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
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

        byte[] bytes = MessageBuilder.pack(header, IsoCupsHeader.class);
        IsoCupsHeader instance = MessageBuilder.unpack(bytes, IsoCupsHeader.class);
    }

    @Test
    public void test02() {
        MessageDefinitionBuilder builder = new IsoYamlMessageDefinitionBuilder();
        builder.build();
        byte[] expected = {46, -127, 49, 48, 50, 52, 119, 114, 111, 105, 101, 113, 114, 117, 101, 105, 32, 100, 97, 106, 102, 107, 100, 108, 115, 106, 97, 32, 32, 32, 32, 0, 113, 97, 122, 119, 115, 120, 101, 100, 0, 48, 48, 48, 48, 48};
        MessageHolder instance = MessageBuilder.unpack(expected, "iso:cups:test:header");
        byte[] actual = MessageBuilder.pack(instance, "iso:cups:test:header");

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void test03() {
        MessageDefinitionBuilder builder = new IsoYamlMessageDefinitionBuilder();
        builder.build();

        List<FieldDefinition> list = MessageDefinitionContext.getInstance().fieldDefinitions("iso:cups:test:payload");
        MessageHolder instance = new MessageHolder();
        instance.put(list.get(0), "0100");
        instance.put(list.get(2), "6225880155238798");
        instance.put(list.get(3), "000000");

        byte[] actual = MessageBuilder.pack(instance, "iso:cups:test:payload");

    }

    @Test
    public void test04() {
        MessageDefinitionBuilder builder = new IsoYamlMessageDefinitionBuilder();
        builder.build();
        byte[] bytes = {48, 49, 48, 48, -32, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 49, 54, 54, 50, 50, 53, 56, 56, 48, 49, 53, 53, 50, 51, 56, 55, 57, 56, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 48, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 48, 48, 48, 48, 48, 48, 48, 48};
        MessageHolder instance = MessageBuilder.unpack(bytes, "iso:cups:test:payload");
    }

    @Test
    public void test05() {
        MessageDefinitionBuilder builder = new IsoYamlMessageDefinitionBuilder();
        builder.build();

        List<FieldDefinition> subList1 = MessageDefinitionContext.getInstance().fieldDefinitions("iso:cups:test:subPayload:F63.TK");
        MessageHolder subInstance1 = new MessageHolder();
        subInstance1.put(subList1.get(0), "1");
        subInstance1.put(subList1.get(1), "AB8C6DD");
        subInstance1.put(subList1.get(2), YearMonth.now());
        subInstance1.put(subList1.get(3), "87");
        subInstance1.put(subList1.get(4), 2);
        subInstance1.put(subList1.get(5), "qwerrr");
        subInstance1.put(subList1.get(6), null);
        subInstance1.put(subList1.get(7), "1ABC".getBytes());

        List<FieldDefinition> subList2 = MessageDefinitionContext.getInstance().fieldDefinitions("iso:cups:test:subPayload:F63.SM");
        MessageHolder subInstance2 = new MessageHolder();
        subInstance2.put(subList2.get(0), new byte[16]);


        List<FieldDefinition> list = MessageDefinitionContext.getInstance().fieldDefinitions("iso:cups:test:payload");

        MessageHolder instance = new MessageHolder();
        instance.put(list.get(0), "0100");
        instance.put(list.get(2), "6225880155238798");
        instance.put(list.get(3), "000000");
        Map<String, Object> map = new HashMap<>();
        map.put("TK", subInstance1);
        map.put("SM", subInstance2);
        instance.put(list.get(14), map);

        byte[] bytes = MessageBuilder.pack(instance, "iso:cups:test:payload");
    }

    @Test
    public void test06() {
        MessageDefinitionBuilder builder = new IsoYamlMessageDefinitionBuilder();
        builder.build();

        List<FieldDefinition> subList11 = MessageDefinitionContext.getInstance().fieldDefinitions("iso:cups:test:subPayload:F61_F10:AR");
        MessageHolder subInstance11 = new MessageHolder();
        subInstance11.put(subList11.get(0), 3498);
        subInstance11.put(subList11.get(1), LocalDateTime.now());
        subInstance11.put(subList11.get(2), 2);

        List<FieldDefinition> subList1 = MessageDefinitionContext.getInstance().fieldDefinitions("iso:cups:test:subPayload:F61");
        MessageHolder subInstance1 = new MessageHolder();
        subInstance1.put(subList1.get(0), "01");
        subInstance1.put(subList1.get(1), "220881199710342398");
        subInstance1.put(subList1.get(2), "1");
        subInstance1.put(subList1.get(3), "2");
        subInstance1.put(subList1.get(4), "3");
        subInstance1.put(subList1.get(5), 3);
        subInstance1.put(subList1.get(6), "298");
        subInstance1.put(subList1.get(7), "1");
        subInstance1.put(subList1.get(8), "1");
        Map<String, Object> usage1 = new HashMap<>();
        usage1.put("AR", subInstance11);
        subInstance1.put(subList1.get(9), usage1);

        List<FieldDefinition> list = MessageDefinitionContext.getInstance().fieldDefinitions("iso:cups:test:payload");

        MessageHolder instance = new MessageHolder();
        instance.put(list.get(0), "0100");
        instance.put(list.get(2), "6225880155238798");
        instance.put(list.get(3), "000000");
        instance.put(list.get(13), subInstance1);

        byte[] bytes = MessageBuilder.pack(instance, "iso:cups:test:payload");
    }

    @Test
    public void test07() {
        MessageDefinitionBuilder builder = new FixedYamlMessageDefinitionBuilder();
        builder.build();

        MessageDefinitionContext context = MessageDefinitionContext.getInstance();
        List<FieldDefinition> list = context.fieldDefinitions("fixed:0305:4118:request");
        MessageHolder instance = new MessageHolder();
        instance.put(list.get(0), "4118");
        instance.put(list.get(1), null);
        instance.put(list.get(2), "0305");
        instance.put(list.get(3), "PR");
        instance.put(list.get(4), "999990");
        instance.put(list.get(5), "000000");
        instance.put(list.get(6), 423817);
        instance.put(list.get(7), "C1");
        instance.put(list.get(8), "220881199438273288");
        instance.put(list.get(9), null);
        instance.put(list.get(10), "CUTAG");
        instance.put(list.get(11), "");
        instance.put(list.get(12), null);
        instance.put(list.get(13), null);

        byte[] bytes = MessageBuilder.pack(instance, "fixed:0305:4118:request");
        MessageHolder object = MessageBuilder.unpack(bytes, "fixed:0305:4118:request");
    }

    @Test
    public void test08() {
        MessageDefinitionBuilder builder = new FixedYamlMessageDefinitionBuilder();
        builder.build();

        MessageDefinitionContext context = MessageDefinitionContext.getInstance();
        List<FieldDefinition> list1 = context.fieldDefinitions("fixed:0305:3006:page");
        List<MessageHolder> elements = new ArrayList<>();
        MessageHolder instance1 = new MessageHolder();
        instance1.put(list1.get(0), 1);
        instance1.put(list1.get(1), LocalDate.now());
        instance1.put(list1.get(2), LocalDate.now());
        instance1.put(list1.get(3), LocalTime.now());
        instance1.put(list1.get(4), 39392);
        instance1.put(list1.get(5), "DDAC");
        MessageHolder instance2 = new MessageHolder();
        instance2.put(list1.get(0), 2);
        instance2.put(list1.get(1), LocalDate.now());
        instance2.put(list1.get(2), LocalDate.now());
        instance2.put(list1.get(3), LocalTime.now());
        instance2.put(list1.get(4), 39392);
        instance2.put(list1.get(5), "DDAC");
        elements.add(instance1);
        elements.add(instance2);

        List<FieldDefinition> list = context.fieldDefinitions("fixed:0305:3006:response");
        MessageHolder instance = new MessageHolder();
        instance.put(list.get(0), "3006");
        instance.put(list.get(1), null);
        instance.put(list.get(2), "0305");
        instance.put(list.get(3), "PR");
        instance.put(list.get(4), "999990");
        instance.put(list.get(5), "000000");
        instance.put(list.get(6), 423817);
        instance.put(list.get(7), "622544495959234");
        instance.put(list.get(8), YearMonth.now());
        instance.put(list.get(9), "1");
        instance.put(list.get(10), 2);
        instance.put(list.get(11), "1");
        instance.put(list.get(12), elements);

        byte[] bytes = MessageBuilder.pack(instance, "fixed:0305:3006:response");
        MessageHolder object = MessageBuilder.unpack(bytes, "fixed:0305:3006:response");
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
        byte[] bytes = MessageBuilder.pack(req, Fixed4118Req.class);
        Fixed4118Req instance = MessageBuilder.unpack(bytes, Fixed4118Req.class);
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
        byte[] bytes = MessageBuilder.pack(req, Fixed4118Req.class);
        Fixed4118Req instance = MessageBuilder.unpack(bytes, Fixed4118Req.class);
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
        byte[] bytes = MessageBuilder.pack(res, Fixed3006Res.class);
        Fixed3006Res instance = MessageBuilder.unpack(bytes, Fixed3006Res.class);
    }

    @Test
    public void test12() {
        System.out.println(LocalTime.now().format(DateTimeFormatter.ofPattern("h")));
    }
}
