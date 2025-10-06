package com.applovin.exoplayer2.h;

import com.applovin.exoplayer2.av;
import com.applovin.exoplayer2.h.n;
import com.applovin.exoplayer2.h.p;
import com.applovin.exoplayer2.l.ai;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;

/* loaded from: classes.dex */
public final class k implements n, n.a {
    private n.a KS;
    private final long Lt;
    private final com.applovin.exoplayer2.k.b Lu;
    private a Lv;
    private boolean Lw;
    private long Lx = C.TIME_UNSET;
    public final p.a fE;
    private n ft;
    private p gf;

    public interface a {
        void a(p.a aVar, IOException iOException);

        void h(p.a aVar);
    }

    public k(p.a aVar, com.applovin.exoplayer2.k.b bVar, long j2) {
        this.fE = aVar;
        this.Lu = bVar;
        this.Lt = j2;
    }

    public long kW() {
        return this.Lt;
    }

    public void aT(long j2) {
        this.Lx = j2;
    }

    public long kX() {
        return this.Lx;
    }

    public void a(p pVar) {
        com.applovin.exoplayer2.l.a.checkState(this.gf == null);
        this.gf = pVar;
    }

    public void g(p.a aVar) {
        long aU = aU(this.Lt);
        n a2 = ((p) com.applovin.exoplayer2.l.a.checkNotNull(this.gf)).a(aVar, this.Lu, aU);
        this.ft = a2;
        if (this.KS != null) {
            a2.a(this, aU);
        }
    }

    public void kY() {
        if (this.ft != null) {
            ((p) com.applovin.exoplayer2.l.a.checkNotNull(this.gf)).f(this.ft);
        }
    }

    @Override // com.applovin.exoplayer2.h.n
    public void a(n.a aVar, long j2) {
        this.KS = aVar;
        n nVar = this.ft;
        if (nVar != null) {
            nVar.a(this, aU(this.Lt));
        }
    }

    @Override // com.applovin.exoplayer2.h.n
    public void kM() throws IOException {
        try {
            n nVar = this.ft;
            if (nVar != null) {
                nVar.kM();
            } else {
                p pVar = this.gf;
                if (pVar != null) {
                    pVar.kS();
                }
            }
        } catch (IOException e2) {
            a aVar = this.Lv;
            if (aVar == null) {
                throw e2;
            }
            if (this.Lw) {
                return;
            }
            this.Lw = true;
            aVar.a(this.fE, e2);
        }
    }

    @Override // com.applovin.exoplayer2.h.n
    public ad cj() {
        return ((n) ai.R(this.ft)).cj();
    }

    @Override // com.applovin.exoplayer2.h.n
    public long a(com.applovin.exoplayer2.j.d[] dVarArr, boolean[] zArr, x[] xVarArr, boolean[] zArr2, long j2) {
        long j3;
        long j4 = this.Lx;
        if (j4 == C.TIME_UNSET || j2 != this.Lt) {
            j3 = j2;
        } else {
            this.Lx = C.TIME_UNSET;
            j3 = j4;
        }
        return ((n) ai.R(this.ft)).a(dVarArr, zArr, xVarArr, zArr2, j3);
    }

    @Override // com.applovin.exoplayer2.h.n
    public void d(long j2, boolean z) {
        ((n) ai.R(this.ft)).d(j2, z);
    }

    @Override // com.applovin.exoplayer2.h.n
    public long kN() {
        return ((n) ai.R(this.ft)).kN();
    }

    @Override // com.applovin.exoplayer2.h.n
    public long cg() {
        return ((n) ai.R(this.ft)).cg();
    }

    @Override // com.applovin.exoplayer2.h.n
    public long aQ(long j2) {
        return ((n) ai.R(this.ft)).aQ(j2);
    }

    @Override // com.applovin.exoplayer2.h.n
    public long a(long j2, av avVar) {
        return ((n) ai.R(this.ft)).a(j2, avVar);
    }

    @Override // com.applovin.exoplayer2.h.n
    public long ch() {
        return ((n) ai.R(this.ft)).ch();
    }

    @Override // com.applovin.exoplayer2.h.n
    public void t(long j2) {
        ((n) ai.R(this.ft)).t(j2);
    }

    @Override // com.applovin.exoplayer2.h.n
    public boolean aR(long j2) {
        n nVar = this.ft;
        return nVar != null && nVar.aR(j2);
    }

    @Override // com.applovin.exoplayer2.h.n
    public boolean kO() {
        n nVar = this.ft;
        return nVar != null && nVar.kO();
    }

    @Override // com.applovin.exoplayer2.h.y.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(n nVar) {
        ((n.a) ai.R(this.KS)).a((n.a) this);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.applovin.exoplayer2.h.n.a
    public void a(n nVar) {
        ((n.a) ai.R(this.KS)).a((n) this);
        a aVar = this.Lv;
        if (aVar != null) {
            aVar.h(this.fE);
        }
    }

    private long aU(long j2) {
        long j3 = this.Lx;
        return j3 != C.TIME_UNSET ? j3 : j2;
    }
}
