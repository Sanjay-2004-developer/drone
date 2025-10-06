package com.bytedance.sdk.component.e.a.a.a;

import com.bytedance.sdk.component.e.a.i;

/* compiled from: TTPathConst.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public static String f3647a = "com.bytedance.openadsdk";

    /* renamed from: b, reason: collision with root package name */
    public static String f3648b = "content://" + f3647a + ".TTMultiProvider";

    static {
        a();
    }

    public static void a() {
        if (i.g().f() != null) {
            f3647a = i.g().f().getPackageName();
            f3648b = "content://" + f3647a + ".TTMultiProvider";
        }
    }
}
