package com.bytedance.sdk.openadsdk.core;

import android.util.Base64;
import kotlin.text.Typography;

/* compiled from: AESKey.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f5816a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final String f5817b = o.d().c();

    public static String a() {
        return new String(Base64.decode(f5816a, 0)).substring(2);
    }

    public static String b() {
        return new String(Base64.decode(f5817b, 0)).substring(2);
    }

    private static String c() {
        char[] cArr = {203, Typography.paragraph, 168, Typography.degree, 207, 148, 149, 178, 205, Typography.paragraph, 149, 166, 134, 178, 184, Typography.degree, 206, Typography.registered, 187, 178, 150, 185, Typography.section, 166};
        char[] cArr2 = new char[24];
        for (int i2 = 23; i2 >= 0; i2--) {
            cArr2[23 - i2] = (char) (cArr[i2] ^ 255);
        }
        return new String(cArr2);
    }
}
