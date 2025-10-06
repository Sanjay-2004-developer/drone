package sg.bigo.ads.common.utils;

import android.content.Context;

/* renamed from: sg.bigo.ads.common.utils.e */
/* loaded from: classes4.dex */
public final class C9120e {
    /* renamed from: a */
    public static float m30722a(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    /* renamed from: a */
    public static int m30723a(Context context, int i2) {
        return (int) ((m30722a(context) * i2) + 0.5d);
    }

    /* renamed from: b */
    public static int m30724b(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: c */
    public static int m30725c(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }
}
