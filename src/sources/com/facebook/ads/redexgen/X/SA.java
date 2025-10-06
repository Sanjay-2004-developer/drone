package com.facebook.ads.redexgen.X;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: assets/audience_network.dex */
public class SA extends K8 {
    public final /* synthetic */ C8B A00;

    public SA(C8B c8b) {
        this.A00 = c8b;
    }

    @Override // com.facebook.ads.redexgen.X.K8
    public final void A06() {
        AbstractC0953Nv abstractC0953Nv;
        int closeButtonStyle;
        AtomicBoolean atomicBoolean;
        AbstractC0953Nv abstractC0953Nv2;
        abstractC0953Nv = this.A00.A00;
        if (abstractC0953Nv != null) {
            abstractC0953Nv2 = this.A00.A00;
            abstractC0953Nv2.A0x();
        }
        AbstractC0898Ls abstractC0898Ls = this.A00.A07;
        closeButtonStyle = this.A00.getCloseButtonStyle();
        abstractC0898Ls.setToolbarActionMode(closeButtonStyle);
        this.A00.A07.A04();
        atomicBoolean = this.A00.A05;
        atomicBoolean.set(true);
    }
}
