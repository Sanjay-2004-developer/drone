package com.iab.omid.library.adcolony;

import android.content.Context;

/* loaded from: classes3.dex */
public final class Omid {
    private static C6466b INSTANCE = new C6466b();

    private Omid() {
    }

    public static void activate(Context context) {
        INSTANCE.m18792a(context.getApplicationContext());
    }

    public static String getVersion() {
        return INSTANCE.m18791a();
    }

    public static boolean isActive() {
        return INSTANCE.m18794b();
    }
}
