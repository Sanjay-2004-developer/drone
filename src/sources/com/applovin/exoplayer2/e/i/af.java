package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.v;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;

/* loaded from: classes.dex */
final class af {
    private final com.applovin.exoplayer2.e.x[] CX;
    private final List<com.applovin.exoplayer2.v> zN;

    public af(List<com.applovin.exoplayer2.v> list) {
        this.zN = list;
        this.CX = new com.applovin.exoplayer2.e.x[list.size()];
    }

    public void a(com.applovin.exoplayer2.e.j jVar, ad.d dVar) {
        for (int i2 = 0; i2 < this.CX.length; i2++) {
            dVar.jy();
            com.applovin.exoplayer2.e.x y = jVar.y(dVar.jz(), 3);
            com.applovin.exoplayer2.v vVar = this.zN.get(i2);
            String str = vVar.dz;
            com.applovin.exoplayer2.l.a.checkArgument(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption mime type provided: " + str);
            y.j(new v.a().g(dVar.jA()).m(str).E(vVar.dr).j(vVar.dq).S(vVar.dQ).c(vVar.dB).bT());
            this.CX[i2] = y;
        }
    }

    public void a(long j2, com.applovin.exoplayer2.l.y yVar) {
        if (yVar.pj() < 9) {
            return;
        }
        int px = yVar.px();
        int px2 = yVar.px();
        int po = yVar.po();
        if (px == 434 && px2 == 1195456820 && po == 3) {
            com.applovin.exoplayer2.e.b.b(j2, yVar, this.CX);
        }
    }
}
