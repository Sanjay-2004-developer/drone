package com.applovin.exoplayer2.p063l;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.l.v */
/* loaded from: classes.dex */
public final class C1414v {
    public static final byte[] abK = {0, 0, 0, 1};
    public static final float[] acq = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object acr = new Object();
    private static int[] acs = new int[10];

    /* renamed from: com.applovin.exoplayer2.l.v$b */
    public static final class b {
        public final boolean acA;
        public final int acB;
        public final int acC;
        public final int acD;
        public final boolean acE;
        public final int act;
        public final int acv;
        public final int acw;
        public final int acx;
        public final float acy;
        public final boolean acz;

        /* renamed from: dE */
        public final int f5101dE;
        public final int height;

        public b(int i2, int i3, int i4, int i5, int i6, int i7, float f2, boolean z, boolean z2, int i8, int i9, int i10, boolean z3) {
            this.acv = i2;
            this.acw = i3;
            this.acx = i4;
            this.act = i5;
            this.f5101dE = i6;
            this.height = i7;
            this.acy = f2;
            this.acz = z;
            this.acA = z2;
            this.acB = i8;
            this.acC = i9;
            this.acD = i10;
            this.acE = z3;
        }
    }

    /* renamed from: com.applovin.exoplayer2.l.v$a */
    public static final class a {

        /* renamed from: DY */
        public final int f5100DY;
        public final int act;
        public final boolean acu;

        public a(int i2, int i3, boolean z) {
            this.f5100DY = i2;
            this.act = i3;
            this.acu = z;
        }
    }

    /* renamed from: i */
    public static int m6031i(byte[] bArr, int i2) {
        int i3;
        synchronized (acr) {
            int i4 = 0;
            int i5 = 0;
            while (i4 < i2) {
                try {
                    i4 = m6037p(bArr, i4, i2);
                    if (i4 < i2) {
                        int[] iArr = acs;
                        if (iArr.length <= i5) {
                            acs = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        acs[i5] = i4;
                        i4 += 3;
                        i5++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i3 = i2 - i5;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i5; i8++) {
                int i9 = acs[i8] - i7;
                System.arraycopy(bArr, i7, bArr, i6, i9);
                int i10 = i6 + i9;
                int i11 = i10 + 1;
                bArr[i10] = 0;
                i6 = i11 + 1;
                bArr[i11] = 0;
                i7 += i9 + 3;
            }
            System.arraycopy(bArr, i7, bArr, i6, i3 - i6);
        }
        return i3;
    }

    /* renamed from: m */
    public static void m6034m(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = i2 + 1;
            if (i4 < position) {
                int i5 = byteBuffer.get(i2) & 255;
                if (i3 == 3) {
                    if (i5 == 1 && (byteBuffer.get(i4) & 31) == 7) {
                        ByteBuffer duplicate = byteBuffer.duplicate();
                        duplicate.position(i2 - 3);
                        duplicate.limit(position);
                        byteBuffer.position(0);
                        byteBuffer.put(duplicate);
                        return;
                    }
                } else if (i5 == 0) {
                    i3++;
                }
                if (i5 != 0) {
                    i3 = 0;
                }
                i2 = i4;
            } else {
                byteBuffer.clear();
                return;
            }
        }
    }

    /* renamed from: a */
    public static boolean m6029a(String str, byte b2) {
        if (MimeTypes.VIDEO_H264.equals(str) && (b2 & 31) == 6) {
            return true;
        }
        return MimeTypes.VIDEO_H265.equals(str) && ((b2 & 126) >> 1) == 39;
    }

    /* renamed from: j */
    public static int m6032j(byte[] bArr, int i2) {
        return bArr[i2 + 3] & 31;
    }

    /* renamed from: k */
    public static int m6033k(byte[] bArr, int i2) {
        return (bArr[i2 + 3] & 126) >> 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0154  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.applovin.exoplayer2.p063l.C1414v.b m6035n(byte[] r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p063l.C1414v.m6035n(byte[], int, int):com.applovin.exoplayer2.l.v$b");
    }

    /* renamed from: o */
    public static a m6036o(byte[] bArr, int i2, int i3) {
        C1418z c1418z = new C1418z(bArr, i2, i3);
        c1418z.m6115bR(8);
        int m6119pM = c1418z.m6119pM();
        int m6119pM2 = c1418z.m6119pM();
        c1418z.m6121ph();
        return new a(m6119pM, m6119pM2, c1418z.m6117ik());
    }

    /* renamed from: a */
    public static int m6027a(byte[] bArr, int i2, int i3, boolean[] zArr) {
        int i4 = i3 - i2;
        C1383a.checkState(i4 >= 0);
        if (i4 == 0) {
            return i3;
        }
        if (zArr[0]) {
            m6030b(zArr);
            return i2 - 3;
        }
        if (i4 > 1 && zArr[1] && bArr[i2] == 1) {
            m6030b(zArr);
            return i2 - 2;
        }
        if (i4 > 2 && zArr[2] && bArr[i2] == 0 && bArr[i2 + 1] == 1) {
            m6030b(zArr);
            return i2 - 1;
        }
        int i5 = i3 - 1;
        int i6 = i2 + 2;
        while (i6 < i5) {
            byte b2 = bArr[i6];
            if ((b2 & 254) == 0) {
                int i7 = i6 - 2;
                if (bArr[i7] == 0 && bArr[i6 - 1] == 0 && b2 == 1) {
                    m6030b(zArr);
                    return i7;
                }
                i6 -= 2;
            }
            i6 += 3;
        }
        zArr[0] = i4 <= 2 ? !(i4 != 2 ? !(zArr[1] && bArr[i5] == 1) : !(zArr[2] && bArr[i3 + (-2)] == 0 && bArr[i5] == 1)) : bArr[i3 + (-3)] == 0 && bArr[i3 + (-2)] == 0 && bArr[i5] == 1;
        zArr[1] = i4 <= 1 ? zArr[2] && bArr[i5] == 0 : bArr[i3 + (-2)] == 0 && bArr[i5] == 0;
        zArr[2] = bArr[i5] == 0;
        return i3;
    }

    /* renamed from: b */
    public static void m6030b(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* renamed from: p */
    private static int m6037p(byte[] bArr, int i2, int i3) {
        while (i2 < i3 - 2) {
            if (bArr[i2] == 0 && bArr[i2 + 1] == 0 && bArr[i2 + 2] == 3) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    /* renamed from: a */
    private static void m6028a(C1418z c1418z, int i2) {
        int i3 = 8;
        int i4 = 8;
        for (int i5 = 0; i5 < i2; i5++) {
            if (i3 != 0) {
                i3 = ((c1418z.m6120pN() + i4) + 256) % 256;
            }
            if (i3 != 0) {
                i4 = i3;
            }
        }
    }
}
