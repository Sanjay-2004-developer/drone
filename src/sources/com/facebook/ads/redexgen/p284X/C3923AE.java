package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.AE */
/* loaded from: assets/audience_network.dex */
public final class C3923AE extends C4964RX {
    public C3923AE(C5371YA c5371ya) {
        super(c5371ya);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int newWidthSpec = View.MeasureSpec.getMode(i2);
        if (newWidthSpec == 1073741824) {
            i3 = i2;
        } else {
            int newWidthSpec2 = View.MeasureSpec.getMode(i3);
            if (newWidthSpec2 == 1073741824) {
                i2 = i3;
            }
        }
        super.onMeasure(i2, i3);
    }
}
