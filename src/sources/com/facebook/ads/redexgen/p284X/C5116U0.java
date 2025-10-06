package com.facebook.ads.redexgen.p284X;

import android.os.Handler;

/* renamed from: com.facebook.ads.redexgen.X.U0 */
/* loaded from: assets/audience_network.dex */
public class C5116U0 extends AbstractRunnableC4507K8 {
    public final /* synthetic */ C4546Kn A00;

    public C5116U0(C4546Kn c4546Kn) {
        this.A00 = c4546Kn;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        Handler handler;
        long j2;
        if (this.A00.A06()) {
            this.A00.A02();
            handler = this.A00.A05;
            j2 = this.A00.A02;
            handler.postDelayed(this, j2);
        }
    }
}
