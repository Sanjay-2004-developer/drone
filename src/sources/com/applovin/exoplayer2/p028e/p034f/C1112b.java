package com.applovin.exoplayer2.p028e.p034f;

import com.applovin.exoplayer2.p028e.C1193w;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1410r;

/* renamed from: com.applovin.exoplayer2.e.f.b */
/* loaded from: classes.dex */
final class C1112b implements InterfaceC1115e {

    /* renamed from: fH */
    private long f3017fH;

    /* renamed from: yO */
    private final long f3018yO;

    /* renamed from: yP */
    private final C1410r f3019yP;

    /* renamed from: yQ */
    private final C1410r f3020yQ;

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: hU */
    public boolean mo3829hU() {
        return true;
    }

    public C1112b(long j2, long j3, long j4) {
        this.f3017fH = j2;
        this.f3018yO = j4;
        C1410r c1410r = new C1410r();
        this.f3019yP = c1410r;
        C1410r c1410r2 = new C1410r();
        this.f3020yQ = c1410r2;
        c1410r.m6005bo(0L);
        c1410r2.m6005bo(j3);
    }

    @Override // com.applovin.exoplayer2.p028e.p034f.InterfaceC1115e
    /* renamed from: aq */
    public long mo4030aq(long j2) {
        return this.f3019yP.m6006fu(C1392ai.m5850a(this.f3020yQ, j2, true, true));
    }

    @Override // com.applovin.exoplayer2.p028e.p034f.InterfaceC1115e
    /* renamed from: iF */
    public long mo4031iF() {
        return this.f3018yO;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: dd */
    public long mo3828dd() {
        return this.f3017fH;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: ai */
    public InterfaceC1192v.a mo3827ai(long j2) {
        int m5850a = C1392ai.m5850a(this.f3019yP, j2, true, true);
        C1193w c1193w = new C1193w(this.f3019yP.m6006fu(m5850a), this.f3020yQ.m6006fu(m5850a));
        if (c1193w.f3738rJ == j2 || m5850a == this.f3019yP.size() - 1) {
            return new InterfaceC1192v.a(c1193w);
        }
        int i2 = m5850a + 1;
        return new InterfaceC1192v.a(c1193w, new C1193w(this.f3019yP.m6006fu(i2), this.f3020yQ.m6006fu(i2)));
    }

    /* renamed from: s */
    public void m4034s(long j2, long j3) {
        if (m4032ar(j2)) {
            return;
        }
        this.f3019yP.m6005bo(j2);
        this.f3020yQ.m6005bo(j3);
    }

    /* renamed from: ar */
    public boolean m4032ar(long j2) {
        C1410r c1410r = this.f3019yP;
        return j2 - c1410r.m6006fu(c1410r.size() - 1) < 100000;
    }

    /* renamed from: as */
    void m4033as(long j2) {
        this.f3017fH = j2;
    }
}
