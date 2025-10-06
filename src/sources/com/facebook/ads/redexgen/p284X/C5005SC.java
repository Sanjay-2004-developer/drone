package com.facebook.ads.redexgen.p284X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.SC */
/* loaded from: assets/audience_network.dex */
public class C5005SC implements InterfaceC36325H {
    public final /* synthetic */ C37988B A00;

    public C5005SC(C37988B c37988b) {
        this.A00 = c37988b;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36325H
    public final boolean A8k() {
        AtomicBoolean atomicBoolean;
        atomicBoolean = this.A00.A05;
        return !atomicBoolean.get() || this.A00.A0T();
    }
}
