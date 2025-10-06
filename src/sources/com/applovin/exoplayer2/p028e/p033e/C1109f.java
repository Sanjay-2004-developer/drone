package com.applovin.exoplayer2.p028e.p033e;

import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.e.e.f */
/* loaded from: classes.dex */
final class C1109f {

    /* renamed from: yN */
    private static final long[] f2999yN = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: Z */
    private int f3000Z;

    /* renamed from: fR */
    private int f3001fR;

    /* renamed from: vw */
    private final byte[] f3002vw = new byte[8];

    /* renamed from: Y */
    public void m4026Y() {
        this.f3000Z = 0;
        this.f3001fR = 0;
    }

    /* renamed from: a */
    public long m4027a(InterfaceC1143i interfaceC1143i, boolean z, boolean z2, int i2) throws IOException {
        if (this.f3000Z == 0) {
            if (!interfaceC1143i.mo3945a(this.f3002vw, 0, 1, z)) {
                return -1L;
            }
            int m4025cd = m4025cd(this.f3002vw[0] & 255);
            this.f3001fR = m4025cd;
            if (m4025cd == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f3000Z = 1;
        }
        int i3 = this.f3001fR;
        if (i3 > i2) {
            this.f3000Z = 0;
            return -2L;
        }
        if (i3 != 1) {
            interfaceC1143i.mo3944a(this.f3002vw, 1, i3 - 1);
        }
        this.f3000Z = 0;
        return m4024b(this.f3002vw, this.f3001fR, z2);
    }

    /* renamed from: iE */
    public int m4028iE() {
        return this.f3001fR;
    }

    /* renamed from: cd */
    public static int m4025cd(int i2) {
        int i3 = 0;
        while (true) {
            long[] jArr = f2999yN;
            if (i3 >= jArr.length) {
                return -1;
            }
            if ((jArr[i3] & i2) != 0) {
                return i3 + 1;
            }
            i3++;
        }
    }

    /* renamed from: b */
    public static long m4024b(byte[] bArr, int i2, boolean z) {
        long j2 = bArr[0] & 255;
        if (z) {
            j2 &= ~f2999yN[i2 - 1];
        }
        for (int i3 = 1; i3 < i2; i3++) {
            j2 = (j2 << 8) | (bArr[i3] & 255);
        }
        return j2;
    }
}
