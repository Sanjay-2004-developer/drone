package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.e.a;
import com.applovin.exoplayer2.l.ag;
import com.applovin.exoplayer2.l.ai;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;

/* loaded from: classes.dex */
final class u extends com.applovin.exoplayer2.e.a {
    public u(ag agVar, long j2, long j3) {
        super(new a.b(), new a(agVar), j2, 0L, j2 + 1, 0L, j3, 188L, 1000);
    }

    private static final class a implements a.f {
        private final com.applovin.exoplayer2.l.y CB;
        private final ag EU;

        private a(ag agVar) {
            this.EU = agVar;
            this.CB = new com.applovin.exoplayer2.l.y();
        }

        @Override // com.applovin.exoplayer2.e.a.f
        public a.e b(com.applovin.exoplayer2.e.i iVar, long j2) throws IOException {
            long ie = iVar.ie();
            int min = (int) Math.min(20000L, iVar.mo123if() - ie);
            this.CB.U(min);
            iVar.c(this.CB.hO(), 0, min);
            return a(this.CB, j2, ie);
        }

        @Override // com.applovin.exoplayer2.e.a.f
        public void ib() {
            this.CB.I(ai.ada);
        }

        private a.e a(com.applovin.exoplayer2.l.y yVar, long j2, long j3) {
            int i2 = -1;
            long j4 = -9223372036854775807L;
            int i3 = -1;
            while (yVar.pj() >= 4) {
                if (u.d(yVar.hO(), yVar.il()) != 442) {
                    yVar.fz(1);
                } else {
                    yVar.fz(4);
                    long T = v.T(yVar);
                    if (T != C.TIME_UNSET) {
                        long br = this.EU.br(T);
                        if (br > j2) {
                            if (j4 == C.TIME_UNSET) {
                                return a.e.m(br, j3);
                            }
                            return a.e.aj(j3 + i3);
                        }
                        if (100000 + br > j2) {
                            return a.e.aj(j3 + yVar.il());
                        }
                        i3 = yVar.il();
                        j4 = br;
                    }
                    S(yVar);
                    i2 = yVar.il();
                }
            }
            if (j4 != C.TIME_UNSET) {
                return a.e.n(j4, j3 + i2);
            }
            return a.e.tO;
        }

        private static void S(com.applovin.exoplayer2.l.y yVar) {
            int d2;
            int pk = yVar.pk();
            if (yVar.pj() < 10) {
                yVar.fx(pk);
                return;
            }
            yVar.fz(9);
            int po = yVar.po() & 7;
            if (yVar.pj() < po) {
                yVar.fx(pk);
                return;
            }
            yVar.fz(po);
            if (yVar.pj() >= 4) {
                if (u.d(yVar.hO(), yVar.il()) == 443) {
                    yVar.fz(4);
                    int pp = yVar.pp();
                    if (yVar.pj() < pp) {
                        yVar.fx(pk);
                        return;
                    }
                    yVar.fz(pp);
                }
                while (yVar.pj() >= 4 && (d2 = u.d(yVar.hO(), yVar.il())) != 442 && d2 != 441 && (d2 >>> 8) == 1) {
                    yVar.fz(4);
                    if (yVar.pj() < 2) {
                        yVar.fx(pk);
                        return;
                    }
                    yVar.fx(Math.min(yVar.pk(), yVar.il() + yVar.pp()));
                }
                return;
            }
            yVar.fx(pk);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(byte[] bArr, int i2) {
        return (bArr[i2 + 3] & 255) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
    }
}
