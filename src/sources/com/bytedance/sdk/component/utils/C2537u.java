package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;

/* compiled from: TTAppInfoUtils.java */
/* renamed from: com.bytedance.sdk.component.utils.u */
/* loaded from: classes2.dex */
public class C2537u {

    /* renamed from: a */
    private static volatile String f8730a;

    /* renamed from: a */
    public static String m13545a() {
        if (!TextUtils.isEmpty(f8730a)) {
            return f8730a;
        }
        f8730a = Build.MODEL;
        return f8730a;
    }
}
