package com.bytedance.sdk.openadsdk.core;

import android.util.Base64;
import kotlin.text.Typography;

/* compiled from: AESKey.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.a */
/* loaded from: classes2.dex */
public final class C2852a {

    /* renamed from: a */
    private static final String f10752a = m15436c();

    /* renamed from: b */
    private static final String f10753b = C2985o.m16727d().mo16880c();

    /* renamed from: a */
    public static String m15434a() {
        return new String(Base64.decode(f10752a, 0)).substring(2);
    }

    /* renamed from: b */
    public static String m15435b() {
        return new String(Base64.decode(f10753b, 0)).substring(2);
    }

    /* renamed from: c */
    private static String m15436c() {
        char[] cArr = {203, Typography.paragraph, 168, Typography.degree, 207, 148, 149, 178, 205, Typography.paragraph, 149, 166, 134, 178, 184, Typography.degree, 206, Typography.registered, 187, 178, 150, 185, Typography.section, 166};
        char[] cArr2 = new char[24];
        for (int i2 = 23; i2 >= 0; i2--) {
            cArr2[23 - i2] = (char) (cArr[i2] ^ 255);
        }
        return new String(cArr2);
    }
}
