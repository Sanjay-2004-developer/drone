package com.facebook.ads.redexgen.p284X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.SB */
/* loaded from: assets/audience_network.dex */
public class C5004SB implements InterfaceC4703NK {
    public final /* synthetic */ C37988B A00;

    public C5004SB(C37988B c37988b) {
        this.A00 = c37988b;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4703NK
    public final void ABX(boolean z) {
        AtomicBoolean atomicBoolean;
        atomicBoolean = this.A00.A04;
        atomicBoolean.set(z);
        this.A00.A05();
    }
}
