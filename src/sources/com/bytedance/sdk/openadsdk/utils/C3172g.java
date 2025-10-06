package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.multipro.p277d.C3144d;

/* compiled from: ExternalSpUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.g */
/* loaded from: classes2.dex */
public class C3172g {
    /* renamed from: a */
    public static void m18422a(String str) {
        m18423a("any_door_id", str);
    }

    /* renamed from: a */
    public static String m18421a() {
        return m18424b("any_door_id", null);
    }

    /* renamed from: a */
    private static void m18423a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            C3144d.m18139a((String) null, str, str2);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    private static String m18424b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return C3144d.m18143b(null, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }
}
