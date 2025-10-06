package com.facebook.ads.redexgen.p284X;

import java.util.concurrent.CountDownLatch;

/* renamed from: com.facebook.ads.redexgen.X.at */
/* loaded from: assets/audience_network.dex */
public class C5537at extends AbstractRunnableC4507K8 {
    public final /* synthetic */ C33650v A00;

    public C5537at(C33650v c33650v) {
        this.A00 = c33650v;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        C33640u c33640u;
        CountDownLatch countDownLatch;
        this.A00.A07();
        c33640u = this.A00.A02;
        c33640u.A06();
        countDownLatch = this.A00.A05;
        countDownLatch.countDown();
    }
}
