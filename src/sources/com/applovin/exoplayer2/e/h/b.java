package com.applovin.exoplayer2.e.h;

import com.applovin.exoplayer2.e.h.h;
import com.applovin.exoplayer2.e.m;
import com.applovin.exoplayer2.e.n;
import com.applovin.exoplayer2.e.o;
import com.applovin.exoplayer2.e.p;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.y;
import java.util.Arrays;

/* loaded from: classes.dex */
final class b extends h {
    private p BD;
    private a BE;

    b() {
    }

    public static boolean F(y yVar) {
        return yVar.pj() >= 5 && yVar.po() == 127 && yVar.pv() == 1179402563;
    }

    @Override // com.applovin.exoplayer2.e.h.h
    protected void e(boolean z) {
        super.e(z);
        if (z) {
            this.BD = null;
            this.BE = null;
        }
    }

    private static boolean A(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.applovin.exoplayer2.e.h.h
    protected long G(y yVar) {
        if (A(yVar.hO())) {
            return H(yVar);
        }
        return -1L;
    }

    @Override // com.applovin.exoplayer2.e.h.h
    protected boolean a(y yVar, long j2, h.a aVar) {
        byte[] hO = yVar.hO();
        p pVar = this.BD;
        if (pVar == null) {
            p pVar2 = new p(hO, 17);
            this.BD = pVar2;
            aVar.dU = pVar2.a(Arrays.copyOfRange(hO, 9, yVar.pk()), (com.applovin.exoplayer2.g.a) null);
            return true;
        }
        if ((hO[0] & Byte.MAX_VALUE) == 3) {
            p.a b2 = n.b(yVar);
            p a2 = pVar.a(b2);
            this.BD = a2;
            this.BE = new a(a2, b2);
            return true;
        }
        if (!A(hO)) {
            return true;
        }
        a aVar2 = this.BE;
        if (aVar2 != null) {
            aVar2.aD(j2);
            aVar.BZ = this.BE;
        }
        com.applovin.exoplayer2.l.a.checkNotNull(aVar.dU);
        return false;
    }

    private int H(y yVar) {
        int i2 = (yVar.hO()[2] & 255) >> 4;
        if (i2 == 6 || i2 == 7) {
            yVar.fz(4);
            yVar.pK();
        }
        int a2 = m.a(yVar, i2);
        yVar.fx(0);
        return a2;
    }

    private static final class a implements f {
        private p BD;
        private p.a uJ;
        private long uA = -1;
        private long BF = -1;

        public a(p pVar, p.a aVar) {
            this.BD = pVar;
            this.uJ = aVar;
        }

        public void aD(long j2) {
            this.uA = j2;
        }

        @Override // com.applovin.exoplayer2.e.h.f
        public long N(com.applovin.exoplayer2.e.i iVar) {
            long j2 = this.BF;
            if (j2 < 0) {
                return -1L;
            }
            long j3 = -(j2 + 2);
            this.BF = -1L;
            return j3;
        }

        @Override // com.applovin.exoplayer2.e.h.f
        public void aC(long j2) {
            long[] jArr = this.uJ.uK;
            this.BF = jArr[ai.a(jArr, j2, true, true)];
        }

        @Override // com.applovin.exoplayer2.e.h.f
        public v iX() {
            com.applovin.exoplayer2.l.a.checkState(this.uA != -1);
            return new o(this.BD, this.uA);
        }
    }
}
