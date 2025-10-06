package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.aU, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1294aU implements NK {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC1293aT A01;
    public final /* synthetic */ UJ A02;

    public C1294aU(AbstractC1293aT abstractC1293aT, int i2, UJ uj) {
        this.A01 = abstractC1293aT;
        this.A00 = i2;
        this.A02 = uj;
    }

    @Override // com.facebook.ads.redexgen.X.NK
    public final void ABX(boolean z) {
        AbstractC1010Qa abstractC1010Qa;
        if (this.A00 == 0) {
            UJ uj = this.A02;
            abstractC1010Qa = this.A01.A04;
            uj.A1Z(abstractC1010Qa);
        }
        this.A02.A1c(z, true);
    }
}
