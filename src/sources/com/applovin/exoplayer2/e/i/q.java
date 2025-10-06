package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.b.r;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.v;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* loaded from: classes.dex */
public final class q implements j {
    private String Ct;
    private long Dj;
    private final com.applovin.exoplayer2.l.y ED;
    private final r.a EE;
    private int EF;
    private boolean EG;
    private int Z;
    private final String dq;
    private int jz;
    private long rJ;
    private boolean vJ;
    private com.applovin.exoplayer2.e.x wl;

    @Override // com.applovin.exoplayer2.e.i.j
    public void jc() {
    }

    public q() {
        this(null);
    }

    public q(String str) {
        this.Z = 0;
        com.applovin.exoplayer2.l.y yVar = new com.applovin.exoplayer2.l.y(4);
        this.ED = yVar;
        yVar.hO()[0] = -1;
        this.EE = new r.a();
        this.rJ = C.TIME_UNSET;
        this.dq = str;
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void jb() {
        this.Z = 0;
        this.EF = 0;
        this.EG = false;
        this.rJ = C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void a(com.applovin.exoplayer2.e.j jVar, ad.d dVar) {
        dVar.jy();
        this.Ct = dVar.jA();
        this.wl = jVar.y(dVar.jz(), 1);
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void e(long j2, int i2) {
        if (j2 != C.TIME_UNSET) {
            this.rJ = j2;
        }
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void K(com.applovin.exoplayer2.l.y yVar) {
        com.applovin.exoplayer2.l.a.N(this.wl);
        while (yVar.pj() > 0) {
            int i2 = this.Z;
            if (i2 == 0) {
                P(yVar);
            } else if (i2 == 1) {
                Q(yVar);
            } else if (i2 == 2) {
                R(yVar);
            } else {
                throw new IllegalStateException();
            }
        }
    }

    private void P(com.applovin.exoplayer2.l.y yVar) {
        byte[] hO = yVar.hO();
        int pk = yVar.pk();
        for (int il = yVar.il(); il < pk; il++) {
            byte b2 = hO[il];
            boolean z = (b2 & 255) == 255;
            boolean z2 = this.EG && (b2 & 224) == 224;
            this.EG = z;
            if (z2) {
                yVar.fx(il + 1);
                this.EG = false;
                this.ED.hO()[1] = hO[il];
                this.EF = 2;
                this.Z = 1;
                return;
            }
        }
        yVar.fx(pk);
    }

    private void Q(com.applovin.exoplayer2.l.y yVar) {
        int min = Math.min(yVar.pj(), 4 - this.EF);
        yVar.r(this.ED.hO(), this.EF, min);
        int i2 = this.EF + min;
        this.EF = i2;
        if (i2 < 4) {
            return;
        }
        this.ED.fx(0);
        if (!this.EE.aK(this.ED.px())) {
            this.EF = 0;
            this.Z = 1;
            return;
        }
        this.jz = this.EE.jz;
        if (!this.vJ) {
            this.Dj = (this.EE.mJ * 1000000) / this.EE.dM;
            this.wl.j(new v.a().g(this.Ct).m(this.EE.eg).I(4096).N(this.EE.mI).O(this.EE.dM).j(this.dq).bT());
            this.vJ = true;
        }
        this.ED.fx(0);
        this.wl.c(this.ED, 4);
        this.Z = 2;
    }

    private void R(com.applovin.exoplayer2.l.y yVar) {
        int min = Math.min(yVar.pj(), this.jz - this.EF);
        this.wl.c(yVar, min);
        int i2 = this.EF + min;
        this.EF = i2;
        int i3 = this.jz;
        if (i2 < i3) {
            return;
        }
        long j2 = this.rJ;
        if (j2 != C.TIME_UNSET) {
            this.wl.a(j2, 1, i3, 0, null);
            this.rJ += this.Dj;
        }
        this.EF = 0;
        this.Z = 0;
    }
}
