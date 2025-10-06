package com.mbridge.msdk.video.dynview.p409i.p411b;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.mbridge.msdk.foundation.tools.C7717af;

/* compiled from: UIDrawableUtil.java */
/* renamed from: com.mbridge.msdk.video.dynview.i.b.a */
/* loaded from: classes4.dex */
public final class C8289a {
    /* renamed from: a */
    public static void m28235a(View view, float f2, float f3, String str, String[] strArr, GradientDrawable.Orientation orientation) {
        if (view == null || strArr == null) {
            return;
        }
        int[] iArr = new int[strArr.length];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            iArr[i2] = Color.parseColor(strArr[i2]);
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
        gradientDrawable.setCornerRadius(C7717af.m26267b(view.getContext(), f3));
        gradientDrawable.setStroke(C7717af.m26267b(view.getContext(), f2), Color.parseColor(str));
        view.setBackground(gradientDrawable);
    }
}
