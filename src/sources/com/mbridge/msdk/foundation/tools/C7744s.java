package com.mbridge.msdk.foundation.tools;

import android.net.ConnectivityManager;
import com.mbridge.msdk.foundation.controller.C7535b;

/* compiled from: NetManager.java */
/* renamed from: com.mbridge.msdk.foundation.tools.s */
/* loaded from: classes3.dex */
public final class C7744s {

    /* renamed from: a */
    private static ConnectivityManager f21217a;

    /* renamed from: a */
    public static synchronized ConnectivityManager m26411a() {
        ConnectivityManager connectivityManager;
        synchronized (C7744s.class) {
            try {
                if (f21217a == null && C7535b.m25216d().m25238g() != null) {
                    f21217a = (ConnectivityManager) C7535b.m25216d().m25238g().getSystemService("connectivity");
                }
            } catch (Exception e2) {
                C7712aa.m26198d("NetManager", e2.getMessage());
            }
            connectivityManager = f21217a;
        }
        return connectivityManager;
    }
}
