package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.SK */
/* loaded from: assets/audience_network.dex */
public class C5013SK implements InterfaceC4545Km {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractRunnableC4507K8 A01;
    public final /* synthetic */ AbstractC5010SH A02;

    public C5013SK(AbstractC5010SH abstractC5010SH, int i2, AbstractRunnableC4507K8 abstractRunnableC4507K8) {
        this.A02 = abstractC5010SH;
        this.A00 = i2;
        this.A01 = abstractRunnableC4507K8;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4545Km
    public final void AAv() {
        this.A01.run();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4545Km
    public final void ACZ(float f2) {
        this.A02.A07.setProgress(100.0f * (1.0f - (f2 / this.A00)));
    }
}
