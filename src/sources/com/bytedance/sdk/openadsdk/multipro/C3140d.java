package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.C2985o;

/* compiled from: TTPathConst.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.d */
/* loaded from: classes2.dex */
public class C3140d {

    /* renamed from: a */
    public static String f12970a = "com.bytedance.openadsdk";

    /* renamed from: b */
    public static String f12971b = "content://" + f12970a + ".TTMultiProvider";

    static {
        m18093a();
    }

    /* renamed from: a */
    public static void m18093a() {
        if (C2985o.m16723a() != null) {
            f12970a = C2985o.m16723a().getPackageName();
            f12971b = "content://" + f12970a + ".TTMultiProvider";
        }
    }
}
