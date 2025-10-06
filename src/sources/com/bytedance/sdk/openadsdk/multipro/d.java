package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.o;

/* compiled from: TTPathConst.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public static String f7602a = "com.bytedance.openadsdk";

    /* renamed from: b, reason: collision with root package name */
    public static String f7603b = "content://" + f7602a + ".TTMultiProvider";

    static {
        a();
    }

    public static void a() {
        if (o.a() != null) {
            f7602a = o.a().getPackageName();
            f7603b = "content://" + f7602a + ".TTMultiProvider";
        }
    }
}
