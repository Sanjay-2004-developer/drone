package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdListener;

/* renamed from: com.facebook.ads.redexgen.X.Yo */
/* loaded from: assets/audience_network.dex */
public class C5411Yo extends AbstractRunnableC4494Jv {
    public final /* synthetic */ C5410Yn A00;

    public C5411Yo(C5410Yn c5410Yn) {
        this.A00 = c5410Yn;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4494Jv
    public final void A01() {
        C36285D c36285d;
        C36285D c36285d2;
        C36285D c36285d3;
        c36285d = this.A00.A01;
        if (c36285d.A06() != null) {
            c36285d2 = this.A00.A01;
            AdListener A06 = c36285d2.A06();
            c36285d3 = this.A00.A01;
            A06.onLoggingImpression(c36285d3.A07());
        }
    }
}
