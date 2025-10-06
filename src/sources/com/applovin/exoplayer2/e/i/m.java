package com.applovin.exoplayer2.e.i;

import android.util.SparseArray;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.v;
import com.applovin.exoplayer2.v;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class m implements j {
    private String Ct;
    private final boolean DA;
    private final boolean DB;
    private a DF;
    private boolean DG;
    private long Dh;
    private final z Dz;
    private boolean vJ;
    private com.applovin.exoplayer2.e.x wl;
    private final boolean[] Df = new boolean[3];
    private final r DC = new r(7, 128);
    private final r DD = new r(8, 128);
    private final r DE = new r(6, 128);
    private long Dk = C.TIME_UNSET;
    private final com.applovin.exoplayer2.l.y DH = new com.applovin.exoplayer2.l.y();

    @Override // com.applovin.exoplayer2.e.i.j
    public void jc() {
    }

    public m(z zVar, boolean z, boolean z2) {
        this.Dz = zVar;
        this.DA = z;
        this.DB = z2;
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void jb() {
        this.Dh = 0L;
        this.DG = false;
        this.Dk = C.TIME_UNSET;
        com.applovin.exoplayer2.l.v.b(this.Df);
        this.DC.Y();
        this.DD.Y();
        this.DE.Y();
        a aVar = this.DF;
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
        this.DF = new a(y, this.DA, this.DB);
        this.Dz.a(jVar, dVar);
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void e(long j2, int i2) {
        if (j2 != C.TIME_UNSET) {
            this.Dk = j2;
        }
        this.DG |= (i2 & 2) != 0;
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void K(com.applovin.exoplayer2.l.y yVar) {
        jm();
        int il = yVar.il();
        int pk = yVar.pk();
        byte[] hO = yVar.hO();
        this.Dh += yVar.pj();
        this.wl.c(yVar, yVar.pj());
        while (true) {
            int a2 = com.applovin.exoplayer2.l.v.a(hO, il, pk, this.Df);
            if (a2 == pk) {
                f(hO, il, pk);
                return;
            }
            int j2 = com.applovin.exoplayer2.l.v.j(hO, a2);
            int i2 = a2 - il;
            if (i2 > 0) {
                f(hO, il, a2);
            }
            int i3 = pk - a2;
            long j3 = this.Dh - i3;
            a(j3, i3, i2 < 0 ? -i2 : 0, this.Dk);
            a(j3, j2, this.Dk);
            il = a2 + 3;
        }
    }

    private void a(long j2, int i2, long j3) {
        if (!this.vJ || this.DF.jo()) {
            this.DC.cB(i2);
            this.DD.cB(i2);
        }
        this.DE.cB(i2);
        this.DF.a(j2, i2, j3);
    }

    private void f(byte[] bArr, int i2, int i3) {
        if (!this.vJ || this.DF.jo()) {
            this.DC.g(bArr, i2, i3);
            this.DD.g(bArr, i2, i3);
        }
        this.DE.g(bArr, i2, i3);
        this.DF.g(bArr, i2, i3);
    }

    private void a(long j2, int i2, int i3, long j3) {
        if (!this.vJ || this.DF.jo()) {
            this.DC.cC(i3);
            this.DD.cC(i3);
            if (!this.vJ) {
                if (this.DC.jq() && this.DD.jq()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Arrays.copyOf(this.DC.EJ, this.DC.EK));
                    arrayList.add(Arrays.copyOf(this.DD.EJ, this.DD.EK));
                    v.b n2 = com.applovin.exoplayer2.l.v.n(this.DC.EJ, 3, this.DC.EK);
                    v.a o2 = com.applovin.exoplayer2.l.v.o(this.DD.EJ, 3, this.DD.EK);
                    this.wl.j(new v.a().g(this.Ct).m(MimeTypes.VIDEO_H264).k(com.applovin.exoplayer2.l.e.i(n2.acv, n2.acw, n2.acx)).J(n2.dE).K(n2.height).e(n2.acy).c(arrayList).bT());
                    this.vJ = true;
                    this.DF.a(n2);
                    this.DF.a(o2);
                    this.DC.Y();
                    this.DD.Y();
                }
            } else if (this.DC.jq()) {
                this.DF.a(com.applovin.exoplayer2.l.v.n(this.DC.EJ, 3, this.DC.EK));
                this.DC.Y();
            } else if (this.DD.jq()) {
                this.DF.a(com.applovin.exoplayer2.l.v.o(this.DD.EJ, 3, this.DD.EK));
                this.DD.Y();
            }
        }
        if (this.DE.cC(i3)) {
            this.DH.l(this.DE.EJ, com.applovin.exoplayer2.l.v.i(this.DE.EJ, this.DE.EK));
            this.DH.fx(4);
            this.Dz.a(j3, this.DH);
        }
        if (this.DF.a(j2, i2, this.vJ, this.DG)) {
            this.DG = false;
        }
    }

    private void jm() {
        com.applovin.exoplayer2.l.a.N(this.wl);
        ai.R(this.DF);
    }

    private static final class a {
        private final boolean DA;
        private final boolean DB;
        private final SparseArray<v.b> DI = new SparseArray<>();
        private final SparseArray<v.a> DJ = new SparseArray<>();
        private final com.applovin.exoplayer2.l.z DK;
        private byte[] DL;
        private int DM;
        private int DN;
        private long DO;
        private long DP;
        private C0037a DQ;
        private C0037a DR;
        private long Da;
        private long Dl;
        private boolean Dm;
        private boolean Dp;
        private boolean Dv;
        private final com.applovin.exoplayer2.e.x wl;

        public a(com.applovin.exoplayer2.e.x xVar, boolean z, boolean z2) {
            this.wl = xVar;
            this.DA = z;
            this.DB = z2;
            this.DQ = new C0037a();
            this.DR = new C0037a();
            byte[] bArr = new byte[128];
            this.DL = bArr;
            this.DK = new com.applovin.exoplayer2.l.z(bArr, 0, 0);
            Y();
        }

        public boolean jo() {
            return this.DB;
        }

        public void a(v.b bVar) {
            this.DI.append(bVar.act, bVar);
        }

        public void a(v.a aVar) {
            this.DJ.append(aVar.DY, aVar);
        }

        public void Y() {
            this.Dp = false;
            this.Dv = false;
            this.DR.clear();
        }

        public void a(long j2, int i2, long j3) {
            this.DN = i2;
            this.DP = j3;
            this.DO = j2;
            if (!this.DA || i2 != 1) {
                if (!this.DB) {
                    return;
                }
                if (i2 != 5 && i2 != 1 && i2 != 2) {
                    return;
                }
            }
            C0037a c0037a = this.DQ;
            this.DQ = this.DR;
            this.DR = c0037a;
            c0037a.clear();
            this.DM = 0;
            this.Dp = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:50:0x00ff  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0106  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x011e  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x014e  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0118  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x0102  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void g(byte[] r24, int r25, int r26) {
            /*
                Method dump skipped, instructions count: 410
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.e.i.m.a.g(byte[], int, int):void");
        }

        public boolean a(long j2, int i2, boolean z, boolean z2) {
            boolean z3 = false;
            if (this.DN == 9 || (this.DB && this.DR.a(this.DQ))) {
                if (z && this.Dv) {
                    cw(i2 + ((int) (j2 - this.DO)));
                }
                this.Dl = this.DO;
                this.Da = this.DP;
                this.Dm = false;
                this.Dv = true;
            }
            if (this.DA) {
                z2 = this.DR.jp();
            }
            boolean z4 = this.Dm;
            int i3 = this.DN;
            if (i3 == 5 || (z2 && i3 == 1)) {
                z3 = true;
            }
            boolean z5 = z4 | z3;
            this.Dm = z5;
            return z5;
        }

        private void cw(int i2) {
            long j2 = this.Da;
            if (j2 == C.TIME_UNSET) {
                return;
            }
            boolean z = this.Dm;
            this.wl.a(j2, z ? 1 : 0, (int) (this.DO - this.Dl), i2, null);
        }

        /* renamed from: com.applovin.exoplayer2.e.i.m$a$a, reason: collision with other inner class name */
        private static final class C0037a {
            private boolean DS;
            private boolean DT;
            private v.b DU;
            private int DV;
            private int DW;
            private int DX;
            private int DY;
            private boolean DZ;
            private boolean Ea;
            private boolean Eb;
            private boolean Ec;
            private int Ed;
            private int Ee;
            private int Ef;
            private int Eg;
            private int Eh;

            private C0037a() {
            }

            public void clear() {
                this.DT = false;
                this.DS = false;
            }

            public void cx(int i2) {
                this.DW = i2;
                this.DT = true;
            }

            public void a(v.b bVar, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4, int i6, int i7, int i8, int i9, int i10) {
                this.DU = bVar;
                this.DV = i2;
                this.DW = i3;
                this.DX = i4;
                this.DY = i5;
                this.DZ = z;
                this.Ea = z2;
                this.Eb = z3;
                this.Ec = z4;
                this.Ed = i6;
                this.Ee = i7;
                this.Ef = i8;
                this.Eg = i9;
                this.Eh = i10;
                this.DS = true;
                this.DT = true;
            }

            public boolean jp() {
                int i2;
                return this.DT && ((i2 = this.DW) == 7 || i2 == 2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean a(C0037a c0037a) {
                int i2;
                int i3;
                boolean z;
                if (!this.DS) {
                    return false;
                }
                if (!c0037a.DS) {
                    return true;
                }
                v.b bVar = (v.b) com.applovin.exoplayer2.l.a.N(this.DU);
                v.b bVar2 = (v.b) com.applovin.exoplayer2.l.a.N(c0037a.DU);
                return (this.DX == c0037a.DX && this.DY == c0037a.DY && this.DZ == c0037a.DZ && (!this.Ea || !c0037a.Ea || this.Eb == c0037a.Eb) && (((i2 = this.DV) == (i3 = c0037a.DV) || (i2 != 0 && i3 != 0)) && ((bVar.acC != 0 || bVar2.acC != 0 || (this.Ee == c0037a.Ee && this.Ef == c0037a.Ef)) && ((bVar.acC != 1 || bVar2.acC != 1 || (this.Eg == c0037a.Eg && this.Eh == c0037a.Eh)) && (z = this.Ec) == c0037a.Ec && (!z || this.Ed == c0037a.Ed))))) ? false : true;
            }
        }
    }
}
