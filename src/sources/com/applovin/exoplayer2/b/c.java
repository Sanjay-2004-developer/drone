package com.applovin.exoplayer2.b;

import com.amazon.device.ads.DtbConstants;
import com.applovin.exoplayer2.v;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class c {
    private static final int[] jB = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, DtbConstants.DEFAULT_PLAYER_HEIGHT, 400, 400, 2048};

    public static final class a {
        public final int dL;
        public final int dM;
        public final int jA;
        public final int jC;
        public final int jz;

        private a(int i2, int i3, int i4, int i5, int i6) {
            this.jC = i2;
            this.dL = i3;
            this.dM = i4;
            this.jz = i5;
            this.jA = i6;
        }
    }

    public static com.applovin.exoplayer2.v c(com.applovin.exoplayer2.l.y yVar, String str, String str2, com.applovin.exoplayer2.d.e eVar) {
        yVar.fz(1);
        return new v.a().g(str).m("audio/ac4").N(2).O(((yVar.po() & 32) >> 5) == 1 ? 48000 : 44100).a(eVar).j(str2).bT();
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.applovin.exoplayer2.b.c.a d(com.applovin.exoplayer2.l.x r11) {
        /*
            r0 = 16
            int r1 = r11.bQ(r0)
            int r0 = r11.bQ(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L18
            r0 = 24
            int r0 = r11.bQ(r0)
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
            int r1 = r11.bQ(r0)
            r2 = 3
            if (r1 != r2) goto L2f
            int r4 = a(r11, r0)
            int r1 = r1 + r4
        L2f:
            r5 = r1
            r1 = 10
            int r1 = r11.bQ(r1)
            boolean r4 = r11.ik()
            if (r4 == 0) goto L45
            int r4 = r11.bQ(r2)
            if (r4 <= 0) goto L45
            r11.bR(r0)
        L45:
            boolean r4 = r11.ik()
            r6 = 48000(0xbb80, float:6.7262E-41)
            r7 = 44100(0xac44, float:6.1797E-41)
            if (r4 == 0) goto L55
            r9 = 48000(0xbb80, float:6.7262E-41)
            goto L58
        L55:
            r9 = 44100(0xac44, float:6.1797E-41)
        L58:
            int r11 = r11.bQ(r3)
            if (r9 != r7) goto L67
            r4 = 13
            if (r11 != r4) goto L67
            int[] r0 = com.applovin.exoplayer2.b.c.jB
            r11 = r0[r11]
            goto L97
        L67:
            if (r9 != r6) goto L96
            int[] r4 = com.applovin.exoplayer2.b.c.jB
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
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.b.c.d(com.applovin.exoplayer2.l.x):com.applovin.exoplayer2.b.c$a");
    }

    public static int b(byte[] bArr, int i2) {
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

    public static int c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int position = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(position);
        return d(new com.applovin.exoplayer2.l.x(bArr)).jA;
    }

    public static void a(int i2, com.applovin.exoplayer2.l.y yVar) {
        yVar.U(7);
        byte[] hO = yVar.hO();
        hO[0] = -84;
        hO[1] = 64;
        hO[2] = -1;
        hO[3] = -1;
        hO[4] = (byte) ((i2 >> 16) & 255);
        hO[5] = (byte) ((i2 >> 8) & 255);
        hO[6] = (byte) (i2 & 255);
    }

    private static int a(com.applovin.exoplayer2.l.x xVar, int i2) {
        int i3 = 0;
        while (true) {
            int bQ = i3 + xVar.bQ(i2);
            if (!xVar.ik()) {
                return bQ;
            }
            i3 = (bQ + 1) << i2;
        }
    }
}
