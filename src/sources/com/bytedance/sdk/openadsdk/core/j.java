package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import java.util.Locale;

/* compiled from: IdUtils.java */
/* loaded from: classes2.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private static String f6231a;

    /* renamed from: b, reason: collision with root package name */
    private static String f6232b;

    /* renamed from: c, reason: collision with root package name */
    private static String f6233c;

    /* renamed from: d, reason: collision with root package name */
    private static String f6234d;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f6235e;

    private static Context d(Context context) {
        return context == null ? o.a() : context;
    }

    public static String a(Context context) {
        if (!TextUtils.isEmpty(f6231a)) {
            return f6231a;
        }
        f(context);
        return f6231a;
    }

    public static String b(Context context) {
        if (f6233c == null && !f6235e) {
            synchronized (j.class) {
                if (!f6235e) {
                    e(context);
                }
            }
        }
        return f6233c;
    }

    public static String c(Context context) {
        if (TextUtils.isEmpty(f6234d) && !f6235e) {
            synchronized (j.class) {
                if (!f6235e) {
                    e(context);
                }
            }
        }
        return f6234d;
    }

    public static void a(Context context, String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(f6231a)) {
            c.a(context).a("did", str);
            f6231a = str;
        }
        if (TextUtils.isEmpty(f6231a)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.e.c.b(f6231a);
    }

    private static void e(Context context) {
        Context d2;
        if (f6235e || (d2 = d(context)) == null) {
            return;
        }
        f6232b = b();
        f6233c = String.valueOf(Build.TIME);
        f6234d = c.a(d2).b("uuid", (String) null);
        f6235e = true;
    }

    private static void f(Context context) {
        Context d2 = d(context);
        if (d2 == null) {
            return;
        }
        f6231a = c.a(d2).b("did", (String) null);
    }

    private static String b() {
        StringBuilder sb = new StringBuilder();
        try {
            if (com.bytedance.sdk.openadsdk.utils.t.e()) {
                sb.append("MIUI-");
            } else if (com.bytedance.sdk.openadsdk.utils.t.b()) {
                sb.append("FLYME-");
            } else {
                String n2 = com.bytedance.sdk.openadsdk.utils.t.n();
                if (com.bytedance.sdk.openadsdk.utils.t.a(n2)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(n2)) {
                    sb.append(n2);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    public static String a() {
        Locale locale;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                locale = LocaleList.getDefault().get(0);
            } else {
                locale = Locale.getDefault();
            }
            String language = locale != null ? locale.getLanguage() : "";
            if (locale == null || !"zh".equals(language)) {
                return language;
            }
            String locale2 = locale.toString();
            if (locale.toString().length() >= 5) {
                locale2 = locale2.substring(0, 5);
            }
            return Locale.SIMPLIFIED_CHINESE.toString().equals(locale2) ? "zh" : "zh-Hant";
        } catch (Throwable unused) {
            return "";
        }
    }
}
