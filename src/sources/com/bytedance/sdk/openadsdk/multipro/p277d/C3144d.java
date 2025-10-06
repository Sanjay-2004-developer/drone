package com.bytedance.sdk.openadsdk.multipro.p277d;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.C2312b;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.multipro.C3136b;

/* compiled from: TTSaveHelper.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.d.d */
/* loaded from: classes2.dex */
public class C3144d {
    /* renamed from: a */
    private static boolean m18140a() {
        return C2985o.m16723a() == null;
    }

    /* renamed from: b */
    private static String m18142b(String str) {
        return TextUtils.isEmpty(str) ? "tt_sp" : str;
    }

    /* renamed from: a */
    public static void m18135a(String str, String str2, Boolean bool) {
        if (m18140a()) {
            return;
        }
        if (C3136b.m18071c()) {
            C3141a.m18102a(m18142b(str), str2, bool);
        } else {
            m18138a(m18142b(str), str2, bool);
        }
    }

    /* renamed from: a */
    public static void m18137a(String str, String str2, Long l2) {
        if (m18140a()) {
            return;
        }
        if (C3136b.m18071c()) {
            C3141a.m18105a(m18142b(str), str2, l2);
        } else {
            m18138a(m18142b(str), str2, l2);
        }
    }

    /* renamed from: a */
    public static void m18139a(String str, String str2, String str3) {
        if (m18140a()) {
            return;
        }
        if (C3136b.m18071c()) {
            C3141a.m18106a(m18142b(str), str2, str3);
        } else {
            m18138a(m18142b(str), str2, str3);
        }
    }

    /* renamed from: a */
    public static void m18136a(String str, String str2, Integer num) {
        if (m18140a()) {
            return;
        }
        if (C3136b.m18071c()) {
            C3141a.m18104a(m18142b(str), str2, num);
        } else {
            m18138a(m18142b(str), str2, num);
        }
    }

    /* renamed from: a */
    public static int m18131a(String str, String str2, int i2) {
        if (m18140a()) {
            return i2;
        }
        if (C3136b.m18071c()) {
            return C3141a.m18096a(m18142b(str), str2, i2);
        }
        return C3141a.m18095a(C2985o.m16723a(), m18142b(str), str2, i2);
    }

    /* renamed from: a */
    public static boolean m18141a(String str, String str2, boolean z) {
        if (m18140a()) {
            return z;
        }
        if (C3136b.m18071c()) {
            return C3141a.m18109a(m18142b(str), str2, z);
        }
        return C3141a.m18108a(C2985o.m16723a(), m18142b(str), str2, z);
    }

    /* renamed from: a */
    public static long m18132a(String str, String str2, long j2) {
        if (m18140a()) {
            return j2;
        }
        if (C3136b.m18071c()) {
            return C3141a.m18098a(m18142b(str), str2, j2);
        }
        return C3141a.m18097a(C2985o.m16723a(), m18142b(str), str2, j2);
    }

    /* renamed from: b */
    public static String m18143b(String str, String str2, String str3) {
        if (m18140a()) {
            return str3;
        }
        if (C3136b.m18071c()) {
            return C3141a.m18112b(m18142b(str), str2, str3);
        }
        return C3141a.m18099a(C2985o.m16723a(), m18142b(str), str2, str3);
    }

    /* renamed from: a */
    public static void m18134a(String str, String str2) {
        if (m18140a()) {
            return;
        }
        try {
            if (C3136b.m18071c()) {
                C3141a.m18113b(m18142b(str), str2);
            } else {
                C3142b.m18127b(C2985o.m16723a(), m18142b(str), str2);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m18133a(String str) {
        if (m18140a()) {
            return;
        }
        if (C3136b.m18071c()) {
            C3141a.m18101a(m18142b(str));
        } else {
            C3142b.m18126b(C2985o.m16723a(), m18142b(str));
        }
    }

    /* renamed from: a */
    private static <T> void m18138a(String str, String str2, T t) {
        String m18100a = C3141a.m18100a(str, str2);
        if (C2922h.m15905e(m18100a)) {
            C2312b.c m12301b = C2312b.m12275a(C2985o.m16723a(), m18142b(m18100a)).m12301b();
            C3142b.m18122a(m12301b, str2, (Object) t);
            m12301b.apply();
        } else {
            SharedPreferences m18116a = C3142b.m18116a(C2985o.m16723a(), m18142b(m18100a));
            if (m18116a == null) {
                return;
            }
            SharedPreferences.Editor edit = m18116a.edit();
            C3142b.m18121a(edit, str2, t);
            edit.apply();
        }
    }
}
