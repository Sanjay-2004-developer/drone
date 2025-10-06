package com.applovin.exoplayer2;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

@Deprecated
/* renamed from: com.applovin.exoplayer2.j */
/* loaded from: classes.dex */
public class C1341j implements InterfaceC1288i {

    /* renamed from: ap */
    private final long f4759ap = C7963C.TIME_UNSET;

    /* renamed from: ao */
    private final long f4758ao = C7963C.TIME_UNSET;

    /* renamed from: aq */
    private final boolean f4760aq = false;

    @Override // com.applovin.exoplayer2.InterfaceC1288i
    /* renamed from: a */
    public boolean mo5142a(InterfaceC0896an interfaceC0896an) {
        interfaceC0896an.mo2681aD();
        return true;
    }

    @Override // com.applovin.exoplayer2.InterfaceC1288i
    /* renamed from: a */
    public boolean mo5145a(InterfaceC0896an interfaceC0896an, boolean z) {
        interfaceC0896an.mo2711k(z);
        return true;
    }

    @Override // com.applovin.exoplayer2.InterfaceC1288i
    /* renamed from: a */
    public boolean mo5144a(InterfaceC0896an interfaceC0896an, int i2, long j2) {
        interfaceC0896an.mo2674a(i2, j2);
        return true;
    }

    @Override // com.applovin.exoplayer2.InterfaceC1288i
    /* renamed from: b */
    public boolean mo5148b(InterfaceC0896an interfaceC0896an) {
        interfaceC0896an.mo2671B();
        return true;
    }

    @Override // com.applovin.exoplayer2.InterfaceC1288i
    /* renamed from: c */
    public boolean mo5150c(InterfaceC0896an interfaceC0896an) {
        interfaceC0896an.mo2672E();
        return true;
    }

    @Override // com.applovin.exoplayer2.InterfaceC1288i
    /* renamed from: d */
    public boolean mo5151d(InterfaceC0896an interfaceC0896an) {
        if (!this.f4760aq) {
            interfaceC0896an.mo2716x();
            return true;
        }
        if (!mo5146aj() || !interfaceC0896an.mo2673J()) {
            return true;
        }
        m5521a(interfaceC0896an, -this.f4758ao);
        return true;
    }

    @Override // com.applovin.exoplayer2.InterfaceC1288i
    /* renamed from: e */
    public boolean mo5152e(InterfaceC0896an interfaceC0896an) {
        if (!this.f4760aq) {
            interfaceC0896an.mo2717y();
            return true;
        }
        if (!mo5147ak() || !interfaceC0896an.mo2673J()) {
            return true;
        }
        m5521a(interfaceC0896an, this.f4759ap);
        return true;
    }

    @Override // com.applovin.exoplayer2.InterfaceC1288i
    /* renamed from: a */
    public boolean mo5143a(InterfaceC0896an interfaceC0896an, int i2) {
        interfaceC0896an.mo2714u(i2);
        return true;
    }

    @Override // com.applovin.exoplayer2.InterfaceC1288i
    /* renamed from: b */
    public boolean mo5149b(InterfaceC0896an interfaceC0896an, boolean z) {
        interfaceC0896an.mo2712l(z);
        return true;
    }

    @Override // com.applovin.exoplayer2.InterfaceC1288i
    /* renamed from: aj */
    public boolean mo5146aj() {
        return !this.f4760aq || this.f4758ao > 0;
    }

    @Override // com.applovin.exoplayer2.InterfaceC1288i
    /* renamed from: ak */
    public boolean mo5147ak() {
        return !this.f4760aq || this.f4759ap > 0;
    }

    /* renamed from: a */
    private static void m5521a(InterfaceC0896an interfaceC0896an, long j2) {
        long mo2691aN = interfaceC0896an.mo2691aN() + j2;
        long mo2690aM = interfaceC0896an.mo2690aM();
        if (mo2690aM != C7963C.TIME_UNSET) {
            mo2691aN = Math.min(mo2691aN, mo2690aM);
        }
        interfaceC0896an.mo2706b(Math.max(mo2691aN, 0L));
    }
}
