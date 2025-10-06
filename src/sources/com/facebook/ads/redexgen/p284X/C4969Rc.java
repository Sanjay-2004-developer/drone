package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Rc */
/* loaded from: assets/audience_network.dex */
public class C4969Rc extends AbstractRunnableC4507K8 {
    public final /* synthetic */ C4843Pa A00;

    public C4969Rc(C4843Pa c4843Pa) {
        this.A00 = c4843Pa;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        C4964RX c4964rx;
        AbstractC4731Nm abstractC4731Nm;
        AbstractC4651MU abstractC4651MU;
        AbstractC4782Ob abstractC4782Ob;
        c4964rx = this.A00.A02;
        C38218Z<AbstractC38228a, C38208Y> eventBus = c4964rx.getEventBus();
        abstractC4731Nm = this.A00.A04;
        abstractC4651MU = this.A00.A05;
        abstractC4782Ob = this.A00.A03;
        eventBus.A04(abstractC4731Nm, abstractC4651MU, abstractC4782Ob);
    }
}
