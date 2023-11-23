package com.alatka.support.parsed.util;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class BytesUtil {

    public static byte[] concat(byte[]... bytesArray) {
        int length = Arrays.stream(bytesArray).mapToInt(bytes -> bytes.length).sum();
        ByteBuffer byteBuffer = ByteBuffer.allocate(length);
        Arrays.stream(bytesArray).forEach(byteBuffer::put);
        return byteBuffer.array();
    }

    public static String toString(byte[] bytes) {
        String binaryStr = new BigInteger(bytes).toString(2);
        // 左补0
        return IntStream.range(0, binaryStr.length() % 8)
                .mapToObj(i -> "0")
                .collect(Collectors.joining(""))
                .concat(binaryStr);
    }

    public static byte[] decimalToBytes(String str) {
        return new BigInteger(str).toByteArray();
    }

    public static byte[] binaryToBytes(String str) {
        return new BigInteger(str, 2).toByteArray();
    }

    public static void main(String[] args) {
        String str = "10000000";
        byte[] bytes = binaryToBytes(str);
        System.out.println(bytes.length);
        System.out.println(new BigInteger(bytes).toString(2));
        System.out.println(Integer.parseInt(str, 2));
    }

    public static byte[] toBCD(byte[] bytes) {
        byte[] bcdBytes = new byte[bytes.length / 2];
        for (int i = 0; i < bcdBytes.length; i++) {
            bcdBytes[i] = (byte) (bytes[2 * i] << 4 | (bytes[2 * i + 1] & 0xf));
        }
        return bcdBytes;
    }

    public static String fromBCD(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bytes.length; i++) {
            sb.append(bytes[i] >> 4 & 0xf).append(bytes[i] & 0xf);
        }
        return sb.toString();
    }

}
