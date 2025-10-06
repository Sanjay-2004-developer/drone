package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1390ag;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.e.i.s */
/* loaded from: classes.dex */
public final class C1168s implements InterfaceC1173x {

    /* renamed from: dU */
    private C1468v f3608dU;

    /* renamed from: wl */
    private InterfaceC1194x f3609wl;

    /* renamed from: zS */
    private C1390ag f3610zS;

    public C1168s(String str) {
        this.f3608dU = new C1468v.a().m6711m(str).m6702bT();
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1173x
    /* renamed from: a */
    public void mo4302a(C1390ag c1390ag, InterfaceC1176j interfaceC1176j, InterfaceC1148ad.d dVar) {
        this.f3610zS = c1390ag;
        dVar.m4311jy();
        InterfaceC1194x mo3931y = interfaceC1176j.mo3931y(dVar.m4312jz(), 5);
        this.f3609wl = mo3931y;
        mo3931y.mo4061j(this.f3608dU);
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1173x
    /* renamed from: K */
    public void mo4301K(C1417y c1417y) {
        m4422io();
        long m5836pT = this.f3610zS.m5836pT();
        long m5837pU = this.f3610zS.m5837pU();
        if (m5836pT == C7963C.TIME_UNSET || m5837pU == C7963C.TIME_UNSET) {
            return;
        }
        if (m5837pU != this.f3608dU.f5512dD) {
            C1468v m6702bT = this.f3608dU.m6649bR().m6712p(m5837pU).m6702bT();
            this.f3608dU = m6702bT;
            this.f3609wl.mo4061j(m6702bT);
        }
        int m6093pj = c1417y.m6093pj();
        this.f3609wl.mo4060c(c1417y, m6093pj);
        this.f3609wl.mo4058a(m5836pT, 1, m6093pj, 0, null);
    }

    /* renamed from: io */
    private void m4422io() {
        C1383a.m5792N(this.f3610zS);
        C1392ai.m5848R(this.f3609wl);
    }
}
