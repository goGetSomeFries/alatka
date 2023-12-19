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
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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
    public void test09() {
        MessageDefinitionBuilder builder = new FixedAnnotationMessageDefinitionBuilder("com.alatka.support.parsed.template");
        builder.build();

        Fixed4118Req req = new Fixed4118Req();
        req.setTrxType("4118");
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
        req.setTrxType("4118");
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
        byte[] bytes = MessageBuilder.init(Fixed3006Res.class).pack(res);
        Fixed3006Res instance = MessageBuilder.init(Fixed3006Res.class).unpack(bytes);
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
        Pattern pattern = Pattern.compile("^([@\\w]+?)(@[A-Z]{2})?(\\$\\w+)?$");
        Matcher matcher = pattern.matcher("F59@SM_F2@AB_F3$TLV");
        if (matcher.find()) {
            System.out.println(matcher.group(1));
            System.out.println(matcher.group(2));
            System.out.println(matcher.group(3));
        }
    }
}
