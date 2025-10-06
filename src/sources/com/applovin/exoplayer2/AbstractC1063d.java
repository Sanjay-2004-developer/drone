package com.applovin.exoplayer2;

import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.InterfaceC0896an;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.d */
/* loaded from: classes.dex */
public abstract class AbstractC1063d implements InterfaceC0896an {

    /* renamed from: U */
    protected final AbstractC0935ba.c f2605U = new AbstractC0935ba.c();

    protected AbstractC1063d() {
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: n */
    public final boolean mo2713n(int i2) {
        return mo2678aA().m2721X(i2);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: v */
    public final boolean mo2715v() {
        return mo2679aB() == 3 && mo2682aE() && mo2680aC() == 0;
    }

    /* renamed from: w */
    public final void m3645w() {
        m3644o(mo2689aL());
    }

    /* renamed from: o */
    public final void m3644o(int i2) {
        mo2674a(i2, C7963C.TIME_UNSET);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: b */
    public final void mo2706b(long j2) {
        mo2674a(mo2689aL(), j2);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: x */
    public final void mo2716x() {
        m3634c(-mo2685aH());
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: y */
    public final void mo2717y() {
        m3634c(mo2686aI());
    }

    /* renamed from: z */
    public final boolean m3646z() {
        return m3639G() != -1;
    }

    /* renamed from: A */
    public final void m3635A() {
        int m3639G = m3639G();
        if (m3639G != -1) {
            m3644o(m3639G);
        }
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: B */
    public final void mo2671B() {
        if (mo2701aX().isEmpty() || mo2693aP()) {
            return;
        }
        boolean m3646z = m3646z();
        if (m3641I() && !mo2673J()) {
            if (m3646z) {
                m3635A();
            }
        } else if (m3646z && mo2691aN() <= mo2687aJ()) {
            m3635A();
        } else {
            mo2706b(0L);
        }
    }

    /* renamed from: C */
    public final boolean m3636C() {
        return m3638F() != -1;
    }

    /* renamed from: D */
    public final void m3637D() {
        int m3638F = m3638F();
        if (m3638F != -1) {
            m3644o(m3638F);
        }
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: E */
    public final void mo2672E() {
        if (mo2701aX().isEmpty() || mo2693aP()) {
            return;
        }
        if (m3636C()) {
            m3637D();
        } else if (m3641I() && m3640H()) {
            m3645w();
        }
    }

    /* renamed from: F */
    public final int m3638F() {
        AbstractC0935ba aX = mo2701aX();
        if (aX.isEmpty()) {
            return -1;
        }
        return aX.mo2215a(mo2689aL(), m3633L(), mo2684aG());
    }

    /* renamed from: G */
    public final int m3639G() {
        AbstractC0935ba aX = mo2701aX();
        if (aX.isEmpty()) {
            return -1;
        }
        return aX.mo2219b(mo2689aL(), m3633L(), mo2684aG());
    }

    /* renamed from: H */
    public final boolean m3640H() {
        AbstractC0935ba aX = mo2701aX();
        return !aX.isEmpty() && aX.m3204a(mo2689aL(), this.f2605U).f2250iN;
    }

    /* renamed from: I */
    public final boolean m3641I() {
        AbstractC0935ba aX = mo2701aX();
        return !aX.isEmpty() && aX.m3204a(mo2689aL(), this.f2605U).m3234dn();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: J */
    public final boolean mo2673J() {
        AbstractC0935ba aX = mo2701aX();
        return !aX.isEmpty() && aX.m3204a(mo2689aL(), this.f2605U).f2249iM;
    }

    /* renamed from: K */
    public final long m3642K() {
        AbstractC0935ba aX = mo2701aX();
        return aX.isEmpty() ? C7963C.TIME_UNSET : aX.m3204a(mo2689aL(), this.f2605U).m3232dl();
    }

    /* renamed from: a */
    protected InterfaceC0896an.a m3643a(InterfaceC0896an.a aVar) {
        return new InterfaceC0896an.a.C9408a().m2724c(aVar).m2726d(3, !mo2693aP()).m2726d(4, mo2673J() && !mo2693aP()).m2726d(5, m3646z() && !mo2693aP()).m2726d(6, !mo2701aX().isEmpty() && (m3646z() || !m3641I() || mo2673J()) && !mo2693aP()).m2726d(7, m3636C() && !mo2693aP()).m2726d(8, !mo2701aX().isEmpty() && (m3636C() || (m3641I() && m3640H())) && !mo2693aP()).m2726d(9, !mo2693aP()).m2726d(10, mo2673J() && !mo2693aP()).m2726d(11, mo2673J() && !mo2693aP()).m2725cC();
    }

    /* renamed from: L */
    private int m3633L() {
        int aF = mo2683aF();
        if (aF == 1) {
            return 0;
        }
        return aF;
    }

    /* renamed from: c */
    private void m3634c(long j2) {
        long aN = mo2691aN() + j2;
        long aM = mo2690aM();
        if (aM != C7963C.TIME_UNSET) {
            aN = Math.min(aN, aM);
        }
        mo2706b(Math.max(aN, 0L));
    }
}
