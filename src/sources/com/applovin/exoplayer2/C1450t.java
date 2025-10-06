package com.applovin.exoplayer2;

import android.os.Build;
import java.util.HashSet;

/* renamed from: com.applovin.exoplayer2.t */
/* loaded from: classes.dex */
public final class C1450t {

    /* renamed from: dj */
    @Deprecated
    public static final String f5288dj = "ExoPlayerLib/2.15.1 (Linux; Android " + Build.VERSION.RELEASE + ") ExoPlayerLib/2.15.1";

    /* renamed from: dk */
    private static final HashSet<String> f5289dk = new HashSet<>();

    /* renamed from: dl */
    private static String f5290dl = "goog.exo.core";

    /* renamed from: bQ */
    public static synchronized String m6475bQ() {
        String str;
        synchronized (C1450t.class) {
            str = f5290dl;
        }
        return str;
    }

    /* renamed from: f */
    public static synchronized void m6476f(String str) {
        synchronized (C1450t.class) {
            if (f5289dk.add(str)) {
                f5290dl += ", " + str;
            }
        }
    }
}
