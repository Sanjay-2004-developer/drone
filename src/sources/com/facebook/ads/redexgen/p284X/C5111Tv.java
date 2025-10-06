package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Tv */
/* loaded from: assets/audience_network.dex */
public class C5111Tv implements InterfaceC4570LB {
    public final C4569LA A00;
    public final InterfaceC4570LB A01;

    public C5111Tv(InterfaceC4570LB interfaceC4570LB, int i2, int i3) {
        this.A01 = interfaceC4570LB;
        this.A00 = new C4569LA(i2, i3);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4570LB
    public final void ADy(String str) {
        boolean A08;
        this.A00.A04(str);
        if (this.A00.A02() != null) {
            A08 = C4572LD.A08(this.A00);
            if (A08) {
                this.A01.ADy(this.A00.A02());
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4570LB
    public final void flush() {
        boolean A08;
        this.A00.A03();
        while (this.A00.A02() != null) {
            A08 = C4572LD.A08(this.A00);
            if (A08) {
                this.A01.ADy(this.A00.A02());
            }
            this.A00.A03();
        }
    }
}
