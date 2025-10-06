package com.applovin.exoplayer2.p028e.p031c;

import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p028e.p031c.AbstractC1095d;
import com.applovin.exoplayer2.p063l.C1414v;
import com.applovin.exoplayer2.p063l.C1417y;
import com.applovin.exoplayer2.p064m.C1420a;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* renamed from: com.applovin.exoplayer2.e.c.e */
/* loaded from: classes.dex */
final class C1096e extends AbstractC1095d {

    /* renamed from: vJ */
    private boolean f2828vJ;

    /* renamed from: wm */
    private final C1417y f2829wm;

    /* renamed from: wn */
    private final C1417y f2830wn;

    /* renamed from: wo */
    private int f2831wo;

    /* renamed from: wp */
    private boolean f2832wp;

    /* renamed from: wq */
    private int f2833wq;

    public C1096e(InterfaceC1194x interfaceC1194x) {
        super(interfaceC1194x);
        this.f2829wm = new C1417y(C1414v.abK);
        this.f2830wn = new C1417y(4);
    }

    @Override // com.applovin.exoplayer2.p028e.p031c.AbstractC1095d
    /* renamed from: e */
    protected boolean mo3889e(C1417y c1417y) throws AbstractC1095d.a {
        int m6098po = c1417y.m6098po();
        int i2 = (m6098po >> 4) & 15;
        int i3 = m6098po & 15;
        if (i3 != 7) {
            throw new AbstractC1095d.a("Video format not supported: " + i3);
        }
        this.f2833wq = i2;
        return i2 != 5;
    }

    @Override // com.applovin.exoplayer2.p028e.p031c.AbstractC1095d
    /* renamed from: a */
    protected boolean mo3888a(C1417y c1417y, long j2) throws C0891ai {
        int m6098po = c1417y.m6098po();
        long m6104pu = j2 + (c1417y.m6104pu() * 1000);
        if (m6098po == 0 && !this.f2828vJ) {
            C1417y c1417y2 = new C1417y(new byte[c1417y.m6093pj()]);
            c1417y.m6110r(c1417y2.m6079hO(), 0, c1417y.m6093pj());
            C1420a m6130as = C1420a.m6130as(c1417y2);
            this.f2831wo = m6130as.f5122wo;
            this.f2827wl.mo4061j(new C1468v.a().m6711m(MimeTypes.VIDEO_H264).m6709k(m6130as.f5121dw).m6687J(m6130as.f5120dE).m6688K(m6130as.height).m6705e(m6130as.acy).m6703c(m6130as.f5119dB).m6702bT());
            this.f2828vJ = true;
            return false;
        }
        if (m6098po != 1 || !this.f2828vJ) {
            return false;
        }
        int i2 = this.f2833wq == 1 ? 1 : 0;
        if (!this.f2832wp && i2 == 0) {
            return false;
        }
        byte[] m6079hO = this.f2830wn.m6079hO();
        m6079hO[0] = 0;
        m6079hO[1] = 0;
        m6079hO[2] = 0;
        int i3 = 4 - this.f2831wo;
        int i4 = 0;
        while (c1417y.m6093pj() > 0) {
            c1417y.m6110r(this.f2830wn.m6079hO(), i3, this.f2831wo);
            this.f2830wn.m6077fx(0);
            int m6085pD = this.f2830wn.m6085pD();
            this.f2829wm.m6077fx(0);
            this.f2827wl.mo4060c(this.f2829wm, 4);
            this.f2827wl.mo4060c(c1417y, m6085pD);
            i4 = i4 + 4 + m6085pD;
        }
        this.f2827wl.mo4058a(m6104pu, i2, i4, 0, null);
        this.f2832wp = true;
        return true;
    }
}
