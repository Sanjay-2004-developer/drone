package com.bytedance.sdk.component.p159a;

import android.util.Log;

/* compiled from: DebugUtil.java */
/* renamed from: com.bytedance.sdk.component.a.i */
/* loaded from: classes2.dex */
class C2116i {

    /* renamed from: a */
    private static boolean f6835a;

    /* renamed from: a */
    static void m11126a(boolean z) {
        f6835a = z;
    }

    /* renamed from: a */
    static void m11124a(String str) {
        if (f6835a) {
            Log.i("JsBridge2", str);
        }
    }

    /* renamed from: b */
    static void m11127b(String str) {
        if (f6835a) {
            Log.w("JsBridge2", str);
        }
    }

    /* renamed from: a */
    static void m11125a(String str, Throwable th) {
        if (f6835a) {
            Log.w("JsBridge2", str, th);
            Log.w("JsBridge2", "Stacktrace: " + Log.getStackTraceString(th));
        }
    }

    /* renamed from: b */
    static void m11128b(String str, Throwable th) {
        if (f6835a) {
            Log.e("JsBridge2", str, th);
            Log.e("JsBridge2", "Stacktrace: " + Log.getStackTraceString(th));
        }
    }

    /* renamed from: a */
    static void m11123a(RuntimeException runtimeException) {
        if (f6835a) {
            throw runtimeException;
        }
    }
}
