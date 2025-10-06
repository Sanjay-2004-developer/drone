package com.applovin.exoplayer2.p023b;

import com.amazon.device.ads.DtbConstants;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p027d.C1068e;
import com.applovin.exoplayer2.p063l.C1416x;
import com.applovin.exoplayer2.p063l.C1417y;
import java.nio.ByteBuffer;

/* renamed from: com.applovin.exoplayer2.b.c */
/* loaded from: classes.dex */
public final class C0912c {

    /* renamed from: jB */
    private static final int[] f1963jB = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, DtbConstants.DEFAULT_PLAYER_HEIGHT, 400, 400, 2048};

    /* renamed from: com.applovin.exoplayer2.b.c$a */
    public static final class a {

        /* renamed from: dL */
        public final int f1964dL;

        /* renamed from: dM */
        public final int f1965dM;

        /* renamed from: jA */
        public final int f1966jA;

        /* renamed from: jC */
        public final int f1967jC;

        /* renamed from: jz */
        public final int f1968jz;

        private a(int i2, int i3, int i4, int i5, int i6) {
            this.f1967jC = i2;
            this.f1964dL = i3;
            this.f1965dM = i4;
            this.f1968jz = i5;
            this.f1966jA = i6;
        }
    }

    /* renamed from: c */
    public static C1468v m2906c(C1417y c1417y, String str, String str2, C1068e c1068e) {
        c1417y.m6078fz(1);
        return new C1468v.a().m6706g(str).m6711m("audio/ac4").m6691N(2).m6692O(((c1417y.m6098po() & 32) >> 5) == 1 ? 48000 : 44100).m6698a(c1068e).m6708j(str2).m6702bT();
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0084, code lost:
    
        if (r11 != 11) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0089, code lost:
    
        if (r11 != 11) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008e, code lost:
    
        if (r11 != 8) goto L46;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.applovin.exoplayer2.p023b.C0912c.a m2907d(com.applovin.exoplayer2.p063l.C1416x r11) {
        /*
            r0 = 16
            int r1 = r11.m6054bQ(r0)
            int r0 = r11.m6054bQ(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L18
            r0 = 24
            int r0 = r11.m6054bQ(r0)
            r2 = 7
            goto L19
        L18:
            r2 = 4
        L19:
            int r0 = r0 + r2
            r2 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r2) goto L21
            int r0 = r0 + 2
        L21:
            r8 = r0
            r0 = 2
            int r1 = r11.m6054bQ(r0)
            r2 = 3
            if (r1 != r2) goto L2f
            int r4 = m2902a(r11, r0)
            int r1 = r1 + r4
        L2f:
            r5 = r1
            r1 = 10
            int r1 = r11.m6054bQ(r1)
            boolean r4 = r11.m6059ik()
            if (r4 == 0) goto L45
            int r4 = r11.m6054bQ(r2)
            if (r4 <= 0) goto L45
            r11.m6055bR(r0)
        L45:
            boolean r4 = r11.m6059ik()
            r6 = 48000(0xbb80, float:6.7262E-41)
            r7 = 44100(0xac44, float:6.1797E-41)
            if (r4 == 0) goto L55
            r9 = 48000(0xbb80, float:6.7262E-41)
            goto L58
        L55:
            r9 = 44100(0xac44, float:6.1797E-41)
        L58:
            int r11 = r11.m6054bQ(r3)
            if (r9 != r7) goto L67
            r4 = 13
            if (r11 != r4) goto L67
            int[] r0 = com.applovin.exoplayer2.p023b.C0912c.f1963jB
            r11 = r0[r11]
            goto L97
        L67:
            if (r9 != r6) goto L96
            int[] r4 = com.applovin.exoplayer2.p023b.C0912c.f1963jB
            int r6 = r4.length
            if (r11 >= r6) goto L96
            r4 = r4[r11]
            int r1 = r1 % 5
            r6 = 8
            r7 = 1
            if (r1 == r7) goto L8c
            r7 = 11
            if (r1 == r0) goto L87
            if (r1 == r2) goto L8c
            if (r1 == r3) goto L80
            goto L91
        L80:
            if (r11 == r2) goto L93
            if (r11 == r6) goto L93
            if (r11 != r7) goto L91
            goto L93
        L87:
            if (r11 == r6) goto L93
            if (r11 != r7) goto L91
            goto L93
        L8c:
            if (r11 == r2) goto L93
            if (r11 != r6) goto L91
            goto L93
        L91:
            r11 = r4
            goto L97
        L93:
            int r4 = r4 + 1
            goto L91
        L96:
            r11 = 0
        L97:
            com.applovin.exoplayer2.b.c$a r0 = new com.applovin.exoplayer2.b.c$a
            r6 = 2
            r10 = 0
            r4 = r0
            r7 = r9
            r9 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p023b.C0912c.m2907d(com.applovin.exoplayer2.l.x):com.applovin.exoplayer2.b.c$a");
    }

    /* renamed from: b */
    public static int m2904b(byte[] bArr, int i2) {
        int i3 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i4 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i4 == 65535) {
            i4 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i3 = 4;
        }
        if (i2 == 44097) {
            i3 += 2;
        }
        return i4 + i3;
    }

    /* renamed from: c */
    public static int m2905c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int position = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(position);
        return m2907d(new C1416x(bArr)).f1966jA;
    }

    /* renamed from: a */
    public static void m2903a(int i2, C1417y c1417y) {
        c1417y.m6069U(7);
        byte[] m6079hO = c1417y.m6079hO();
        m6079hO[0] = -84;
        m6079hO[1] = 64;
        m6079hO[2] = -1;
        m6079hO[3] = -1;
        m6079hO[4] = (byte) ((i2 >> 16) & 255);
        m6079hO[5] = (byte) ((i2 >> 8) & 255);
        m6079hO[6] = (byte) (i2 & 255);
    }

    /* renamed from: a */
    private static int m2902a(C1416x c1416x, int i2) {
        int i3 = 0;
        while (true) {
            int m6054bQ = i3 + c1416x.m6054bQ(i2);
            if (!c1416x.m6059ik()) {
                return m6054bQ;
            }
            i3 = (m6054bQ + 1) << i2;
        }
    }
}
