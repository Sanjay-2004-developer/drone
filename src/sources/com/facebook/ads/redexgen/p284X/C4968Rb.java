package com.facebook.ads.redexgen.p284X;

import android.os.Handler;

/* renamed from: com.facebook.ads.redexgen.X.Rb */
/* loaded from: assets/audience_network.dex */
public class C4968Rb extends AbstractRunnableC4507K8 {
    public final /* synthetic */ C4964RX A00;

    public C4968Rb(C4964RX c4964rx) {
        this.A00 = c4964rx;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        boolean z;
        C38218Z c38218z;
        Handler handler;
        int i2;
        z = this.A00.A03;
        if (!z) {
            c38218z = this.A00.A0B;
            final int currentPositionInMillis = this.A00.getCurrentPositionInMillis();
            c38218z.A02(new AbstractC4814P7(currentPositionInMillis) { // from class: com.facebook.ads.redexgen.X.71
            });
            handler = this.A00.A07;
            i2 = this.A00.A00;
            handler.postDelayed(this, i2);
        }
    }
}
