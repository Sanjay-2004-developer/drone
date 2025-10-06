package com.facebook.ads.redexgen.p284X;

import java.lang.ref.WeakReference;

/* renamed from: com.facebook.ads.redexgen.X.UW */
/* loaded from: assets/audience_network.dex */
public class C5148UW implements InterfaceC4437Ix {
    public WeakReference<C5135UJ> A00;

    public C5148UW(C5135UJ c5135uj) {
        this.A00 = new WeakReference<>(c5135uj);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4437Ix
    public final void ACK(boolean z) {
        if (this.A00.get() != null) {
            this.A00.get().A1c(z, false);
        }
    }
}
