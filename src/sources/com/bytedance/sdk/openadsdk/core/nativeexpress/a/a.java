package com.bytedance.sdk.openadsdk.core.nativeexpress.a;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.Window;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.utils.ad;

/* compiled from: DynamicViewUtils.java */
/* loaded from: classes2.dex */
public class a {
    public static Pair<Float, Float> a(Window window, int i2) {
        View decorView = window.getDecorView();
        float[] fArr = {decorView.getWidth() - (decorView.getPaddingLeft() * 2), decorView.getHeight() - (decorView.getPaddingTop() * 2)};
        fArr[0] = ad.c(window.getContext(), fArr[0]);
        float c2 = ad.c(window.getContext(), fArr[1]);
        fArr[1] = c2;
        if (fArr[0] < 10.0f || c2 < 10.0f) {
            l.b("DynamicViewUtils", "get root view size error, so run backup");
            fArr = a(window.getContext(), ad.c(window.getContext(), ad.a()), i2);
        }
        float max = Math.max(fArr[0], fArr[1]);
        float min = Math.min(fArr[0], fArr[1]);
        if (i2 == 1) {
            fArr[0] = min;
            fArr[1] = max;
        } else {
            fArr[0] = max;
            fArr[1] = min;
        }
        return new Pair<>(Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
    }

    private static float[] a(Context context, int i2, int i3) {
        float a2 = a(context);
        float b2 = b(context);
        if ((i3 == 1) != (a2 > b2)) {
            float f2 = a2 + b2;
            b2 = f2 - b2;
            a2 = f2 - b2;
        }
        if (i3 == 1) {
            a2 -= i2;
        } else {
            b2 -= i2;
        }
        return new float[]{b2, a2};
    }

    public static float a(Context context) {
        return ad.c(context, ad.i(context));
    }

    public static float b(Context context) {
        return ad.c(context, ad.j(context));
    }
}
