package com.facebook.ads.redexgen.p284X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.SS */
/* loaded from: assets/audience_network.dex */
public class C5021SS implements InterfaceC4703NK {
    public final /* synthetic */ C5019SQ A00;

    public C5021SS(C5019SQ c5019sq) {
        this.A00 = c5019sq;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4703NK
    public final void ABX(boolean z) {
        AtomicBoolean atomicBoolean;
        atomicBoolean = this.A00.A06;
        atomicBoolean.set(z);
        this.A00.A07();
    }
}
