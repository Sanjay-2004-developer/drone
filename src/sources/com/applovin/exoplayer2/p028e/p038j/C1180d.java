package com.applovin.exoplayer2.p028e.p038j;

import com.applovin.exoplayer2.p028e.C1193w;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p063l.C1392ai;

/* renamed from: com.applovin.exoplayer2.e.j.d */
/* loaded from: classes.dex */
final class C1180d implements InterfaceC1192v {

    /* renamed from: Gd */
    private final int f3699Gd;

    /* renamed from: Gt */
    private final C1178b f3700Gt;

    /* renamed from: Gu */
    private final long f3701Gu;

    /* renamed from: Gv */
    private final long f3702Gv;

    /* renamed from: fH */
    private final long f3703fH;

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: hU */
    public boolean mo3829hU() {
        return true;
    }

    public C1180d(C1178b c1178b, int i2, long j2, long j3) {
        this.f3700Gt = c1178b;
        this.f3699Gd = i2;
        this.f3701Gu = j2;
        long j4 = (j3 - j2) / c1178b.f3694Gq;
        this.f3702Gv = j4;
        this.f3703fH = m4466aJ(j4);
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: dd */
    public long mo3828dd() {
        return this.f3703fH;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: ai */
    public InterfaceC1192v.a mo3827ai(long j2) {
        long m5879b = C1392ai.m5879b((this.f3700Gt.f3692Go * j2) / (this.f3699Gd * 1000000), 0L, this.f3702Gv - 1);
        long j3 = this.f3701Gu + (this.f3700Gt.f3694Gq * m5879b);
        long m4466aJ = m4466aJ(m5879b);
        C1193w c1193w = new C1193w(m4466aJ, j3);
        if (m4466aJ >= j2 || m5879b == this.f3702Gv - 1) {
            return new InterfaceC1192v.a(c1193w);
        }
        long j4 = m5879b + 1;
        return new InterfaceC1192v.a(c1193w, new C1193w(m4466aJ(j4), this.f3701Gu + (this.f3700Gt.f3694Gq * j4)));
    }

    /* renamed from: aJ */
    private long m4466aJ(long j2) {
        return C1392ai.m5898e(j2 * this.f3699Gd, 1000000L, this.f3700Gt.f3692Go);
    }
}
