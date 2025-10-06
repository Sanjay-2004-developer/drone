package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* renamed from: com.applovin.exoplayer2.e.i.o */
/* loaded from: classes.dex */
public final class C1164o implements InterfaceC1159j {

    /* renamed from: Ai */
    private int f3564Ai;

    /* renamed from: CY */
    private boolean f3565CY;

    /* renamed from: wl */
    private InterfaceC1194x f3568wl;

    /* renamed from: xI */
    private int f3569xI;

    /* renamed from: Et */
    private final C1417y f3567Et = new C1417y(10);

    /* renamed from: Da */
    private long f3566Da = C7963C.TIME_UNSET;

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jb */
    public void mo4325jb() {
        this.f3565CY = false;
        this.f3566Da = C7963C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: a */
    public void mo4323a(InterfaceC1176j interfaceC1176j, InterfaceC1148ad.d dVar) {
        dVar.m4311jy();
        InterfaceC1194x mo3931y = interfaceC1176j.mo3931y(dVar.m4312jz(), 5);
        this.f3568wl = mo3931y;
        mo3931y.mo4061j(new C1468v.a().m6706g(dVar.m4310jA()).m6711m(MimeTypes.APPLICATION_ID3).m6702bT());
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: e */
    public void mo4324e(long j2, int i2) {
        if ((i2 & 4) == 0) {
            return;
        }
        this.f3565CY = true;
        if (j2 != C7963C.TIME_UNSET) {
            this.f3566Da = j2;
        }
        this.f3564Ai = 0;
        this.f3569xI = 0;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: K */
    public void mo4322K(C1417y c1417y) {
        C1383a.m5792N(this.f3568wl);
        if (this.f3565CY) {
            int m6093pj = c1417y.m6093pj();
            int i2 = this.f3569xI;
            if (i2 < 10) {
                int min = Math.min(m6093pj, 10 - i2);
                System.arraycopy(c1417y.m6079hO(), c1417y.m6080il(), this.f3567Et.m6079hO(), this.f3569xI, min);
                if (this.f3569xI + min == 10) {
                    this.f3567Et.m6077fx(0);
                    if (73 != this.f3567Et.m6098po() || 68 != this.f3567Et.m6098po() || 51 != this.f3567Et.m6098po()) {
                        C1409q.m6001h("Id3Reader", "Discarding invalid ID3 tag");
                        this.f3565CY = false;
                        return;
                    } else {
                        this.f3567Et.m6078fz(3);
                        this.f3564Ai = this.f3567Et.m6084pC() + 10;
                    }
                }
            }
            int min2 = Math.min(m6093pj, this.f3564Ai - this.f3569xI);
            this.f3568wl.mo4060c(c1417y, min2);
            this.f3569xI += min2;
        }
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jc */
    public void mo4326jc() {
        int i2;
        C1383a.m5792N(this.f3568wl);
        if (this.f3565CY && (i2 = this.f3564Ai) != 0 && this.f3569xI == i2) {
            long j2 = this.f3566Da;
            if (j2 != C7963C.TIME_UNSET) {
                this.f3568wl.mo4058a(j2, 1, i2, 0, null);
            }
            this.f3565CY = false;
        }
    }
}
