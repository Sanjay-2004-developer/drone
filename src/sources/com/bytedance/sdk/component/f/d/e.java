package com.bytedance.sdk.component.f.d;

import android.util.Log;
import com.bytedance.sdk.component.utils.l;

/* compiled from: NLogger.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f3945a = false;

    /* renamed from: b, reason: collision with root package name */
    private static int f3946b = 4;

    public static boolean a() {
        return f3945a;
    }

    public static void a(String str) {
        a("NetLog", str);
    }

    public static void a(String str, String str2) {
        if (f3945a && str2 != null && f3946b <= 2) {
            Log.v(l.e(str), str2);
        }
    }

    public static void b(String str, String str2) {
        if (f3945a && str2 != null && f3946b <= 4) {
            Log.i(l.e(str), str2);
        }
    }
}
