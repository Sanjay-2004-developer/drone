package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;
import java.nio.charset.StandardCharsets;
import okio.Utf8;

/* compiled from: FastBuffer.java */
/* renamed from: com.mbridge.msdk.foundation.tools.m */
/* loaded from: classes3.dex */
public final class C7738m {

    /* renamed from: a */
    public byte[] f21183a;

    /* renamed from: b */
    public int f21184b;

    /* renamed from: c */
    private char[] f21185c;

    public C7738m(int i2) {
        this(new byte[i2], 0);
    }

    public C7738m(byte[] bArr) {
        this(bArr, 0);
    }

    public C7738m(byte[] bArr, int i2) {
        this.f21185c = null;
        this.f21183a = bArr;
        this.f21184b = i2;
    }

    /* renamed from: a */
    public final byte m26371a() {
        byte[] bArr = this.f21183a;
        int i2 = this.f21184b;
        this.f21184b = i2 + 1;
        return bArr[i2];
    }

    /* renamed from: a */
    public final void m26372a(byte b2) {
        byte[] bArr = this.f21183a;
        int i2 = this.f21184b;
        this.f21184b = i2 + 1;
        bArr[i2] = b2;
    }

    /* renamed from: b */
    public final short m26382b() {
        byte[] bArr = this.f21183a;
        int i2 = this.f21184b;
        int i3 = i2 + 1;
        int i4 = bArr[i2] & 255;
        this.f21184b = i3 + 1;
        return (short) ((bArr[i3] << 8) | i4);
    }

    /* renamed from: a */
    public final void m26378a(short s2) {
        byte[] bArr = this.f21183a;
        int i2 = this.f21184b;
        int i3 = i2 + 1;
        bArr[i2] = (byte) s2;
        this.f21184b = i3 + 1;
        bArr[i3] = (byte) (s2 >> 8);
    }

    /* renamed from: c */
    public final int m26383c() {
        byte[] bArr = this.f21183a;
        int i2 = this.f21184b;
        int i3 = i2 + 1;
        int i4 = i3 + 1;
        int i5 = (bArr[i2] & 255) | ((bArr[i3] & 255) << 8);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 16);
        this.f21184b = i6 + 1;
        return (bArr[i6] << 24) | i7;
    }

    /* renamed from: a */
    public final void m26373a(int i2) {
        byte[] bArr = this.f21183a;
        int i3 = this.f21184b;
        int i4 = i3 + 1;
        bArr[i3] = (byte) i2;
        int i5 = i4 + 1;
        bArr[i4] = (byte) (i2 >> 8);
        int i6 = i5 + 1;
        bArr[i5] = (byte) (i2 >> 16);
        this.f21184b = i6 + 1;
        bArr[i6] = (byte) (i2 >> 24);
    }

    /* renamed from: a */
    public final void m26374a(int i2, int i3) {
        byte[] bArr = this.f21183a;
        int i4 = i2 + 1;
        bArr[i2] = (byte) i3;
        int i5 = i4 + 1;
        bArr[i4] = (byte) (i3 >> 8);
        bArr[i5] = (byte) (i3 >> 16);
        bArr[i5 + 1] = (byte) (i3 >> 24);
    }

    /* renamed from: a */
    public final void m26375a(int i2, long j2) {
        byte[] bArr = this.f21183a;
        int i3 = i2 + 1;
        bArr[i2] = (byte) j2;
        int i4 = i3 + 1;
        bArr[i3] = (byte) (j2 >> 8);
        int i5 = i4 + 1;
        bArr[i4] = (byte) (j2 >> 16);
        int i6 = i5 + 1;
        bArr[i5] = (byte) (j2 >> 24);
        int i7 = i6 + 1;
        bArr[i6] = (byte) (j2 >> 32);
        int i8 = i7 + 1;
        bArr[i7] = (byte) (j2 >> 40);
        bArr[i8] = (byte) (j2 >> 48);
        bArr[i8 + 1] = (byte) (j2 >> 56);
    }

    /* renamed from: a */
    public final void m26376a(long j2) {
        m26375a(this.f21184b, j2);
        this.f21184b += 8;
    }

    /* renamed from: c */
    private long m26370c(int i2) {
        byte[] bArr = this.f21183a;
        long j2 = bArr[i2] & 255;
        int i3 = i2 + 1 + 1 + 1;
        long j3 = j2 | ((bArr[r1] & 255) << 8) | ((bArr[r9] & 255) << 16);
        long j4 = j3 | ((bArr[i3] & 255) << 24);
        long j5 = j4 | ((bArr[r9] & 255) << 32);
        int i4 = i3 + 1 + 1 + 1;
        return j5 | ((bArr[r3] & 255) << 40) | ((255 & bArr[i4]) << 48) | (bArr[i4 + 1] << 56);
    }

    /* renamed from: d */
    public final long m26384d() {
        long m26370c = m26370c(this.f21184b);
        this.f21184b += 8;
        return m26370c;
    }

    /* renamed from: a */
    public final void m26379a(byte[] bArr) {
        int length = bArr.length;
        if (length > 0) {
            System.arraycopy(bArr, 0, this.f21183a, this.f21184b, length);
            this.f21184b += length;
        }
    }

    /* renamed from: a */
    public final void m26377a(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        byte[] bArr = this.f21183a;
        int i2 = this.f21184b;
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            int i4 = i3 + 1;
            char charAt = str.charAt(i3);
            if (charAt < 128) {
                bArr[i2] = (byte) charAt;
                i3 = i4;
                i2++;
            } else if (charAt < 2048) {
                int i5 = i2 + 1;
                bArr[i2] = (byte) ((charAt >>> 6) | 192);
                i2 = i5 + 1;
                bArr[i5] = (byte) ((charAt & '?') | 128);
                i3 = i4;
            } else if (charAt < 55296 || charAt > 57343) {
                int i6 = i2 + 1;
                bArr[i2] = (byte) ((charAt >>> '\f') | 224);
                int i7 = i6 + 1;
                bArr[i6] = (byte) (((charAt >>> 6) & 63) | 128);
                bArr[i7] = (byte) ((charAt & '?') | 128);
                i3 = i4;
                i2 = i7 + 1;
            } else {
                int i8 = i4 + 1;
                int charAt2 = ((charAt << '\n') + str.charAt(i4)) - 56613888;
                int i9 = i2 + 1;
                bArr[i2] = (byte) ((charAt2 >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                int i10 = i9 + 1;
                bArr[i9] = (byte) (((charAt2 >>> 12) & 63) | 128);
                int i11 = i10 + 1;
                bArr[i10] = (byte) (((charAt2 >>> 6) & 63) | 128);
                i2 = i11 + 1;
                bArr[i11] = (byte) ((charAt2 & 63) | 128);
                i3 = i8;
            }
        }
        this.f21184b = i2;
    }

    /* renamed from: b */
    public static int m26369b(String str) {
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = i2 + 1;
            char charAt = str.charAt(i2);
            if (charAt < 128) {
                i3++;
            } else if (charAt < 2048) {
                i3 += 2;
            } else if (charAt < 55296 || charAt > 57343) {
                i3 += 3;
            } else {
                i4++;
                i3 += 4;
            }
            i2 = i4;
        }
        return i3;
    }

    /* renamed from: b */
    final long m26380b(int i2, int i3) {
        long j2 = 0;
        if (i3 <= 0) {
            return 0L;
        }
        int i4 = i3 >> 3;
        int i5 = i3 & 7;
        int i6 = 0;
        int i7 = i2;
        for (int i8 = 0; i8 < i4; i8++) {
            j2 ^= m26370c(i7);
            i7 += 8;
        }
        while (i6 < (i5 << 3)) {
            j2 ^= (this.f21183a[i7] & 255) << i6;
            i6 += 8;
            i7++;
        }
        int i9 = (i2 & 7) << 3;
        return (j2 >>> (64 - i9)) | (j2 << i9);
    }

    /* renamed from: b */
    public final String m26381b(int i2) {
        String str;
        if (i2 < 0) {
            return null;
        }
        if (i2 == 0) {
            return "";
        }
        if (i2 > 2048) {
            str = new String(this.f21183a, this.f21184b, i2, StandardCharsets.UTF_8);
        } else {
            char[] cArr = this.f21185c;
            if (cArr == null) {
                if (i2 <= 256) {
                    this.f21185c = new char[256];
                } else {
                    this.f21185c = new char[2048];
                }
            } else if (cArr.length < i2) {
                this.f21185c = new char[2048];
            }
            char[] cArr2 = this.f21185c;
            byte[] bArr = this.f21183a;
            int i3 = this.f21184b;
            int i4 = i3 + i2;
            int i5 = 0;
            while (i3 < i4) {
                int i6 = i3 + 1;
                byte b2 = bArr[i3];
                if (b2 > 0) {
                    cArr2[i5] = (char) b2;
                    i3 = i6;
                    i5++;
                } else if (b2 < -32) {
                    cArr2[i5] = (char) (((b2 & 31) << 6) | (bArr[i6] & Utf8.REPLACEMENT_BYTE));
                    i3 = i6 + 1;
                    i5++;
                } else if (b2 < -16) {
                    int i7 = i6 + 1;
                    cArr2[i5] = (char) (((b2 & 15) << 12) | ((bArr[i6] & Utf8.REPLACEMENT_BYTE) << 6) | (bArr[i7] & Utf8.REPLACEMENT_BYTE));
                    i3 = i7 + 1;
                    i5++;
                } else {
                    int i8 = i6 + 1;
                    int i9 = i8 + 1;
                    int i10 = ((b2 & 7) << 18) | ((bArr[i6] & Utf8.REPLACEMENT_BYTE) << 12) | ((bArr[i8] & Utf8.REPLACEMENT_BYTE) << 6) | (bArr[i9] & Utf8.REPLACEMENT_BYTE);
                    int i11 = i5 + 1;
                    cArr2[i5] = (char) ((i10 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                    i5 = i11 + 1;
                    cArr2[i11] = (char) ((i10 & 1023) + Utf8.LOG_SURROGATE_HEADER);
                    i3 = i9 + 1;
                }
            }
            if (i3 > i4) {
                throw new IllegalArgumentException("Invalid String");
            }
            str = new String(cArr2, 0, i5);
        }
        this.f21184b += i2;
        return str;
    }
}
