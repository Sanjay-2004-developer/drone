package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.InterfaceC2107a;
import com.ironsource.sdk.constants.C7198a;

/* compiled from: Logger.java */
/* renamed from: com.bytedance.sdk.component.utils.l */
/* loaded from: classes2.dex */
public class C2528l {

    /* renamed from: a */
    private static boolean f8717a = false;

    /* renamed from: b */
    private static int f8718b = 4;

    /* renamed from: c */
    private static InterfaceC2107a f8719c = null;

    /* renamed from: d */
    private static String f8720d = "";

    /* renamed from: a */
    public static void m13469a(String str) {
        f8720d = str;
    }

    /* renamed from: a */
    public static void m13468a(int i2) {
        f8718b = i2;
    }

    /* renamed from: a */
    public static boolean m13474a() {
        return f8718b <= 3;
    }

    /* renamed from: b */
    public static void m13475b() {
        f8717a = true;
        m13468a(3);
    }

    /* renamed from: c */
    public static void m13480c() {
        f8717a = false;
        m13468a(7);
    }

    /* renamed from: d */
    public static boolean m13488d() {
        return f8717a;
    }

    /* renamed from: a */
    public static void m13470a(String str, String str2) {
        InterfaceC2107a interfaceC2107a = f8719c;
        if (interfaceC2107a != null) {
            interfaceC2107a.m11073a(m13489e(str), str2);
        }
        if (f8717a && str2 != null && f8718b <= 2) {
            Log.v(m13489e(str), str2);
        }
    }

    /* renamed from: b */
    public static void m13476b(String str) {
        if (f8717a) {
            m13477b("Logger", str);
        }
    }

    /* renamed from: b */
    public static void m13477b(String str, String str2) {
        InterfaceC2107a interfaceC2107a = f8719c;
        if (interfaceC2107a != null) {
            interfaceC2107a.m11075b(m13489e(str), str2);
        }
        if (f8717a && str2 != null && f8718b <= 3) {
            Log.d(m13489e(str), str2);
        }
    }

    /* renamed from: a */
    public static void m13472a(String str, String str2, Throwable th) {
        InterfaceC2107a interfaceC2107a = f8719c;
        if (interfaceC2107a != null) {
            interfaceC2107a.m11075b(m13489e(str), str2 + Log.getStackTraceString(th));
        }
        if (f8717a) {
            if (!(str2 == null && th == null) && f8718b <= 3) {
                Log.d(m13489e(str), str2, th);
            }
        }
    }

    /* renamed from: a */
    public static void m13473a(String str, Object... objArr) {
        InterfaceC2107a interfaceC2107a = f8719c;
        if (interfaceC2107a != null) {
            interfaceC2107a.m11075b(m13489e(str), m13467a(objArr));
        }
        if (f8717a && objArr != null && f8718b <= 3) {
            Log.d(m13489e(str), m13467a(objArr));
        }
    }

    /* renamed from: c */
    public static void m13482c(String str, String str2) {
        InterfaceC2107a interfaceC2107a = f8719c;
        if (interfaceC2107a != null) {
            interfaceC2107a.m11077c(m13489e(str), str2);
        }
        if (f8717a && str2 != null && f8718b <= 4) {
            Log.i(m13489e(str), str2);
        }
    }

    /* renamed from: b */
    public static void m13479b(String str, Object... objArr) {
        InterfaceC2107a interfaceC2107a = f8719c;
        if (interfaceC2107a != null) {
            interfaceC2107a.m11077c(m13489e(str), m13467a(objArr));
        }
        if (f8717a && objArr != null && f8718b <= 4) {
            Log.i(m13489e(str), m13467a(objArr));
        }
    }

    /* renamed from: c */
    public static void m13481c(String str) {
        if (f8717a) {
            m13486d("Logger", str);
        }
    }

    /* renamed from: d */
    public static void m13486d(String str, String str2) {
        InterfaceC2107a interfaceC2107a = f8719c;
        if (interfaceC2107a != null) {
            interfaceC2107a.m11078d(m13489e(str), str2);
        }
        if (f8717a && str2 != null && f8718b <= 5) {
            Log.w(m13489e(str), str2);
        }
    }

    /* renamed from: b */
    public static void m13478b(String str, String str2, Throwable th) {
        InterfaceC2107a interfaceC2107a = f8719c;
        if (interfaceC2107a != null) {
            interfaceC2107a.m11074a(m13489e(str), str2, th);
        }
        if (f8717a) {
            if (!(str2 == null && th == null) && f8718b <= 5) {
                Log.w(m13489e(str), str2, th);
            }
        }
    }

    /* renamed from: c */
    public static void m13484c(String str, Object... objArr) {
        InterfaceC2107a interfaceC2107a = f8719c;
        if (interfaceC2107a != null) {
            interfaceC2107a.m11078d(m13489e(str), m13467a(objArr));
        }
        if (f8717a && objArr != null && f8718b <= 5) {
            Log.w(m13489e(str), m13467a(objArr));
        }
    }

    /* renamed from: d */
    public static void m13485d(String str) {
        if (f8717a) {
            m13490e("Logger", str);
        }
    }

    /* renamed from: e */
    public static void m13490e(String str, String str2) {
        InterfaceC2107a interfaceC2107a = f8719c;
        if (interfaceC2107a != null) {
            interfaceC2107a.m11079e(m13489e(str), str2);
        }
        if (f8717a && str2 != null && f8718b <= 6) {
            Log.e(m13489e(str), str2);
        }
    }

    /* renamed from: a */
    public static void m13471a(String str, String str2, String str3, Throwable th) {
        if (f8717a) {
            m13483c(m13491f(str, str2), str3, th);
        }
    }

    /* renamed from: c */
    public static void m13483c(String str, String str2, Throwable th) {
        InterfaceC2107a interfaceC2107a = f8719c;
        if (interfaceC2107a != null) {
            interfaceC2107a.m11076b(m13489e(str), str2, th);
        }
        if (f8717a) {
            if (!(str2 == null && th == null) && f8718b <= 6) {
                Log.e(m13489e(str), str2, th);
            }
        }
    }

    /* renamed from: d */
    public static void m13487d(String str, Object... objArr) {
        InterfaceC2107a interfaceC2107a = f8719c;
        if (interfaceC2107a != null) {
            interfaceC2107a.m11079e(m13489e(str), m13467a(objArr));
        }
        if (f8717a && objArr != null && f8718b <= 6) {
            Log.e(m13489e(str), m13467a(objArr));
        }
    }

    /* renamed from: a */
    private static String m13467a(Object... objArr) {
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

    /* renamed from: e */
    public static String m13489e(String str) {
        if (TextUtils.isEmpty(f8720d)) {
            return str;
        }
        return m13467a(C7198a.i.f17667d + f8720d + "]-[" + str + C7198a.i.f17669e);
    }

    /* renamed from: f */
    public static String m13491f(String str, String str2) {
        if (TextUtils.isEmpty(f8720d)) {
            return str;
        }
        return m13467a(str2 + "]-[" + str);
    }
}
