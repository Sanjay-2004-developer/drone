package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.v;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* loaded from: classes.dex */
public final class n implements j {
    private String Ct;
    private long Dh;
    private final z Dz;
    private a Ei;
    private boolean vJ;
    private com.applovin.exoplayer2.e.x wl;
    private final boolean[] Df = new boolean[3];
    private final r Ej = new r(32, 128);
    private final r DC = new r(33, 128);
    private final r DD = new r(34, 128);
    private final r Ek = new r(39, 128);
    private final r El = new r(40, 128);
    private long Dk = C.TIME_UNSET;
    private final com.applovin.exoplayer2.l.y DH = new com.applovin.exoplayer2.l.y();

    @Override // com.applovin.exoplayer2.e.i.j
    public void jc() {
    }

    public n(z zVar) {
        this.Dz = zVar;
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void jb() {
        this.Dh = 0L;
        this.Dk = C.TIME_UNSET;
        com.applovin.exoplayer2.l.v.b(this.Df);
        this.Ej.Y();
        this.DC.Y();
        this.DD.Y();
        this.Ek.Y();
        this.El.Y();
        a aVar = this.Ei;
        if (aVar != null) {
            aVar.Y();
        }
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void a(com.applovin.exoplayer2.e.j jVar, ad.d dVar) {
        dVar.jy();
        this.Ct = dVar.jA();
        com.applovin.exoplayer2.e.x y = jVar.y(dVar.jz(), 2);
        this.wl = y;
        this.Ei = new a(y);
        this.Dz.a(jVar, dVar);
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void e(long j2, int i2) {
        if (j2 != C.TIME_UNSET) {
            this.Dk = j2;
        }
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void K(com.applovin.exoplayer2.l.y yVar) {
        jm();
        while (yVar.pj() > 0) {
            int il = yVar.il();
            int pk = yVar.pk();
            byte[] hO = yVar.hO();
            this.Dh += yVar.pj();
            this.wl.c(yVar, yVar.pj());
            while (il < pk) {
                int a2 = com.applovin.exoplayer2.l.v.a(hO, il, pk, this.Df);
                if (a2 == pk) {
                    f(hO, il, pk);
                    return;
                }
                int k2 = com.applovin.exoplayer2.l.v.k(hO, a2);
                int i2 = a2 - il;
                if (i2 > 0) {
                    f(hO, il, a2);
                }
                int i3 = pk - a2;
                long j2 = this.Dh - i3;
                a(j2, i3, i2 < 0 ? -i2 : 0, this.Dk);
                b(j2, i3, k2, this.Dk);
                il = a2 + 3;
            }
        }
    }

    private void b(long j2, int i2, int i3, long j3) {
        this.Ei.a(j2, i2, i3, j3, this.vJ);
        if (!this.vJ) {
            this.Ej.cB(i3);
            this.DC.cB(i3);
            this.DD.cB(i3);
        }
        this.Ek.cB(i3);
        this.El.cB(i3);
    }

    private void f(byte[] bArr, int i2, int i3) {
        this.Ei.h(bArr, i2, i3);
        if (!this.vJ) {
            this.Ej.g(bArr, i2, i3);
            this.DC.g(bArr, i2, i3);
            this.DD.g(bArr, i2, i3);
        }
        this.Ek.g(bArr, i2, i3);
        this.El.g(bArr, i2, i3);
    }

    private void a(long j2, int i2, int i3, long j3) {
        this.Ei.b(j2, i2, this.vJ);
        if (!this.vJ) {
            this.Ej.cC(i3);
            this.DC.cC(i3);
            this.DD.cC(i3);
            if (this.Ej.jq() && this.DC.jq() && this.DD.jq()) {
                this.wl.j(a(this.Ct, this.Ej, this.DC, this.DD));
                this.vJ = true;
            }
        }
        if (this.Ek.cC(i3)) {
            this.DH.l(this.Ek.EJ, com.applovin.exoplayer2.l.v.i(this.Ek.EJ, this.Ek.EK));
            this.DH.fz(5);
            this.Dz.a(j3, this.DH);
        }
        if (this.El.cC(i3)) {
            this.DH.l(this.El.EJ, com.applovin.exoplayer2.l.v.i(this.El.EJ, this.El.EK));
            this.DH.fz(5);
            this.Dz.a(j3, this.DH);
        }
    }

    private static com.applovin.exoplayer2.v a(String str, r rVar, r rVar2, r rVar3) {
        byte[] bArr = new byte[rVar.EK + rVar2.EK + rVar3.EK];
        System.arraycopy(rVar.EJ, 0, bArr, 0, rVar.EK);
        System.arraycopy(rVar2.EJ, 0, bArr, rVar.EK, rVar2.EK);
        System.arraycopy(rVar3.EJ, 0, bArr, rVar.EK + rVar2.EK, rVar3.EK);
        com.applovin.exoplayer2.l.z zVar = new com.applovin.exoplayer2.l.z(rVar2.EJ, 0, rVar2.EK);
        zVar.bR(44);
        int bQ = zVar.bQ(3);
        zVar.ph();
        zVar.bR(88);
        zVar.bR(8);
        int i2 = 0;
        for (int i3 = 0; i3 < bQ; i3++) {
            if (zVar.ik()) {
                i2 += 89;
            }
            if (zVar.ik()) {
                i2 += 8;
            }
        }
        zVar.bR(i2);
        if (bQ > 0) {
            zVar.bR((8 - bQ) * 2);
        }
        zVar.pM();
        int pM = zVar.pM();
        if (pM == 3) {
            zVar.ph();
        }
        int pM2 = zVar.pM();
        int pM3 = zVar.pM();
        if (zVar.ik()) {
            int pM4 = zVar.pM();
            int pM5 = zVar.pM();
            int pM6 = zVar.pM();
            int pM7 = zVar.pM();
            pM2 -= ((pM == 1 || pM == 2) ? 2 : 1) * (pM4 + pM5);
            pM3 -= (pM == 1 ? 2 : 1) * (pM6 + pM7);
        }
        zVar.pM();
        zVar.pM();
        int pM8 = zVar.pM();
        for (int i4 = zVar.ik() ? 0 : bQ; i4 <= bQ; i4++) {
            zVar.pM();
            zVar.pM();
            zVar.pM();
        }
        zVar.pM();
        zVar.pM();
        zVar.pM();
        zVar.pM();
        zVar.pM();
        zVar.pM();
        if (zVar.ik() && zVar.ik()) {
            a(zVar);
        }
        zVar.bR(2);
        if (zVar.ik()) {
            zVar.bR(8);
            zVar.pM();
            zVar.pM();
            zVar.ph();
        }
        b(zVar);
        if (zVar.ik()) {
            for (int i5 = 0; i5 < zVar.pM(); i5++) {
                zVar.bR(pM8 + 4 + 1);
            }
        }
        zVar.bR(2);
        float f2 = 1.0f;
        if (zVar.ik()) {
            if (zVar.ik()) {
                int bQ2 = zVar.bQ(8);
                if (bQ2 == 255) {
                    int bQ3 = zVar.bQ(16);
                    int bQ4 = zVar.bQ(16);
                    if (bQ3 != 0 && bQ4 != 0) {
                        f2 = bQ3 / bQ4;
                    }
                } else if (bQ2 < com.applovin.exoplayer2.l.v.acq.length) {
                    f2 = com.applovin.exoplayer2.l.v.acq[bQ2];
                } else {
                    com.applovin.exoplayer2.l.q.h("H265Reader", "Unexpected aspect_ratio_idc value: " + bQ2);
                }
            }
            if (zVar.ik()) {
                zVar.ph();
            }
            if (zVar.ik()) {
                zVar.bR(4);
                if (zVar.ik()) {
                    zVar.bR(24);
                }
            }
            if (zVar.ik()) {
                zVar.pM();
                zVar.pM();
            }
            zVar.ph();
            if (zVar.ik()) {
                pM3 *= 2;
            }
        }
        zVar.s(rVar2.EJ, 0, rVar2.EK);
        zVar.bR(24);
        return new v.a().g(str).m(MimeTypes.VIDEO_H265).k(com.applovin.exoplayer2.l.e.c(zVar)).J(pM2).K(pM3).e(f2).c(Collections.singletonList(bArr)).bT();
    }

    private static void a(com.applovin.exoplayer2.l.z zVar) {
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = 0;
            while (i3 < 6) {
                int i4 = 1;
                if (!zVar.ik()) {
                    zVar.pM();
                } else {
                    int min = Math.min(64, 1 << ((i2 << 1) + 4));
                    if (i2 > 1) {
                        zVar.pN();
                    }
                    for (int i5 = 0; i5 < min; i5++) {
                        zVar.pN();
                    }
                }
                if (i2 == 3) {
                    i4 = 3;
                }
                i3 += i4;
            }
        }
    }

    private static void b(com.applovin.exoplayer2.l.z zVar) {
        int pM = zVar.pM();
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < pM; i3++) {
            if (i3 != 0) {
                z = zVar.ik();
            }
            if (z) {
                zVar.ph();
                zVar.pM();
                for (int i4 = 0; i4 <= i2; i4++) {
                    if (zVar.ik()) {
                        zVar.ph();
                    }
                }
            } else {
                int pM2 = zVar.pM();
                int pM3 = zVar.pM();
                int i5 = pM2 + pM3;
                for (int i6 = 0; i6 < pM2; i6++) {
                    zVar.pM();
                    zVar.ph();
                }
                for (int i7 = 0; i7 < pM3; i7++) {
                    zVar.pM();
                    zVar.ph();
                }
                i2 = i5;
            }
        }
    }

    private void jm() {
        com.applovin.exoplayer2.l.a.N(this.wl);
        ai.R(this.Ei);
    }

    private static final class a {
        private long DP;
        private long Da;
        private long Dl;
        private boolean Dm;
        private boolean Dv;
        private long Em;
        private boolean En;
        private int Eo;
        private boolean Ep;
        private boolean Eq;
        private boolean Er;
        private boolean Es;
        private final com.applovin.exoplayer2.e.x wl;

        private static boolean cy(int i2) {
            return (32 <= i2 && i2 <= 35) || i2 == 39;
        }

        private static boolean cz(int i2) {
            return i2 < 32 || i2 == 40;
        }

        public a(com.applovin.exoplayer2.e.x xVar) {
            this.wl = xVar;
        }

        public void Y() {
            this.Ep = false;
            this.Eq = false;
            this.Er = false;
            this.Dv = false;
            this.Es = false;
        }

        public void a(long j2, int i2, int i3, long j3, boolean z) {
            this.Eq = false;
            this.Er = false;
            this.DP = j3;
            this.Eo = 0;
            this.Em = j2;
            if (!cz(i3)) {
                if (this.Dv && !this.Es) {
                    if (z) {
                        cw(i2);
                    }
                    this.Dv = false;
                }
                if (cy(i3)) {
                    this.Er = !this.Es;
                    this.Es = true;
                }
            }
            boolean z2 = i3 >= 16 && i3 <= 21;
            this.En = z2;
            this.Ep = z2 || i3 <= 9;
        }

        public void h(byte[] bArr, int i2, int i3) {
            if (this.Ep) {
                int i4 = this.Eo;
                int i5 = (i2 + 2) - i4;
                if (i5 < i3) {
                    this.Eq = (bArr[i5] & 128) != 0;
                    this.Ep = false;
                } else {
                    this.Eo = i4 + (i3 - i2);
                }
            }
        }

        public void b(long j2, int i2, boolean z) {
            if (this.Es && this.Eq) {
                this.Dm = this.En;
                this.Es = false;
            } else if (this.Er || this.Eq) {
                if (z && this.Dv) {
                    cw(i2 + ((int) (j2 - this.Em)));
                }
                this.Dl = this.Em;
                this.Da = this.DP;
                this.Dm = this.En;
                this.Dv = true;
            }
        }

        private void cw(int i2) {
            long j2 = this.Da;
            if (j2 == C.TIME_UNSET) {
                return;
            }
            boolean z = this.Dm;
            this.wl.a(j2, z ? 1 : 0, (int) (this.Em - this.Dl), i2, null);
        }
    }
}
