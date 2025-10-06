package com.bytedance.sdk.openadsdk.core.customview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* loaded from: classes2.dex */
public class PAGRelativeLayout extends RelativeLayout {
    /* renamed from: a */
    private void m15607a() {
    }

    public PAGRelativeLayout(Context context) {
        super(context);
        m15607a();
    }

    public PAGRelativeLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        m15607a();
    }

    @Override // android.widget.RelativeLayout
    public void setGravity(int i2) {
        super.setGravity(C2886a.m15609a(i2));
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C2886a.m15610a(layoutParams);
        super.setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void setPadding(int i2, int i3, int i4, int i5) {
        super.setPaddingRelative(i2, i3, i4, i5);
    }
}
