package com.facebook.ads.redexgen.X;

import android.view.View;

/* loaded from: assets/audience_network.dex */
public final class AE extends RX {
    public AE(YA ya) {
        super(ya);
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
