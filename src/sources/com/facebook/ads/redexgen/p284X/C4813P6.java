package com.facebook.ads.redexgen.p284X;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.facebook.ads.redexgen.X.P6 */
/* loaded from: assets/audience_network.dex */
public final class C4813P6 {
    public final int[] A00(View view, int i2, int i3) {
        C35924d c35924d = (C35924d) view.getLayoutParams();
        int childHeightSpec = ViewGroup.getChildMeasureSpec(i2, view.getPaddingLeft() + view.getPaddingRight(), c35924d.width);
        int childWidthSpec = view.getPaddingTop();
        view.measure(childHeightSpec, ViewGroup.getChildMeasureSpec(i3, childWidthSpec + view.getPaddingBottom(), c35924d.height));
        int childWidthSpec2 = view.getMeasuredWidth();
        int childWidthSpec3 = view.getMeasuredHeight();
        return new int[]{childWidthSpec2 + c35924d.leftMargin + c35924d.rightMargin, childWidthSpec3 + c35924d.bottomMargin + c35924d.topMargin};
    }
}
