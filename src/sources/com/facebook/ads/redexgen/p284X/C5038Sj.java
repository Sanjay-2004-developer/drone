package com.facebook.ads.redexgen.p284X;

import java.lang.ref.WeakReference;

/* renamed from: com.facebook.ads.redexgen.X.Sj */
/* loaded from: assets/audience_network.dex */
public class C5038Sj implements InterfaceC4703NK {
    public final WeakReference<AbstractC385597> A00;

    public C5038Sj(AbstractC385597 abstractC385597) {
        this.A00 = new WeakReference<>(abstractC385597);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4703NK
    public final void ABX(boolean z) {
        AbstractC385597 cardLayout = this.A00.get();
        if (cardLayout != null) {
            cardLayout.A06 = z;
            cardLayout.A03();
        }
    }
}
