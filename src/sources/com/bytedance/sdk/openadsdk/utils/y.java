package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: TempSPUtils.java */
/* loaded from: classes2.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<String, y> f7763a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private SharedPreferences f7764b;

    public static y a(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_ad_sdk_sp";
        }
        Map<String, y> map = f7763a;
        y yVar = map.get(str);
        if (yVar != null) {
            return yVar;
        }
        y yVar2 = new y(str, context);
        map.put(str, yVar2);
        return yVar2;
    }

    private y(String str, Context context) {
        if (context != null) {
            this.f7764b = context.getSharedPreferences(str, 0);
        }
    }

    public String a(String str, String str2) {
        try {
            return this.f7764b.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public void a(String str) {
        try {
            this.f7764b.edit().remove(str).apply();
        } catch (Throwable unused) {
        }
    }
}
