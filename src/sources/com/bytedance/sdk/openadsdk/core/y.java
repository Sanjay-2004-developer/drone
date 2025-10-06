package com.bytedance.sdk.openadsdk.core;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.utils.ad;

/* compiled from: VisibilityChecker.java */
/* loaded from: classes2.dex */
public class y {
    private static boolean a(View view, int i2) {
        float a2 = a(view);
        return a2 > 0.0f && a2 >= ((float) i2) / 100.0f;
    }

    public static float a(View view) {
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

    private static boolean b(View view) {
        return view != null && view.isShown();
    }

    private static boolean b(View view, int i2) {
        return view.getWidth() >= c(view, i2) && view.getHeight() >= d(view, i2);
    }

    private static int c(View view, int i2) {
        if (i2 == 3) {
            return (int) (ad.c(view.getContext().getApplicationContext()) * 0.7d);
        }
        return 20;
    }

    private static int d(View view, int i2) {
        if (i2 == 3) {
            return ad.d(view.getContext().getApplicationContext()) / 2;
        }
        return 20;
    }

    private static int b(View view, int i2, int i3) throws Throwable {
        if (view.getWindowVisibility() != 0) {
            return 4;
        }
        if (!b(view)) {
            return 1;
        }
        if (b(view, i3)) {
            return !a(view, i2) ? 3 : 0;
        }
        return 6;
    }

    public static boolean a(View view, int i2, int i3) {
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
        return b(view, i2, i3) == 0;
    }
}
