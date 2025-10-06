package com.bytedance.sdk.component.p173b.p174a.p177b;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* compiled from: Buffer.java */
/* renamed from: com.bytedance.sdk.component.b.a.b.a */
/* loaded from: classes2.dex */
public final class C2323a implements InterfaceC2324b, InterfaceC2325c, Cloneable, ByteChannel {

    /* renamed from: c */
    private static final byte[] f7934c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* renamed from: a */
    C2327e f7935a;

    /* renamed from: b */
    long f7936b;

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    /* renamed from: a */
    public boolean m12346a() {
        return this.f7936b == 0;
    }

    /* renamed from: b */
    public byte m12348b() {
        if (this.f7936b == 0) {
            throw new IllegalStateException("size == 0");
        }
        C2327e c2327e = this.f7935a;
        int i2 = c2327e.f7944b;
        int i3 = c2327e.f7945c;
        int i4 = i2 + 1;
        byte b2 = c2327e.f7943a[i2];
        this.f7936b--;
        if (i4 == i3) {
            this.f7935a = c2327e.m12370b();
            C2328f.m12372a(c2327e);
        } else {
            c2327e.f7944b = i4;
        }
        return b2;
    }

    /* renamed from: c */
    public String m12353c() {
        try {
            return m12344a(this.f7936b, C2331i.f7954a);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    /* renamed from: a */
    public String m12344a(long j2, Charset charset) throws EOFException {
        C2331i.m12381a(this.f7936b, 0L, j2);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j2 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j2);
        }
        if (j2 == 0) {
            return "";
        }
        C2327e c2327e = this.f7935a;
        if (c2327e.f7944b + j2 > c2327e.f7945c) {
            return new String(m12347a(j2), charset);
        }
        String str = new String(c2327e.f7943a, c2327e.f7944b, (int) j2, charset);
        c2327e.f7944b = (int) (c2327e.f7944b + j2);
        this.f7936b -= j2;
        if (c2327e.f7944b == c2327e.f7945c) {
            this.f7935a = c2327e.m12370b();
            C2328f.m12372a(c2327e);
        }
        return str;
    }

    /* renamed from: a */
    public byte[] m12347a(long j2) throws EOFException {
        C2331i.m12381a(this.f7936b, 0L, j2);
        if (j2 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j2);
        }
        byte[] bArr = new byte[(int) j2];
        m12345a(bArr);
        return bArr;
    }

    /* renamed from: a */
    public void m12345a(byte[] bArr) throws EOFException {
        int i2 = 0;
        while (i2 < bArr.length) {
            int m12339a = m12339a(bArr, i2, bArr.length - i2);
            if (m12339a == -1) {
                throw new EOFException();
            }
            i2 += m12339a;
        }
    }

    /* renamed from: a */
    public int m12339a(byte[] bArr, int i2, int i3) {
        C2331i.m12381a(bArr.length, i2, i3);
        C2327e c2327e = this.f7935a;
        if (c2327e == null) {
            return -1;
        }
        int min = Math.min(i3, c2327e.f7945c - c2327e.f7944b);
        System.arraycopy(c2327e.f7943a, c2327e.f7944b, bArr, i2, min);
        c2327e.f7944b += min;
        this.f7936b -= min;
        if (c2327e.f7944b == c2327e.f7945c) {
            this.f7935a = c2327e.m12370b();
            C2328f.m12372a(c2327e);
        }
        return min;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        C2327e c2327e = this.f7935a;
        if (c2327e == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), c2327e.f7945c - c2327e.f7944b);
        byteBuffer.put(c2327e.f7943a, c2327e.f7944b, min);
        c2327e.f7944b += min;
        this.f7936b -= min;
        if (c2327e.f7944b == c2327e.f7945c) {
            this.f7935a = c2327e.m12370b();
            C2328f.m12372a(c2327e);
        }
        return min;
    }

    /* renamed from: a */
    public C2323a m12341a(String str) {
        return m12342a(str, 0, str.length());
    }

    /* renamed from: a */
    public C2323a m12342a(String str, int i2, int i3) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i2);
        }
        if (i3 < i2) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i3 + " < " + i2);
        }
        if (i3 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i3 + " > " + str.length());
        }
        while (i2 < i3) {
            char charAt = str.charAt(i2);
            if (charAt < 128) {
                C2327e m12352c = m12352c(1);
                byte[] bArr = m12352c.f7943a;
                int i4 = m12352c.f7945c - i2;
                int min = Math.min(i3, 8192 - i4);
                int i5 = i2 + 1;
                bArr[i2 + i4] = (byte) charAt;
                while (i5 < min) {
                    char charAt2 = str.charAt(i5);
                    if (charAt2 >= 128) {
                        break;
                    }
                    bArr[i5 + i4] = (byte) charAt2;
                    i5++;
                }
                int i6 = (i4 + i5) - m12352c.f7945c;
                m12352c.f7945c += i6;
                this.f7936b += i6;
                i2 = i5;
            } else {
                if (charAt < 2048) {
                    m12349b((charAt >> 6) | 192);
                    m12349b((charAt & '?') | 128);
                } else if (charAt < 55296 || charAt > 57343) {
                    m12349b((charAt >> '\f') | 224);
                    m12349b(((charAt >> 6) & 63) | 128);
                    m12349b((charAt & '?') | 128);
                } else {
                    int i7 = i2 + 1;
                    char charAt3 = i7 < i3 ? str.charAt(i7) : (char) 0;
                    if (charAt > 56319 || charAt3 < 56320 || charAt3 > 57343) {
                        m12349b(63);
                        i2 = i7;
                    } else {
                        int i8 = (((charAt & 10239) << 10) | (9215 & charAt3)) + 65536;
                        m12349b((i8 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        m12349b(((i8 >> 12) & 63) | 128);
                        m12349b(((i8 >> 6) & 63) | 128);
                        m12349b((i8 & 63) | 128);
                        i2 += 2;
                    }
                }
                i2++;
            }
        }
        return this;
    }

    /* renamed from: a */
    public C2323a m12340a(int i2) {
        if (i2 < 128) {
            m12349b(i2);
        } else if (i2 < 2048) {
            m12349b((i2 >> 6) | 192);
            m12349b((i2 & 63) | 128);
        } else if (i2 < 65536) {
            if (i2 >= 55296 && i2 <= 57343) {
                m12349b(63);
            } else {
                m12349b((i2 >> 12) | 224);
                m12349b(((i2 >> 6) & 63) | 128);
                m12349b((i2 & 63) | 128);
            }
        } else if (i2 <= 1114111) {
            m12349b((i2 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            m12349b(((i2 >> 12) & 63) | 128);
            m12349b(((i2 >> 6) & 63) | 128);
            m12349b((i2 & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i2));
        }
        return this;
    }

    /* renamed from: a */
    public C2323a m12343a(String str, int i2, int i3, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i2 < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i2);
        }
        if (i3 < i2) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i3 + " < " + i2);
        }
        if (i3 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i3 + " > " + str.length());
        }
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (charset.equals(C2331i.f7954a)) {
            return m12342a(str, i2, i3);
        }
        byte[] bytes = str.substring(i2, i3).getBytes(charset);
        return m12351b(bytes, 0, bytes.length);
    }

    /* renamed from: b */
    public C2323a m12351b(byte[] bArr, int i2, int i3) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j2 = i3;
        C2331i.m12381a(bArr.length, i2, j2);
        int i4 = i3 + i2;
        while (i2 < i4) {
            C2327e m12352c = m12352c(1);
            int min = Math.min(i4 - i2, 8192 - m12352c.f7945c);
            System.arraycopy(bArr, i2, m12352c.f7943a, m12352c.f7945c, min);
            i2 += min;
            m12352c.f7945c += min;
        }
        this.f7936b += j2;
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int remaining = byteBuffer.remaining();
        int i2 = remaining;
        while (i2 > 0) {
            C2327e m12352c = m12352c(1);
            int min = Math.min(i2, 8192 - m12352c.f7945c);
            byteBuffer.get(m12352c.f7943a, m12352c.f7945c, min);
            i2 -= min;
            m12352c.f7945c += min;
        }
        this.f7936b += remaining;
        return remaining;
    }

    /* renamed from: b */
    public C2323a m12349b(int i2) {
        C2327e m12352c = m12352c(1);
        byte[] bArr = m12352c.f7943a;
        int i3 = m12352c.f7945c;
        m12352c.f7945c = i3 + 1;
        bArr[i3] = (byte) i2;
        this.f7936b++;
        return this;
    }

    /* renamed from: b */
    public C2323a m12350b(long j2) {
        if (j2 == 0) {
            return m12349b(48);
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j2)) / 4) + 1;
        C2327e m12352c = m12352c(numberOfTrailingZeros);
        byte[] bArr = m12352c.f7943a;
        int i2 = m12352c.f7945c;
        for (int i3 = (m12352c.f7945c + numberOfTrailingZeros) - 1; i3 >= i2; i3--) {
            bArr[i3] = f7934c[(int) (15 & j2)];
            j2 >>>= 4;
        }
        m12352c.f7945c += numberOfTrailingZeros;
        this.f7936b += numberOfTrailingZeros;
        return this;
    }

    /* renamed from: c */
    C2327e m12352c(int i2) {
        if (i2 < 1 || i2 > 8192) {
            throw new IllegalArgumentException();
        }
        C2327e c2327e = this.f7935a;
        if (c2327e == null) {
            C2327e m12371a = C2328f.m12371a();
            this.f7935a = m12371a;
            m12371a.f7949g = m12371a;
            m12371a.f7948f = m12371a;
            return m12371a;
        }
        C2327e c2327e2 = c2327e.f7949g;
        return (c2327e2.f7945c + i2 > 8192 || !c2327e2.f7947e) ? c2327e2.m12369a(C2328f.m12371a()) : c2327e2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2323a)) {
            return false;
        }
        C2323a c2323a = (C2323a) obj;
        long j2 = this.f7936b;
        if (j2 != c2323a.f7936b) {
            return false;
        }
        long j3 = 0;
        if (j2 == 0) {
            return true;
        }
        C2327e c2327e = this.f7935a;
        C2327e c2327e2 = c2323a.f7935a;
        int i2 = c2327e.f7944b;
        int i3 = c2327e2.f7944b;
        while (j3 < this.f7936b) {
            long min = Math.min(c2327e.f7945c - i2, c2327e2.f7945c - i3);
            int i4 = 0;
            while (i4 < min) {
                int i5 = i2 + 1;
                int i6 = i3 + 1;
                if (c2327e.f7943a[i2] != c2327e2.f7943a[i3]) {
                    return false;
                }
                i4++;
                i2 = i5;
                i3 = i6;
            }
            if (i2 == c2327e.f7945c) {
                c2327e = c2327e.f7948f;
                i2 = c2327e.f7944b;
            }
            if (i3 == c2327e2.f7945c) {
                c2327e2 = c2327e2.f7948f;
                i3 = c2327e2.f7944b;
            }
            j3 += min;
        }
        return true;
    }

    public int hashCode() {
        C2327e c2327e = this.f7935a;
        if (c2327e == null) {
            return 0;
        }
        int i2 = 1;
        do {
            int i3 = c2327e.f7945c;
            for (int i4 = c2327e.f7944b; i4 < i3; i4++) {
                i2 = (i2 * 31) + c2327e.f7943a[i4];
            }
            c2327e = c2327e.f7948f;
        } while (c2327e != this.f7935a);
        return i2;
    }

    public String toString() {
        return m12356e().toString();
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C2323a clone() {
        C2323a c2323a = new C2323a();
        if (this.f7936b == 0) {
            return c2323a;
        }
        C2327e m12368a = this.f7935a.m12368a();
        c2323a.f7935a = m12368a;
        m12368a.f7949g = m12368a;
        m12368a.f7948f = m12368a;
        C2327e c2327e = this.f7935a;
        while (true) {
            c2327e = c2327e.f7948f;
            if (c2327e != this.f7935a) {
                c2323a.f7935a.f7949g.m12369a(c2327e.m12368a());
            } else {
                c2323a.f7936b = this.f7936b;
                return c2323a;
            }
        }
    }

    /* renamed from: e */
    public final C2326d m12356e() {
        long j2 = this.f7936b;
        if (j2 > 2147483647L) {
            throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f7936b);
        }
        return m12355d((int) j2);
    }

    /* renamed from: d */
    public final C2326d m12355d(int i2) {
        if (i2 == 0) {
            return C2326d.f7939c;
        }
        return new C2329g(this, i2);
    }
}
