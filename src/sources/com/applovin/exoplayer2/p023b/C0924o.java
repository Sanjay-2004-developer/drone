package com.applovin.exoplayer2.p023b;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p027d.C1068e;
import com.applovin.exoplayer2.p063l.C1416x;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.b.o */
/* loaded from: classes.dex */
public final class C0924o {

    /* renamed from: mk */
    private static final int[] f2135mk = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* renamed from: ml */
    private static final int[] f2136ml = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* renamed from: mm */
    private static final int[] f2137mm = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* renamed from: aF */
    public static boolean m3097aF(int i2) {
        return i2 == 2147385345 || i2 == -25230976 || i2 == 536864768 || i2 == -14745368;
    }

    /* renamed from: a */
    public static C1468v m3096a(byte[] bArr, String str, String str2, C1068e c1068e) {
        C1416x m3101g = m3101g(bArr);
        m3101g.m6055bR(60);
        int i2 = f2135mk[m3101g.m6054bQ(6)];
        int i3 = f2136ml[m3101g.m6054bQ(4)];
        int m6054bQ = m3101g.m6054bQ(5);
        int[] iArr = f2137mm;
        int i4 = m6054bQ >= iArr.length ? -1 : (iArr[m6054bQ] * 1000) / 2;
        m3101g.m6055bR(10);
        return new C1468v.a().m6706g(str).m6711m(MimeTypes.AUDIO_DTS).m6684G(i4).m6691N(i2 + (m3101g.m6054bQ(2) > 0 ? 1 : 0)).m6692O(i3).m6698a(c1068e).m6708j(str2).m6702bT();
    }

    /* renamed from: e */
    public static int m3099e(byte[] bArr) {
        int i2;
        byte b2;
        int i3;
        byte b3;
        byte b4 = bArr[0];
        if (b4 != -2) {
            if (b4 == -1) {
                i2 = (bArr[4] & 7) << 4;
                b3 = bArr[7];
            } else if (b4 == 31) {
                i2 = (bArr[5] & 7) << 4;
                b3 = bArr[6];
            } else {
                i2 = (bArr[4] & 1) << 6;
                b2 = bArr[5];
            }
            i3 = b3 & 60;
            return (((i3 >> 2) | i2) + 1) * 32;
        }
        i2 = (bArr[5] & 1) << 6;
        b2 = bArr[4];
        i3 = b2 & 252;
        return (((i3 >> 2) | i2) + 1) * 32;
    }

    /* renamed from: e */
    public static int m3098e(ByteBuffer byteBuffer) {
        int i2;
        byte b2;
        int i3;
        byte b3;
        int position = byteBuffer.position();
        byte b4 = byteBuffer.get(position);
        if (b4 != -2) {
            if (b4 == -1) {
                i2 = (byteBuffer.get(position + 4) & 7) << 4;
                b3 = byteBuffer.get(position + 7);
            } else if (b4 == 31) {
                i2 = (byteBuffer.get(position + 5) & 7) << 4;
                b3 = byteBuffer.get(position + 6);
            } else {
                i2 = (byteBuffer.get(position + 4) & 1) << 6;
                b2 = byteBuffer.get(position + 5);
            }
            i3 = b3 & 60;
            return (((i3 >> 2) | i2) + 1) * 32;
        }
        i2 = (byteBuffer.get(position + 5) & 1) << 6;
        b2 = byteBuffer.get(position + 4);
        i3 = b2 & 252;
        return (((i3 >> 2) | i2) + 1) * 32;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m3100f(byte[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            r2 = -2
            r3 = 6
            r4 = 7
            r5 = 1
            r6 = 4
            if (r1 == r2) goto L4a
            r2 = -1
            if (r1 == r2) goto L32
            r2 = 31
            if (r1 == r2) goto L21
            r1 = 5
            r1 = r7[r1]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r3]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r4]
            goto L58
        L21:
            r0 = r7[r3]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r4]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 8
            r7 = r7[r1]
            goto L42
        L32:
            r0 = r7[r4]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r3]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 9
            r7 = r7[r1]
        L42:
            r7 = r7 & 60
            int r7 = r7 >> 2
            r7 = r7 | r0
            int r7 = r7 + r5
            r0 = 1
            goto L5d
        L4a:
            r1 = r7[r6]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r4]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r3]
        L58:
            r7 = r7 & 240(0xf0, float:3.36E-43)
            int r7 = r7 >> r6
            r7 = r7 | r1
            int r7 = r7 + r5
        L5d:
            if (r0 == 0) goto L63
            int r7 = r7 * 16
            int r7 = r7 / 14
        L63:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p023b.C0924o.m3100f(byte[]):int");
    }

    /* renamed from: g */
    private static C1416x m3101g(byte[] bArr) {
        if (bArr[0] == Byte.MAX_VALUE) {
            return new C1416x(bArr);
        }
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        if (m3102h(copyOf)) {
            for (int i2 = 0; i2 < copyOf.length - 1; i2 += 2) {
                byte b2 = copyOf[i2];
                int i3 = i2 + 1;
                copyOf[i2] = copyOf[i3];
                copyOf[i3] = b2;
            }
        }
        C1416x c1416x = new C1416x(copyOf);
        if (copyOf[0] == 31) {
            C1416x c1416x2 = new C1416x(copyOf);
            while (c1416x2.m6062pf() >= 16) {
                c1416x2.m6055bR(2);
                c1416x.m6051K(c1416x2.m6054bQ(14), 14);
            }
        }
        c1416x.m6050I(copyOf);
        return c1416x;
    }

    /* renamed from: h */
    private static boolean m3102h(byte[] bArr) {
        byte b2 = bArr[0];
        return b2 == -2 || b2 == -1;
    }
}
