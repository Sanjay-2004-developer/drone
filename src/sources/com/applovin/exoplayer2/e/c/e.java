package com.applovin.exoplayer2.e.c;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.e.c.d;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.v;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* loaded from: classes.dex */
final class e extends d {
    private boolean vJ;
    private final y wm;
    private final y wn;
    private int wo;
    private boolean wp;
    private int wq;

    public e(x xVar) {
        super(xVar);
        this.wm = new y(v.abK);
        this.wn = new y(4);
    }

    @Override // com.applovin.exoplayer2.e.c.d
    protected boolean e(y yVar) throws d.a {
        int po = yVar.po();
        int i2 = (po >> 4) & 15;
        int i3 = po & 15;
        if (i3 != 7) {
            throw new d.a("Video format not supported: " + i3);
        }
        this.wq = i2;
        return i2 != 5;
    }

    @Override // com.applovin.exoplayer2.e.c.d
    protected boolean a(y yVar, long j2) throws ai {
        int po = yVar.po();
        long pu = j2 + (yVar.pu() * 1000);
        if (po == 0 && !this.vJ) {
            y yVar2 = new y(new byte[yVar.pj()]);
            yVar.r(yVar2.hO(), 0, yVar.pj());
            com.applovin.exoplayer2.m.a as = com.applovin.exoplayer2.m.a.as(yVar2);
            this.wo = as.wo;
            this.wl.j(new v.a().m(MimeTypes.VIDEO_H264).k(as.dw).J(as.dE).K(as.height).e(as.acy).c(as.dB).bT());
            this.vJ = true;
            return false;
        }
        if (po != 1 || !this.vJ) {
            return false;
        }
        int i2 = this.wq == 1 ? 1 : 0;
        if (!this.wp && i2 == 0) {
            return false;
        }
        byte[] hO = this.wn.hO();
        hO[0] = 0;
        hO[1] = 0;
        hO[2] = 0;
        int i3 = 4 - this.wo;
        int i4 = 0;
        while (yVar.pj() > 0) {
            yVar.r(this.wn.hO(), i3, this.wo);
            this.wn.fx(0);
            int pD = this.wn.pD();
            this.wm.fx(0);
            this.wl.c(this.wm, 4);
            this.wl.c(yVar, pD);
            i4 = i4 + 4 + pD;
        }
        this.wl.a(pu, i2, i4, 0, null);
        this.wp = true;
        return true;
    }
}
