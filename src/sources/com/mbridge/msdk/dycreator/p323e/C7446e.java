package com.mbridge.msdk.dycreator.p323e;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

/* compiled from: DensityUtil.java */
/* renamed from: com.mbridge.msdk.dycreator.e.e */
/* loaded from: classes3.dex */
public final class C7446e {
    /* renamed from: a */
    public static int m24763a(Context context, float f2) {
        return (int) ((f2 / m24764a(context).density) + 0.5f);
    }

    /* renamed from: a */
    public static DisplayMetrics m24764a(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics;
    }
}
