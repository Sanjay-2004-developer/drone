package com.facebook.ads.redexgen.p284X;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.facebook.ads.redexgen.X.Np */
/* loaded from: assets/audience_network.dex */
public final class C4734Np {
    public static final int A00 = C4590LV.A00();

    public static void A00(C5371YA c5371ya, ViewGroup viewGroup, String str) {
        new AsyncTaskC5063T8(viewGroup, c5371ya).A07(str);
        View view = new View(c5371ya);
        view.setId(A00);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        C4590LV.A0R(view, c5371ya);
        viewGroup.addView(view, 0);
    }
}
