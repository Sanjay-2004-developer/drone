package com.applovin.exoplayer2.p028e;

import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.e.d */
/* loaded from: classes.dex */
public class C1097d implements InterfaceC1192v {

    /* renamed from: dv */
    private final int f2834dv;

    /* renamed from: fH */
    private final long f2835fH;

    /* renamed from: jz */
    private final int f2836jz;

    /* renamed from: tV */
    private final long f2837tV;

    /* renamed from: tW */
    private final long f2838tW;

    /* renamed from: tX */
    private final long f2839tX;

    /* renamed from: tY */
    private final boolean f2840tY;

    public C1097d(long j2, long j3, int i2, int i3, boolean z) {
        this.f2837tV = j2;
        this.f2838tW = j3;
        this.f2836jz = i3 == -1 ? 1 : i3;
        this.f2834dv = i2;
        this.f2840tY = z;
        if (j2 == -1) {
            this.f2839tX = -1L;
            this.f2835fH = C7963C.TIME_UNSET;
        } else {
            this.f2839tX = j2 - j3;
            this.f2835fH = m3911a(j2, j3, i2);
        }
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: hU */
    public boolean mo3829hU() {
        return this.f2839tX != -1 || this.f2840tY;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: ai */
    public InterfaceC1192v.a mo3827ai(long j2) {
        if (this.f2839tX == -1 && !this.f2840tY) {
            return new InterfaceC1192v.a(new C1193w(0L, this.f2838tW));
        }
        long m3912am = m3912am(j2);
        long m3913al = m3913al(m3912am);
        C1193w c1193w = new C1193w(m3913al, m3912am);
        if (this.f2839tX != -1 && m3913al < j2) {
            int i2 = this.f2836jz;
            if (i2 + m3912am < this.f2837tV) {
                long j3 = m3912am + i2;
                return new InterfaceC1192v.a(c1193w, new C1193w(m3913al(j3), j3));
            }
        }
        return new InterfaceC1192v.a(c1193w);
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: dd */
    public long mo3828dd() {
        return this.f2835fH;
    }

    /* renamed from: al */
    public long m3913al(long j2) {
        return m3911a(j2, this.f2838tW, this.f2834dv);
    }

    /* renamed from: a */
    private static long m3911a(long j2, long j3, int i2) {
        return ((Math.max(0L, j2 - j3) * 8) * 1000000) / i2;
    }

    /* renamed from: am */
    private long m3912am(long j2) {
        int i2 = this.f2836jz;
        long j3 = (((j2 * this.f2834dv) / 8000000) / i2) * i2;
        long j4 = this.f2839tX;
        if (j4 != -1) {
            j3 = Math.min(j3, j4 - i2);
        }
        return this.f2838tW + Math.max(j3, 0L);
    }
}
