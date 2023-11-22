package com.alatka.support.parsed.util;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class BytesUtil {

    public static byte[] concat(int length, byte[]... bytesArray) {
        ByteBuffer byteBuffer = ByteBuffer.allocate(length);
        Arrays.stream(bytesArray).forEach(byteBuffer::put);
        return byteBuffer.array();
    }

    public static String toString(byte[] bytes) {
        int length = bytes.length * 8;
        String binaryStr = new BigInteger(1, bytes).toString(2);
        // 左补0
        return IntStream.range(0, length - binaryStr.length())
                .mapToObj(i -> "0")
                .collect(Collectors.joining("")).concat(binaryStr);
    }

    public static byte[] toBytes(String binaryStr) {
        int count = binaryStr.length() % 8;
        String result = IntStream.range(0, count)
                .mapToObj(i -> "0").collect(Collectors.joining("")).concat(binaryStr);
        List<Byte> list = IntStream.range(0, result.length() / 8)
                .mapToObj(i -> result.substring(i * 8, (i + 1) * 8))
                .map(s -> Byte.parseByte(s, 2))
                .collect(Collectors.toList());
        byte[] bytes = new byte[list.size()];
        IntStream.range(0, list.size()).forEach(i -> bytes[i] = list.get(i));
        return bytes;
    }

    public static byte[] toBCD(byte[] bytes) {
        byte[] bcdBytes = new byte[bytes.length / 2];
        for (int i = 0; i < bcdBytes.length; i++) {
            bcdBytes[i] = (byte) (bytes[2 * i] << 4 | (bytes[2 * i + 1] & 0xf));
        }
        return bcdBytes;
    }

    public static byte[] fromBCD(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bytes.length; i++) {
            sb.append(bytes[i] >> 4 & 0xf).append(bytes[i] & 0xf);
        }
        return sb.toString().getBytes();
    }
}
