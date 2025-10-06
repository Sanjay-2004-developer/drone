package com.bytedance.sdk.openadsdk.multipro.d;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.b;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.o;

/* compiled from: TTSaveHelper.java */
/* loaded from: classes2.dex */
public class d {
    private static boolean a() {
        return o.a() == null;
    }

    private static String b(String str) {
        return TextUtils.isEmpty(str) ? "tt_sp" : str;
    }

    public static void a(String str, String str2, Boolean bool) {
        if (a()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            a.a(b(str), str2, bool);
        } else {
            a(b(str), str2, bool);
        }
    }

    public static void a(String str, String str2, Long l2) {
        if (a()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            a.a(b(str), str2, l2);
        } else {
            a(b(str), str2, l2);
        }
    }

    public static void a(String str, String str2, String str3) {
        if (a()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            a.a(b(str), str2, str3);
        } else {
            a(b(str), str2, str3);
        }
    }

    public static void a(String str, String str2, Integer num) {
        if (a()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            a.a(b(str), str2, num);
        } else {
            a(b(str), str2, num);
        }
    }

    public static int a(String str, String str2, int i2) {
        if (a()) {
            return i2;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return a.a(b(str), str2, i2);
        }
        return a.a(o.a(), b(str), str2, i2);
    }

    public static boolean a(String str, String str2, boolean z) {
        if (a()) {
            return z;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return a.a(b(str), str2, z);
        }
        return a.a(o.a(), b(str), str2, z);
    }

    public static long a(String str, String str2, long j2) {
        if (a()) {
            return j2;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return a.a(b(str), str2, j2);
        }
        return a.a(o.a(), b(str), str2, j2);
    }

    public static String b(String str, String str2, String str3) {
        if (a()) {
            return str3;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            return a.b(b(str), str2, str3);
        }
        return a.a(o.a(), b(str), str2, str3);
    }

    public static void a(String str, String str2) {
        if (a()) {
            return;
        }
        try {
            if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
                a.b(b(str), str2);
            } else {
                b.b(o.a(), b(str), str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(String str) {
        if (a()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
            a.a(b(str));
        } else {
            b.b(o.a(), b(str));
        }
    }

    private static <T> void a(String str, String str2, T t) {
        String a2 = a.a(str, str2);
        if (h.e(a2)) {
            b.c b2 = com.bytedance.sdk.component.b.a(o.a(), b(a2)).b();
            b.a(b2, str2, (Object) t);
            b2.apply();
        } else {
            SharedPreferences a3 = b.a(o.a(), b(a2));
            if (a3 == null) {
                return;
            }
            SharedPreferences.Editor edit = a3.edit();
            b.a(edit, str2, t);
            edit.apply();
        }
    }
}
