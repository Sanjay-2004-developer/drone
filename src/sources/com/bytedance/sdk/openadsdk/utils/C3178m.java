package com.bytedance.sdk.openadsdk.utils;

import com.bytedance.sdk.openadsdk.multipro.p277d.C3144d;

/* compiled from: LastShowAdSP.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.m */
/* loaded from: classes2.dex */
public class C3178m {
    /* renamed from: a */
    public static String m18435a() {
        return "sp_last_ad_show_cache_show_ad";
    }

    /* renamed from: b */
    public static String m18437b() {
        try {
            return C3144d.m18143b(m18435a(), "material_data", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static String m18438c() {
        try {
            return C3144d.m18143b(m18435a(), "show_ad_tag", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static long m18439d() {
        try {
            return C3144d.m18132a(m18435a(), "show_time", 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: a */
    public static void m18436a(String str, String str2) {
        try {
            C3144d.m18137a(m18435a(), "show_time", Long.valueOf(System.currentTimeMillis()));
            C3144d.m18139a(m18435a(), "material_data", str);
            C3144d.m18139a(m18435a(), "show_ad_tag", str2);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: e */
    public static void m18440e() {
        try {
            C3144d.m18133a(m18435a());
        } catch (Throwable unused) {
        }
    }
}
