package com.mbridge.msdk.p327e.p328a;

import android.util.Log;
import java.util.List;
import java.util.Locale;

/* compiled from: VolleyLog.java */
/* renamed from: com.mbridge.msdk.e.a.v */
/* loaded from: classes3.dex */
public class C7495v {

    /* renamed from: a */
    public static String f19943a = "TrackManager_Volley";

    /* renamed from: b */
    private static final String f19944b = "com.mbridge.msdk.e.a.v";

    /* renamed from: a */
    public static void m24887a(String str, Object... objArr) {
    }

    /* renamed from: b */
    public static void m24889b(String str, Object... objArr) {
        Log.d(f19943a, m24891d(str, objArr));
    }

    /* renamed from: c */
    public static void m24890c(String str, Object... objArr) {
        Log.e(f19943a, m24891d(str, objArr));
    }

    /* renamed from: a */
    public static void m24888a(Throwable th, String str, Object... objArr) {
        Log.e(f19943a, m24891d(str, objArr), th);
    }

    /* renamed from: d */
    private static String m24891d(String str, Object... objArr) {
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
            if (!stackTrace[i2].getClassName().equals(f19944b)) {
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
    /* renamed from: com.mbridge.msdk.e.a.v$a */
    static class a {

        /* renamed from: a */
        private final List<C9458a> f19945a;

        /* renamed from: b */
        private boolean f19946b;

        /* compiled from: VolleyLog.java */
        /* renamed from: com.mbridge.msdk.e.a.v$a$a, reason: collision with other inner class name */
        private static class C9458a {

            /* renamed from: a */
            public final String f19947a;

            /* renamed from: b */
            public final long f19948b;

            /* renamed from: c */
            public final long f19949c;
        }

        protected final void finalize() throws Throwable {
            long j2;
            if (this.f19946b) {
                return;
            }
            this.f19946b = true;
            if (this.f19945a.size() == 0) {
                j2 = 0;
            } else {
                long j3 = this.f19945a.get(0).f19949c;
                List<C9458a> list = this.f19945a;
                j2 = list.get(list.size() - 1).f19949c - j3;
            }
            if (j2 > 0) {
                long j4 = this.f19945a.get(0).f19949c;
                C7495v.m24889b("(%-4d ms) %s", Long.valueOf(j2), "Request on the loose");
                for (C9458a c9458a : this.f19945a) {
                    long j5 = c9458a.f19949c;
                    C7495v.m24889b("(+%-4d) [%2d] %s", Long.valueOf(j5 - j4), Long.valueOf(c9458a.f19948b), c9458a.f19947a);
                    j4 = j5;
                }
            }
            C7495v.m24890c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
        }
    }
}
