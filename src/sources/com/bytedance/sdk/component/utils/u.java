package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;

/* compiled from: TTAppInfoUtils.java */
/* loaded from: classes2.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    private static volatile String f4032a;

    public static String a() {
        if (!TextUtils.isEmpty(f4032a)) {
            return f4032a;
        }
        f4032a = Build.MODEL;
        return f4032a;
    }
}
