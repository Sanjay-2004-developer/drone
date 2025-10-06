package com.iab.omid.library.amazon;

import android.content.Context;

/* loaded from: classes3.dex */
public final class Omid {
    private static C6503b INSTANCE = new C6503b();

    private Omid() {
    }

    public static void activate(Context context) {
        INSTANCE.m18998a(context.getApplicationContext());
    }

    public static String getVersion() {
        return INSTANCE.m18997a();
    }

    public static boolean isActive() {
        return INSTANCE.m19000b();
    }

    public static void updateLastActivity() {
        INSTANCE.m19001c();
    }
}
