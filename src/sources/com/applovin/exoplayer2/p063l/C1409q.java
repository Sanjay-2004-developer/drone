package com.applovin.exoplayer2.p063l;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

/* renamed from: com.applovin.exoplayer2.l.q */
/* loaded from: classes.dex */
public final class C1409q {
    private static int aci = 0;
    private static boolean acj = true;

    /* renamed from: f */
    public static void m5999f(String str, String str2) {
        if (aci == 0) {
            Log.d(str, str2);
        }
    }

    /* renamed from: g */
    public static void m6000g(String str, String str2) {
        if (aci <= 1) {
            Log.i(str, str2);
        }
    }

    /* renamed from: a */
    public static void m5995a(String str, String str2, Throwable th) {
        m6000g(str, m5998d(str2, th));
    }

    /* renamed from: h */
    public static void m6001h(String str, String str2) {
        if (aci <= 2) {
            Log.w(str, str2);
        }
    }

    /* renamed from: b */
    public static void m5996b(String str, String str2, Throwable th) {
        m6001h(str, m5998d(str2, th));
    }

    /* renamed from: i */
    public static void m6002i(String str, String str2) {
        if (aci <= 3) {
            Log.e(str, str2);
        }
    }

    /* renamed from: c */
    public static void m5997c(String str, String str2, Throwable th) {
        m6002i(str, m5998d(str2, th));
    }

    /* renamed from: l */
    public static String m6003l(Throwable th) {
        if (th == null) {
            return null;
        }
        if (m6004m(th)) {
            return "UnknownHostException (no network)";
        }
        if (!acj) {
            return th.getMessage();
        }
        return Log.getStackTraceString(th).trim().replace("\t", "    ");
    }

    /* renamed from: d */
    private static String m5998d(String str, Throwable th) {
        String m6003l = m6003l(th);
        if (TextUtils.isEmpty(m6003l)) {
            return str;
        }
        return str + "\n  " + m6003l.replace("\n", "\n  ") + '\n';
    }

    /* renamed from: m */
    private static boolean m6004m(Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }
}
