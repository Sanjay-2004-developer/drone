package com.bytedance.sdk.openadsdk.core.nativeexpress.p251a;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.Window;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* compiled from: DynamicViewUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.a.a */
/* loaded from: classes2.dex */
public class C2968a {
    /* renamed from: a */
    public static Pair<Float, Float> m16608a(Window window, int i2) {
        View decorView = window.getDecorView();
        float[] fArr = {decorView.getWidth() - (decorView.getPaddingLeft() * 2), decorView.getHeight() - (decorView.getPaddingTop() * 2)};
        fArr[0] = C3165ad.m18383c(window.getContext(), fArr[0]);
        float m18383c = C3165ad.m18383c(window.getContext(), fArr[1]);
        fArr[1] = m18383c;
        if (fArr[0] < 10.0f || m18383c < 10.0f) {
            C2528l.m13477b("DynamicViewUtils", "get root view size error, so run backup");
            fArr = m16609a(window.getContext(), C3165ad.m18383c(window.getContext(), C3165ad.m18347a()), i2);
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

    /* renamed from: a */
    private static float[] m16609a(Context context, int i2, int i3) {
        float m16607a = m16607a(context);
        float m16610b = m16610b(context);
        if ((i3 == 1) != (m16607a > m16610b)) {
            float f2 = m16607a + m16610b;
            m16610b = f2 - m16610b;
            m16607a = f2 - m16610b;
        }
        if (i3 == 1) {
            m16607a -= i2;
        } else {
            m16610b -= i2;
        }
        return new float[]{m16610b, m16607a};
    }

    /* renamed from: a */
    public static float m16607a(Context context) {
        return C3165ad.m18383c(context, C3165ad.m18396i(context));
    }

    /* renamed from: b */
    public static float m16610b(Context context) {
        return C3165ad.m18383c(context, C3165ad.m18397j(context));
    }
}
