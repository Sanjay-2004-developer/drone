package com.mbridge.msdk.foundation.tools;

import android.net.ConnectivityManager;

/* compiled from: NetManager.java */
/* loaded from: classes3.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    private static ConnectivityManager f14303a;

    public static synchronized ConnectivityManager a() {
        ConnectivityManager connectivityManager;
        synchronized (s.class) {
            try {
                if (f14303a == null && com.mbridge.msdk.foundation.controller.b.d().g() != null) {
                    f14303a = (ConnectivityManager) com.mbridge.msdk.foundation.controller.b.d().g().getSystemService("connectivity");
                }
            } catch (Exception e2) {
                aa.d("NetManager", e2.getMessage());
            }
            connectivityManager = f14303a;
        }
        return connectivityManager;
    }
}
