package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: assets/audience_network.dex */
public final class P6 {
    public final int[] A00(View view, int i2, int i3) {
        C04814d c04814d = (C04814d) view.getLayoutParams();
        int childHeightSpec = ViewGroup.getChildMeasureSpec(i2, view.getPaddingLeft() + view.getPaddingRight(), c04814d.width);
        int childWidthSpec = view.getPaddingTop();
        view.measure(childHeightSpec, ViewGroup.getChildMeasureSpec(i3, childWidthSpec + view.getPaddingBottom(), c04814d.height));
        int childWidthSpec2 = view.getMeasuredWidth();
        int childWidthSpec3 = view.getMeasuredHeight();
        return new int[]{childWidthSpec2 + c04814d.leftMargin + c04814d.rightMargin, childWidthSpec3 + c04814d.bottomMargin + c04814d.topMargin};
    }
}
