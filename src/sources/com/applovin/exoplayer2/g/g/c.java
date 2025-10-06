package com.applovin.exoplayer2.g.g;

import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.l.ag;
import com.applovin.exoplayer2.l.x;
import com.applovin.exoplayer2.l.y;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class c extends com.applovin.exoplayer2.g.g {
    private final y Fk = new y();
    private final x Kr = new x();
    private ag zS;

    @Override // com.applovin.exoplayer2.g.g
    protected com.applovin.exoplayer2.g.a a(com.applovin.exoplayer2.g.d dVar, ByteBuffer byteBuffer) {
        a.InterfaceC0040a eVar;
        if (this.zS == null || dVar.dD != this.zS.pU()) {
            ag agVar = new ag(dVar.rJ);
            this.zS = agVar;
            agVar.bs(dVar.rJ - dVar.dD);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        this.Fk.l(array, limit);
        this.Kr.l(array, limit);
        this.Kr.bR(39);
        long bQ = (this.Kr.bQ(1) << 32) | this.Kr.bQ(32);
        this.Kr.bR(20);
        int bQ2 = this.Kr.bQ(12);
        int bQ3 = this.Kr.bQ(8);
        this.Fk.fz(14);
        if (bQ3 == 0) {
            eVar = new e();
        } else if (bQ3 == 255) {
            eVar = a.a(this.Fk, bQ2, bQ);
        } else if (bQ3 == 4) {
            eVar = f.Y(this.Fk);
        } else if (bQ3 == 5) {
            eVar = d.a(this.Fk, bQ, this.zS);
        } else {
            eVar = bQ3 != 6 ? null : g.b(this.Fk, bQ, this.zS);
        }
        return eVar == null ? new com.applovin.exoplayer2.g.a(new a.InterfaceC0040a[0]) : new com.applovin.exoplayer2.g.a(eVar);
    }
}
