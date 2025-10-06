package com.bytedance.sdk.component.a;

import android.util.Log;

/* compiled from: DebugUtil.java */
/* loaded from: classes2.dex */
class i {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f2301a;

    static void a(boolean z) {
        f2301a = z;
    }

    static void a(String str) {
        if (f2301a) {
            Log.i("JsBridge2", str);
        }
    }

    static void b(String str) {
        if (f2301a) {
            Log.w("JsBridge2", str);
        }
    }

    static void a(String str, Throwable th) {
        if (f2301a) {
            Log.w("JsBridge2", str, th);
            Log.w("JsBridge2", "Stacktrace: " + Log.getStackTraceString(th));
        }
    }

    static void b(String str, Throwable th) {
        if (f2301a) {
            Log.e("JsBridge2", str, th);
            Log.e("JsBridge2", "Stacktrace: " + Log.getStackTraceString(th));
        }
    }

    static void a(RuntimeException runtimeException) {
        if (f2301a) {
            throw runtimeException;
        }
    }
}
