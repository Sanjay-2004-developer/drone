package com.facebook.ads.redexgen.p284X;

import android.os.Handler;

/* renamed from: com.facebook.ads.redexgen.X.T9 */
/* loaded from: assets/audience_network.dex */
public class C5064T9 extends AbstractRunnableC4507K8 {
    public final /* synthetic */ C4702NJ A00;

    public C5064T9(C4702NJ c4702nj) {
        this.A00 = c4702nj;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        boolean z;
        Handler handler;
        Runnable runnable;
        this.A00.A03();
        z = this.A00.A08;
        if (z) {
            handler = this.A00.A0D;
            runnable = this.A00.A0F;
            handler.postDelayed(runnable, 250L);
        }
    }
}
