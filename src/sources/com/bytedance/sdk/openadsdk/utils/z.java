package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;

/* compiled from: TestHelperUtils.java */
/* loaded from: classes2.dex */
public class z {

    /* renamed from: a, reason: collision with root package name */
    private static String f7765a;

    public static boolean c() {
        return false;
    }

    public static boolean a() {
        return com.bytedance.sdk.component.utils.l.d() && com.bytedance.sdk.openadsdk.core.h.b().q() && com.bytedance.sdk.openadsdk.core.h.b().r();
    }

    public static String a(String str) {
        try {
            if (!a()) {
                return str;
            }
            String s2 = com.bytedance.sdk.openadsdk.core.h.b().s();
            if (TextUtils.isEmpty(s2)) {
                return str;
            }
            Log.d("TestHelperUtils", "AnyDoorId=" + s2);
            return Uri.parse(str).buildUpon().appendQueryParameter(b(), s2).appendQueryParameter("aid", "5001121").toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    public static String b() {
        if (TextUtils.isEmpty(f7765a)) {
            f7765a = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return f7765a;
    }
}
