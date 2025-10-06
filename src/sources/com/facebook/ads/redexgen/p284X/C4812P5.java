package com.facebook.ads.redexgen.p284X;

import android.util.SparseArray;

/* renamed from: com.facebook.ads.redexgen.X.P5 */
/* loaded from: assets/audience_network.dex */
public final class C4812P5 {
    public final SparseArray<int[]> A00 = new SparseArray<>();

    public final void A00(int i2, int[] iArr) {
        this.A00.put(i2, iArr);
    }

    public final boolean A01(int i2) {
        return this.A00.indexOfKey(i2) >= 0;
    }

    public final int[] A02(int i2) {
        return this.A00.get(i2);
    }
}
