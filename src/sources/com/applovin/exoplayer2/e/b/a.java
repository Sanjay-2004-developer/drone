package com.applovin.exoplayer2.e.b;

import com.applovin.exoplayer2.e.a;
import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.m;
import com.applovin.exoplayer2.e.p;
import java.io.IOException;
import java.util.Objects;

/* loaded from: classes.dex */
final class a extends com.applovin.exoplayer2.e.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(final p pVar, int i2, long j2, long j3) {
        super(new a.d() { // from class: com.applovin.exoplayer2.e.b.a$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.e.a.d
            public final long timeUsToTargetTime(long j4) {
                return p.this.an(j4);
            }
        }, new C0032a(pVar, i2), pVar.dd(), 0L, pVar.uI, j2, j3, pVar.ii(), Math.max(6, pVar.uD));
        Objects.requireNonNull(pVar);
    }

    /* renamed from: com.applovin.exoplayer2.e.b.a$a, reason: collision with other inner class name */
    private static final class C0032a implements a.f {
        private final p uz;
        private final int vK;
        private final m.a vL;

        @Override // com.applovin.exoplayer2.e.a.f
        public /* synthetic */ void ib() {
            a.f.CC.$default$ib(this);
        }

        private C0032a(p pVar, int i2) {
            this.uz = pVar;
            this.vK = i2;
            this.vL = new m.a();
        }

        @Override // com.applovin.exoplayer2.e.a.f
        public a.e b(i iVar, long j2) throws IOException {
            long ie = iVar.ie();
            long i2 = i(iVar);
            long id = iVar.id();
            iVar.bI(Math.max(6, this.uz.uD));
            long i3 = i(iVar);
            long id2 = iVar.id();
            if (i2 <= j2 && i3 > j2) {
                return a.e.aj(id);
            }
            if (i3 <= j2) {
                return a.e.n(i3, id2);
            }
            return a.e.m(i2, ie);
        }

        private long i(i iVar) throws IOException {
            while (iVar.id() < iVar.mo123if() - 6 && !m.a(iVar, this.uz, this.vK, this.vL)) {
                iVar.bI(1);
            }
            if (iVar.id() >= iVar.mo123if() - 6) {
                iVar.bI((int) (iVar.mo123if() - iVar.id()));
                return this.uz.uI;
            }
            return this.vL.uy;
        }
    }
}
