package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1390ag;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1416x;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.e.i.t */
/* loaded from: classes.dex */
public final class C1169t implements InterfaceC1148ad {

    /* renamed from: Cu */
    private int f3611Cu;

    /* renamed from: EL */
    private final InterfaceC1159j f3612EL;

    /* renamed from: EO */
    private boolean f3614EO;

    /* renamed from: EP */
    private boolean f3615EP;

    /* renamed from: EQ */
    private boolean f3616EQ;

    /* renamed from: ER */
    private int f3617ER;

    /* renamed from: ES */
    private int f3618ES;

    /* renamed from: ET */
    private boolean f3619ET;

    /* renamed from: rJ */
    private long f3621rJ;

    /* renamed from: zS */
    private C1390ag f3622zS;

    /* renamed from: EN */
    private final C1416x f3613EN = new C1416x(new byte[10]);

    /* renamed from: Z */
    private int f3620Z = 0;

    public C1169t(InterfaceC1159j interfaceC1159j) {
        this.f3612EL = interfaceC1159j;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad
    /* renamed from: a */
    public void mo4304a(C1390ag c1390ag, InterfaceC1176j interfaceC1176j, InterfaceC1148ad.d dVar) {
        this.f3622zS = c1390ag;
        this.f3612EL.mo4323a(interfaceC1176j, dVar);
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad
    /* renamed from: jb */
    public final void mo4305jb() {
        this.f3620Z = 0;
        this.f3611Cu = 0;
        this.f3616EQ = false;
        this.f3612EL.mo4325jb();
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad
    /* renamed from: p */
    public final void mo4306p(C1417y c1417y, int i2) throws C0891ai {
        C1383a.m5792N(this.f3622zS);
        if ((i2 & 1) != 0) {
            int i3 = this.f3620Z;
            if (i3 != 0 && i3 != 1) {
                if (i3 == 2) {
                    C1409q.m6001h("PesReader", "Unexpected start indicator reading extended header");
                } else if (i3 == 3) {
                    if (this.f3618ES != -1) {
                        C1409q.m6001h("PesReader", "Unexpected start indicator: expected " + this.f3618ES + " more bytes");
                    }
                    this.f3612EL.mo4326jc();
                } else {
                    throw new IllegalStateException();
                }
            }
            m4426v(1);
        }
        while (c1417y.m6093pj() > 0) {
            int i4 = this.f3620Z;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 2) {
                        if (m4423a(c1417y, this.f3613EN.f5103tf, Math.min(10, this.f3617ER)) && m4423a(c1417y, (byte[]) null, this.f3617ER)) {
                            m4425js();
                            i2 |= this.f3619ET ? 4 : 0;
                            this.f3612EL.mo4324e(this.f3621rJ, i2);
                            m4426v(3);
                        }
                    } else if (i4 == 3) {
                        int m6093pj = c1417y.m6093pj();
                        int i5 = this.f3618ES;
                        int i6 = i5 != -1 ? m6093pj - i5 : 0;
                        if (i6 > 0) {
                            m6093pj -= i6;
                            c1417y.m6074fA(c1417y.m6080il() + m6093pj);
                        }
                        this.f3612EL.mo4322K(c1417y);
                        int i7 = this.f3618ES;
                        if (i7 != -1) {
                            int i8 = i7 - m6093pj;
                            this.f3618ES = i8;
                            if (i8 == 0) {
                                this.f3612EL.mo4326jc();
                                m4426v(1);
                            }
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (m4423a(c1417y, this.f3613EN.f5103tf, 9)) {
                    m4426v(m4424jr() ? 2 : 0);
                }
            } else {
                c1417y.m6078fz(c1417y.m6093pj());
            }
        }
    }

    /* renamed from: v */
    private void m4426v(int i2) {
        this.f3620Z = i2;
        this.f3611Cu = 0;
    }

    /* renamed from: a */
    private boolean m4423a(C1417y c1417y, byte[] bArr, int i2) {
        int min = Math.min(c1417y.m6093pj(), i2 - this.f3611Cu);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            c1417y.m6078fz(min);
        } else {
            c1417y.m6110r(bArr, this.f3611Cu, min);
        }
        int i3 = this.f3611Cu + min;
        this.f3611Cu = i3;
        return i3 == i2;
    }

    /* renamed from: jr */
    private boolean m4424jr() {
        this.f3613EN.m6056fx(0);
        int m6054bQ = this.f3613EN.m6054bQ(24);
        if (m6054bQ != 1) {
            C1409q.m6001h("PesReader", "Unexpected start code prefix: " + m6054bQ);
            this.f3618ES = -1;
            return false;
        }
        this.f3613EN.m6055bR(8);
        int m6054bQ2 = this.f3613EN.m6054bQ(16);
        this.f3613EN.m6055bR(5);
        this.f3619ET = this.f3613EN.m6059ik();
        this.f3613EN.m6055bR(2);
        this.f3614EO = this.f3613EN.m6059ik();
        this.f3615EP = this.f3613EN.m6059ik();
        this.f3613EN.m6055bR(6);
        int m6054bQ3 = this.f3613EN.m6054bQ(8);
        this.f3617ER = m6054bQ3;
        if (m6054bQ2 == 0) {
            this.f3618ES = -1;
        } else {
            int i2 = ((m6054bQ2 + 6) - 9) - m6054bQ3;
            this.f3618ES = i2;
            if (i2 < 0) {
                C1409q.m6001h("PesReader", "Found negative packet payload size: " + this.f3618ES);
                this.f3618ES = -1;
            }
        }
        return true;
    }

    /* renamed from: js */
    private void m4425js() {
        this.f3613EN.m6056fx(0);
        this.f3621rJ = C7963C.TIME_UNSET;
        if (this.f3614EO) {
            this.f3613EN.m6055bR(4);
            this.f3613EN.m6055bR(1);
            this.f3613EN.m6055bR(1);
            long m6054bQ = (this.f3613EN.m6054bQ(3) << 30) | (this.f3613EN.m6054bQ(15) << 15) | this.f3613EN.m6054bQ(15);
            this.f3613EN.m6055bR(1);
            if (!this.f3616EQ && this.f3615EP) {
                this.f3613EN.m6055bR(4);
                this.f3613EN.m6055bR(1);
                this.f3613EN.m6055bR(1);
                this.f3613EN.m6055bR(1);
                this.f3622zS.m5833br((this.f3613EN.m6054bQ(3) << 30) | (this.f3613EN.m6054bQ(15) << 15) | this.f3613EN.m6054bQ(15));
                this.f3616EQ = true;
            }
            this.f3621rJ = this.f3622zS.m5833br(m6054bQ);
        }
    }
}
