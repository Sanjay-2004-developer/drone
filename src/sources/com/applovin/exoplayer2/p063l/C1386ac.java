package com.applovin.exoplayer2.p063l;

import com.applovin.exoplayer2.C0895am;
import com.applovin.exoplayer2.C1253h;

/* renamed from: com.applovin.exoplayer2.l.ac */
/* loaded from: classes.dex */
public final class C1386ac implements InterfaceC1411s {

    /* renamed from: GL */
    private boolean f5079GL;
    private long acM;
    private long acN;

    /* renamed from: bR */
    private final InterfaceC1396d f5080bR;

    /* renamed from: gy */
    private C0895am f5081gy = C0895am.f1801gC;

    public C1386ac(InterfaceC1396d interfaceC1396d) {
        this.f5080bR = interfaceC1396d;
    }

    public void start() {
        if (this.f5079GL) {
            return;
        }
        this.acN = this.f5080bR.mo5803oK();
        this.f5079GL = true;
    }

    /* renamed from: W */
    public void m5800W() {
        if (this.f5079GL) {
            m5801d(mo3128au());
            this.f5079GL = false;
        }
    }

    /* renamed from: d */
    public void m5801d(long j2) {
        this.acM = j2;
        if (this.f5079GL) {
            this.acN = this.f5080bR.mo5803oK();
        }
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1411s
    /* renamed from: au */
    public long mo3128au() {
        long m2670x;
        long j2 = this.acM;
        if (!this.f5079GL) {
            return j2;
        }
        long mo5803oK = this.f5080bR.mo5803oK() - this.acN;
        if (this.f5081gy.f1802gD == 1.0f) {
            m2670x = C1253h.m4880g(mo5803oK);
        } else {
            m2670x = this.f5081gy.m2670x(mo5803oK);
        }
        return j2 + m2670x;
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1411s
    /* renamed from: a */
    public void mo3119a(C0895am c0895am) {
        if (this.f5079GL) {
            m5801d(mo3128au());
        }
        this.f5081gy = c0895am;
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1411s
    /* renamed from: av */
    public C0895am mo3129av() {
        return this.f5081gy;
    }
}
