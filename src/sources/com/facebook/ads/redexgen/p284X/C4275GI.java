package com.facebook.ads.redexgen.p284X;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.facebook.ads.redexgen.X.GI */
/* loaded from: assets/audience_network.dex */
public class C4275GI implements InterfaceC4913Qi {
    public final /* synthetic */ C35433p A00;
    public final /* synthetic */ CountDownLatch A01;
    public final /* synthetic */ AtomicReference A02;
    public final /* synthetic */ AtomicReference A03;

    public C4275GI(C35433p c35433p, AtomicReference atomicReference, AtomicReference atomicReference2, CountDownLatch countDownLatch) {
        this.A00 = c35433p;
        this.A03 = atomicReference;
        this.A02 = atomicReference2;
        this.A01 = countDownLatch;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4913Qi
    public final void AAu(InterfaceC4911Qg interfaceC4911Qg) {
        C35433p.A06(interfaceC4911Qg.A64(), this.A03, this.A02);
        this.A01.countDown();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4913Qi
    public final void ABI(Exception exc) {
        this.A02.set(exc);
        this.A01.countDown();
    }
}
