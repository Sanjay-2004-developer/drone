package com.bytedance.sdk.openadsdk.core.customview;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* compiled from: RTLUtil.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.customview.a */
/* loaded from: classes2.dex */
public class C2886a {
    /* renamed from: a */
    public static int m15609a(int i2) {
        return ((i2 & 3) == 3 || (i2 & 5) == 5) ? i2 | 8388608 : i2;
    }

    /* renamed from: a */
    public static void m15610a(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginStart(marginLayoutParams.leftMargin);
            marginLayoutParams.setMarginEnd(marginLayoutParams.rightMargin);
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = m15609a(layoutParams2.gravity);
        }
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams3.gravity = m15609a(layoutParams3.gravity);
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams;
            int[] rules = layoutParams4.getRules();
            if (rules[9] != 0) {
                layoutParams4.addRule(20);
            }
            if (rules[11] != 0) {
                layoutParams4.addRule(21);
            }
            int i2 = rules[0];
            if (i2 != 0) {
                layoutParams4.addRule(16, i2);
            }
            int i3 = rules[1];
            if (i3 != 0) {
                layoutParams4.addRule(17, i3);
            }
            int i4 = rules[5];
            if (i4 != 0) {
                layoutParams4.addRule(18, i4);
            }
            int i5 = rules[7];
            if (i5 != 0) {
                layoutParams4.addRule(19, i5);
            }
        }
    }
}
