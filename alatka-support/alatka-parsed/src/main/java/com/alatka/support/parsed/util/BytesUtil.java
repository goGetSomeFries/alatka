package com.alatka.support.parsed.util;

import java.nio.ByteBuffer;
import java.util.Arrays;

public class BytesUtil {

    public static byte[] concat(int length, byte[]... bytesArray) {
        ByteBuffer byteBuffer = ByteBuffer.allocate(length);
        Arrays.stream(bytesArray).forEach(byteBuffer::put);
        return byteBuffer.array();
    }

    public static String toString(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%08d", Integer.toBinaryString(b)));
        }
        return sb.toString();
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
