package com.facebook.ads.redexgen.p284X;

import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: com.facebook.ads.redexgen.X.Ul */
/* loaded from: assets/audience_network.dex */
public class C5163Ul extends AbstractRunnableC4507K8 {
    public final /* synthetic */ C5162Uk A00;

    public C5163Ul(C5162Uk c5162Uk) {
        this.A00 = c5162Uk;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        ThreadPoolExecutor threadPoolExecutor;
        ThreadPoolExecutor threadPoolExecutor2;
        Runnable runnable;
        this.A00.A0C = false;
        threadPoolExecutor = this.A00.A0B;
        if (threadPoolExecutor.getQueue().isEmpty()) {
            threadPoolExecutor2 = this.A00.A0B;
            runnable = this.A00.A0A;
            threadPoolExecutor2.execute(runnable);
        }
    }
}
