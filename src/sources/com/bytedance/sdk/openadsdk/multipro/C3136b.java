package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.multipro.p277d.C3141a;

/* compiled from: MultiGlobalInfo.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.b */
/* loaded from: classes2.dex */
public class C3136b {

    /* renamed from: a */
    public static Boolean f12960a;

    /* renamed from: a */
    public static void m18069a() {
        f12960a = true;
        C3141a.m18102a("sp_multi_info", "is_support_multi_process", (Boolean) true);
    }

    /* renamed from: b */
    public static void m18070b() {
        f12960a = false;
        BinderPoolService.f12908a = true;
    }

    /* renamed from: c */
    public static boolean m18071c() {
        Boolean bool = f12960a;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (!C2926l.m15963e()) {
            return false;
        }
        if (f12960a == null) {
            f12960a = Boolean.valueOf(C3141a.m18109a("sp_multi_info", "is_support_multi_process", false));
        }
        return f12960a.booleanValue();
    }
}
