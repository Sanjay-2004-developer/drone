package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.p244e.C2894c;
import com.bytedance.sdk.openadsdk.utils.C3185t;
import java.util.Locale;

/* compiled from: IdUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.j */
/* loaded from: classes2.dex */
public class C2924j {

    /* renamed from: a */
    private static String f11190a;

    /* renamed from: b */
    private static String f11191b;

    /* renamed from: c */
    private static String f11192c;

    /* renamed from: d */
    private static String f11193d;

    /* renamed from: e */
    private static boolean f11194e;

    /* renamed from: d */
    private static Context m15954d(Context context) {
        return context == null ? C2985o.m16723a() : context;
    }

    /* renamed from: a */
    public static String m15949a(Context context) {
        if (!TextUtils.isEmpty(f11190a)) {
            return f11190a;
        }
        m15956f(context);
        return f11190a;
    }

    /* renamed from: b */
    public static String m15952b(Context context) {
        if (f11192c == null && !f11194e) {
            synchronized (C2924j.class) {
                if (!f11194e) {
                    m15955e(context);
                }
            }
        }
        return f11192c;
    }

    /* renamed from: c */
    public static String m15953c(Context context) {
        if (TextUtils.isEmpty(f11193d) && !f11194e) {
            synchronized (C2924j.class) {
                if (!f11194e) {
                    m15955e(context);
                }
            }
        }
        return f11193d;
    }

    /* renamed from: a */
    public static void m15950a(Context context, String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(f11190a)) {
            C2883c.m15594a(context).m15597a("did", str);
            f11190a = str;
        }
        if (TextUtils.isEmpty(f11190a)) {
            return;
        }
        C2894c.m15654b(f11190a);
    }

    /* renamed from: e */
    private static void m15955e(Context context) {
        Context m15954d;
        if (f11194e || (m15954d = m15954d(context)) == null) {
            return;
        }
        f11191b = m15951b();
        f11192c = String.valueOf(Build.TIME);
        f11193d = C2883c.m15594a(m15954d).m15600b("uuid", (String) null);
        f11194e = true;
    }

    /* renamed from: f */
    private static void m15956f(Context context) {
        Context m15954d = m15954d(context);
        if (m15954d == null) {
            return;
        }
        f11190a = C2883c.m15594a(m15954d).m15600b("did", (String) null);
    }

    /* renamed from: b */
    private static String m15951b() {
        StringBuilder sb = new StringBuilder();
        try {
            if (C3185t.m18462e()) {
                sb.append("MIUI-");
            } else if (C3185t.m18457b()) {
                sb.append("FLYME-");
            } else {
                String m18471n = C3185t.m18471n();
                if (C3185t.m18455a(m18471n)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(m18471n)) {
                    sb.append(m18471n);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m15948a() {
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
