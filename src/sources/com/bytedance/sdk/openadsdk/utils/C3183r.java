package com.bytedance.sdk.openadsdk.utils;

import java.security.SecureRandom;
import java.util.UUID;
import okio.Utf8;

/* compiled from: PangleUUID.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.r */
/* loaded from: classes2.dex */
public class C3183r {

    /* renamed from: a */
    private static final ThreadLocal<SecureRandom> f13222a = new ThreadLocal<>();

    /* renamed from: a */
    public static String m18451a() {
        byte[] bArr = new byte[16];
        ThreadLocal<SecureRandom> threadLocal = f13222a;
        SecureRandom secureRandom = threadLocal.get();
        if (secureRandom == null) {
            secureRandom = new SecureRandom();
            threadLocal.set(secureRandom);
        }
        secureRandom.nextBytes(bArr);
        byte b2 = (byte) (bArr[6] & 15);
        bArr[6] = b2;
        bArr[6] = (byte) (b2 | 64);
        byte b3 = (byte) (bArr[8] & Utf8.REPLACEMENT_BYTE);
        bArr[8] = b3;
        bArr[8] = (byte) (b3 | 128);
        long j2 = 0;
        long j3 = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            j3 = (j3 << 8) | (bArr[i2] & 255);
        }
        for (int i3 = 8; i3 < 16; i3++) {
            j2 = (j2 << 8) | (bArr[i3] & 255);
        }
        return new UUID(j3, j2).toString();
    }
}
