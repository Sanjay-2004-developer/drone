package com.bytedance.sdk.openadsdk.utils;

import android.content.SharedPreferences;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2985o;

/* compiled from: PropSwitchUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.s */
/* loaded from: classes2.dex */
public class C3184s {

    /* renamed from: a */
    public static boolean f13223a = m18453a();

    /* renamed from: a */
    private static boolean m18453a() {
        SharedPreferences sharedPreferences;
        try {
            if (C2985o.m16723a() != null && (sharedPreferences = C2985o.m16723a().getSharedPreferences("pag_sp_prop_switch", 0)) != null) {
                return sharedPreferences.getInt("perf_con_use_prop", 1) == 1;
            }
        } catch (Throwable th) {
            C2528l.m13485d(th.getMessage());
        }
        return true;
    }

    /* renamed from: a */
    public static void m18452a(int i2) {
        try {
            SharedPreferences.Editor edit = C2985o.m16723a().getSharedPreferences("pag_sp_prop_switch", 0).edit();
            edit.putInt("perf_con_use_prop", i2);
            edit.apply();
        } catch (Throwable th) {
            C2528l.m13485d(th.getMessage());
        }
    }
}
