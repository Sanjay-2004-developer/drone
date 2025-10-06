package com.ironsource.sdk.controller;

import com.ironsource.sdk.utils.C7293c;
import java.security.MessageDigest;
import java.util.UUID;

/* renamed from: com.ironsource.sdk.controller.a0 */
/* loaded from: classes3.dex */
final class C7209a0 {

    /* renamed from: b */
    private static final String f17792b = "MD5";

    /* renamed from: a */
    private String f17793a;

    C7209a0(String str) {
        this.f17793a = str;
    }

    /* renamed from: a */
    static String m23098a() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: a */
    private String m23099a(String str) {
        try {
            return C7293c.m23838a(str);
        } catch (Exception e2) {
            e2.printStackTrace();
            return m23101b(str);
        }
    }

    /* renamed from: a */
    private String m23100a(byte[] bArr) throws Exception {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() < 2) {
                hexString = "0" + hexString;
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    /* renamed from: b */
    private String m23101b(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return m23100a(messageDigest.digest());
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    boolean m23102a(String str, String str2, String str3) {
        try {
            return str3.equalsIgnoreCase(m23099a(str + str2 + this.f17793a));
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    String m23103b() {
        return this.f17793a;
    }
}
