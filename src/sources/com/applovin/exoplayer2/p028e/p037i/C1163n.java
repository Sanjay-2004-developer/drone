package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1397e;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1414v;
import com.applovin.exoplayer2.p063l.C1417y;
import com.applovin.exoplayer2.p063l.C1418z;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* renamed from: com.applovin.exoplayer2.e.i.n */
/* loaded from: classes.dex */
public final class C1163n implements InterfaceC1159j {

    /* renamed from: Ct */
    private String f3537Ct;

    /* renamed from: Dh */
    private long f3542Dh;

    /* renamed from: Dz */
    private final C1175z f3544Dz;

    /* renamed from: Ei */
    private a f3545Ei;

    /* renamed from: vJ */
    private boolean f3549vJ;

    /* renamed from: wl */
    private InterfaceC1194x f3550wl;

    /* renamed from: Df */
    private final boolean[] f3541Df = new boolean[3];

    /* renamed from: Ej */
    private final C1167r f3546Ej = new C1167r(32, 128);

    /* renamed from: DC */
    private final C1167r f3538DC = new C1167r(33, 128);

    /* renamed from: DD */
    private final C1167r f3539DD = new C1167r(34, 128);

    /* renamed from: Ek */
    private final C1167r f3547Ek = new C1167r(39, 128);

    /* renamed from: El */
    private final C1167r f3548El = new C1167r(40, 128);

    /* renamed from: Dk */
    private long f3543Dk = C7963C.TIME_UNSET;

    /* renamed from: DH */
    private final C1417y f3540DH = new C1417y();

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jc */
    public void mo4326jc() {
    }

    public C1163n(C1175z c1175z) {
        this.f3544Dz = c1175z;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jb */
    public void mo4325jb() {
        this.f3542Dh = 0L;
        this.f3543Dk = C7963C.TIME_UNSET;
        C1414v.m6030b(this.f3541Df);
        this.f3546Ej.m4417Y();
        this.f3538DC.m4417Y();
        this.f3539DD.m4417Y();
        this.f3547Ek.m4417Y();
        this.f3548El.m4417Y();
        a aVar = this.f3545Ei;
        if (aVar != null) {
            aVar.m4402Y();
        }
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: a */
    public void mo4323a(InterfaceC1176j interfaceC1176j, InterfaceC1148ad.d dVar) {
        dVar.m4311jy();
        this.f3537Ct = dVar.m4310jA();
        InterfaceC1194x mo3931y = interfaceC1176j.mo3931y(dVar.m4312jz(), 2);
        this.f3550wl = mo3931y;
        this.f3545Ei = new a(mo3931y);
        this.f3544Dz.m4451a(interfaceC1176j, dVar);
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: e */
    public void mo4324e(long j2, int i2) {
        if (j2 != C7963C.TIME_UNSET) {
            this.f3543Dk = j2;
        }
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: K */
    public void mo4322K(C1417y c1417y) {
        m4398jm();
        while (c1417y.m6093pj() > 0) {
            int m6080il = c1417y.m6080il();
            int m6094pk = c1417y.m6094pk();
            byte[] m6079hO = c1417y.m6079hO();
            this.f3542Dh += c1417y.m6093pj();
            this.f3550wl.mo4060c(c1417y, c1417y.m6093pj());
            while (m6080il < m6094pk) {
                int m6027a = C1414v.m6027a(m6079hO, m6080il, m6094pk, this.f3541Df);
                if (m6027a == m6094pk) {
                    m4397f(m6079hO, m6080il, m6094pk);
                    return;
                }
                int m6033k = C1414v.m6033k(m6079hO, m6027a);
                int i2 = m6027a - m6080il;
                if (i2 > 0) {
                    m4397f(m6079hO, m6080il, m6027a);
                }
                int i3 = m6094pk - m6027a;
                long j2 = this.f3542Dh - i3;
                m4393a(j2, i3, i2 < 0 ? -i2 : 0, this.f3543Dk);
                m4395b(j2, i3, m6033k, this.f3543Dk);
                m6080il = m6027a + 3;
            }
        }
    }

    /* renamed from: b */
    private void m4395b(long j2, int i2, int i3, long j3) {
        this.f3545Ei.m4403a(j2, i2, i3, j3, this.f3549vJ);
        if (!this.f3549vJ) {
            this.f3546Ej.m4418cB(i3);
            this.f3538DC.m4418cB(i3);
            this.f3539DD.m4418cB(i3);
        }
        this.f3547Ek.m4418cB(i3);
        this.f3548El.m4418cB(i3);
    }

    /* renamed from: f */
    private void m4397f(byte[] bArr, int i2, int i3) {
        this.f3545Ei.m4405h(bArr, i2, i3);
        if (!this.f3549vJ) {
            this.f3546Ej.m4420g(bArr, i2, i3);
            this.f3538DC.m4420g(bArr, i2, i3);
            this.f3539DD.m4420g(bArr, i2, i3);
        }
        this.f3547Ek.m4420g(bArr, i2, i3);
        this.f3548El.m4420g(bArr, i2, i3);
    }

    /* renamed from: a */
    private void m4393a(long j2, int i2, int i3, long j3) {
        this.f3545Ei.m4404b(j2, i2, this.f3549vJ);
        if (!this.f3549vJ) {
            this.f3546Ej.m4419cC(i3);
            this.f3538DC.m4419cC(i3);
            this.f3539DD.m4419cC(i3);
            if (this.f3546Ej.m4421jq() && this.f3538DC.m4421jq() && this.f3539DD.m4421jq()) {
                this.f3550wl.mo4061j(m4392a(this.f3537Ct, this.f3546Ej, this.f3538DC, this.f3539DD));
                this.f3549vJ = true;
            }
        }
        if (this.f3547Ek.m4419cC(i3)) {
            this.f3540DH.m6081l(this.f3547Ek.f3606EJ, C1414v.m6031i(this.f3547Ek.f3606EJ, this.f3547Ek.f3607EK));
            this.f3540DH.m6078fz(5);
            this.f3544Dz.m4450a(j3, this.f3540DH);
        }
        if (this.f3548El.m4419cC(i3)) {
            this.f3540DH.m6081l(this.f3548El.f3606EJ, C1414v.m6031i(this.f3548El.f3606EJ, this.f3548El.f3607EK));
            this.f3540DH.m6078fz(5);
            this.f3544Dz.m4450a(j3, this.f3540DH);
        }
    }

    /* renamed from: a */
    private static C1468v m4392a(String str, C1167r c1167r, C1167r c1167r2, C1167r c1167r3) {
        byte[] bArr = new byte[c1167r.f3607EK + c1167r2.f3607EK + c1167r3.f3607EK];
        System.arraycopy(c1167r.f3606EJ, 0, bArr, 0, c1167r.f3607EK);
        System.arraycopy(c1167r2.f3606EJ, 0, bArr, c1167r.f3607EK, c1167r2.f3607EK);
        System.arraycopy(c1167r3.f3606EJ, 0, bArr, c1167r.f3607EK + c1167r2.f3607EK, c1167r3.f3607EK);
        C1418z c1418z = new C1418z(c1167r2.f3606EJ, 0, c1167r2.f3607EK);
        c1418z.m6115bR(44);
        int m6114bQ = c1418z.m6114bQ(3);
        c1418z.m6121ph();
        c1418z.m6115bR(88);
        c1418z.m6115bR(8);
        int i2 = 0;
        for (int i3 = 0; i3 < m6114bQ; i3++) {
            if (c1418z.m6117ik()) {
                i2 += 89;
            }
            if (c1418z.m6117ik()) {
                i2 += 8;
            }
        }
        c1418z.m6115bR(i2);
        if (m6114bQ > 0) {
            c1418z.m6115bR((8 - m6114bQ) * 2);
        }
        c1418z.m6119pM();
        int m6119pM = c1418z.m6119pM();
        if (m6119pM == 3) {
            c1418z.m6121ph();
        }
        int m6119pM2 = c1418z.m6119pM();
        int m6119pM3 = c1418z.m6119pM();
        if (c1418z.m6117ik()) {
            int m6119pM4 = c1418z.m6119pM();
            int m6119pM5 = c1418z.m6119pM();
            int m6119pM6 = c1418z.m6119pM();
            int m6119pM7 = c1418z.m6119pM();
            m6119pM2 -= ((m6119pM == 1 || m6119pM == 2) ? 2 : 1) * (m6119pM4 + m6119pM5);
            m6119pM3 -= (m6119pM == 1 ? 2 : 1) * (m6119pM6 + m6119pM7);
        }
        c1418z.m6119pM();
        c1418z.m6119pM();
        int m6119pM8 = c1418z.m6119pM();
        for (int i4 = c1418z.m6117ik() ? 0 : m6114bQ; i4 <= m6114bQ; i4++) {
            c1418z.m6119pM();
            c1418z.m6119pM();
            c1418z.m6119pM();
        }
        c1418z.m6119pM();
        c1418z.m6119pM();
        c1418z.m6119pM();
        c1418z.m6119pM();
        c1418z.m6119pM();
        c1418z.m6119pM();
        if (c1418z.m6117ik() && c1418z.m6117ik()) {
            m4394a(c1418z);
        }
        c1418z.m6115bR(2);
        if (c1418z.m6117ik()) {
            c1418z.m6115bR(8);
            c1418z.m6119pM();
            c1418z.m6119pM();
            c1418z.m6121ph();
        }
        m4396b(c1418z);
        if (c1418z.m6117ik()) {
            for (int i5 = 0; i5 < c1418z.m6119pM(); i5++) {
                c1418z.m6115bR(m6119pM8 + 4 + 1);
            }
        }
        c1418z.m6115bR(2);
        float f2 = 1.0f;
        if (c1418z.m6117ik()) {
            if (c1418z.m6117ik()) {
                int m6114bQ2 = c1418z.m6114bQ(8);
                if (m6114bQ2 == 255) {
                    int m6114bQ3 = c1418z.m6114bQ(16);
                    int m6114bQ4 = c1418z.m6114bQ(16);
                    if (m6114bQ3 != 0 && m6114bQ4 != 0) {
                        f2 = m6114bQ3 / m6114bQ4;
                    }
                } else if (m6114bQ2 < C1414v.acq.length) {
                    f2 = C1414v.acq[m6114bQ2];
                } else {
                    C1409q.m6001h("H265Reader", "Unexpected aspect_ratio_idc value: " + m6114bQ2);
                }
            }
            if (c1418z.m6117ik()) {
                c1418z.m6121ph();
            }
            if (c1418z.m6117ik()) {
                c1418z.m6115bR(4);
                if (c1418z.m6117ik()) {
                    c1418z.m6115bR(24);
                }
            }
            if (c1418z.m6117ik()) {
                c1418z.m6119pM();
                c1418z.m6119pM();
            }
            c1418z.m6121ph();
            if (c1418z.m6117ik()) {
                m6119pM3 *= 2;
            }
        }
        c1418z.m6122s(c1167r2.f3606EJ, 0, c1167r2.f3607EK);
        c1418z.m6115bR(24);
        return new C1468v.a().m6706g(str).m6711m(MimeTypes.VIDEO_H265).m6709k(C1397e.m5942c(c1418z)).m6687J(m6119pM2).m6688K(m6119pM3).m6705e(f2).m6703c(Collections.singletonList(bArr)).m6702bT();
    }

    /* renamed from: a */
    private static void m4394a(C1418z c1418z) {
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = 0;
            while (i3 < 6) {
                int i4 = 1;
                if (!c1418z.m6117ik()) {
                    c1418z.m6119pM();
                } else {
                    int min = Math.min(64, 1 << ((i2 << 1) + 4));
                    if (i2 > 1) {
                        c1418z.m6120pN();
                    }
                    for (int i5 = 0; i5 < min; i5++) {
                        c1418z.m6120pN();
                    }
                }
                if (i2 == 3) {
                    i4 = 3;
                }
                i3 += i4;
            }
        }
    }

    /* renamed from: b */
    private static void m4396b(C1418z c1418z) {
        int m6119pM = c1418z.m6119pM();
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < m6119pM; i3++) {
            if (i3 != 0) {
                z = c1418z.m6117ik();
            }
            if (z) {
                c1418z.m6121ph();
                c1418z.m6119pM();
                for (int i4 = 0; i4 <= i2; i4++) {
                    if (c1418z.m6117ik()) {
                        c1418z.m6121ph();
                    }
                }
            } else {
                int m6119pM2 = c1418z.m6119pM();
                int m6119pM3 = c1418z.m6119pM();
                int i5 = m6119pM2 + m6119pM3;
                for (int i6 = 0; i6 < m6119pM2; i6++) {
                    c1418z.m6119pM();
                    c1418z.m6121ph();
                }
                for (int i7 = 0; i7 < m6119pM3; i7++) {
                    c1418z.m6119pM();
                    c1418z.m6121ph();
                }
                i2 = i5;
            }
        }
    }

    /* renamed from: jm */
    private void m4398jm() {
        C1383a.m5792N(this.f3550wl);
        C1392ai.m5848R(this.f3545Ei);
    }

    /* renamed from: com.applovin.exoplayer2.e.i.n$a */
    private static final class a {

        /* renamed from: DP */
        private long f3551DP;

        /* renamed from: Da */
        private long f3552Da;

        /* renamed from: Dl */
        private long f3553Dl;

        /* renamed from: Dm */
        private boolean f3554Dm;

        /* renamed from: Dv */
        private boolean f3555Dv;

        /* renamed from: Em */
        private long f3556Em;

        /* renamed from: En */
        private boolean f3557En;

        /* renamed from: Eo */
        private int f3558Eo;

        /* renamed from: Ep */
        private boolean f3559Ep;

        /* renamed from: Eq */
        private boolean f3560Eq;

        /* renamed from: Er */
        private boolean f3561Er;

        /* renamed from: Es */
        private boolean f3562Es;

        /* renamed from: wl */
        private final InterfaceC1194x f3563wl;

        /* renamed from: cy */
        private static boolean m4400cy(int i2) {
            return (32 <= i2 && i2 <= 35) || i2 == 39;
        }

        /* renamed from: cz */
        private static boolean m4401cz(int i2) {
            return i2 < 32 || i2 == 40;
        }

        public a(InterfaceC1194x interfaceC1194x) {
            this.f3563wl = interfaceC1194x;
        }

        /* renamed from: Y */
        public void m4402Y() {
            this.f3559Ep = false;
            this.f3560Eq = false;
            this.f3561Er = false;
            this.f3555Dv = false;
            this.f3562Es = false;
        }

        /* renamed from: a */
        public void m4403a(long j2, int i2, int i3, long j3, boolean z) {
            this.f3560Eq = false;
            this.f3561Er = false;
            this.f3551DP = j3;
            this.f3558Eo = 0;
            this.f3556Em = j2;
            if (!m4401cz(i3)) {
                if (this.f3555Dv && !this.f3562Es) {
                    if (z) {
                        m4399cw(i2);
                    }
                    this.f3555Dv = false;
                }
                if (m4400cy(i3)) {
                    this.f3561Er = !this.f3562Es;
                    this.f3562Es = true;
                }
            }
            boolean z2 = i3 >= 16 && i3 <= 21;
            this.f3557En = z2;
            this.f3559Ep = z2 || i3 <= 9;
        }

        /* renamed from: h */
        public void m4405h(byte[] bArr, int i2, int i3) {
            if (this.f3559Ep) {
                int i4 = this.f3558Eo;
                int i5 = (i2 + 2) - i4;
                if (i5 < i3) {
                    this.f3560Eq = (bArr[i5] & 128) != 0;
                    this.f3559Ep = false;
                } else {
                    this.f3558Eo = i4 + (i3 - i2);
                }
            }
        }

        /* renamed from: b */
        public void m4404b(long j2, int i2, boolean z) {
            if (this.f3562Es && this.f3560Eq) {
                this.f3554Dm = this.f3557En;
                this.f3562Es = false;
            } else if (this.f3561Er || this.f3560Eq) {
                if (z && this.f3555Dv) {
                    m4399cw(i2 + ((int) (j2 - this.f3556Em)));
                }
                this.f3553Dl = this.f3556Em;
                this.f3552Da = this.f3551DP;
                this.f3554Dm = this.f3557En;
                this.f3555Dv = true;
            }
        }

        /* renamed from: cw */
        private void m4399cw(int i2) {
            long j2 = this.f3552Da;
            if (j2 == C7963C.TIME_UNSET) {
                return;
            }
            boolean z = this.f3554Dm;
            this.f3563wl.mo4058a(j2, z ? 1 : 0, (int) (this.f3556Em - this.f3553Dl), i2, null);
        }
    }
}
