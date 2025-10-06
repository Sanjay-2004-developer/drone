package com.bytedance.sdk.component.p206f.p210d;

import android.util.Log;
import com.bytedance.sdk.component.utils.C2528l;

/* compiled from: NLogger.java */
/* renamed from: com.bytedance.sdk.component.f.d.e */
/* loaded from: classes2.dex */
public class C2499e {

    /* renamed from: a */
    private static boolean f8643a = false;

    /* renamed from: b */
    private static int f8644b = 4;

    /* renamed from: a */
    public static boolean m13349a() {
        return f8643a;
    }

    /* renamed from: a */
    public static void m13347a(String str) {
        m13348a("NetLog", str);
    }

    /* renamed from: a */
    public static void m13348a(String str, String str2) {
        if (f8643a && str2 != null && f8644b <= 2) {
            Log.v(C2528l.m13489e(str), str2);
        }
    }

    /* renamed from: b */
    public static void m13350b(String str, String str2) {
        if (f8643a && str2 != null && f8644b <= 4) {
            Log.i(C2528l.m13489e(str), str2);
        }
    }
}
