package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdListener;

/* renamed from: com.facebook.ads.redexgen.X.Yr, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1231Yr extends AbstractRunnableC0851Jv {
    public final /* synthetic */ C1227Yn A00;
    public final /* synthetic */ JG A01;

    public C1231Yr(C1227Yn c1227Yn, JG jg) {
        this.A00 = c1227Yn;
        this.A01 = jg;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0851Jv
    public final void A01() {
        C5D c5d;
        C5D c5d2;
        C5D c5d3;
        c5d = this.A00.A01;
        if (c5d.A06() != null) {
            c5d2 = this.A00.A01;
            AdListener A06 = c5d2.A06();
            c5d3 = this.A00.A01;
            A06.onError(c5d3.A07(), C0861Kf.A00(this.A01));
        }
    }
}
