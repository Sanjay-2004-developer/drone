package com.facebook.ads.redexgen.p284X;

import android.database.Observable;

/* renamed from: com.facebook.ads.redexgen.X.4R */
/* loaded from: assets/audience_network.dex */
public class C35804R extends Observable<AbstractC35814S> {
    public final void A00() {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC35814S) this.mObservers.get(size)).A00();
        }
    }
}
