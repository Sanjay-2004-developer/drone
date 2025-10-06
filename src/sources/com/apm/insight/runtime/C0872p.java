package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;

/* renamed from: com.apm.insight.runtime.p */
/* loaded from: classes.dex */
public class C0872p {

    /* renamed from: a */
    private static volatile C0877u f1501a;

    /* renamed from: b */
    private static volatile Handler f1502b;

    /* renamed from: a */
    public static HandlerThread m2144a() {
        if (f1501a == null) {
            synchronized (C0872p.class) {
                if (f1501a == null) {
                    f1501a = new C0877u("default_npth_thread");
                    f1501a.m2198b();
                }
            }
        }
        return f1501a.m2200c();
    }

    /* renamed from: b */
    public static C0877u m2145b() {
        if (f1501a == null) {
            m2144a();
        }
        return f1501a;
    }
}
