package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdListener;

/* renamed from: com.facebook.ads.redexgen.X.Yr */
/* loaded from: assets/audience_network.dex */
public class C5414Yr extends AbstractRunnableC4494Jv {
    public final /* synthetic */ C5410Yn A00;
    public final /* synthetic */ C4455JG A01;

    public C5414Yr(C5410Yn c5410Yn, C4455JG c4455jg) {
        this.A00 = c5410Yn;
        this.A01 = c4455jg;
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
            A06.onError(c36285d3.A07(), C4538Kf.A00(this.A01));
        }
    }
}
