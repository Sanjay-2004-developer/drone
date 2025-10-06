package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Tz */
/* loaded from: assets/audience_network.dex */
public class C5115Tz implements InterfaceC4570LB {
    public int A00;
    public final InterfaceC4570LB A01;
    public final InterfaceC4570LB A02;

    public C5115Tz(InterfaceC4570LB interfaceC4570LB, int i2, InterfaceC4570LB interfaceC4570LB2) {
        this.A01 = interfaceC4570LB;
        this.A00 = i2;
        this.A02 = interfaceC4570LB2;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4570LB
    public final void ADy(String str) {
        if (this.A00 > 0) {
            this.A01.ADy(str);
            this.A01.flush();
            this.A00--;
            return;
        }
        this.A02.ADy(str);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4570LB
    public final void flush() {
        this.A02.flush();
    }
}
