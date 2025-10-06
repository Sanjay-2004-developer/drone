package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Rc, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1038Rc extends K8 {
    public final /* synthetic */ C0984Pa A00;

    public C1038Rc(C0984Pa c0984Pa) {
        this.A00 = c0984Pa;
    }

    @Override // com.facebook.ads.redexgen.X.K8
    public final void A06() {
        RX rx;
        AbstractC0944Nm abstractC0944Nm;
        MU mu;
        AbstractC0959Ob abstractC0959Ob;
        rx = this.A00.A02;
        C8Z<AbstractC05708a, C8Y> eventBus = rx.getEventBus();
        abstractC0944Nm = this.A00.A04;
        mu = this.A00.A05;
        abstractC0959Ob = this.A00.A03;
        eventBus.A04(abstractC0944Nm, mu, abstractC0959Ob);
    }
}
