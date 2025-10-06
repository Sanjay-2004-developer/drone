package com.iab.omid.library.bytedance2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class Omid {
    private static C6649b INSTANCE = new C6649b();

    private Omid() {
    }

    public static void activate(Context context) {
        INSTANCE.m19581a(context.getApplicationContext());
    }

    public static String getVersion() {
        return INSTANCE.m19580a();
    }

    public static boolean isActive() {
        return INSTANCE.m19583b();
    }

    public static void updateLastActivity() {
        INSTANCE.m19584c();
    }
}
