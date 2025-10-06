package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p023b.C0924o;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.e.i.h */
/* loaded from: classes.dex */
public final class C1157h implements InterfaceC1159j {

    /* renamed from: Ai */
    private int f3423Ai;

    /* renamed from: CV */
    private int f3424CV;

    /* renamed from: Ct */
    private String f3426Ct;

    /* renamed from: Cu */
    private int f3427Cu;

    /* renamed from: Cw */
    private long f3428Cw;

    /* renamed from: dU */
    private C1468v f3430dU;

    /* renamed from: dq */
    private final String f3431dq;

    /* renamed from: wl */
    private InterfaceC1194x f3433wl;

    /* renamed from: Cs */
    private final C1417y f3425Cs = new C1417y(new byte[18]);

    /* renamed from: Z */
    private int f3429Z = 0;

    /* renamed from: rJ */
    private long f3432rJ = C7963C.TIME_UNSET;

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jc */
    public void mo4326jc() {
    }

    public C1157h(String str) {
        this.f3431dq = str;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jb */
    public void mo4325jb() {
        this.f3429Z = 0;
        this.f3427Cu = 0;
        this.f3424CV = 0;
        this.f3432rJ = C7963C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: a */
    public void mo4323a(InterfaceC1176j interfaceC1176j, InterfaceC1148ad.d dVar) {
        dVar.m4311jy();
        this.f3426Ct = dVar.m4310jA();
        this.f3433wl = interfaceC1176j.mo3931y(dVar.m4312jz(), 1);
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: e */
    public void mo4324e(long j2, int i2) {
        if (j2 != C7963C.TIME_UNSET) {
            this.f3432rJ = j2;
        }
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: K */
    public void mo4322K(C1417y c1417y) {
        C1383a.m5792N(this.f3433wl);
        while (c1417y.m6093pj() > 0) {
            int i2 = this.f3429Z;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        int min = Math.min(c1417y.m6093pj(), this.f3423Ai - this.f3427Cu);
                        this.f3433wl.mo4060c(c1417y, min);
                        int i3 = this.f3427Cu + min;
                        this.f3427Cu = i3;
                        int i4 = this.f3423Ai;
                        if (i3 == i4) {
                            long j2 = this.f3432rJ;
                            if (j2 != C7963C.TIME_UNSET) {
                                this.f3433wl.mo4058a(j2, 1, i4, 0, null);
                                this.f3432rJ += this.f3428Cw;
                            }
                            this.f3429Z = 0;
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (m4360a(c1417y, this.f3425Cs.m6079hO(), 18)) {
                    m4361jd();
                    this.f3425Cs.m6077fx(0);
                    this.f3433wl.mo4060c(this.f3425Cs, 18);
                    this.f3429Z = 2;
                }
            } else if (m4359L(c1417y)) {
                this.f3429Z = 1;
            }
        }
    }

    /* renamed from: a */
    private boolean m4360a(C1417y c1417y, byte[] bArr, int i2) {
        int min = Math.min(c1417y.m6093pj(), i2 - this.f3427Cu);
        c1417y.m6110r(bArr, this.f3427Cu, min);
        int i3 = this.f3427Cu + min;
        this.f3427Cu = i3;
        return i3 == i2;
    }

    /* renamed from: L */
    private boolean m4359L(C1417y c1417y) {
        while (c1417y.m6093pj() > 0) {
            int i2 = this.f3424CV << 8;
            this.f3424CV = i2;
            int m6098po = i2 | c1417y.m6098po();
            this.f3424CV = m6098po;
            if (C0924o.m3097aF(m6098po)) {
                byte[] m6079hO = this.f3425Cs.m6079hO();
                int i3 = this.f3424CV;
                m6079hO[0] = (byte) ((i3 >> 24) & 255);
                m6079hO[1] = (byte) ((i3 >> 16) & 255);
                m6079hO[2] = (byte) ((i3 >> 8) & 255);
                m6079hO[3] = (byte) (i3 & 255);
                this.f3427Cu = 4;
                this.f3424CV = 0;
                return true;
            }
        }
        return false;
    }

    /* renamed from: jd */
    private void m4361jd() {
        byte[] m6079hO = this.f3425Cs.m6079hO();
        if (this.f3430dU == null) {
            C1468v m3096a = C0924o.m3096a(m6079hO, this.f3426Ct, this.f3431dq, null);
            this.f3430dU = m3096a;
            this.f3433wl.mo4061j(m3096a);
        }
        this.f3423Ai = C0924o.m3100f(m6079hO);
        this.f3428Cw = (int) ((C0924o.m3099e(m6079hO) * 1000000) / this.f3430dU.f5521dM);
    }
}
