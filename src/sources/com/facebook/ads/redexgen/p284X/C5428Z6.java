package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Z6 */
/* loaded from: assets/audience_network.dex */
public class C5428Z6 implements InterfaceC35503w {
    public final /* synthetic */ C4149ED A00;

    public C5428Z6(C4149ED c4149ed) {
        this.A00 = c4149ed;
    }

    private final void A00(C35513x c35513x) {
        switch (c35513x.A00) {
            case 1:
                this.A00.A06.A1Q(this.A00, c35513x.A02, c35513x.A01);
                break;
            case 2:
                this.A00.A06.A1R(this.A00, c35513x.A02, c35513x.A01);
                break;
            case 4:
                this.A00.A06.A1T(this.A00, c35513x.A02, c35513x.A01, c35513x.A03);
                break;
            case 8:
                this.A00.A06.A1S(this.A00, c35513x.A02, c35513x.A01, 1);
                break;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35503w
    public final AbstractC36094u A5e(int i2) {
        AbstractC36094u A1G = this.A00.A1G(i2, true);
        if (A1G == null || this.A00.A01.A0K(A1G.A0H)) {
            return null;
        }
        return A1G;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35503w
    public final void A9z(int i2, int i3, Object obj) {
        this.A00.A1g(i2, i3, obj);
        this.A00.A0H = true;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35503w
    public final void AAJ(int i2, int i3) {
        this.A00.A1d(i2, i3);
        this.A00.A0G = true;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35503w
    public final void AAK(int i2, int i3) {
        this.A00.A1e(i2, i3);
        this.A00.A0G = true;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35503w
    public final void AAL(int i2, int i3) {
        this.A00.A1h(i2, i3, true);
        this.A00.A0G = true;
        this.A00.A0s.A00 += i3;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35503w
    public final void AAM(int i2, int i3) {
        this.A00.A1h(i2, i3, false);
        this.A00.A0G = true;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35503w
    public final void AB4(C35513x c35513x) {
        A00(c35513x);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35503w
    public final void AB6(C35513x c35513x) {
        A00(c35513x);
    }
}
