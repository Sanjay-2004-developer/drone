package com.iab.omid.library.vungle;

import android.content.Context;

/* loaded from: classes3.dex */
public final class Omid {
    private static C6787b INSTANCE = new C6787b();

    private Omid() {
    }

    public static void activate(Context context) {
        INSTANCE.m20286a(context.getApplicationContext());
    }

    public static String getVersion() {
        return INSTANCE.m20285a();
    }

    public static boolean isActive() {
        return INSTANCE.m20288b();
    }

    public static void updateLastActivity() {
        INSTANCE.m20289c();
    }
}
