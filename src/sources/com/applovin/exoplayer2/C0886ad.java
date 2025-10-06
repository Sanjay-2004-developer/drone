package com.applovin.exoplayer2;

import com.applovin.exoplayer2.p048h.C1259ad;
import com.applovin.exoplayer2.p048h.C1265d;
import com.applovin.exoplayer2.p048h.C1268g;
import com.applovin.exoplayer2.p048h.InterfaceC1275n;
import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p048h.InterfaceC1285x;
import com.applovin.exoplayer2.p061j.AbstractC1351j;
import com.applovin.exoplayer2.p061j.C1352k;
import com.applovin.exoplayer2.p061j.InterfaceC1345d;
import com.applovin.exoplayer2.p062k.InterfaceC1357b;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1409q;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.ad */
/* loaded from: classes.dex */
final class C0886ad {

    /* renamed from: bC */
    private final AbstractC1351j f1714bC;

    /* renamed from: ch */
    public final Object f1715ch;

    /* renamed from: ck */
    private final InterfaceC0901as[] f1716ck;

    /* renamed from: cs */
    private final C0890ah f1717cs;

    /* renamed from: fA */
    private C0886ad f1718fA;

    /* renamed from: fB */
    private C1259ad f1719fB = C1259ad.f4125NG;

    /* renamed from: fC */
    private C1352k f1720fC;

    /* renamed from: fD */
    private long f1721fD;

    /* renamed from: ft */
    public final InterfaceC1275n f1722ft;

    /* renamed from: fu */
    public final InterfaceC1285x[] f1723fu;

    /* renamed from: fv */
    public boolean f1724fv;

    /* renamed from: fw */
    public boolean f1725fw;

    /* renamed from: fx */
    public C0887ae f1726fx;

    /* renamed from: fy */
    public boolean f1727fy;

    /* renamed from: fz */
    private final boolean[] f1728fz;

    public C0886ad(InterfaceC0901as[] interfaceC0901asArr, long j2, AbstractC1351j abstractC1351j, InterfaceC1357b interfaceC1357b, C0890ah c0890ah, C0887ae c0887ae, C1352k c1352k) {
        this.f1716ck = interfaceC0901asArr;
        this.f1721fD = j2;
        this.f1714bC = abstractC1351j;
        this.f1717cs = c0890ah;
        this.f1715ch = c0887ae.f1730fE.f4206gM;
        this.f1726fx = c0887ae;
        this.f1720fC = c1352k;
        this.f1723fu = new InterfaceC1285x[interfaceC0901asArr.length];
        this.f1728fz = new boolean[interfaceC0901asArr.length];
        this.f1722ft = m2551a(c0887ae.f1730fE, c0890ah, interfaceC1357b, c0887ae.f1731fF, c0887ae.f1732fG);
    }

    /* renamed from: q */
    public long m2572q(long j2) {
        return j2 + m2563cd();
    }

    /* renamed from: r */
    public long m2573r(long j2) {
        return j2 - m2563cd();
    }

    /* renamed from: cd */
    public long m2563cd() {
        return this.f1721fD;
    }

    /* renamed from: s */
    public void m2574s(long j2) {
        this.f1721fD = j2;
    }

    /* renamed from: ce */
    public long m2564ce() {
        return this.f1726fx.f1731fF + this.f1721fD;
    }

    /* renamed from: cf */
    public boolean m2565cf() {
        return this.f1724fv && (!this.f1725fw || this.f1722ft.mo4949cg() == Long.MIN_VALUE);
    }

    /* renamed from: cg */
    public long m2566cg() {
        if (!this.f1724fv) {
            return this.f1726fx.f1731fF;
        }
        long mo4949cg = this.f1725fw ? this.f1722ft.mo4949cg() : Long.MIN_VALUE;
        return mo4949cg == Long.MIN_VALUE ? this.f1726fx.f1733fH : mo4949cg;
    }

    /* renamed from: ch */
    public long m2567ch() {
        if (this.f1724fv) {
            return this.f1722ft.mo4950ch();
        }
        return 0L;
    }

    /* renamed from: a */
    public void m2560a(float f2, AbstractC0935ba abstractC0935ba) throws C1446p {
        this.f1724fv = true;
        this.f1719fB = this.f1722ft.mo4951cj();
        C1352k m2562b = m2562b(f2, abstractC0935ba);
        long j2 = this.f1726fx.f1731fF;
        if (this.f1726fx.f1733fH != C7963C.TIME_UNSET && j2 >= this.f1726fx.f1733fH) {
            j2 = Math.max(0L, this.f1726fx.f1733fH - 1);
        }
        long m2558a = m2558a(m2562b, j2, false);
        this.f1721fD += this.f1726fx.f1731fF - m2558a;
        this.f1726fx = this.f1726fx.m2577v(m2558a);
    }

    /* renamed from: t */
    public void m2575t(long j2) {
        C1383a.checkState(m2557co());
        if (this.f1724fv) {
            this.f1722ft.mo4957t(m2573r(j2));
        }
    }

    /* renamed from: u */
    public void m2576u(long j2) {
        C1383a.checkState(m2557co());
        this.f1722ft.mo4947aR(m2573r(j2));
    }

    /* renamed from: b */
    public C1352k m2562b(float f2, AbstractC0935ba abstractC0935ba) throws C1446p {
        C1352k mo5623a = this.f1714bC.mo5623a(this.f1716ck, m2569cj(), this.f1726fx.f1730fE, abstractC0935ba);
        for (InterfaceC1345d interfaceC1345d : mo5623a.f4928VE) {
            if (interfaceC1345d != null) {
                interfaceC1345d.mo5529v(f2);
            }
        }
        return mo5623a;
    }

    /* renamed from: a */
    public long m2558a(C1352k c1352k, long j2, boolean z) {
        return m2559a(c1352k, j2, z, new boolean[this.f1716ck.length]);
    }

    /* renamed from: a */
    public long m2559a(C1352k c1352k, long j2, boolean z, boolean[] zArr) {
        int i2 = 0;
        while (true) {
            boolean z2 = true;
            if (i2 >= c1352k.f4930fR) {
                break;
            }
            boolean[] zArr2 = this.f1728fz;
            if (z || !c1352k.m5658a(this.f1720fC, i2)) {
                z2 = false;
            }
            zArr2[i2] = z2;
            i2++;
        }
        m2553a(this.f1723fu);
        m2556cn();
        this.f1720fC = c1352k;
        m2555cm();
        long mo4942a = this.f1722ft.mo4942a(c1352k.f4928VE, this.f1728fz, this.f1723fu, zArr, j2);
        m2554b(this.f1723fu);
        this.f1725fw = false;
        int i3 = 0;
        while (true) {
            InterfaceC1285x[] interfaceC1285xArr = this.f1723fu;
            if (i3 >= interfaceC1285xArr.length) {
                return mo4942a;
            }
            if (interfaceC1285xArr[i3] != null) {
                C1383a.checkState(c1352k.m5660eW(i3));
                if (this.f1716ck[i3].mo2752M() != -2) {
                    this.f1725fw = true;
                }
            } else {
                C1383a.checkState(c1352k.f4928VE[i3] == null);
            }
            i3++;
        }
    }

    public void release() {
        m2556cn();
        m2552a(this.f1717cs, this.f1722ft);
    }

    /* renamed from: a */
    public void m2561a(C0886ad c0886ad) {
        if (c0886ad == this.f1718fA) {
            return;
        }
        m2556cn();
        this.f1718fA = c0886ad;
        m2555cm();
    }

    /* renamed from: ci */
    public C0886ad m2568ci() {
        return this.f1718fA;
    }

    /* renamed from: cj */
    public C1259ad m2569cj() {
        return this.f1719fB;
    }

    /* renamed from: ck */
    public C1352k m2570ck() {
        return this.f1720fC;
    }

    /* renamed from: cl */
    public void m2571cl() {
        if (this.f1722ft instanceof C1265d) {
            ((C1265d) this.f1722ft).m4958v(0L, this.f1726fx.f1732fG == C7963C.TIME_UNSET ? Long.MIN_VALUE : this.f1726fx.f1732fG);
        }
    }

    /* renamed from: cm */
    private void m2555cm() {
        if (m2557co()) {
            for (int i2 = 0; i2 < this.f1720fC.f4930fR; i2++) {
                boolean m5660eW = this.f1720fC.m5660eW(i2);
                InterfaceC1345d interfaceC1345d = this.f1720fC.f4928VE[i2];
                if (m5660eW && interfaceC1345d != null) {
                    interfaceC1345d.enable();
                }
            }
        }
    }

    /* renamed from: cn */
    private void m2556cn() {
        if (m2557co()) {
            for (int i2 = 0; i2 < this.f1720fC.f4930fR; i2++) {
                boolean m5660eW = this.f1720fC.m5660eW(i2);
                InterfaceC1345d interfaceC1345d = this.f1720fC.f4928VE[i2];
                if (m5660eW && interfaceC1345d != null) {
                    interfaceC1345d.mo5527X();
                }
            }
        }
    }

    /* renamed from: a */
    private void m2553a(InterfaceC1285x[] interfaceC1285xArr) {
        int i2 = 0;
        while (true) {
            InterfaceC0901as[] interfaceC0901asArr = this.f1716ck;
            if (i2 >= interfaceC0901asArr.length) {
                return;
            }
            if (interfaceC0901asArr[i2].mo2752M() == -2) {
                interfaceC1285xArr[i2] = null;
            }
            i2++;
        }
    }

    /* renamed from: b */
    private void m2554b(InterfaceC1285x[] interfaceC1285xArr) {
        int i2 = 0;
        while (true) {
            InterfaceC0901as[] interfaceC0901asArr = this.f1716ck;
            if (i2 >= interfaceC0901asArr.length) {
                return;
            }
            if (interfaceC0901asArr[i2].mo2752M() == -2 && this.f1720fC.m5660eW(i2)) {
                interfaceC1285xArr[i2] = new C1268g();
            }
            i2++;
        }
    }

    /* renamed from: co */
    private boolean m2557co() {
        return this.f1718fA == null;
    }

    /* renamed from: a */
    private static InterfaceC1275n m2551a(InterfaceC1277p.a aVar, C0890ah c0890ah, InterfaceC1357b interfaceC1357b, long j2, long j3) {
        InterfaceC1275n m2633a = c0890ah.m2633a(aVar, interfaceC1357b, j2);
        return j3 != C7963C.TIME_UNSET ? new C1265d(m2633a, true, 0L, j3) : m2633a;
    }

    /* renamed from: a */
    private static void m2552a(C0890ah c0890ah, InterfaceC1275n interfaceC1275n) {
        try {
            if (interfaceC1275n instanceof C1265d) {
                c0890ah.m2640f(((C1265d) interfaceC1275n).f4139ft);
            } else {
                c0890ah.m2640f(interfaceC1275n);
            }
        } catch (RuntimeException e2) {
            C1409q.m5997c("MediaPeriodHolder", "Period release failed.", e2);
        }
    }
}
