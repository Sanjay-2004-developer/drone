package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: classes.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private static volatile u f1329a;

    /* renamed from: b, reason: collision with root package name */
    private static volatile Handler f1330b;

    public static HandlerThread a() {
        if (f1329a == null) {
            synchronized (p.class) {
                if (f1329a == null) {
                    f1329a = new u("default_npth_thread");
                    f1329a.b();
                }
            }
        }
        return f1329a.c();
    }

    public static u b() {
        if (f1329a == null) {
            a();
        }
        return f1329a;
    }
}
