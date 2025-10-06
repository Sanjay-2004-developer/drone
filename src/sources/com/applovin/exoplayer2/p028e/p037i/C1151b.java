package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p023b.C0911b;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1416x;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.e.i.b */
/* loaded from: classes.dex */
public final class C1151b implements InterfaceC1159j {

    /* renamed from: Ai */
    private int f3357Ai;

    /* renamed from: Cr */
    private final C1416x f3358Cr;

    /* renamed from: Cs */
    private final C1417y f3359Cs;

    /* renamed from: Ct */
    private String f3360Ct;

    /* renamed from: Cu */
    private int f3361Cu;

    /* renamed from: Cv */
    private boolean f3362Cv;

    /* renamed from: Cw */
    private long f3363Cw;

    /* renamed from: Z */
    private int f3364Z;

    /* renamed from: dU */
    private C1468v f3365dU;

    /* renamed from: dq */
    private final String f3366dq;

    /* renamed from: rJ */
    private long f3367rJ;

    /* renamed from: wl */
    private InterfaceC1194x f3368wl;

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jc */
    public void mo4326jc() {
    }

    public C1151b() {
        this(null);
    }

    public C1151b(String str) {
        C1416x c1416x = new C1416x(new byte[128]);
        this.f3358Cr = c1416x;
        this.f3359Cs = new C1417y(c1416x.f5103tf);
        this.f3364Z = 0;
        this.f3367rJ = C7963C.TIME_UNSET;
        this.f3366dq = str;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jb */
    public void mo4325jb() {
        this.f3364Z = 0;
        this.f3361Cu = 0;
        this.f3362Cv = false;
        this.f3367rJ = C7963C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: a */
    public void mo4323a(InterfaceC1176j interfaceC1176j, InterfaceC1148ad.d dVar) {
        dVar.m4311jy();
        this.f3360Ct = dVar.m4310jA();
        this.f3368wl = interfaceC1176j.mo3931y(dVar.m4312jz(), 1);
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: e */
    public void mo4324e(long j2, int i2) {
        if (j2 != C7963C.TIME_UNSET) {
            this.f3367rJ = j2;
        }
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: K */
    public void mo4322K(C1417y c1417y) {
        C1383a.m5792N(this.f3368wl);
        while (c1417y.m6093pj() > 0) {
            int i2 = this.f3364Z;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        int min = Math.min(c1417y.m6093pj(), this.f3357Ai - this.f3361Cu);
                        this.f3368wl.mo4060c(c1417y, min);
                        int i3 = this.f3361Cu + min;
                        this.f3361Cu = i3;
                        int i4 = this.f3357Ai;
                        if (i3 == i4) {
                            long j2 = this.f3367rJ;
                            if (j2 != C7963C.TIME_UNSET) {
                                this.f3368wl.mo4058a(j2, 1, i4, 0, null);
                                this.f3367rJ += this.f3363Cw;
                            }
                            this.f3364Z = 0;
                        }
                    }
                } else if (m4320a(c1417y, this.f3359Cs.m6079hO(), 128)) {
                    m4321jd();
                    this.f3359Cs.m6077fx(0);
                    this.f3368wl.mo4060c(this.f3359Cs, 128);
                    this.f3364Z = 2;
                }
            } else if (m4319L(c1417y)) {
                this.f3364Z = 1;
                this.f3359Cs.m6079hO()[0] = 11;
                this.f3359Cs.m6079hO()[1] = 119;
                this.f3361Cu = 2;
            }
        }
    }

    /* renamed from: a */
    private boolean m4320a(C1417y c1417y, byte[] bArr, int i2) {
        int min = Math.min(c1417y.m6093pj(), i2 - this.f3361Cu);
        c1417y.m6110r(bArr, this.f3361Cu, min);
        int i3 = this.f3361Cu + min;
        this.f3361Cu = i3;
        return i3 == i2;
    }

    /* renamed from: L */
    private boolean m4319L(C1417y c1417y) {
        while (true) {
            if (c1417y.m6093pj() <= 0) {
                return false;
            }
            if (!this.f3362Cv) {
                this.f3362Cv = c1417y.m6098po() == 11;
            } else {
                int m6098po = c1417y.m6098po();
                if (m6098po == 119) {
                    this.f3362Cv = false;
                    return true;
                }
                this.f3362Cv = m6098po == 11;
            }
        }
    }

    /* renamed from: jd */
    private void m4321jd() {
        this.f3358Cr.m6056fx(0);
        C0911b.a m2899c = C0911b.m2899c(this.f3358Cr);
        if (this.f3365dU == null || m2899c.f1957dL != this.f3365dU.f5520dL || m2899c.f1958dM != this.f3365dU.f5521dM || !C1392ai.m5926r(m2899c.f1959eg, this.f3365dU.f5539dz)) {
            C1468v m6702bT = new C1468v.a().m6706g(this.f3360Ct).m6711m(m2899c.f1959eg).m6691N(m2899c.f1957dL).m6692O(m2899c.f1958dM).m6708j(this.f3366dq).m6702bT();
            this.f3365dU = m6702bT;
            this.f3368wl.mo4061j(m6702bT);
        }
        this.f3357Ai = m2899c.f1962jz;
        this.f3363Cw = (m2899c.f1961jA * 1000000) / this.f3365dU.f5521dM;
    }
}
