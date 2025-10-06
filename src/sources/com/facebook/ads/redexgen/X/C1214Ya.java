package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Ya, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1214Ya extends AbstractRunnableC0851Jv {
    public final /* synthetic */ YX A00;
    public final /* synthetic */ JG A01;

    public C1214Ya(YX yx, JG jg) {
        this.A00 = yx;
        this.A01 = jg;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0851Jv
    public final void A01() {
        C05035a c05035a;
        C05035a c05035a2;
        c05035a = this.A00.A00;
        if (c05035a.A00() != null) {
            c05035a2 = this.A00.A00;
            c05035a2.A00().onAdError(C0861Kf.A00(this.A01));
        }
    }
}
