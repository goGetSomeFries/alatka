package com.alatka.support.parsed;

import com.alatka.support.parsed.definition.IsoAnnotationMessageDefinitionBuilder;
import com.alatka.support.parsed.holder.MessageHolder;
import com.alatka.support.parsed.message.MessageBuilder;
import com.alatka.support.parsed.template.IsoCupsHeader;
import com.alatka.support.parsed.template.IsoCupsPayload;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.MonthDay;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class IsoAnnotationMessageBuilderTest {

    @BeforeAll
    public static void beforeAll() {
        new IsoAnnotationMessageDefinitionBuilder("com.alatka.support.parsed.template").build();
    }

    @Test
    @DisplayName("消息头")
    public void test01() {
        String key = "iso:cups:test:header";
        IsoCupsHeader instance = new IsoCupsHeader();
        instance.setHeaderLength(46);
        instance.setVersion("10000001");
        instance.setMessageLength(1024);
        instance.setDestinationId("wroieqruei");
        instance.setSourceId("dajfkdlsja");
        instance.setReserved(new byte[]{0, 0, 0});
        instance.setBatchNum("00000000");
        instance.setTransInfo("qazwsxed");
        instance.setUserInfo("00000000");
        instance.setRejectCode("00000");

        byte[] expected = MessageBuilder.init(key).pack(instance);
        IsoCupsHeader object = MessageBuilder.init(key).unpack(expected);
        byte[] actual = MessageBuilder.init(key).pack(object);

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("各类型域")
    public void test02() {
        String key = "iso:cups:test:payload";
        IsoCupsPayload instance = new IsoCupsPayload();
        instance.setMessageType("0100");
        instance.setPrimaryAcctNum("6225880155238798");
        instance.setProcessingCode("000000");
        instance.setAmtTrans(new BigDecimal("10000012"));
        instance.setTransmsnDateTime(LocalDateTime.now());
        instance.setConvRateSettlmt(null); // TODO
        instance.setSysTraceAuditNum(new Random().nextInt(1000000));
        instance.setTimeLocalTrans(LocalTime.now());
        instance.setDateLocalTrans(MonthDay.now());
/*
        instance.put(14, YearMonth.now());
        instance.put(25, "83");
        instance.put(28, null); // TODO
        instance.put(32, "220881");
        instance.put(35, null); // TODO
        instance.put(36, null); // TODO
        instance.put(45, null); // TODO
*/

        byte[] expected = MessageBuilder.init(key).pack(instance);
        IsoCupsPayload object = MessageBuilder.init(key).unpack(expected);
        byte[] actual = MessageBuilder.init(key).pack(object);

        Assertions.assertArrayEquals(expected, actual);

    }

    @Test
    @DisplayName("子域:UV单条")
    public void test03() {
        MessageHolder instance1 = MessageHolder.newInstance("iso:cups:test:subPayload:F48:AA");
        instance1.put(1, "DJIEJ47824781IFQIJFJOEJKL:SJE$@!!");
        Map<String, Object> map = new HashMap<>();
        map.put("AA", instance1);

        String key = "iso:cups:test:payload";
        MessageHolder instance = MessageHolder.newInstance(key);
        instance.put(0, "0100");
        instance.put(48, map);

        byte[] expected = MessageBuilder.init(key).pack(instance);
        MessageHolder object = MessageBuilder.init(key).unpack(expected);
        byte[] actual = MessageBuilder.init(key).pack(object);

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("子域:UV多条")
    public void test04() {
        MessageHolder instance1 = MessageHolder.newInstance("iso:cups:test:subPayload:F48:PB");
        instance1.put(1, "DJI");
        instance1.put(2, "1");
        MessageHolder instance2 = MessageHolder.newInstance("iso:cups:test:subPayload:F48:RP");
        instance2.put(1, "DEIJ888FJEIJIL");
        instance2.put(2, null);
        Map<String, Object> map = new HashMap<>();
        map.put("PB", instance1);
        map.put("RP", instance2);

        String key = "iso:cups:test:payload";
        MessageHolder instance = MessageHolder.newInstance(key);
        instance.put(0, "0100");
        instance.put(48, map);

        byte[] expected = MessageBuilder.init(key).pack(instance);
        MessageHolder object = MessageBuilder.init(key).unpack(expected);
        byte[] actual = MessageBuilder.init(key).pack(object);

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("子域:UV-分页")
    public void test05() {
        List<MessageHolder> list = new ArrayList<>();
        MessageHolder instance11 = MessageHolder.newInstance("iso:cups:test:subPayload:F59@QR_F3");
        instance11.put(1, 1);
        instance11.put(2, LocalDate.now());
        instance11.put(3, "156");
        instance11.put(4, "15400");
        instance11.put(5, "45700000");
        instance11.put(6, "test");
        MessageHolder instance12 = MessageHolder.newInstance("iso:cups:test:subPayload:F59@QR_F3");
        instance12.put(1, 1);
        instance12.put(2, LocalDate.now());
        instance12.put(3, "156");
        instance12.put(4, "15400");
        instance12.put(5, "45700000");
        instance12.put(6, "test");
        list.add(instance11);
        list.add(instance12);

        MessageHolder instance1 = MessageHolder.newInstance("iso:cups:test:subPayload:F59:QR");
        instance1.put(1, "156");
        instance1.put(2, 2);
        instance1.put(3, list);

        Map<String, Object> map = new HashMap<>();
        map.put("QR", instance1);

        String key = "iso:cups:test:payload";
        MessageHolder instance = MessageHolder.newInstance(key);
        instance.put(0, "0100");
        instance.put(59, map);

        byte[] expected = MessageBuilder.init(key).pack(instance);
        MessageHolder object = MessageBuilder.init(key).unpack(expected);
        byte[] actual = MessageBuilder.init(key).pack(object);

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("子域:UV-TV")
    public void test06() {
        MessageHolder instance1 = MessageHolder.newInstance("iso:cups:test:subPayload:F62:IO");
        instance1.put(1, "VIS");
        instance1.put(2, LocalDateTime.now());
        instance1.put(3, "838822");
        instance1.put(4, "8977");
        instance1.put(5, "87987657678");
        instance1.put(6, "87987657678");
        instance1.put(7, "00");
        instance1.put(8, "000000000033");
        instance1.put(9, "99999999");
        instance1.put(10, null);
        instance1.put(11, null);
        instance1.put(12, null);

        Map<String, Object> map = new HashMap<>();
        map.put("IO", instance1);

        String key = "iso:cups:test:payload";
        MessageHolder instance = MessageHolder.newInstance(key);
        instance.put(0, "0100");
        instance.put(62, map);

        byte[] expected = MessageBuilder.init(key).pack(instance);
        MessageHolder object = MessageBuilder.init(key).unpack(expected);
        byte[] actual = MessageBuilder.init(key).pack(object);

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("子域:TLV")
    public void test07() {
        MessageHolder instance1 = MessageHolder.newInstance("iso:cups:test:subPayload:F55");
        instance1.put(0x9A, LocalDate.now());
        instance1.put(0x9C, 1);

        String key = "iso:cups:test:payload";
        MessageHolder instance = MessageHolder.newInstance(key);
        instance.put(0, "0100");
        instance.put(55, instance1);

        byte[] expected = MessageBuilder.init(key).pack(instance);
        MessageHolder object = MessageBuilder.init(key).unpack(expected);
        byte[] actual = MessageBuilder.init(key).pack(object);

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("子域:DEFAULT")
    public void test08() {
        MessageHolder instance1 = MessageHolder.newInstance("iso:cups:test:subPayload:F53");
        instance1.put(1, "D");
        instance1.put(2, "1");
        instance1.put(3, null);

        String key = "iso:cups:test:payload";
        MessageHolder instance = MessageHolder.newInstance(key);
        instance.put(0, "0100");
        instance.put(53, instance1);

        byte[] expected = MessageBuilder.init(key).pack(instance);
        MessageHolder object = MessageBuilder.init(key).unpack(expected);
        byte[] actual = MessageBuilder.init(key).pack(object);

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("子域:DEFAULT-UV")
    public void test09() {
        MessageHolder instance11 = MessageHolder.newInstance("iso:cups:test:subPayload:F56:PR");
        instance11.put(1, "K");

        Map<String, Object> map = new HashMap<>();
        map.put("CR", instance11);

        MessageHolder instance1 = MessageHolder.newInstance("iso:cups:test:subPayload:F61");
        instance1.put(1, "01");
        instance1.put(2, "220881199873641934");
        instance1.put(3, "0");
        instance1.put(4, "1");
        instance1.put(5, "134");
        instance1.put(6, 3);
        instance1.put(7, "E");
        instance1.put(8, "D");
        instance1.put(9, "U");
        instance1.put(10, map);

        String key = "iso:cups:test:payload";
        MessageHolder instance = MessageHolder.newInstance(key);
        instance.put(0, "0100");
        instance.put(61, instance1);

        byte[] expected = MessageBuilder.init(key).pack(instance);
        MessageHolder object = MessageBuilder.init(key).unpack(expected);
        byte[] actual = MessageBuilder.init(key).pack(object);

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("子域:ULV-TLV")
    public void test10() {
        MessageHolder instance1 = MessageHolder.newInstance("iso:cups:test:subPayload:F56:PR");
        instance1.put(0x01, "DJK");

        Map<String, Object> map = new HashMap<>();
        map.put("PR", instance1);

        String key = "iso:cups:test:payload";
        MessageHolder instance = MessageHolder.newInstance(key);
        instance.put(0, "0100");
        instance.put(56, map);

        byte[] expected = MessageBuilder.init(key).pack(instance);
        MessageHolder object = MessageBuilder.init(key).unpack(expected);
        byte[] actual = MessageBuilder.init(key).pack(object);

        Assertions.assertArrayEquals(expected, actual);
    }


    @Test
    public void test99() {
        System.out.println(DateTimeFormatter.ofPattern("MMddHHmmss").format(LocalDateTime.now()));
    }

}
