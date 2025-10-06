package com.applovin.impl.sdk.utils;

import android.text.TextUtils;
import android.util.Base64;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import org.objectweb.asm.signature.SignatureVisitor;

/* renamed from: com.applovin.impl.sdk.utils.p */
/* loaded from: classes.dex */
public class C1807p {
    private static final byte[] aVS = {-83, -98, -53, -112, -29, -118, 55, 117, 59, 8, -12, -15, 73, 110, -67, 57, 117, 4, -26, 97, 66, -12, 125, 91, -119, -103, -30, 114, 123, 54, 51, -77};
    private static final byte[] aVT;

    /* renamed from: com.applovin.impl.sdk.utils.p$a */
    public enum a {
        NONE(-1),
        DEFAULT(0),
        V2(1);

        private final int ahF;

        public int getValue() {
            return this.ahF;
        }

        a(int i2) {
            this.ahF = i2;
        }

        /* renamed from: gW */
        public static a m9843gW(int i2) {
            if (i2 == 0) {
                return DEFAULT;
            }
            if (i2 == 1) {
                return V2;
            }
            return DEFAULT;
        }
    }

    static {
        byte[] bArr = new byte[32];
        aVT = bArr;
        System.arraycopy(new byte[]{18, 12, 28, 20, 17, 23, 26, 9, 21, 3, 14, 29, 4, 0, 2, 7, 10, 29, 6, 20, 1}, 0, bArr, 0, 21);
    }

    /* renamed from: a */
    public static String m9830a(String str, long j2, a aVar, String str2, C1760n c1760n) {
        byte[] m9833a;
        if (str2 == null) {
            throw new IllegalArgumentException("No SDK key specified");
        }
        if (str2.length() < 80) {
            throw new IllegalArgumentException("SDK key is too short");
        }
        if (TextUtils.isEmpty(str) || a.NONE == aVar) {
            return str;
        }
        if (a.V2 == aVar) {
            m9833a = m9834a(str, j2, true, str2, c1760n);
        } else {
            m9833a = m9833a(str, j2, str2, c1760n);
        }
        if (m9833a != null) {
            return new String(m9833a);
        }
        return null;
    }

    /* renamed from: b */
    public static byte[] m9839b(String str, long j2, a aVar, String str2, C1760n c1760n) {
        if (str2 == null) {
            throw new IllegalArgumentException("No SDK key specified");
        }
        if (str2.length() < 80) {
            throw new IllegalArgumentException("SDK key is too short");
        }
        if (!TextUtils.isEmpty(str) && a.NONE != aVar) {
            if (a.V2 == aVar) {
                return m9834a(str, j2, false, str2, c1760n);
            }
            return m9833a(str, j2, str2, c1760n);
        }
        return str.getBytes();
    }

    /* renamed from: a */
    public static String m9832a(byte[] bArr, String str, C1760n c1760n) {
        if (str == null) {
            throw new IllegalArgumentException("No SDK key specified");
        }
        if (str.length() < 80) {
            throw new IllegalArgumentException("SDK key is too short");
        }
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return "";
        }
        a m9826N = m9826N(bArr);
        if (a.NONE == m9826N) {
            return new String(bArr);
        }
        if (m9826N == a.V2) {
            return m9838b(bArr, str, c1760n);
        }
        return m9837b(new String(bArr), str, c1760n);
    }

    /* renamed from: N */
    public static a m9826N(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return a.NONE;
        }
        char c2 = (char) bArr[0];
        if (c2 == '2') {
            return a.V2;
        }
        if (c2 == '{') {
            return a.NONE;
        }
        return a.DEFAULT;
    }

    /* renamed from: a */
    private static byte[] m9833a(String str, long j2, String str2, C1760n c1760n) {
        String str3 = C7963C.UTF8_NAME;
        char c2 = ' ';
        try {
            String substring = str2.substring(32);
            char c3 = 0;
            String substring2 = str2.substring(0, 32);
            byte[] bytes = str.getBytes(C7963C.UTF8_NAME);
            byte[] m9835a = m9835a(substring2, aVS, c1760n);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(((byte) ((j2 >> 0) & 255)) ^ m9835a[0]);
            byteArrayOutputStream.write(((byte) ((j2 >> 8) & 255)) ^ m9835a[1]);
            byteArrayOutputStream.write(((byte) ((j2 >> 16) & 255)) ^ m9835a[2]);
            byteArrayOutputStream.write(((byte) ((j2 >> 24) & 255)) ^ m9835a[3]);
            byteArrayOutputStream.write(((byte) ((j2 >> 32) & 255)) ^ m9835a[4]);
            byteArrayOutputStream.write(((byte) ((j2 >> 40) & 255)) ^ m9835a[5]);
            byteArrayOutputStream.write(((byte) ((j2 >> 48) & 255)) ^ m9835a[6]);
            byteArrayOutputStream.write(((byte) ((j2 >> 56) & 255)) ^ m9835a[7]);
            int i2 = 0;
            while (i2 < bytes.length) {
                long j3 = j2 + i2;
                long j4 = (j3 ^ (j3 >> 33)) * (-4417276706812531889L);
                long j5 = (j4 ^ (j4 >> 29)) * (-8796714831421723037L);
                long j6 = j5 ^ (j5 >> c2);
                String str4 = str3;
                byteArrayOutputStream.write((byte) (((i2 + 0 >= bytes.length ? (byte) 0 : bytes[r15]) ^ m9835a[r15 % m9835a.length]) ^ ((j6 >> c3) & 255)));
                byteArrayOutputStream.write((byte) ((m9835a[r3 % m9835a.length] ^ (i2 + 1 >= bytes.length ? (byte) 0 : bytes[r3])) ^ ((j6 >> 8) & 255)));
                byteArrayOutputStream.write((byte) ((m9835a[r3 % m9835a.length] ^ (i2 + 2 >= bytes.length ? (byte) 0 : bytes[r3])) ^ ((j6 >> 16) & 255)));
                byteArrayOutputStream.write((byte) ((m9835a[r3 % m9835a.length] ^ (i2 + 3 >= bytes.length ? (byte) 0 : bytes[r3])) ^ ((j6 >> 24) & 255)));
                byteArrayOutputStream.write((byte) ((m9835a[r3 % m9835a.length] ^ (i2 + 4 >= bytes.length ? (byte) 0 : bytes[r3])) ^ ((j6 >> 32) & 255)));
                byteArrayOutputStream.write((byte) ((m9835a[r3 % m9835a.length] ^ (i2 + 5 >= bytes.length ? (byte) 0 : bytes[r3])) ^ ((j6 >> 40) & 255)));
                byteArrayOutputStream.write((byte) ((m9835a[r3 % m9835a.length] ^ (i2 + 6 >= bytes.length ? (byte) 0 : bytes[r3])) ^ ((j6 >> 48) & 255)));
                byteArrayOutputStream.write((byte) ((m9835a[r3 % m9835a.length] ^ (i2 + 7 >= bytes.length ? (byte) 0 : bytes[r3])) ^ ((j6 >> 56) & 255)));
                i2 += 8;
                str3 = str4;
                c2 = ' ';
                c3 = 0;
            }
            String str5 = str3;
            String m9827O = m9827O(byteArrayOutputStream.toByteArray());
            return ("1:" + m9831a(aVS, c1760n) + ":" + substring + ":" + m9827O).getBytes(str5);
        } catch (UnsupportedEncodingException e2) {
            c1760n.m9156Cs().m9562d("AppLovinSdk", "encode", e2);
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m9834a(String str, long j2, boolean z, String str2, C1760n c1760n) {
        ByteBuffer allocate;
        try {
            byte[] bytes = str.getBytes(C7963C.UTF8_NAME);
            int length = bytes.length;
            String substring = str2.substring(32);
            String substring2 = str2.substring(0, 32);
            byte[] bArr = aVT;
            byte[] m9835a = m9835a(substring2, bArr, c1760n);
            long m9896T = AbstractC1812u.m9896T(m9835a) ^ j2;
            byte[] bytes2 = String.format("2:%s:%s:", m9831a(bArr, c1760n), substring).getBytes();
            ByteBuffer allocate2 = ByteBuffer.allocate(16);
            allocate2.order(ByteOrder.LITTLE_ENDIAN);
            allocate2.putLong(length);
            allocate2.putLong(m9896T);
            allocate2.flip();
            byte[] m9836a = m9836a(AbstractC1812u.m9894R(bytes), j2, m9835a);
            if (z) {
                byte[] bytes3 = m9827O(allocate2.array()).getBytes();
                byte[] bytes4 = m9827O(m9836a).getBytes();
                allocate = ByteBuffer.allocate(bytes2.length + bytes3.length + bytes4.length);
                allocate.put(bytes2);
                allocate.put(bytes3);
                allocate.put(bytes4);
            } else {
                allocate = ByteBuffer.allocate(bytes2.length + allocate2.remaining() + m9836a.length);
                allocate.put(bytes2);
                allocate.put(allocate2);
                allocate.put(m9836a);
            }
            allocate.flip();
            return allocate.array();
        } catch (UnsupportedEncodingException e2) {
            c1760n.m9156Cs().m9562d("AppLovinSdk", "encode2", e2);
            throw new RuntimeException("UTF-8 encoding not found", e2);
        } catch (IOException e3) {
            c1760n.m9156Cs().m9562d("AppLovinSdk", "encode2", e3);
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m9836a(byte[] bArr, long j2, byte[] bArr2) {
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        long j3 = j2;
        for (int i2 = 0; i2 < bArr.length; i2++) {
            if (i2 % 8 == 0) {
                long j4 = i2 + j2;
                long j5 = (j4 ^ (j4 >>> 33)) * (-4417276706812531889L);
                long j6 = (j5 ^ (j5 >>> 29)) * (-8796714831421723037L);
                j3 = j6 ^ (j6 >>> 32);
            }
            byte b2 = copyOf[i2];
            copyOf[i2] = (byte) (b2 ^ (((j3 >> (r4 * 8)) & 255) ^ bArr2[i2 % bArr2.length]));
        }
        return copyOf;
    }

    /* renamed from: b */
    private static String m9837b(String str, String str2, C1760n c1760n) {
        String str3;
        String[] split = str.split(":");
        char c2 = 0;
        try {
            try {
                if (!"1".equals(split[0]) || split.length != 4) {
                    return null;
                }
                String str4 = split[1];
                String str5 = split[2];
                byte[] m9841dB = m9841dB(split[3]);
                if (!str2.endsWith(str5)) {
                    return null;
                }
                byte[] bArr = aVS;
                if (!m9831a(bArr, c1760n).equals(str4)) {
                    return null;
                }
                char c3 = ' ';
                byte[] m9835a = m9835a(str2.substring(0, 32), bArr, c1760n);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(m9841dB);
                char c4 = '\b';
                try {
                    long read = (((byteArrayInputStream.read() ^ m9835a[1]) & 255) << 8) | (((byteArrayInputStream.read() ^ m9835a[0]) & 255) << 0) | (((byteArrayInputStream.read() ^ m9835a[2]) & 255) << 16) | (((byteArrayInputStream.read() ^ m9835a[3]) & 255) << 24) | (((byteArrayInputStream.read() ^ m9835a[4]) & 255) << 32) | (((byteArrayInputStream.read() ^ m9835a[5]) & 255) << 40) | (((byteArrayInputStream.read() ^ m9835a[6]) & 255) << 48) | (((byteArrayInputStream.read() ^ m9835a[7]) & 255) << 56);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr2 = new byte[8];
                    int read2 = byteArrayInputStream.read(bArr2);
                    int i2 = 0;
                    while (read2 >= 0) {
                        ByteArrayInputStream byteArrayInputStream2 = byteArrayInputStream;
                        long j2 = i2 + read;
                        long j3 = (j2 ^ (j2 >> 33)) * (-4417276706812531889L);
                        long j4 = (j3 ^ (j3 >> 29)) * (-8796714831421723037L);
                        long j5 = j4 ^ (j4 >> c3);
                        byteArrayOutputStream.write((byte) ((bArr2[c2] ^ m9835a[(i2 + 0) % m9835a.length]) ^ ((j5 >> c2) & 255)));
                        byteArrayOutputStream.write((byte) ((m9835a[(i2 + 1) % m9835a.length] ^ bArr2[1]) ^ ((j5 >> c4) & 255)));
                        byteArrayOutputStream.write((byte) ((m9835a[(i2 + 2) % m9835a.length] ^ bArr2[2]) ^ ((j5 >> 16) & 255)));
                        byteArrayOutputStream.write((byte) ((bArr2[3] ^ m9835a[(i2 + 3) % m9835a.length]) ^ ((j5 >> 24) & 255)));
                        byteArrayOutputStream.write((byte) ((m9835a[(i2 + 4) % m9835a.length] ^ bArr2[4]) ^ ((j5 >> 32) & 255)));
                        byteArrayOutputStream.write((byte) ((m9835a[(i2 + 5) % m9835a.length] ^ bArr2[5]) ^ ((j5 >> 40) & 255)));
                        byteArrayOutputStream.write((byte) ((m9835a[(i2 + 6) % m9835a.length] ^ bArr2[6]) ^ ((j5 >> 48) & 255)));
                        byteArrayOutputStream.write((byte) ((bArr2[7] ^ m9835a[(i2 + 7) % m9835a.length]) ^ ((j5 >> 56) & 255)));
                        i2 += 8;
                        byteArrayInputStream = byteArrayInputStream2;
                        read2 = byteArrayInputStream2.read(bArr2);
                        read = read;
                        c4 = '\b';
                        c2 = 0;
                        c3 = ' ';
                    }
                    return new String(byteArrayOutputStream.toByteArray(), C7963C.UTF8_NAME).trim();
                } catch (IOException e2) {
                    e = e2;
                    str3 = null;
                    C1820x.m10028f("AppLovinSdk", "Failed to read bytes", e);
                    c1760n.m9156Cs().m9562d("AppLovinSdk", "decode", e);
                    return str3;
                }
            } catch (UnsupportedEncodingException e3) {
                c1760n.m9156Cs().m9562d("AppLovinSdk", "decode", e3);
                throw new RuntimeException("UTF-8 encoding not found", e3);
            }
        } catch (IOException e4) {
            e = e4;
            str3 = null;
        }
    }

    /* renamed from: b */
    private static String m9838b(byte[] bArr, String str, C1760n c1760n) {
        try {
            int m9840c = m9840c(bArr, str, c1760n);
            if (m9840c == 0) {
                return null;
            }
            byte[] copyOfRange = Arrays.copyOfRange(bArr, m9840c, bArr.length);
            if (copyOfRange.length < 16) {
                return null;
            }
            long m9970n = AbstractC1812u.m9970n(copyOfRange, 8);
            byte[] m9835a = m9835a(str.substring(0, 32), aVT, c1760n);
            return new String(AbstractC1812u.m9895S(m9836a(Arrays.copyOfRange(copyOfRange, 16, copyOfRange.length), m9970n ^ AbstractC1812u.m9896T(m9835a), m9835a)), C7963C.UTF8_NAME);
        } catch (UnsupportedEncodingException e2) {
            c1760n.m9156Cs().m9562d("AppLovinSdk", "decode2", e2);
            throw new RuntimeException("UTF-8 encoding not found", e2);
        } catch (IOException e3) {
            C1820x.m10028f("AppLovinSdk", "Failed to ungzip decode", e3);
            c1760n.m9156Cs().m9562d("AppLovinSdk", "decode2", e3);
            return null;
        }
    }

    /* renamed from: c */
    private static int m9840c(byte[] bArr, String str, C1760n c1760n) {
        int m9829a;
        int i2;
        if (bArr == null || bArr.length == 0 || TextUtils.isEmpty(str) || (m9829a = m9829a(bArr, (byte) 58)) < 0) {
            return 0;
        }
        byte[] bytes = m9831a(aVT, c1760n).getBytes();
        int i3 = m9829a + 1;
        int length = bytes.length + i3;
        if (bArr.length <= length || bArr[length] != 58 || bArr.length <= (i2 = length + 54 + 1) || bArr[i2] != 58 || !Arrays.equals(Arrays.copyOfRange(bArr, i3, bytes.length + i3), bytes)) {
            return 0;
        }
        int i4 = i2 + 1;
        if (i4 + 8 > bArr.length) {
            return 0;
        }
        return i4;
    }

    /* renamed from: a */
    private static int m9829a(byte[] bArr, byte b2) {
        if (bArr != null && bArr.length != 0) {
            for (int i2 = 0; i2 < bArr.length; i2++) {
                if (bArr[i2] == b2) {
                    return i2;
                }
            }
        }
        return -1;
    }

    /* renamed from: a */
    private static byte[] m9835a(String str, byte[] bArr, C1760n c1760n) throws UnsupportedEncodingException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArr);
            messageDigest.update(str.getBytes(C7963C.UTF8_NAME));
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e2) {
            c1760n.m9156Cs().m9562d("AppLovinSdk", "SHA256", e2);
            throw new RuntimeException("SHA-256 algorithm not found", e2);
        }
    }

    /* renamed from: a */
    private static String m9831a(byte[] bArr, C1760n c1760n) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bArr);
            return StringUtils.toHexString(messageDigest.digest());
        } catch (NoSuchAlgorithmException e2) {
            c1760n.m9156Cs().m9562d("AppLovinSdk", "SHA1", e2);
            throw new RuntimeException("SHA-1 algorithm not found", e2);
        }
    }

    /* renamed from: dB */
    private static byte[] m9841dB(String str) {
        return Base64.decode(m9842dC(str), 0);
    }

    /* renamed from: O */
    private static String m9827O(byte[] bArr) throws UnsupportedEncodingException {
        return m9828P(Base64.encode(bArr, 2));
    }

    /* renamed from: dC */
    private static String m9842dC(String str) {
        return str.replace(SignatureVisitor.SUPER, SignatureVisitor.EXTENDS).replace('_', '/').replace('*', '=');
    }

    /* renamed from: P */
    private static String m9828P(byte[] bArr) throws UnsupportedEncodingException {
        return new String(bArr, C7963C.UTF8_NAME).replace(SignatureVisitor.EXTENDS, SignatureVisitor.SUPER).replace('/', '_').replace('=', '*');
    }
}
