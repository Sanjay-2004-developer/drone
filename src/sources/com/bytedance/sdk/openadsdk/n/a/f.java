package com.bytedance.sdk.openadsdk.n.a;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.y;

/* compiled from: PAGMrcVisibilityTracker.java */
/* loaded from: classes2.dex */
public class f {
    public static boolean a(View view, int i2) {
        return a(view, false, i2);
    }

    public static boolean a(View view, boolean z, int i2) {
        if (view == null) {
            return false;
        }
        return y.a(view, z ? 30 : 50, i2);
    }
}
