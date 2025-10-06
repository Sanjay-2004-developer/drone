package com.applovin.exoplayer2.p028e.p037i;

import android.util.SparseArray;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1397e;
import com.applovin.exoplayer2.p063l.C1414v;
import com.applovin.exoplayer2.p063l.C1417y;
import com.applovin.exoplayer2.p063l.C1418z;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.e.i.m */
/* loaded from: classes.dex */
public final class C1162m implements InterfaceC1159j {

    /* renamed from: Ct */
    private String f3488Ct;

    /* renamed from: DA */
    private final boolean f3489DA;

    /* renamed from: DB */
    private final boolean f3490DB;

    /* renamed from: DF */
    private a f3494DF;

    /* renamed from: DG */
    private boolean f3495DG;

    /* renamed from: Dh */
    private long f3498Dh;

    /* renamed from: Dz */
    private final C1175z f3500Dz;

    /* renamed from: vJ */
    private boolean f3501vJ;

    /* renamed from: wl */
    private InterfaceC1194x f3502wl;

    /* renamed from: Df */
    private final boolean[] f3497Df = new boolean[3];

    /* renamed from: DC */
    private final C1167r f3491DC = new C1167r(7, 128);

    /* renamed from: DD */
    private final C1167r f3492DD = new C1167r(8, 128);

    /* renamed from: DE */
    private final C1167r f3493DE = new C1167r(6, 128);

    /* renamed from: Dk */
    private long f3499Dk = C7963C.TIME_UNSET;

    /* renamed from: DH */
    private final C1417y f3496DH = new C1417y();

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jc */
    public void mo4326jc() {
    }

    public C1162m(C1175z c1175z, boolean z, boolean z2) {
        this.f3500Dz = c1175z;
        this.f3489DA = z;
        this.f3490DB = z2;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jb */
    public void mo4325jb() {
        this.f3498Dh = 0L;
        this.f3495DG = false;
        this.f3499Dk = C7963C.TIME_UNSET;
        C1414v.m6030b(this.f3497Df);
        this.f3491DC.m4417Y();
        this.f3492DD.m4417Y();
        this.f3493DE.m4417Y();
        a aVar = this.f3494DF;
        if (aVar != null) {
            aVar.m4380Y();
        }
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: a */
    public void mo4323a(InterfaceC1176j interfaceC1176j, InterfaceC1148ad.d dVar) {
        dVar.m4311jy();
        this.f3488Ct = dVar.m4310jA();
        InterfaceC1194x mo3931y = interfaceC1176j.mo3931y(dVar.m4312jz(), 2);
        this.f3502wl = mo3931y;
        this.f3494DF = new a(mo3931y, this.f3489DA, this.f3490DB);
        this.f3500Dz.m4451a(interfaceC1176j, dVar);
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: e */
    public void mo4324e(long j2, int i2) {
        if (j2 != C7963C.TIME_UNSET) {
            this.f3499Dk = j2;
        }
        this.f3495DG |= (i2 & 2) != 0;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: K */
    public void mo4322K(C1417y c1417y) {
        m4378jm();
        int m6080il = c1417y.m6080il();
        int m6094pk = c1417y.m6094pk();
        byte[] m6079hO = c1417y.m6079hO();
        this.f3498Dh += c1417y.m6093pj();
        this.f3502wl.mo4060c(c1417y, c1417y.m6093pj());
        while (true) {
            int m6027a = C1414v.m6027a(m6079hO, m6080il, m6094pk, this.f3497Df);
            if (m6027a == m6094pk) {
                m4377f(m6079hO, m6080il, m6094pk);
                return;
            }
            int m6032j = C1414v.m6032j(m6079hO, m6027a);
            int i2 = m6027a - m6080il;
            if (i2 > 0) {
                m4377f(m6079hO, m6080il, m6027a);
            }
            int i3 = m6094pk - m6027a;
            long j2 = this.f3498Dh - i3;
            m4375a(j2, i3, i2 < 0 ? -i2 : 0, this.f3499Dk);
            m4376a(j2, m6032j, this.f3499Dk);
            m6080il = m6027a + 3;
        }
    }

    /* renamed from: a */
    private void m4376a(long j2, int i2, long j3) {
        if (!this.f3501vJ || this.f3494DF.m4386jo()) {
            this.f3491DC.m4418cB(i2);
            this.f3492DD.m4418cB(i2);
        }
        this.f3493DE.m4418cB(i2);
        this.f3494DF.m4381a(j2, i2, j3);
    }

    /* renamed from: f */
    private void m4377f(byte[] bArr, int i2, int i3) {
        if (!this.f3501vJ || this.f3494DF.m4386jo()) {
            this.f3491DC.m4420g(bArr, i2, i3);
            this.f3492DD.m4420g(bArr, i2, i3);
        }
        this.f3493DE.m4420g(bArr, i2, i3);
        this.f3494DF.m4385g(bArr, i2, i3);
    }

    /* renamed from: a */
    private void m4375a(long j2, int i2, int i3, long j3) {
        if (!this.f3501vJ || this.f3494DF.m4386jo()) {
            this.f3491DC.m4419cC(i3);
            this.f3492DD.m4419cC(i3);
            if (!this.f3501vJ) {
                if (this.f3491DC.m4421jq() && this.f3492DD.m4421jq()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Arrays.copyOf(this.f3491DC.f3606EJ, this.f3491DC.f3607EK));
                    arrayList.add(Arrays.copyOf(this.f3492DD.f3606EJ, this.f3492DD.f3607EK));
                    C1414v.b m6035n = C1414v.m6035n(this.f3491DC.f3606EJ, 3, this.f3491DC.f3607EK);
                    C1414v.a m6036o = C1414v.m6036o(this.f3492DD.f3606EJ, 3, this.f3492DD.f3607EK);
                    this.f3502wl.mo4061j(new C1468v.a().m6706g(this.f3488Ct).m6711m(MimeTypes.VIDEO_H264).m6709k(C1397e.m5943i(m6035n.acv, m6035n.acw, m6035n.acx)).m6687J(m6035n.f5101dE).m6688K(m6035n.height).m6705e(m6035n.acy).m6703c(arrayList).m6702bT());
                    this.f3501vJ = true;
                    this.f3494DF.m4383a(m6035n);
                    this.f3494DF.m4382a(m6036o);
                    this.f3491DC.m4417Y();
                    this.f3492DD.m4417Y();
                }
            } else if (this.f3491DC.m4421jq()) {
                this.f3494DF.m4383a(C1414v.m6035n(this.f3491DC.f3606EJ, 3, this.f3491DC.f3607EK));
                this.f3491DC.m4417Y();
            } else if (this.f3492DD.m4421jq()) {
                this.f3494DF.m4382a(C1414v.m6036o(this.f3492DD.f3606EJ, 3, this.f3492DD.f3607EK));
                this.f3492DD.m4417Y();
            }
        }
        if (this.f3493DE.m4419cC(i3)) {
            this.f3496DH.m6081l(this.f3493DE.f3606EJ, C1414v.m6031i(this.f3493DE.f3606EJ, this.f3493DE.f3607EK));
            this.f3496DH.m6077fx(4);
            this.f3500Dz.m4450a(j3, this.f3496DH);
        }
        if (this.f3494DF.m4384a(j2, i2, this.f3501vJ, this.f3495DG)) {
            this.f3495DG = false;
        }
    }

    /* renamed from: jm */
    private void m4378jm() {
        C1383a.m5792N(this.f3502wl);
        C1392ai.m5848R(this.f3494DF);
    }

    /* renamed from: com.applovin.exoplayer2.e.i.m$a */
    private static final class a {

        /* renamed from: DA */
        private final boolean f3503DA;

        /* renamed from: DB */
        private final boolean f3504DB;

        /* renamed from: DI */
        private final SparseArray<C1414v.b> f3505DI = new SparseArray<>();

        /* renamed from: DJ */
        private final SparseArray<C1414v.a> f3506DJ = new SparseArray<>();

        /* renamed from: DK */
        private final C1418z f3507DK;

        /* renamed from: DL */
        private byte[] f3508DL;

        /* renamed from: DM */
        private int f3509DM;

        /* renamed from: DN */
        private int f3510DN;

        /* renamed from: DO */
        private long f3511DO;

        /* renamed from: DP */
        private long f3512DP;

        /* renamed from: DQ */
        private C9412a f3513DQ;

        /* renamed from: DR */
        private C9412a f3514DR;

        /* renamed from: Da */
        private long f3515Da;

        /* renamed from: Dl */
        private long f3516Dl;

        /* renamed from: Dm */
        private boolean f3517Dm;

        /* renamed from: Dp */
        private boolean f3518Dp;

        /* renamed from: Dv */
        private boolean f3519Dv;

        /* renamed from: wl */
        private final InterfaceC1194x f3520wl;

        public a(InterfaceC1194x interfaceC1194x, boolean z, boolean z2) {
            this.f3520wl = interfaceC1194x;
            this.f3503DA = z;
            this.f3504DB = z2;
            this.f3513DQ = new C9412a();
            this.f3514DR = new C9412a();
            byte[] bArr = new byte[128];
            this.f3508DL = bArr;
            this.f3507DK = new C1418z(bArr, 0, 0);
            m4380Y();
        }

        /* renamed from: jo */
        public boolean m4386jo() {
            return this.f3504DB;
        }

        /* renamed from: a */
        public void m4383a(C1414v.b bVar) {
            this.f3505DI.append(bVar.act, bVar);
        }

        /* renamed from: a */
        public void m4382a(C1414v.a aVar) {
            this.f3506DJ.append(aVar.f5100DY, aVar);
        }

        /* renamed from: Y */
        public void m4380Y() {
            this.f3518Dp = false;
            this.f3519Dv = false;
            this.f3514DR.clear();
        }

        /* renamed from: a */
        public void m4381a(long j2, int i2, long j3) {
            this.f3510DN = i2;
            this.f3512DP = j3;
            this.f3511DO = j2;
            if (!this.f3503DA || i2 != 1) {
                if (!this.f3504DB) {
                    return;
                }
                if (i2 != 5 && i2 != 1 && i2 != 2) {
                    return;
                }
            }
            C9412a c9412a = this.f3513DQ;
            this.f3513DQ = this.f3514DR;
            this.f3514DR = c9412a;
            c9412a.clear();
            this.f3509DM = 0;
            this.f3518Dp = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:50:0x00ff  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0106  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x011e  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x014e  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0118  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x0102  */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void m4385g(byte[] r24, int r25, int r26) {
            /*
                Method dump skipped, instructions count: 410
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p028e.p037i.C1162m.a.m4385g(byte[], int, int):void");
        }

        /* renamed from: a */
        public boolean m4384a(long j2, int i2, boolean z, boolean z2) {
            boolean z3 = false;
            if (this.f3510DN == 9 || (this.f3504DB && this.f3514DR.m4387a(this.f3513DQ))) {
                if (z && this.f3519Dv) {
                    m4379cw(i2 + ((int) (j2 - this.f3511DO)));
                }
                this.f3516Dl = this.f3511DO;
                this.f3515Da = this.f3512DP;
                this.f3517Dm = false;
                this.f3519Dv = true;
            }
            if (this.f3503DA) {
                z2 = this.f3514DR.m4391jp();
            }
            boolean z4 = this.f3517Dm;
            int i3 = this.f3510DN;
            if (i3 == 5 || (z2 && i3 == 1)) {
                z3 = true;
            }
            boolean z5 = z4 | z3;
            this.f3517Dm = z5;
            return z5;
        }

        /* renamed from: cw */
        private void m4379cw(int i2) {
            long j2 = this.f3515Da;
            if (j2 == C7963C.TIME_UNSET) {
                return;
            }
            boolean z = this.f3517Dm;
            this.f3520wl.mo4058a(j2, z ? 1 : 0, (int) (this.f3511DO - this.f3516Dl), i2, null);
        }

        /* renamed from: com.applovin.exoplayer2.e.i.m$a$a, reason: collision with other inner class name */
        private static final class C9412a {

            /* renamed from: DS */
            private boolean f3521DS;

            /* renamed from: DT */
            private boolean f3522DT;

            /* renamed from: DU */
            private C1414v.b f3523DU;

            /* renamed from: DV */
            private int f3524DV;

            /* renamed from: DW */
            private int f3525DW;

            /* renamed from: DX */
            private int f3526DX;

            /* renamed from: DY */
            private int f3527DY;

            /* renamed from: DZ */
            private boolean f3528DZ;

            /* renamed from: Ea */
            private boolean f3529Ea;

            /* renamed from: Eb */
            private boolean f3530Eb;

            /* renamed from: Ec */
            private boolean f3531Ec;

            /* renamed from: Ed */
            private int f3532Ed;

            /* renamed from: Ee */
            private int f3533Ee;

            /* renamed from: Ef */
            private int f3534Ef;

            /* renamed from: Eg */
            private int f3535Eg;

            /* renamed from: Eh */
            private int f3536Eh;

            private C9412a() {
            }

            public void clear() {
                this.f3522DT = false;
                this.f3521DS = false;
            }

            /* renamed from: cx */
            public void m4390cx(int i2) {
                this.f3525DW = i2;
                this.f3522DT = true;
            }

            /* renamed from: a */
            public void m4389a(C1414v.b bVar, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4, int i6, int i7, int i8, int i9, int i10) {
                this.f3523DU = bVar;
                this.f3524DV = i2;
                this.f3525DW = i3;
                this.f3526DX = i4;
                this.f3527DY = i5;
                this.f3528DZ = z;
                this.f3529Ea = z2;
                this.f3530Eb = z3;
                this.f3531Ec = z4;
                this.f3532Ed = i6;
                this.f3533Ee = i7;
                this.f3534Ef = i8;
                this.f3535Eg = i9;
                this.f3536Eh = i10;
                this.f3521DS = true;
                this.f3522DT = true;
            }

            /* renamed from: jp */
            public boolean m4391jp() {
                int i2;
                return this.f3522DT && ((i2 = this.f3525DW) == 7 || i2 == 2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public boolean m4387a(C9412a c9412a) {
                int i2;
                int i3;
                boolean z;
                if (!this.f3521DS) {
                    return false;
                }
                if (!c9412a.f3521DS) {
                    return true;
                }
                C1414v.b bVar = (C1414v.b) C1383a.m5792N(this.f3523DU);
                C1414v.b bVar2 = (C1414v.b) C1383a.m5792N(c9412a.f3523DU);
                return (this.f3526DX == c9412a.f3526DX && this.f3527DY == c9412a.f3527DY && this.f3528DZ == c9412a.f3528DZ && (!this.f3529Ea || !c9412a.f3529Ea || this.f3530Eb == c9412a.f3530Eb) && (((i2 = this.f3524DV) == (i3 = c9412a.f3524DV) || (i2 != 0 && i3 != 0)) && ((bVar.acC != 0 || bVar2.acC != 0 || (this.f3533Ee == c9412a.f3533Ee && this.f3534Ef == c9412a.f3534Ef)) && ((bVar.acC != 1 || bVar2.acC != 1 || (this.f3535Eg == c9412a.f3535Eg && this.f3536Eh == c9412a.f3536Eh)) && (z = this.f3531Ec) == c9412a.f3531Ec && (!z || this.f3532Ed == c9412a.f3532Ed))))) ? false : true;
            }
        }
    }
}
