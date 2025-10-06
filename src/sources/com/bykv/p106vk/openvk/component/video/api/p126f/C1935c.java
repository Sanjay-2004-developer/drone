package com.bykv.p106vk.openvk.component.video.api.p126f;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.sdk.constants.C7198a;

/* compiled from: VLogger.java */
/* renamed from: com.bykv.vk.openvk.component.video.api.f.c */
/* loaded from: classes.dex */
public class C1935c {

    /* renamed from: a */
    private static boolean f6196a = false;

    /* renamed from: b */
    private static int f6197b = 4;

    /* renamed from: c */
    private static String f6198c = "";

    /* renamed from: a */
    public static void m10689a(String str) {
        f6198c = str;
    }

    /* renamed from: a */
    public static void m10688a(int i2) {
        f6197b = i2;
    }

    /* renamed from: a */
    public static void m10687a() {
        f6196a = true;
        m10688a(3);
    }

    /* renamed from: b */
    public static void m10693b() {
        f6196a = false;
        m10688a(7);
    }

    /* renamed from: c */
    public static boolean m10701c() {
        return f6196a;
    }

    /* renamed from: a */
    public static void m10690a(String str, String str2) {
        if (f6196a && str2 != null && f6197b <= 3) {
            Log.d(m10698c(str), str2);
        }
    }

    /* renamed from: a */
    public static void m10691a(String str, String str2, Throwable th) {
        if (f6196a) {
            if (!(str2 == null && th == null) && f6197b <= 3) {
                Log.d(m10698c(str), str2, th);
            }
        }
    }

    /* renamed from: a */
    public static void m10692a(String str, Object... objArr) {
        if (f6196a && objArr != null && f6197b <= 3) {
            Log.v(m10698c(str), m10686a(objArr));
        }
    }

    /* renamed from: b */
    public static void m10694b(String str) {
        if (f6196a) {
            m10695b("Logger", str);
        }
    }

    /* renamed from: b */
    public static void m10695b(String str, String str2) {
        if (f6196a && str2 != null && f6197b <= 4) {
            Log.i(m10698c(str), str2);
        }
    }

    /* renamed from: b */
    public static void m10696b(String str, String str2, Throwable th) {
        if (f6196a) {
            if (!(str2 == null && th == null) && f6197b <= 4) {
                Log.i(m10698c(str), str2, th);
            }
        }
    }

    /* renamed from: b */
    public static void m10697b(String str, Object... objArr) {
        if (f6196a && objArr != null && f6197b <= 4) {
            Log.v(m10698c(str), m10686a(objArr));
        }
    }

    /* renamed from: c */
    public static void m10699c(String str, String str2) {
        if (f6196a && str2 != null && f6197b <= 6) {
            Log.e(m10698c(str), str2);
        }
    }

    /* renamed from: c */
    public static void m10700c(String str, String str2, Throwable th) {
        if (f6196a) {
            if (!(str2 == null && th == null) && f6197b <= 6) {
                Log.e(m10698c(str), str2, th);
            }
        }
    }

    /* renamed from: a */
    private static String m10686a(Object... objArr) {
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

    /* renamed from: c */
    private static String m10698c(String str) {
        if (TextUtils.isEmpty(f6198c)) {
            return str;
        }
        return m10686a(C7198a.i.f17667d + f6198c + "]-[" + str + C7198a.i.f17669e);
    }
}
