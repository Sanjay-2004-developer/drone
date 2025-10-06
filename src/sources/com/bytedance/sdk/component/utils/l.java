package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.sdk.constants.a;

/* compiled from: Logger.java */
/* loaded from: classes2.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f4019a = false;

    /* renamed from: b, reason: collision with root package name */
    private static int f4020b = 4;

    /* renamed from: c, reason: collision with root package name */
    private static com.bytedance.sdk.component.a f4021c = null;

    /* renamed from: d, reason: collision with root package name */
    private static String f4022d = "";

    public static void a(String str) {
        f4022d = str;
    }

    public static void a(int i2) {
        f4020b = i2;
    }

    public static boolean a() {
        return f4020b <= 3;
    }

    public static void b() {
        f4019a = true;
        a(3);
    }

    public static void c() {
        f4019a = false;
        a(7);
    }

    public static boolean d() {
        return f4019a;
    }

    public static void a(String str, String str2) {
        com.bytedance.sdk.component.a aVar = f4021c;
        if (aVar != null) {
            aVar.a(e(str), str2);
        }
        if (f4019a && str2 != null && f4020b <= 2) {
            Log.v(e(str), str2);
        }
    }

    public static void b(String str) {
        if (f4019a) {
            b("Logger", str);
        }
    }

    public static void b(String str, String str2) {
        com.bytedance.sdk.component.a aVar = f4021c;
        if (aVar != null) {
            aVar.b(e(str), str2);
        }
        if (f4019a && str2 != null && f4020b <= 3) {
            Log.d(e(str), str2);
        }
    }

    public static void a(String str, String str2, Throwable th) {
        com.bytedance.sdk.component.a aVar = f4021c;
        if (aVar != null) {
            aVar.b(e(str), str2 + Log.getStackTraceString(th));
        }
        if (f4019a) {
            if (!(str2 == null && th == null) && f4020b <= 3) {
                Log.d(e(str), str2, th);
            }
        }
    }

    public static void a(String str, Object... objArr) {
        com.bytedance.sdk.component.a aVar = f4021c;
        if (aVar != null) {
            aVar.b(e(str), a(objArr));
        }
        if (f4019a && objArr != null && f4020b <= 3) {
            Log.d(e(str), a(objArr));
        }
    }

    public static void c(String str, String str2) {
        com.bytedance.sdk.component.a aVar = f4021c;
        if (aVar != null) {
            aVar.c(e(str), str2);
        }
        if (f4019a && str2 != null && f4020b <= 4) {
            Log.i(e(str), str2);
        }
    }

    public static void b(String str, Object... objArr) {
        com.bytedance.sdk.component.a aVar = f4021c;
        if (aVar != null) {
            aVar.c(e(str), a(objArr));
        }
        if (f4019a && objArr != null && f4020b <= 4) {
            Log.i(e(str), a(objArr));
        }
    }

    public static void c(String str) {
        if (f4019a) {
            d("Logger", str);
        }
    }

    public static void d(String str, String str2) {
        com.bytedance.sdk.component.a aVar = f4021c;
        if (aVar != null) {
            aVar.d(e(str), str2);
        }
        if (f4019a && str2 != null && f4020b <= 5) {
            Log.w(e(str), str2);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        com.bytedance.sdk.component.a aVar = f4021c;
        if (aVar != null) {
            aVar.a(e(str), str2, th);
        }
        if (f4019a) {
            if (!(str2 == null && th == null) && f4020b <= 5) {
                Log.w(e(str), str2, th);
            }
        }
    }

    public static void c(String str, Object... objArr) {
        com.bytedance.sdk.component.a aVar = f4021c;
        if (aVar != null) {
            aVar.d(e(str), a(objArr));
        }
        if (f4019a && objArr != null && f4020b <= 5) {
            Log.w(e(str), a(objArr));
        }
    }

    public static void d(String str) {
        if (f4019a) {
            e("Logger", str);
        }
    }

    public static void e(String str, String str2) {
        com.bytedance.sdk.component.a aVar = f4021c;
        if (aVar != null) {
            aVar.e(e(str), str2);
        }
        if (f4019a && str2 != null && f4020b <= 6) {
            Log.e(e(str), str2);
        }
    }

    public static void a(String str, String str2, String str3, Throwable th) {
        if (f4019a) {
            c(f(str, str2), str3, th);
        }
    }

    public static void c(String str, String str2, Throwable th) {
        com.bytedance.sdk.component.a aVar = f4021c;
        if (aVar != null) {
            aVar.b(e(str), str2, th);
        }
        if (f4019a) {
            if (!(str2 == null && th == null) && f4020b <= 6) {
                Log.e(e(str), str2, th);
            }
        }
    }

    public static void d(String str, Object... objArr) {
        com.bytedance.sdk.component.a aVar = f4021c;
        if (aVar != null) {
            aVar.e(e(str), a(objArr));
        }
        if (f4019a && objArr != null && f4020b <= 6) {
            Log.e(e(str), a(objArr));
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

    public static String e(String str) {
        if (TextUtils.isEmpty(f4022d)) {
            return str;
        }
        return a(a.i.f11175d + f4022d + "]-[" + str + a.i.f11176e);
    }

    public static String f(String str, String str2) {
        if (TextUtils.isEmpty(f4022d)) {
            return str;
        }
        return a(str2 + "]-[" + str);
    }
}
