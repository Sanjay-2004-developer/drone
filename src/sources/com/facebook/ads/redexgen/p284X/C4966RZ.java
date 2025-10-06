package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.RZ */
/* loaded from: assets/audience_network.dex */
public class C4966RZ extends AbstractRunnableC4507K8 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C4964RX A02;

    public C4966RZ(C4964RX c4964rx, int i2, int i3) {
        this.A02 = c4964rx;
        this.A00 = i2;
        this.A01 = i3;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        C38218Z c38218z;
        c38218z = this.A02.A0B;
        c38218z.A02(new C4629M8(this.A00, this.A01));
    }
}
