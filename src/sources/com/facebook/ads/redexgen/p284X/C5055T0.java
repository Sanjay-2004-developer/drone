package com.facebook.ads.redexgen.p284X;

import java.lang.ref.WeakReference;

/* renamed from: com.facebook.ads.redexgen.X.T0 */
/* loaded from: assets/audience_network.dex */
public class C5055T0 implements InterfaceC4703NK {
    public final WeakReference<C38649G> A00;

    public C5055T0(C38649G c38649g) {
        this.A00 = new WeakReference<>(c38649g);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4703NK
    public final void ABX(boolean z) {
        C38649G cardLayout = this.A00.get();
        if (cardLayout != null) {
            cardLayout.A04 = z;
            cardLayout.A04();
        }
    }
}
