package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.aU */
/* loaded from: assets/audience_network.dex */
public class C5512aU implements InterfaceC4703NK {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC5511aT A01;
    public final /* synthetic */ C5135UJ A02;

    public C5512aU(AbstractC5511aT abstractC5511aT, int i2, C5135UJ c5135uj) {
        this.A01 = abstractC5511aT;
        this.A00 = i2;
        this.A02 = c5135uj;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4703NK
    public final void ABX(boolean z) {
        AbstractC4905Qa abstractC4905Qa;
        if (this.A00 == 0) {
            C5135UJ c5135uj = this.A02;
            abstractC4905Qa = this.A01.A04;
            c5135uj.A1Z(abstractC4905Qa);
        }
        this.A02.A1c(z, true);
    }
}
