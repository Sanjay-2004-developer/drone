package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p023b.C0912c;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1416x;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.e.i.d */
/* loaded from: classes.dex */
public final class C1153d implements InterfaceC1159j {

    /* renamed from: Ai */
    private int f3373Ai;

    /* renamed from: Cr */
    private final C1416x f3374Cr;

    /* renamed from: Cs */
    private final C1417y f3375Cs;

    /* renamed from: Ct */
    private String f3376Ct;

    /* renamed from: Cu */
    private int f3377Cu;

    /* renamed from: Cw */
    private long f3378Cw;

    /* renamed from: Cy */
    private boolean f3379Cy;

    /* renamed from: Cz */
    private boolean f3380Cz;

    /* renamed from: Z */
    private int f3381Z;

    /* renamed from: dU */
    private C1468v f3382dU;

    /* renamed from: dq */
    private final String f3383dq;

    /* renamed from: rJ */
    private long f3384rJ;

    /* renamed from: wl */
    private InterfaceC1194x f3385wl;

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jc */
    public void mo4326jc() {
    }

    public C1153d() {
        this(null);
    }

    public C1153d(String str) {
        C1416x c1416x = new C1416x(new byte[16]);
        this.f3374Cr = c1416x;
        this.f3375Cs = new C1417y(c1416x.f5103tf);
        this.f3381Z = 0;
        this.f3377Cu = 0;
        this.f3379Cy = false;
        this.f3380Cz = false;
        this.f3384rJ = C7963C.TIME_UNSET;
        this.f3383dq = str;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jb */
    public void mo4325jb() {
        this.f3381Z = 0;
        this.f3377Cu = 0;
        this.f3379Cy = false;
        this.f3380Cz = false;
        this.f3384rJ = C7963C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: a */
    public void mo4323a(InterfaceC1176j interfaceC1176j, InterfaceC1148ad.d dVar) {
        dVar.m4311jy();
        this.f3376Ct = dVar.m4310jA();
        this.f3385wl = interfaceC1176j.mo3931y(dVar.m4312jz(), 1);
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: e */
    public void mo4324e(long j2, int i2) {
        if (j2 != C7963C.TIME_UNSET) {
            this.f3384rJ = j2;
        }
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: K */
    public void mo4322K(C1417y c1417y) {
        C1383a.m5792N(this.f3385wl);
        while (c1417y.m6093pj() > 0) {
            int i2 = this.f3381Z;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        int min = Math.min(c1417y.m6093pj(), this.f3373Ai - this.f3377Cu);
                        this.f3385wl.mo4060c(c1417y, min);
                        int i3 = this.f3377Cu + min;
                        this.f3377Cu = i3;
                        int i4 = this.f3373Ai;
                        if (i3 == i4) {
                            long j2 = this.f3384rJ;
                            if (j2 != C7963C.TIME_UNSET) {
                                this.f3385wl.mo4058a(j2, 1, i4, 0, null);
                                this.f3384rJ += this.f3378Cw;
                            }
                            this.f3381Z = 0;
                        }
                    }
                } else if (m4329a(c1417y, this.f3375Cs.m6079hO(), 16)) {
                    m4330jd();
                    this.f3375Cs.m6077fx(0);
                    this.f3385wl.mo4060c(this.f3375Cs, 16);
                    this.f3381Z = 2;
                }
            } else if (m4328L(c1417y)) {
                this.f3381Z = 1;
                this.f3375Cs.m6079hO()[0] = -84;
                this.f3375Cs.m6079hO()[1] = (byte) (this.f3380Cz ? 65 : 64);
                this.f3377Cu = 2;
            }
        }
    }

    /* renamed from: a */
    private boolean m4329a(C1417y c1417y, byte[] bArr, int i2) {
        int min = Math.min(c1417y.m6093pj(), i2 - this.f3377Cu);
        c1417y.m6110r(bArr, this.f3377Cu, min);
        int i3 = this.f3377Cu + min;
        this.f3377Cu = i3;
        return i3 == i2;
    }

    /* renamed from: L */
    private boolean m4328L(C1417y c1417y) {
        int m6098po;
        while (true) {
            if (c1417y.m6093pj() <= 0) {
                return false;
            }
            if (!this.f3379Cy) {
                this.f3379Cy = c1417y.m6098po() == 172;
            } else {
                m6098po = c1417y.m6098po();
                this.f3379Cy = m6098po == 172;
                if (m6098po == 64 || m6098po == 65) {
                    break;
                }
            }
        }
        this.f3380Cz = m6098po == 65;
        return true;
    }

    /* renamed from: jd */
    private void m4330jd() {
        this.f3374Cr.m6056fx(0);
        C0912c.a m2907d = C0912c.m2907d(this.f3374Cr);
        if (this.f3382dU == null || m2907d.f1964dL != this.f3382dU.f5520dL || m2907d.f1965dM != this.f3382dU.f5521dM || !"audio/ac4".equals(this.f3382dU.f5539dz)) {
            C1468v m6702bT = new C1468v.a().m6706g(this.f3376Ct).m6711m("audio/ac4").m6691N(m2907d.f1964dL).m6692O(m2907d.f1965dM).m6708j(this.f3383dq).m6702bT();
            this.f3382dU = m6702bT;
            this.f3385wl.mo4061j(m6702bT);
        }
        this.f3373Ai = m2907d.f1968jz;
        this.f3378Cw = (m2907d.f1966jA * 1000000) / this.f3382dU.f5521dM;
    }
}
