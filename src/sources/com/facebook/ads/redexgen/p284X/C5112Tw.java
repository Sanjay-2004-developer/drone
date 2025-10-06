package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Tw */
/* loaded from: assets/audience_network.dex */
public class C5112Tw implements InterfaceC4570LB {
    public int A00;
    public final InterfaceC4570LB A01;

    public C5112Tw(InterfaceC4570LB interfaceC4570LB, int i2) {
        this.A01 = interfaceC4570LB;
        this.A00 = i2;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4570LB
    public final void ADy(String str) {
        if (this.A00 > 0) {
            this.A01.ADy(str);
            this.A00--;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4570LB
    public final void flush() {
        this.A01.flush();
    }
}
