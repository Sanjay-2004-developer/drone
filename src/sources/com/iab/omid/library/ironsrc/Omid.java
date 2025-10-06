package com.iab.omid.library.ironsrc;

import android.content.Context;

/* loaded from: classes3.dex */
public final class Omid {
    private static C6695b INSTANCE = new C6695b();

    private Omid() {
    }

    public static void activate(Context context) {
        INSTANCE.m19816a(context.getApplicationContext());
    }

    public static String getVersion() {
        return INSTANCE.m19815a();
    }

    public static boolean isActive() {
        return INSTANCE.m19818b();
    }

    public static void updateLastActivity() {
        INSTANCE.m19819c();
    }
}
