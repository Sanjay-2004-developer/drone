package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p063l.C1390ag;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.e.i.ab */
/* loaded from: classes.dex */
final class C1146ab {

    /* renamed from: EV */
    private boolean f3308EV;

    /* renamed from: Fq */
    private final int f3310Fq;

    /* renamed from: Fr */
    private boolean f3311Fr;

    /* renamed from: Fs */
    private boolean f3312Fs;

    /* renamed from: Fo */
    private final C1390ag f3309Fo = new C1390ag(0);

    /* renamed from: Ft */
    private long f3313Ft = C7963C.TIME_UNSET;

    /* renamed from: Fu */
    private long f3314Fu = C7963C.TIME_UNSET;

    /* renamed from: fH */
    private long f3315fH = C7963C.TIME_UNSET;

    /* renamed from: CB */
    private final C1417y f3307CB = new C1417y();

    C1146ab(int i2) {
        this.f3310Fq = i2;
    }

    /* renamed from: jt */
    public boolean m4278jt() {
        return this.f3308EV;
    }

    /* renamed from: a */
    public int m4276a(InterfaceC1143i interfaceC1143i, C1191u c1191u, int i2) throws IOException {
        if (i2 <= 0) {
            return m4271Y(interfaceC1143i);
        }
        if (!this.f3312Fs) {
            return m4273c(interfaceC1143i, c1191u, i2);
        }
        if (this.f3314Fu == C7963C.TIME_UNSET) {
            return m4271Y(interfaceC1143i);
        }
        if (!this.f3311Fr) {
            return m4272b(interfaceC1143i, c1191u, i2);
        }
        long j2 = this.f3313Ft;
        if (j2 == C7963C.TIME_UNSET) {
            return m4271Y(interfaceC1143i);
        }
        long m5833br = this.f3309Fo.m5833br(this.f3314Fu) - this.f3309Fo.m5833br(j2);
        this.f3315fH = m5833br;
        if (m5833br < 0) {
            C1409q.m6001h("TsDurationReader", "Invalid duration: " + this.f3315fH + ". Using TIME_UNSET instead.");
            this.f3315fH = C7963C.TIME_UNSET;
        }
        return m4271Y(interfaceC1143i);
    }

    /* renamed from: dd */
    public long m4277dd() {
        return this.f3315fH;
    }

    /* renamed from: jv */
    public C1390ag m4279jv() {
        return this.f3309Fo;
    }

    /* renamed from: Y */
    private int m4271Y(InterfaceC1143i interfaceC1143i) {
        this.f3307CB.m6068I(C1392ai.ada);
        this.f3308EV = true;
        interfaceC1143i.mo3953ic();
        return 0;
    }

    /* renamed from: b */
    private int m4272b(InterfaceC1143i interfaceC1143i, C1191u c1191u, int i2) throws IOException {
        int min = (int) Math.min(this.f3310Fq, interfaceC1143i.mo3927if());
        long j2 = 0;
        if (interfaceC1143i.mo3926ie() != j2) {
            c1191u.f3732uc = j2;
            return 1;
        }
        this.f3307CB.m6069U(min);
        interfaceC1143i.mo3953ic();
        interfaceC1143i.mo3951c(this.f3307CB.m6079hO(), 0, min);
        this.f3313Ft = m4274q(this.f3307CB, i2);
        this.f3311Fr = true;
        return 0;
    }

    /* renamed from: q */
    private long m4274q(C1417y c1417y, int i2) {
        int m6094pk = c1417y.m6094pk();
        for (int m6080il = c1417y.m6080il(); m6080il < m6094pk; m6080il++) {
            if (c1417y.m6079hO()[m6080il] == 71) {
                long m4315f = C1149ae.m4315f(c1417y, m6080il, i2);
                if (m4315f != C7963C.TIME_UNSET) {
                    return m4315f;
                }
            }
        }
        return C7963C.TIME_UNSET;
    }

    /* renamed from: c */
    private int m4273c(InterfaceC1143i interfaceC1143i, C1191u c1191u, int i2) throws IOException {
        long mo3927if = interfaceC1143i.mo3927if();
        int min = (int) Math.min(this.f3310Fq, mo3927if);
        long j2 = mo3927if - min;
        if (interfaceC1143i.mo3926ie() != j2) {
            c1191u.f3732uc = j2;
            return 1;
        }
        this.f3307CB.m6069U(min);
        interfaceC1143i.mo3953ic();
        interfaceC1143i.mo3951c(this.f3307CB.m6079hO(), 0, min);
        this.f3314Fu = m4275r(this.f3307CB, i2);
        this.f3312Fs = true;
        return 0;
    }

    /* renamed from: r */
    private long m4275r(C1417y c1417y, int i2) {
        int m6080il = c1417y.m6080il();
        int m6094pk = c1417y.m6094pk();
        for (int i3 = m6094pk - 188; i3 >= m6080il; i3--) {
            if (C1149ae.m4314a(c1417y.m6079hO(), m6080il, m6094pk, i3)) {
                long m4315f = C1149ae.m4315f(c1417y, i3, i2);
                if (m4315f != C7963C.TIME_UNSET) {
                    return m4315f;
                }
            }
        }
        return C7963C.TIME_UNSET;
    }
}
