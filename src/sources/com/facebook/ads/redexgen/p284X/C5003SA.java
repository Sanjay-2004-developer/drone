package com.facebook.ads.redexgen.p284X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.SA */
/* loaded from: assets/audience_network.dex */
public class C5003SA extends AbstractRunnableC4507K8 {
    public final /* synthetic */ C37988B A00;

    public C5003SA(C37988B c37988b) {
        this.A00 = c37988b;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        AbstractC4740Nv abstractC4740Nv;
        int closeButtonStyle;
        AtomicBoolean atomicBoolean;
        AbstractC4740Nv abstractC4740Nv2;
        abstractC4740Nv = this.A00.A00;
        if (abstractC4740Nv != null) {
            abstractC4740Nv2 = this.A00.A00;
            abstractC4740Nv2.A0x();
        }
        AbstractC4613Ls abstractC4613Ls = this.A00.A07;
        closeButtonStyle = this.A00.getCloseButtonStyle();
        abstractC4613Ls.setToolbarActionMode(closeButtonStyle);
        this.A00.A07.A04();
        atomicBoolean = this.A00.A05;
        atomicBoolean.set(true);
    }
}
