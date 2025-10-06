package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.e.a;
import com.applovin.exoplayer2.l.ag;
import com.applovin.exoplayer2.l.ai;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import org.objectweb.asm.Opcodes;

/* loaded from: classes.dex */
final class aa extends com.applovin.exoplayer2.e.a {
    public aa(ag agVar, long j2, long j3, int i2, int i3) {
        super(new a.b(), new a(i2, agVar, i3), j2, 0L, j2 + 1, 0L, j3, 188L, 940);
    }

    private static final class a implements a.f {
        private final com.applovin.exoplayer2.l.y CB = new com.applovin.exoplayer2.l.y();
        private final ag Fo;
        private final int Fp;
        private final int Fq;

        public a(int i2, ag agVar, int i3) {
            this.Fp = i2;
            this.Fo = agVar;
            this.Fq = i3;
        }

        @Override // com.applovin.exoplayer2.e.a.f
        public a.e b(com.applovin.exoplayer2.e.i iVar, long j2) throws IOException {
            long ie = iVar.ie();
            int min = (int) Math.min(this.Fq, iVar.mo123if() - ie);
            this.CB.U(min);
            iVar.c(this.CB.hO(), 0, min);
            return b(this.CB, j2, ie);
        }

        private a.e b(com.applovin.exoplayer2.l.y yVar, long j2, long j3) {
            int i2;
            int i3;
            int pk = yVar.pk();
            long j4 = -1;
            long j5 = -1;
            long j6 = -9223372036854775807L;
            while (yVar.pj() >= 188 && (i3 = (i2 = ae.i(yVar.hO(), yVar.il(), pk)) + Opcodes.NEWARRAY) <= pk) {
                long f2 = ae.f(yVar, i2, this.Fp);
                if (f2 != C.TIME_UNSET) {
                    long br = this.Fo.br(f2);
                    if (br > j2) {
                        if (j6 == C.TIME_UNSET) {
                            return a.e.m(br, j3);
                        }
                        return a.e.aj(j3 + j5);
                    }
                    if (100000 + br > j2) {
                        return a.e.aj(j3 + i2);
                    }
                    j5 = i2;
                    j6 = br;
                }
                yVar.fx(i3);
                j4 = i3;
            }
            if (j6 != C.TIME_UNSET) {
                return a.e.n(j6, j3 + j4);
            }
            return a.e.tO;
        }

        @Override // com.applovin.exoplayer2.e.a.f
        public void ib() {
            this.CB.I(ai.ada);
        }
    }
}
