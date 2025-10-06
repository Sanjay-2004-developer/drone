package com.applovin.exoplayer2.p028e;

import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;

/* renamed from: com.applovin.exoplayer2.e.t */
/* loaded from: classes.dex */
public final class C1190t implements InterfaceC1192v {

    /* renamed from: fH */
    private final long f3728fH;

    /* renamed from: iM */
    private final boolean f3729iM;

    /* renamed from: tU */
    private final long[] f3730tU;

    /* renamed from: uP */
    private final long[] f3731uP;

    public C1190t(long[] jArr, long[] jArr2, long j2) {
        C1383a.checkArgument(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z = length > 0;
        this.f3729iM = z;
        if (z && jArr2[0] > 0) {
            int i2 = length + 1;
            long[] jArr3 = new long[i2];
            this.f3731uP = jArr3;
            long[] jArr4 = new long[i2];
            this.f3730tU = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        } else {
            this.f3731uP = jArr;
            this.f3730tU = jArr2;
        }
        this.f3728fH = j2;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: hU */
    public boolean mo3829hU() {
        return this.f3729iM;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: dd */
    public long mo3828dd() {
        return this.f3728fH;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: ai */
    public InterfaceC1192v.a mo3827ai(long j2) {
        if (!this.f3729iM) {
            return new InterfaceC1192v.a(C1193w.f3737uT);
        }
        int m5853a = C1392ai.m5853a(this.f3730tU, j2, true, true);
        C1193w c1193w = new C1193w(this.f3730tU[m5853a], this.f3731uP[m5853a]);
        if (c1193w.f3738rJ == j2 || m5853a == this.f3730tU.length - 1) {
            return new InterfaceC1192v.a(c1193w);
        }
        int i2 = m5853a + 1;
        return new InterfaceC1192v.a(c1193w, new C1193w(this.f3730tU[i2], this.f3731uP[i2]));
    }
}
