package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.UA */
/* loaded from: assets/audience_network.dex */
public class C5126UA extends AbstractRunnableC4507K8 {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C4480Jg A01;
    public final /* synthetic */ C4483Jj A02;
    public final /* synthetic */ String A03;

    public C5126UA(C4483Jj c4483Jj, String str, long j2, C4480Jg c4480Jg) {
        this.A02 = c4483Jj;
        this.A03 = str;
        this.A00 = j2;
        this.A01 = c4480Jg;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        this.A02.A0M(this.A03, this.A00, this.A01);
    }
}
