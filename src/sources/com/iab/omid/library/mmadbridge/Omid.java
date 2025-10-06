package com.iab.omid.library.mmadbridge;

import android.content.Context;

/* loaded from: classes3.dex */
public final class Omid {
    private static C6741b INSTANCE = new C6741b();

    private Omid() {
    }

    public static void activate(Context context) {
        INSTANCE.m20051a(context.getApplicationContext());
    }

    public static String getVersion() {
        return INSTANCE.m20050a();
    }

    public static boolean isActive() {
        return INSTANCE.m20053b();
    }

    public static void updateLastActivity() {
        INSTANCE.m20054c();
    }
}
