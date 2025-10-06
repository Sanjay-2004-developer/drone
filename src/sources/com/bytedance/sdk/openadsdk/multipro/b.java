package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;

/* compiled from: MultiGlobalInfo.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static Boolean f7592a;

    public static void a() {
        f7592a = true;
        com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_info", "is_support_multi_process", (Boolean) true);
    }

    public static void b() {
        f7592a = false;
        BinderPoolService.f7540a = true;
    }

    public static boolean c() {
        Boolean bool = f7592a;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (!l.e()) {
            return false;
        }
        if (f7592a == null) {
            f7592a = Boolean.valueOf(com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_info", "is_support_multi_process", false));
        }
        return f7592a.booleanValue();
    }
}
