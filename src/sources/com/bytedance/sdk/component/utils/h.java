package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;

/* compiled from: HandlerUtils.java */
/* loaded from: classes2.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private static volatile Handler f4016a;

    public static Handler a() {
        return com.bytedance.sdk.component.g.a.a.a().b();
    }

    public static Handler b() {
        if (f4016a == null) {
            synchronized (h.class) {
                if (f4016a == null) {
                    f4016a = new Handler(Looper.getMainLooper());
                }
            }
        }
        return f4016a;
    }
}
