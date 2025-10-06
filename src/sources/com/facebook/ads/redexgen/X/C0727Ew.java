package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Ew, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0727Ew extends AbstractC1273a9 {
    public C0727Ew(YA ya, C04191r c04191r) {
        super(ya, c04191r);
    }

    private C1270a6 A00(Runnable runnable) {
        return new C1270a6(this, runnable);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1273a9
    public final C1C A0F() {
        C1309aj successfullyLoadedAdapter = (C1309aj) this.A01;
        if (successfullyLoadedAdapter != null) {
            return successfullyLoadedAdapter.A09();
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1273a9
    public final void A0L() {
        C1309aj interstitialAdapter = (C1309aj) this.A01;
        interstitialAdapter.A0B();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1273a9
    public final void A0N(InterfaceC03900o interfaceC03900o, C8F c8f, C8D c8d, C04201s c04201s) {
        C1309aj c1309aj = (C1309aj) interfaceC03900o;
        C1271a7 c1271a7 = new C1271a7(this, c04201s, c1309aj);
        A0E().postDelayed(c1271a7, c8f.A05().A05());
        c1309aj.A0A(this.A0B, A00(c1271a7), c04201s, this.A07.A0A, this.A07.A04, this.A07.A05, this.A07.A02);
    }
}
