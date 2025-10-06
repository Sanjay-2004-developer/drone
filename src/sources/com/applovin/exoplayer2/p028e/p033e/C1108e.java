package com.applovin.exoplayer2.p028e.p033e;

import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p063l.C1417y;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.e.e.e */
/* loaded from: classes.dex */
final class C1108e {

    /* renamed from: uO */
    private final C1417y f2997uO = new C1417y(8);

    /* renamed from: yM */
    private int f2998yM;

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0098, code lost:
    
        return false;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m4023a(com.applovin.exoplayer2.p028e.InterfaceC1143i r15) throws java.io.IOException {
        /*
            r14 = this;
            long r0 = r15.mo3927if()
            r2 = -1
            r4 = 1024(0x400, double:5.06E-321)
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L12
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 <= 0) goto L11
            goto L12
        L11:
            r4 = r0
        L12:
            int r2 = (int) r4
            com.applovin.exoplayer2.l.y r3 = r14.f2997uO
            byte[] r3 = r3.m6079hO()
            r4 = 0
            r5 = 4
            r15.mo3951c(r3, r4, r5)
            com.applovin.exoplayer2.l.y r3 = r14.f2997uO
            long r7 = r3.m6105pv()
            r14.f2998yM = r5
        L26:
            r9 = 440786851(0x1a45dfa3, double:2.1777764E-315)
            r3 = 1
            int r5 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r5 == 0) goto L52
            int r5 = r14.f2998yM
            int r5 = r5 + r3
            r14.f2998yM = r5
            if (r5 != r2) goto L36
            return r4
        L36:
            com.applovin.exoplayer2.l.y r5 = r14.f2997uO
            byte[] r5 = r5.m6079hO()
            r15.mo3951c(r5, r4, r3)
            r3 = 8
            long r7 = r7 << r3
            r9 = -256(0xffffffffffffff00, double:NaN)
            long r7 = r7 & r9
            com.applovin.exoplayer2.l.y r3 = r14.f2997uO
            byte[] r3 = r3.m6079hO()
            r3 = r3[r4]
            r3 = r3 & 255(0xff, float:3.57E-43)
            long r9 = (long) r3
            long r7 = r7 | r9
            goto L26
        L52:
            long r7 = r14.m4022B(r15)
            int r2 = r14.f2998yM
            long r9 = (long) r2
            r11 = -9223372036854775808
            int r2 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r2 == 0) goto L9f
            if (r6 == 0) goto L68
            long r5 = r9 + r7
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 < 0) goto L68
            goto L9f
        L68:
            int r0 = r14.f2998yM
            long r1 = (long) r0
            long r5 = r9 + r7
            int r13 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r13 >= 0) goto L99
            long r0 = r14.m4022B(r15)
            int r2 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r2 != 0) goto L7a
            return r4
        L7a:
            long r0 = r14.m4022B(r15)
            r5 = 0
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 < 0) goto L98
            r5 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r13 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r13 <= 0) goto L8c
            goto L98
        L8c:
            if (r2 == 0) goto L68
            int r1 = (int) r0
            r15.mo3950bI(r1)
            int r0 = r14.f2998yM
            int r0 = r0 + r1
            r14.f2998yM = r0
            goto L68
        L98:
            return r4
        L99:
            long r0 = (long) r0
            int r15 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r15 != 0) goto L9f
            r4 = 1
        L9f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p028e.p033e.C1108e.m4023a(com.applovin.exoplayer2.e.i):boolean");
    }

    /* renamed from: B */
    private long m4022B(InterfaceC1143i interfaceC1143i) throws IOException {
        int i2 = 0;
        interfaceC1143i.mo3951c(this.f2997uO.m6079hO(), 0, 1);
        int i3 = this.f2997uO.m6079hO()[0] & 255;
        if (i3 == 0) {
            return Long.MIN_VALUE;
        }
        int i4 = 128;
        int i5 = 0;
        while ((i3 & i4) == 0) {
            i4 >>= 1;
            i5++;
        }
        int i6 = i3 & (~i4);
        interfaceC1143i.mo3951c(this.f2997uO.m6079hO(), 1, i5);
        while (i2 < i5) {
            i2++;
            i6 = (this.f2997uO.m6079hO()[i2] & 255) + (i6 << 8);
        }
        this.f2998yM += i5 + 1;
        return i6;
    }
}
