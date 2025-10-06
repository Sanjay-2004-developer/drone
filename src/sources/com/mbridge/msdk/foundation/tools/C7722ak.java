package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;

/* compiled from: StringUtils.java */
/* renamed from: com.mbridge.msdk.foundation.tools.ak */
/* loaded from: classes3.dex */
public final class C7722ak {
    /* renamed from: a */
    public static boolean m26317a(String str) {
        return str == null || TextUtils.isEmpty(str.trim()) || "null".equals(str);
    }

    /* renamed from: b */
    public static boolean m26318b(String str) {
        return (str == null || TextUtils.isEmpty(str.trim()) || "null".equals(str)) ? false : true;
    }
}
