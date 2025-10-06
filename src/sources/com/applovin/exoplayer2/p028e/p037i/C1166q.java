package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p023b.C0927r;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.e.i.q */
/* loaded from: classes.dex */
public final class C1166q implements InterfaceC1159j {

    /* renamed from: Ct */
    private String f3591Ct;

    /* renamed from: Dj */
    private long f3592Dj;

    /* renamed from: ED */
    private final C1417y f3593ED;

    /* renamed from: EE */
    private final C0927r.a f3594EE;

    /* renamed from: EF */
    private int f3595EF;

    /* renamed from: EG */
    private boolean f3596EG;

    /* renamed from: Z */
    private int f3597Z;

    /* renamed from: dq */
    private final String f3598dq;

    /* renamed from: jz */
    private int f3599jz;

    /* renamed from: rJ */
    private long f3600rJ;

    /* renamed from: vJ */
    private boolean f3601vJ;

    /* renamed from: wl */
    private InterfaceC1194x f3602wl;

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jc */
    public void mo4326jc() {
    }

    public C1166q() {
        this(null);
    }

    public C1166q(String str) {
        this.f3597Z = 0;
        C1417y c1417y = new C1417y(4);
        this.f3593ED = c1417y;
        c1417y.m6079hO()[0] = -1;
        this.f3594EE = new C0927r.a();
        this.f3600rJ = C7963C.TIME_UNSET;
        this.f3598dq = str;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jb */
    public void mo4325jb() {
        this.f3597Z = 0;
        this.f3595EF = 0;
        this.f3596EG = false;
        this.f3600rJ = C7963C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: a */
    public void mo4323a(InterfaceC1176j interfaceC1176j, InterfaceC1148ad.d dVar) {
        dVar.m4311jy();
        this.f3591Ct = dVar.m4310jA();
        this.f3602wl = interfaceC1176j.mo3931y(dVar.m4312jz(), 1);
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: e */
    public void mo4324e(long j2, int i2) {
        if (j2 != C7963C.TIME_UNSET) {
            this.f3600rJ = j2;
        }
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: K */
    public void mo4322K(C1417y c1417y) {
        C1383a.m5792N(this.f3602wl);
        while (c1417y.m6093pj() > 0) {
            int i2 = this.f3597Z;
            if (i2 == 0) {
                m4414P(c1417y);
            } else if (i2 == 1) {
                m4415Q(c1417y);
            } else if (i2 == 2) {
                m4416R(c1417y);
            } else {
                throw new IllegalStateException();
            }
        }
    }

    /* renamed from: P */
    private void m4414P(C1417y c1417y) {
        byte[] m6079hO = c1417y.m6079hO();
        int m6094pk = c1417y.m6094pk();
        for (int m6080il = c1417y.m6080il(); m6080il < m6094pk; m6080il++) {
            byte b2 = m6079hO[m6080il];
            boolean z = (b2 & 255) == 255;
            boolean z2 = this.f3596EG && (b2 & 224) == 224;
            this.f3596EG = z;
            if (z2) {
                c1417y.m6077fx(m6080il + 1);
                this.f3596EG = false;
                this.f3593ED.m6079hO()[1] = m6079hO[m6080il];
                this.f3595EF = 2;
                this.f3597Z = 1;
                return;
            }
        }
        c1417y.m6077fx(m6094pk);
    }

    /* renamed from: Q */
    private void m4415Q(C1417y c1417y) {
        int min = Math.min(c1417y.m6093pj(), 4 - this.f3595EF);
        c1417y.m6110r(this.f3593ED.m6079hO(), this.f3595EF, min);
        int i2 = this.f3595EF + min;
        this.f3595EF = i2;
        if (i2 < 4) {
            return;
        }
        this.f3593ED.m6077fx(0);
        if (!this.f3594EE.m3150aK(this.f3593ED.m6107px())) {
            this.f3595EF = 0;
            this.f3597Z = 1;
            return;
        }
        this.f3599jz = this.f3594EE.f2162jz;
        if (!this.f3601vJ) {
            this.f3592Dj = (this.f3594EE.f2165mJ * 1000000) / this.f3594EE.f2159dM;
            this.f3602wl.mo4061j(new C1468v.a().m6706g(this.f3591Ct).m6711m(this.f3594EE.f2161eg).m6686I(4096).m6691N(this.f3594EE.f2164mI).m6692O(this.f3594EE.f2159dM).m6708j(this.f3598dq).m6702bT());
            this.f3601vJ = true;
        }
        this.f3593ED.m6077fx(0);
        this.f3602wl.mo4060c(this.f3593ED, 4);
        this.f3597Z = 2;
    }

    /* renamed from: R */
    private void m4416R(C1417y c1417y) {
        int min = Math.min(c1417y.m6093pj(), this.f3599jz - this.f3595EF);
        this.f3602wl.mo4060c(c1417y, min);
        int i2 = this.f3595EF + min;
        this.f3595EF = i2;
        int i3 = this.f3599jz;
        if (i2 < i3) {
            return;
        }
        long j2 = this.f3600rJ;
        if (j2 != C7963C.TIME_UNSET) {
            this.f3602wl.mo4058a(j2, 1, i3, 0, null);
            this.f3600rJ += this.f3592Dj;
        }
        this.f3595EF = 0;
        this.f3597Z = 0;
    }
}
