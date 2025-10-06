package com.bytedance.sdk.component.b.a.b;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* compiled from: Buffer.java */
/* loaded from: classes2.dex */
public final class a implements b, c, Cloneable, ByteChannel {

    /* renamed from: c, reason: collision with root package name */
    private static final byte[] f3292c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* renamed from: a, reason: collision with root package name */
    e f3293a;

    /* renamed from: b, reason: collision with root package name */
    long f3294b;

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

    public boolean a() {
        return this.f3294b == 0;
    }

    public byte b() {
        if (this.f3294b == 0) {
            throw new IllegalStateException("size == 0");
        }
        e eVar = this.f3293a;
        int i2 = eVar.f3302b;
        int i3 = eVar.f3303c;
        int i4 = i2 + 1;
        byte b2 = eVar.f3301a[i2];
        this.f3294b--;
        if (i4 == i3) {
            this.f3293a = eVar.b();
            f.a(eVar);
        } else {
            eVar.f3302b = i4;
        }
        return b2;
    }

    public String c() {
        try {
            return a(this.f3294b, i.f3312a);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    public String a(long j2, Charset charset) throws EOFException {
        i.a(this.f3294b, 0L, j2);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j2 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j2);
        }
        if (j2 == 0) {
            return "";
        }
        e eVar = this.f3293a;
        if (eVar.f3302b + j2 > eVar.f3303c) {
            return new String(a(j2), charset);
        }
        String str = new String(eVar.f3301a, eVar.f3302b, (int) j2, charset);
        eVar.f3302b = (int) (eVar.f3302b + j2);
        this.f3294b -= j2;
        if (eVar.f3302b == eVar.f3303c) {
            this.f3293a = eVar.b();
            f.a(eVar);
        }
        return str;
    }

    public byte[] a(long j2) throws EOFException {
        i.a(this.f3294b, 0L, j2);
        if (j2 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j2);
        }
        byte[] bArr = new byte[(int) j2];
        a(bArr);
        return bArr;
    }

    public void a(byte[] bArr) throws EOFException {
        int i2 = 0;
        while (i2 < bArr.length) {
            int a2 = a(bArr, i2, bArr.length - i2);
            if (a2 == -1) {
                throw new EOFException();
            }
            i2 += a2;
        }
    }

    public int a(byte[] bArr, int i2, int i3) {
        i.a(bArr.length, i2, i3);
        e eVar = this.f3293a;
        if (eVar == null) {
            return -1;
        }
        int min = Math.min(i3, eVar.f3303c - eVar.f3302b);
        System.arraycopy(eVar.f3301a, eVar.f3302b, bArr, i2, min);
        eVar.f3302b += min;
        this.f3294b -= min;
        if (eVar.f3302b == eVar.f3303c) {
            this.f3293a = eVar.b();
            f.a(eVar);
        }
        return min;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        e eVar = this.f3293a;
        if (eVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), eVar.f3303c - eVar.f3302b);
        byteBuffer.put(eVar.f3301a, eVar.f3302b, min);
        eVar.f3302b += min;
        this.f3294b -= min;
        if (eVar.f3302b == eVar.f3303c) {
            this.f3293a = eVar.b();
            f.a(eVar);
        }
        return min;
    }

    public a a(String str) {
        return a(str, 0, str.length());
    }

    public a a(String str, int i2, int i3) {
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
                e c2 = c(1);
                byte[] bArr = c2.f3301a;
                int i4 = c2.f3303c - i2;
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
                int i6 = (i4 + i5) - c2.f3303c;
                c2.f3303c += i6;
                this.f3294b += i6;
                i2 = i5;
            } else {
                if (charAt < 2048) {
                    b((charAt >> 6) | 192);
                    b((charAt & '?') | 128);
                } else if (charAt < 55296 || charAt > 57343) {
                    b((charAt >> '\f') | 224);
                    b(((charAt >> 6) & 63) | 128);
                    b((charAt & '?') | 128);
                } else {
                    int i7 = i2 + 1;
                    char charAt3 = i7 < i3 ? str.charAt(i7) : (char) 0;
                    if (charAt > 56319 || charAt3 < 56320 || charAt3 > 57343) {
                        b(63);
                        i2 = i7;
                    } else {
                        int i8 = (((charAt & 10239) << 10) | (9215 & charAt3)) + 65536;
                        b((i8 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        b(((i8 >> 12) & 63) | 128);
                        b(((i8 >> 6) & 63) | 128);
                        b((i8 & 63) | 128);
                        i2 += 2;
                    }
                }
                i2++;
            }
        }
        return this;
    }

    public a a(int i2) {
        if (i2 < 128) {
            b(i2);
        } else if (i2 < 2048) {
            b((i2 >> 6) | 192);
            b((i2 & 63) | 128);
        } else if (i2 < 65536) {
            if (i2 >= 55296 && i2 <= 57343) {
                b(63);
            } else {
                b((i2 >> 12) | 224);
                b(((i2 >> 6) & 63) | 128);
                b((i2 & 63) | 128);
            }
        } else if (i2 <= 1114111) {
            b((i2 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            b(((i2 >> 12) & 63) | 128);
            b(((i2 >> 6) & 63) | 128);
            b((i2 & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i2));
        }
        return this;
    }

    public a a(String str, int i2, int i3, Charset charset) {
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
        if (charset.equals(i.f3312a)) {
            return a(str, i2, i3);
        }
        byte[] bytes = str.substring(i2, i3).getBytes(charset);
        return b(bytes, 0, bytes.length);
    }

    public a b(byte[] bArr, int i2, int i3) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j2 = i3;
        i.a(bArr.length, i2, j2);
        int i4 = i3 + i2;
        while (i2 < i4) {
            e c2 = c(1);
            int min = Math.min(i4 - i2, 8192 - c2.f3303c);
            System.arraycopy(bArr, i2, c2.f3301a, c2.f3303c, min);
            i2 += min;
            c2.f3303c += min;
        }
        this.f3294b += j2;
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
            e c2 = c(1);
            int min = Math.min(i2, 8192 - c2.f3303c);
            byteBuffer.get(c2.f3301a, c2.f3303c, min);
            i2 -= min;
            c2.f3303c += min;
        }
        this.f3294b += remaining;
        return remaining;
    }

    public a b(int i2) {
        e c2 = c(1);
        byte[] bArr = c2.f3301a;
        int i3 = c2.f3303c;
        c2.f3303c = i3 + 1;
        bArr[i3] = (byte) i2;
        this.f3294b++;
        return this;
    }

    public a b(long j2) {
        if (j2 == 0) {
            return b(48);
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j2)) / 4) + 1;
        e c2 = c(numberOfTrailingZeros);
        byte[] bArr = c2.f3301a;
        int i2 = c2.f3303c;
        for (int i3 = (c2.f3303c + numberOfTrailingZeros) - 1; i3 >= i2; i3--) {
            bArr[i3] = f3292c[(int) (15 & j2)];
            j2 >>>= 4;
        }
        c2.f3303c += numberOfTrailingZeros;
        this.f3294b += numberOfTrailingZeros;
        return this;
    }

    e c(int i2) {
        if (i2 < 1 || i2 > 8192) {
            throw new IllegalArgumentException();
        }
        e eVar = this.f3293a;
        if (eVar == null) {
            e a2 = f.a();
            this.f3293a = a2;
            a2.f3307g = a2;
            a2.f3306f = a2;
            return a2;
        }
        e eVar2 = eVar.f3307g;
        return (eVar2.f3303c + i2 > 8192 || !eVar2.f3305e) ? eVar2.a(f.a()) : eVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        long j2 = this.f3294b;
        if (j2 != aVar.f3294b) {
            return false;
        }
        long j3 = 0;
        if (j2 == 0) {
            return true;
        }
        e eVar = this.f3293a;
        e eVar2 = aVar.f3293a;
        int i2 = eVar.f3302b;
        int i3 = eVar2.f3302b;
        while (j3 < this.f3294b) {
            long min = Math.min(eVar.f3303c - i2, eVar2.f3303c - i3);
            int i4 = 0;
            while (i4 < min) {
                int i5 = i2 + 1;
                int i6 = i3 + 1;
                if (eVar.f3301a[i2] != eVar2.f3301a[i3]) {
                    return false;
                }
                i4++;
                i2 = i5;
                i3 = i6;
            }
            if (i2 == eVar.f3303c) {
                eVar = eVar.f3306f;
                i2 = eVar.f3302b;
            }
            if (i3 == eVar2.f3303c) {
                eVar2 = eVar2.f3306f;
                i3 = eVar2.f3302b;
            }
            j3 += min;
        }
        return true;
    }

    public int hashCode() {
        e eVar = this.f3293a;
        if (eVar == null) {
            return 0;
        }
        int i2 = 1;
        do {
            int i3 = eVar.f3303c;
            for (int i4 = eVar.f3302b; i4 < i3; i4++) {
                i2 = (i2 * 31) + eVar.f3301a[i4];
            }
            eVar = eVar.f3306f;
        } while (eVar != this.f3293a);
        return i2;
    }

    public String toString() {
        return e().toString();
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public a clone() {
        a aVar = new a();
        if (this.f3294b == 0) {
            return aVar;
        }
        e a2 = this.f3293a.a();
        aVar.f3293a = a2;
        a2.f3307g = a2;
        a2.f3306f = a2;
        e eVar = this.f3293a;
        while (true) {
            eVar = eVar.f3306f;
            if (eVar != this.f3293a) {
                aVar.f3293a.f3307g.a(eVar.a());
            } else {
                aVar.f3294b = this.f3294b;
                return aVar;
            }
        }
    }

    public final d e() {
        long j2 = this.f3294b;
        if (j2 > 2147483647L) {
            throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f3294b);
        }
        return d((int) j2);
    }

    public final d d(int i2) {
        if (i2 == 0) {
            return d.f3297c;
        }
        return new g(this, i2);
    }
}
