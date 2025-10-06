package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.4X */
/* loaded from: assets/audience_network.dex */
public class C35864X {
    public int A00;
    public int A01;
    public int A02;
    public int A03;

    private final C35864X A00(AbstractC36094u abstractC36094u, int i2) {
        View view = abstractC36094u.A0H;
        this.A01 = view.getLeft();
        this.A03 = view.getTop();
        this.A02 = view.getRight();
        this.A00 = view.getBottom();
        return this;
    }

    public final C35864X A01(AbstractC36094u abstractC36094u) {
        return A00(abstractC36094u, 0);
    }
}
