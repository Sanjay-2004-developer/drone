package com.facebook.ads.redexgen.p284X;

import java.lang.ref.WeakReference;

/* renamed from: com.facebook.ads.redexgen.X.TC */
/* loaded from: assets/audience_network.dex */
public class C5067TC extends AbstractRunnableC4507K8 {
    public final WeakReference<C4906Qb> A00;

    public C5067TC(C4906Qb c4906Qb) {
        this.A00 = new WeakReference<>(c4906Qb);
    }

    public C5067TC(WeakReference<C4906Qb> weakReference) {
        this.A00 = weakReference;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        C4906Qb viewabilityChecker = this.A00.get();
        if (viewabilityChecker != null) {
            viewabilityChecker.A0U();
        }
    }
}
