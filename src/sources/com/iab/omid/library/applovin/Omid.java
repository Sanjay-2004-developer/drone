package com.iab.omid.library.applovin;

import android.content.Context;

/* loaded from: classes3.dex */
public final class Omid {
    private static C6549b INSTANCE = new C6549b();

    private Omid() {
    }

    public static void activate(Context context) {
        INSTANCE.m19233a(context.getApplicationContext());
    }

    public static String getVersion() {
        return INSTANCE.m19232a();
    }

    public static boolean isActive() {
        return INSTANCE.m19235b();
    }

    public static void updateLastActivity() {
        INSTANCE.m19236c();
    }
}
