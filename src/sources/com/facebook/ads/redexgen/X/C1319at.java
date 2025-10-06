package com.facebook.ads.redexgen.X;

import java.util.concurrent.CountDownLatch;

/* renamed from: com.facebook.ads.redexgen.X.at, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1319at extends K8 {
    public final /* synthetic */ C03970v A00;

    public C1319at(C03970v c03970v) {
        this.A00 = c03970v;
    }

    @Override // com.facebook.ads.redexgen.X.K8
    public final void A06() {
        C03960u c03960u;
        CountDownLatch countDownLatch;
        this.A00.A07();
        c03960u = this.A00.A02;
        c03960u.A06();
        countDownLatch = this.A00.A05;
        countDownLatch.countDown();
    }
}
