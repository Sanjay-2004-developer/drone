package com.bytedance.sdk.openadsdk.component.reward;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.multipro.p277d.C3144d;

/* compiled from: SpCache.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.m */
/* loaded from: classes2.dex */
class C2818m {

    /* renamed from: a */
    private final String f10576a;

    C2818m(String str) {
        this.f10576a = TextUtils.isEmpty(str) ? "" : str;
    }

    /* renamed from: e */
    private String m15238e(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "0";
        }
        return this.f10576a + "_cache_" + str;
    }

    /* renamed from: a */
    String m15239a(String str) {
        try {
            return C3144d.m18143b(m15238e(str), "material_data", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    long m15241b(String str) {
        try {
            return C3144d.m18132a(m15238e(str), "create_time", 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: c */
    boolean m15242c(String str) {
        try {
            return C3144d.m18141a(m15238e(str), "has_played", true);
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: a */
    void m15240a(String str, String str2) {
        try {
            C3144d.m18135a(m15238e(str), "has_played", (Boolean) false);
            C3144d.m18137a(m15238e(str), "create_time", Long.valueOf(System.currentTimeMillis()));
            C3144d.m18139a(m15238e(str), "material_data", str2);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    void m15243d(String str) {
        try {
            C3144d.m18133a(m15238e(str));
        } catch (Throwable unused) {
        }
    }
}
