package com.bytedance.sdk.component.p159a;

import android.text.TextUtils;

/* compiled from: SerializeHelper.java */
/* renamed from: com.bytedance.sdk.component.a.y */
/* loaded from: classes2.dex */
class C2132y {

    /* renamed from: a */
    private static boolean f6907a;

    /* renamed from: a */
    static String m11198a() {
        return "";
    }

    /* renamed from: a */
    static String m11200a(Throwable th) {
        StringBuilder sb = new StringBuilder("{\"code\":");
        sb.append(th instanceof C2126s ? ((C2126s) th).f6875a : 0);
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: a */
    static String m11199a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "{\"code\":1}";
        }
        String substring = f6907a ? str.substring(1, str.length() - 1) : "";
        String str2 = "{\"code\":1,\"__data\":" + str;
        if (!substring.isEmpty()) {
            return str2 + "," + substring + "}";
        }
        return str2 + "}";
    }

    /* renamed from: a */
    static void m11201a(boolean z) {
        f6907a = z;
    }
}
