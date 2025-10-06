package com.bytedance.sdk.openadsdk.core;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* compiled from: VisibilityChecker.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.y */
/* loaded from: classes2.dex */
public class C3047y {
    /* renamed from: a */
    private static boolean m17610a(View view, int i2) {
        float m17609a = m17609a(view);
        return m17609a > 0.0f && m17609a >= ((float) i2) / 100.0f;
    }

    /* renamed from: a */
    public static float m17609a(View view) {
        if (view != null) {
            try {
                if (view.getVisibility() == 0 && view.getParent() != null) {
                    if (!view.getGlobalVisibleRect(new Rect())) {
                        return -1.0f;
                    }
                    long height = r1.height() * r1.width();
                    long height2 = view.getHeight() * view.getWidth();
                    if (height2 <= 0) {
                        return -1.0f;
                    }
                    return height / height2;
                }
            } catch (Throwable unused) {
            }
        }
        return -1.0f;
    }

    /* renamed from: b */
    private static boolean m17613b(View view) {
        return view != null && view.isShown();
    }

    /* renamed from: b */
    private static boolean m17614b(View view, int i2) {
        return view.getWidth() >= m17615c(view, i2) && view.getHeight() >= m17616d(view, i2);
    }

    /* renamed from: c */
    private static int m17615c(View view, int i2) {
        if (i2 == 3) {
            return (int) (C3165ad.m18382c(view.getContext().getApplicationContext()) * 0.7d);
        }
        return 20;
    }

    /* renamed from: d */
    private static int m17616d(View view, int i2) {
        if (i2 == 3) {
            return C3165ad.m18387d(view.getContext().getApplicationContext()) / 2;
        }
        return 20;
    }

    /* renamed from: b */
    private static int m17612b(View view, int i2, int i3) throws Throwable {
        if (view.getWindowVisibility() != 0) {
            return 4;
        }
        if (!m17613b(view)) {
            return 1;
        }
        if (m17614b(view, i3)) {
            return !m17610a(view, i2) ? 3 : 0;
        }
        return 6;
    }

    /* renamed from: a */
    public static boolean m17611a(View view, int i2, int i3) {
        if (i3 == 1) {
            while (view != null) {
                try {
                    if (view.getVisibility() == 0) {
                        if ((view instanceof NativeExpressView) || (view instanceof BannerExpressView)) {
                            break;
                        }
                        view = (View) view.getParent();
                    } else {
                        return false;
                    }
                } catch (Throwable unused) {
                    return false;
                }
            }
        }
        return m17612b(view, i2, i3) == 0;
    }
}
