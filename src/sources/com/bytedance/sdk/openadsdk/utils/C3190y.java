package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: TempSPUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.y */
/* loaded from: classes2.dex */
public class C3190y {

    /* renamed from: a */
    private static final Map<String, C3190y> f13242a = new HashMap();

    /* renamed from: b */
    private SharedPreferences f13243b;

    /* renamed from: a */
    public static C3190y m18495a(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_ad_sdk_sp";
        }
        Map<String, C3190y> map = f13242a;
        C3190y c3190y = map.get(str);
        if (c3190y != null) {
            return c3190y;
        }
        C3190y c3190y2 = new C3190y(str, context);
        map.put(str, c3190y2);
        return c3190y2;
    }

    private C3190y(String str, Context context) {
        if (context != null) {
            this.f13243b = context.getSharedPreferences(str, 0);
        }
    }

    /* renamed from: a */
    public String m18496a(String str, String str2) {
        try {
            return this.f13243b.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    /* renamed from: a */
    public void m18497a(String str) {
        try {
            this.f13243b.edit().remove(str).apply();
        } catch (Throwable unused) {
        }
    }
}
