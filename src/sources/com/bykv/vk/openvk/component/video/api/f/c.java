package com.bykv.vk.openvk.component.video.api.f;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.sdk.constants.a;

/* compiled from: VLogger.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f1729a = false;

    /* renamed from: b, reason: collision with root package name */
    private static int f1730b = 4;

    /* renamed from: c, reason: collision with root package name */
    private static String f1731c = "";

    public static void a(String str) {
        f1731c = str;
    }

    public static void a(int i2) {
        f1730b = i2;
    }

    public static void a() {
        f1729a = true;
        a(3);
    }

    public static void b() {
        f1729a = false;
        a(7);
    }

    public static boolean c() {
        return f1729a;
    }

    public static void a(String str, String str2) {
        if (f1729a && str2 != null && f1730b <= 3) {
            Log.d(c(str), str2);
        }
    }

    public static void a(String str, String str2, Throwable th) {
        if (f1729a) {
            if (!(str2 == null && th == null) && f1730b <= 3) {
                Log.d(c(str), str2, th);
            }
        }
    }

    public static void a(String str, Object... objArr) {
        if (f1729a && objArr != null && f1730b <= 3) {
            Log.v(c(str), a(objArr));
        }
    }

    public static void b(String str) {
        if (f1729a) {
            b("Logger", str);
        }
    }

    public static void b(String str, String str2) {
        if (f1729a && str2 != null && f1730b <= 4) {
            Log.i(c(str), str2);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        if (f1729a) {
            if (!(str2 == null && th == null) && f1730b <= 4) {
                Log.i(c(str), str2, th);
            }
        }
    }

    public static void b(String str, Object... objArr) {
        if (f1729a && objArr != null && f1730b <= 4) {
            Log.v(c(str), a(objArr));
        }
    }

    public static void c(String str, String str2) {
        if (f1729a && str2 != null && f1730b <= 6) {
            Log.e(c(str), str2);
        }
    }

    public static void c(String str, String str2, Throwable th) {
        if (f1729a) {
            if (!(str2 == null && th == null) && f1730b <= 6) {
                Log.e(c(str), str2, th);
            }
        }
    }

    private static String a(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            if (obj != null) {
                sb.append(obj.toString());
            } else {
                sb.append(" null ");
            }
            sb.append(" ");
        }
        return sb.toString();
    }

    private static String c(String str) {
        if (TextUtils.isEmpty(f1731c)) {
            return str;
        }
        return a(a.i.f11175d + f1731c + "]-[" + str + a.i.f11176e);
    }
}
