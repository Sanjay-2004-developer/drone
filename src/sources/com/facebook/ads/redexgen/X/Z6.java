package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class Z6 implements InterfaceC04743w {
    public final /* synthetic */ ED A00;

    public Z6(ED ed) {
        this.A00 = ed;
    }

    private final void A00(C04753x c04753x) {
        switch (c04753x.A00) {
            case 1:
                this.A00.A06.A1Q(this.A00, c04753x.A02, c04753x.A01);
                break;
            case 2:
                this.A00.A06.A1R(this.A00, c04753x.A02, c04753x.A01);
                break;
            case 4:
                this.A00.A06.A1T(this.A00, c04753x.A02, c04753x.A01, c04753x.A03);
                break;
            case 8:
                this.A00.A06.A1S(this.A00, c04753x.A02, c04753x.A01, 1);
                break;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04743w
    public final AbstractC04974u A5e(int i2) {
        AbstractC04974u A1G = this.A00.A1G(i2, true);
        if (A1G == null || this.A00.A01.A0K(A1G.A0H)) {
            return null;
        }
        return A1G;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04743w
    public final void A9z(int i2, int i3, Object obj) {
        this.A00.A1g(i2, i3, obj);
        this.A00.A0H = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04743w
    public final void AAJ(int i2, int i3) {
        this.A00.A1d(i2, i3);
        this.A00.A0G = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04743w
    public final void AAK(int i2, int i3) {
        this.A00.A1e(i2, i3);
        this.A00.A0G = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04743w
    public final void AAL(int i2, int i3) {
        this.A00.A1h(i2, i3, true);
        this.A00.A0G = true;
        this.A00.A0s.A00 += i3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04743w
    public final void AAM(int i2, int i3) {
        this.A00.A1h(i2, i3, false);
        this.A00.A0G = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04743w
    public final void AB4(C04753x c04753x) {
        A00(c04753x);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04743w
    public final void AB6(C04753x c04753x) {
        A00(c04753x);
    }
}
