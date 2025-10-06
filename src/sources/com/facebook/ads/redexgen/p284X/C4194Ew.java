package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Ew */
/* loaded from: assets/audience_network.dex */
public final class C4194Ew extends AbstractC5491a9 {
    public C4194Ew(C5371YA c5371ya, C34231r c34231r) {
        super(c5371ya, c34231r);
    }

    private C5488a6 A00(Runnable runnable) {
        return new C5488a6(this, runnable);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5491a9
    public final AbstractC33821C A0F() {
        C5527aj successfullyLoadedAdapter = (C5527aj) this.A01;
        if (successfullyLoadedAdapter != null) {
            return successfullyLoadedAdapter.A09();
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5491a9
    public final void A0L() {
        C5527aj interstitialAdapter = (C5527aj) this.A01;
        interstitialAdapter.A0B();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5491a9
    public final void A0N(InterfaceC33580o interfaceC33580o, C38028F c38028f, C38008D c38008d, C34241s c34241s) {
        C5527aj c5527aj = (C5527aj) interfaceC33580o;
        C5489a7 c5489a7 = new C5489a7(this, c34241s, c5527aj);
        A0E().postDelayed(c5489a7, c38028f.A05().A05());
        c5527aj.A0A(this.A0B, A00(c5489a7), c34241s, this.A07.A0A, this.A07.A04, this.A07.A05, this.A07.A02);
    }
}
