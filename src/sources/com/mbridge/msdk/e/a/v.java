package com.mbridge.msdk.e.a;

import android.util.Log;
import java.util.List;
import java.util.Locale;

/* compiled from: VolleyLog.java */
/* loaded from: classes3.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    public static String f13134a = "TrackManager_Volley";

    /* renamed from: b, reason: collision with root package name */
    private static final String f13135b = "com.mbridge.msdk.e.a.v";

    public static void a(String str, Object... objArr) {
    }

    public static void b(String str, Object... objArr) {
        Log.d(f13134a, d(str, objArr));
    }

    public static void c(String str, Object... objArr) {
        Log.e(f13134a, d(str, objArr));
    }

    public static void a(Throwable th, String str, Object... objArr) {
        Log.e(f13134a, d(str, objArr), th);
    }

    private static String d(String str, Object... objArr) {
        String str2;
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i2 = 2;
        while (true) {
            if (i2 >= stackTrace.length) {
                str2 = "<unknown>";
                break;
            }
            if (!stackTrace[i2].getClassName().equals(f13135b)) {
                String className = stackTrace[i2].getClassName();
                String substring = className.substring(className.lastIndexOf(46) + 1);
                str2 = substring.substring(substring.lastIndexOf(36) + 1) + "." + stackTrace[i2].getMethodName();
                break;
            }
            i2++;
        }
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str2, str);
    }

    /* compiled from: VolleyLog.java */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        private final List<C0258a> f13136a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f13137b;

        /* compiled from: VolleyLog.java */
        /* renamed from: com.mbridge.msdk.e.a.v$a$a, reason: collision with other inner class name */
        private static class C0258a {

            /* renamed from: a, reason: collision with root package name */
            public final String f13138a;

            /* renamed from: b, reason: collision with root package name */
            public final long f13139b;

            /* renamed from: c, reason: collision with root package name */
            public final long f13140c;
        }

        protected final void finalize() throws Throwable {
            long j2;
            if (this.f13137b) {
                return;
            }
            this.f13137b = true;
            if (this.f13136a.size() == 0) {
                j2 = 0;
            } else {
                long j3 = this.f13136a.get(0).f13140c;
                List<C0258a> list = this.f13136a;
                j2 = list.get(list.size() - 1).f13140c - j3;
            }
            if (j2 > 0) {
                long j4 = this.f13136a.get(0).f13140c;
                v.b("(%-4d ms) %s", Long.valueOf(j2), "Request on the loose");
                for (C0258a c0258a : this.f13136a) {
                    long j5 = c0258a.f13140c;
                    v.b("(+%-4d) [%2d] %s", Long.valueOf(j5 - j4), Long.valueOf(c0258a.f13139b), c0258a.f13138a);
                    j4 = j5;
                }
            }
            v.c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
        }
    }
}
