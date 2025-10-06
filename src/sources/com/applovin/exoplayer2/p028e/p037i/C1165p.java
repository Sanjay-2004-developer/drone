package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p023b.C0910a;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1416x;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* renamed from: com.applovin.exoplayer2.e.i.p */
/* loaded from: classes.dex */
public final class C1165p implements InterfaceC1159j {

    /* renamed from: Ai */
    private int f3570Ai;

    /* renamed from: Ct */
    private String f3571Ct;

    /* renamed from: Cu */
    private int f3572Cu;

    /* renamed from: Cw */
    private long f3573Cw;

    /* renamed from: EA */
    private int f3574EA;

    /* renamed from: EB */
    private boolean f3575EB;

    /* renamed from: EC */
    private long f3576EC;

    /* renamed from: Eu */
    private final C1417y f3577Eu;

    /* renamed from: Ev */
    private final C1416x f3578Ev;

    /* renamed from: Ew */
    private int f3579Ew;

    /* renamed from: Ex */
    private boolean f3580Ex;

    /* renamed from: Ey */
    private int f3581Ey;

    /* renamed from: Ez */
    private int f3582Ez;

    /* renamed from: Z */
    private int f3583Z;

    /* renamed from: dL */
    private int f3584dL;

    /* renamed from: dU */
    private C1468v f3585dU;

    /* renamed from: dq */
    private final String f3586dq;

    /* renamed from: dw */
    private String f3587dw;

    /* renamed from: js */
    private int f3588js;

    /* renamed from: rJ */
    private long f3589rJ;

    /* renamed from: wl */
    private InterfaceC1194x f3590wl;

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jc */
    public void mo4326jc() {
    }

    public C1165p(String str) {
        this.f3586dq = str;
        C1417y c1417y = new C1417y(1024);
        this.f3577Eu = c1417y;
        this.f3578Ev = new C1416x(c1417y.m6079hO());
        this.f3589rJ = C7963C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jb */
    public void mo4325jb() {
        this.f3583Z = 0;
        this.f3589rJ = C7963C.TIME_UNSET;
        this.f3580Ex = false;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: a */
    public void mo4323a(InterfaceC1176j interfaceC1176j, InterfaceC1148ad.d dVar) {
        dVar.m4311jy();
        this.f3590wl = interfaceC1176j.mo3931y(dVar.m4312jz(), 1);
        this.f3571Ct = dVar.m4310jA();
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: e */
    public void mo4324e(long j2, int i2) {
        if (j2 != C7963C.TIME_UNSET) {
            this.f3589rJ = j2;
        }
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: K */
    public void mo4322K(C1417y c1417y) throws C0891ai {
        C1383a.m5792N(this.f3590wl);
        while (c1417y.m6093pj() > 0) {
            int i2 = this.f3583Z;
            if (i2 != 0) {
                if (i2 == 1) {
                    int m6098po = c1417y.m6098po();
                    if ((m6098po & 224) == 224) {
                        this.f3579Ew = m6098po;
                        this.f3583Z = 2;
                    } else if (m6098po != 86) {
                        this.f3583Z = 0;
                    }
                } else if (i2 == 2) {
                    int m6098po2 = ((this.f3579Ew & (-225)) << 8) | c1417y.m6098po();
                    this.f3570Ai = m6098po2;
                    if (m6098po2 > this.f3577Eu.m6079hO().length) {
                        m4407cA(this.f3570Ai);
                    }
                    this.f3572Cu = 0;
                    this.f3583Z = 3;
                } else if (i2 == 3) {
                    int min = Math.min(c1417y.m6093pj(), this.f3570Ai - this.f3572Cu);
                    c1417y.m6110r(this.f3578Ev.f5103tf, this.f3572Cu, min);
                    int i3 = this.f3572Cu + min;
                    this.f3572Cu = i3;
                    if (i3 == this.f3570Ai) {
                        this.f3578Ev.m6056fx(0);
                        m4408e(this.f3578Ev);
                        this.f3583Z = 0;
                    }
                } else {
                    throw new IllegalStateException();
                }
            } else if (c1417y.m6098po() == 86) {
                this.f3583Z = 1;
            }
        }
    }

    /* renamed from: e */
    private void m4408e(C1416x c1416x) throws C0891ai {
        if (!c1416x.m6059ik()) {
            this.f3580Ex = true;
            m4409f(c1416x);
        } else if (!this.f3580Ex) {
            return;
        }
        if (this.f3581Ey == 0) {
            if (this.f3582Ez != 0) {
                throw C0891ai.m2645c(null, null);
            }
            m4406b(c1416x, m4412i(c1416x));
            if (this.f3575EB) {
                c1416x.m6055bR((int) this.f3576EC);
                return;
            }
            return;
        }
        throw C0891ai.m2645c(null, null);
    }

    /* renamed from: f */
    private void m4409f(C1416x c1416x) throws C0891ai {
        boolean m6059ik;
        int m6054bQ = c1416x.m6054bQ(1);
        int m6054bQ2 = m6054bQ == 1 ? c1416x.m6054bQ(1) : 0;
        this.f3581Ey = m6054bQ2;
        if (m6054bQ2 == 0) {
            if (m6054bQ == 1) {
                m4413j(c1416x);
            }
            if (!c1416x.m6059ik()) {
                throw C0891ai.m2645c(null, null);
            }
            this.f3582Ez = c1416x.m6054bQ(6);
            int m6054bQ3 = c1416x.m6054bQ(4);
            int m6054bQ4 = c1416x.m6054bQ(3);
            if (m6054bQ3 != 0 || m6054bQ4 != 0) {
                throw C0891ai.m2645c(null, null);
            }
            if (m6054bQ == 0) {
                int m6060il = c1416x.m6060il();
                int m4411h = m4411h(c1416x);
                c1416x.m6056fx(m6060il);
                byte[] bArr = new byte[(m4411h + 7) / 8];
                c1416x.m6066q(bArr, 0, m4411h);
                C1468v m6702bT = new C1468v.a().m6706g(this.f3571Ct).m6711m(MimeTypes.AUDIO_AAC).m6709k(this.f3587dw).m6691N(this.f3584dL).m6692O(this.f3588js).m6703c(Collections.singletonList(bArr)).m6708j(this.f3586dq).m6702bT();
                if (!m6702bT.equals(this.f3585dU)) {
                    this.f3585dU = m6702bT;
                    this.f3573Cw = 1024000000 / m6702bT.f5521dM;
                    this.f3590wl.mo4061j(m6702bT);
                }
            } else {
                c1416x.m6055bR(((int) m4413j(c1416x)) - m4411h(c1416x));
            }
            m4410g(c1416x);
            boolean m6059ik2 = c1416x.m6059ik();
            this.f3575EB = m6059ik2;
            this.f3576EC = 0L;
            if (m6059ik2) {
                if (m6054bQ == 1) {
                    this.f3576EC = m4413j(c1416x);
                } else {
                    do {
                        m6059ik = c1416x.m6059ik();
                        this.f3576EC = (this.f3576EC << 8) + c1416x.m6054bQ(8);
                    } while (m6059ik);
                }
            }
            if (c1416x.m6059ik()) {
                c1416x.m6055bR(8);
                return;
            }
            return;
        }
        throw C0891ai.m2645c(null, null);
    }

    /* renamed from: g */
    private void m4410g(C1416x c1416x) {
        int m6054bQ = c1416x.m6054bQ(3);
        this.f3574EA = m6054bQ;
        if (m6054bQ == 0) {
            c1416x.m6055bR(8);
            return;
        }
        if (m6054bQ == 1) {
            c1416x.m6055bR(9);
            return;
        }
        if (m6054bQ == 3 || m6054bQ == 4 || m6054bQ == 5) {
            c1416x.m6055bR(6);
        } else {
            if (m6054bQ == 6 || m6054bQ == 7) {
                c1416x.m6055bR(1);
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* renamed from: h */
    private int m4411h(C1416x c1416x) throws C0891ai {
        int m6062pf = c1416x.m6062pf();
        C0910a.a m2888a = C0910a.m2888a(c1416x, true);
        this.f3587dw = m2888a.f1949dw;
        this.f3588js = m2888a.f1950js;
        this.f3584dL = m2888a.f1948dL;
        return m6062pf - c1416x.m6062pf();
    }

    /* renamed from: i */
    private int m4412i(C1416x c1416x) throws C0891ai {
        int m6054bQ;
        if (this.f3574EA != 0) {
            throw C0891ai.m2645c(null, null);
        }
        int i2 = 0;
        do {
            m6054bQ = c1416x.m6054bQ(8);
            i2 += m6054bQ;
        } while (m6054bQ == 255);
        return i2;
    }

    /* renamed from: b */
    private void m4406b(C1416x c1416x, int i2) {
        int m6060il = c1416x.m6060il();
        if ((m6060il & 7) == 0) {
            this.f3577Eu.m6077fx(m6060il >> 3);
        } else {
            c1416x.m6066q(this.f3577Eu.m6079hO(), 0, i2 * 8);
            this.f3577Eu.m6077fx(0);
        }
        this.f3590wl.mo4060c(this.f3577Eu, i2);
        long j2 = this.f3589rJ;
        if (j2 != C7963C.TIME_UNSET) {
            this.f3590wl.mo4058a(j2, 1, i2, 0, null);
            this.f3589rJ += this.f3573Cw;
        }
    }

    /* renamed from: cA */
    private void m4407cA(int i2) {
        this.f3577Eu.m6069U(i2);
        this.f3578Ev.m6050I(this.f3577Eu.m6079hO());
    }

    /* renamed from: j */
    private static long m4413j(C1416x c1416x) {
        return c1416x.m6054bQ((c1416x.m6054bQ(2) + 1) * 8);
    }
}
