package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p063l.C1390ag;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.e.i.v */
/* loaded from: classes.dex */
final class C1171v {

    /* renamed from: EV */
    private boolean f3627EV;

    /* renamed from: EW */
    private boolean f3628EW;

    /* renamed from: EX */
    private boolean f3629EX;

    /* renamed from: EU */
    private final C1390ag f3626EU = new C1390ag(0);

    /* renamed from: EY */
    private long f3630EY = C7963C.TIME_UNSET;

    /* renamed from: EZ */
    private long f3631EZ = C7963C.TIME_UNSET;

    /* renamed from: fH */
    private long f3632fH = C7963C.TIME_UNSET;

    /* renamed from: CB */
    private final C1417y f3625CB = new C1417y();

    C1171v() {
    }

    /* renamed from: jt */
    public boolean m4442jt() {
        return this.f3627EV;
    }

    /* renamed from: ju */
    public C1390ag m4443ju() {
        return this.f3626EU;
    }

    /* renamed from: j */
    public int m4441j(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        if (!this.f3629EX) {
            return m4439l(interfaceC1143i, c1191u);
        }
        if (this.f3631EZ == C7963C.TIME_UNSET) {
            return m4436Y(interfaceC1143i);
        }
        if (!this.f3628EW) {
            return m4438k(interfaceC1143i, c1191u);
        }
        long j2 = this.f3630EY;
        if (j2 == C7963C.TIME_UNSET) {
            return m4436Y(interfaceC1143i);
        }
        long m5833br = this.f3626EU.m5833br(this.f3631EZ) - this.f3626EU.m5833br(j2);
        this.f3632fH = m5833br;
        if (m5833br < 0) {
            C1409q.m6001h("PsDurationReader", "Invalid duration: " + this.f3632fH + ". Using TIME_UNSET instead.");
            this.f3632fH = C7963C.TIME_UNSET;
        }
        return m4436Y(interfaceC1143i);
    }

    /* renamed from: dd */
    public long m4440dd() {
        return this.f3632fH;
    }

    /* renamed from: T */
    public static long m4433T(C1417y c1417y) {
        int m6080il = c1417y.m6080il();
        if (c1417y.m6093pj() < 9) {
            return C7963C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        c1417y.m6110r(bArr, 0, 9);
        c1417y.m6077fx(m6080il);
        return !m4431C(bArr) ? C7963C.TIME_UNSET : m4432D(bArr);
    }

    /* renamed from: Y */
    private int m4436Y(InterfaceC1143i interfaceC1143i) {
        this.f3625CB.m6068I(C1392ai.ada);
        this.f3627EV = true;
        interfaceC1143i.mo3953ic();
        return 0;
    }

    /* renamed from: k */
    private int m4438k(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        int min = (int) Math.min(20000L, interfaceC1143i.mo3927if());
        long j2 = 0;
        if (interfaceC1143i.mo3926ie() != j2) {
            c1191u.f3732uc = j2;
            return 1;
        }
        this.f3625CB.m6069U(min);
        interfaceC1143i.mo3953ic();
        interfaceC1143i.mo3951c(this.f3625CB.m6079hO(), 0, min);
        this.f3630EY = m4434U(this.f3625CB);
        this.f3628EW = true;
        return 0;
    }

    /* renamed from: U */
    private long m4434U(C1417y c1417y) {
        int m6094pk = c1417y.m6094pk();
        for (int m6080il = c1417y.m6080il(); m6080il < m6094pk - 3; m6080il++) {
            if (m4437d(c1417y.m6079hO(), m6080il) == 442) {
                c1417y.m6077fx(m6080il + 4);
                long m4433T = m4433T(c1417y);
                if (m4433T != C7963C.TIME_UNSET) {
                    return m4433T;
                }
            }
        }
        return C7963C.TIME_UNSET;
    }

    /* renamed from: l */
    private int m4439l(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        long mo3927if = interfaceC1143i.mo3927if();
        int min = (int) Math.min(20000L, mo3927if);
        long j2 = mo3927if - min;
        if (interfaceC1143i.mo3926ie() != j2) {
            c1191u.f3732uc = j2;
            return 1;
        }
        this.f3625CB.m6069U(min);
        interfaceC1143i.mo3953ic();
        interfaceC1143i.mo3951c(this.f3625CB.m6079hO(), 0, min);
        this.f3631EZ = m4435V(this.f3625CB);
        this.f3629EX = true;
        return 0;
    }

    /* renamed from: V */
    private long m4435V(C1417y c1417y) {
        int m6080il = c1417y.m6080il();
        for (int m6094pk = c1417y.m6094pk() - 4; m6094pk >= m6080il; m6094pk--) {
            if (m4437d(c1417y.m6079hO(), m6094pk) == 442) {
                c1417y.m6077fx(m6094pk + 4);
                long m4433T = m4433T(c1417y);
                if (m4433T != C7963C.TIME_UNSET) {
                    return m4433T;
                }
            }
        }
        return C7963C.TIME_UNSET;
    }

    /* renamed from: d */
    private int m4437d(byte[] bArr, int i2) {
        return (bArr[i2 + 3] & 255) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
    }

    /* renamed from: C */
    private static boolean m4431C(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    /* renamed from: D */
    private static long m4432D(byte[] bArr) {
        byte b2 = bArr[0];
        long j2 = (((b2 & 56) >> 3) << 30) | ((b2 & 3) << 28) | ((bArr[1] & 255) << 20);
        byte b3 = bArr[2];
        return j2 | (((b3 & 248) >> 3) << 15) | ((b3 & 3) << 13) | ((bArr[3] & 255) << 5) | ((bArr[4] & 248) >> 3);
    }
}
