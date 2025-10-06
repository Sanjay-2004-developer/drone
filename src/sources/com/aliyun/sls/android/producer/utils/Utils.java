package com.aliyun.sls.android.producer.utils;

import android.content.Context;

/* loaded from: classes.dex */
public final class Utils {
    private static Context context;

    private Utils() {
    }

    public static Context getContext() {
        return context;
    }

    public static void setContext(Context context2) {
        context = context2 != null ? context2.getApplicationContext() : null;
    }
}
