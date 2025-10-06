package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

/* compiled from: AESUtils.java */
/* loaded from: classes2.dex */
public class a {

    /* compiled from: AESUtils.java */
    /* renamed from: com.bytedance.sdk.component.utils.a$a, reason: collision with other inner class name */
    static class C0128a {

        /* renamed from: a, reason: collision with root package name */
        static final Random f4008a = a.c();
    }

    public static JSONObject a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        return a(jSONObject.toString());
    }

    public static JSONObject a(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            try {
                String b2 = b(str);
                if (!TextUtils.isEmpty(b2)) {
                    jSONObject.put("message", b2);
                    jSONObject.put("cypher", 3);
                } else {
                    jSONObject.put("message", str);
                    jSONObject.put("cypher", 0);
                }
            } catch (Throwable th) {
                l.b(th.getMessage());
            }
        } catch (Throwable unused) {
            jSONObject.put("message", str);
            jSONObject.put("cypher", 0);
        }
        return jSONObject;
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String a2 = a();
        String a3 = a(a2, 32);
        String b2 = b();
        return "3" + a2 + b2 + ((a3 == null || b2 == null) ? null : com.bytedance.sdk.component.c.a.a(str, b2, a3));
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String a2 = a(str.substring(1, 33), 32);
        String substring = str.substring(33, 49);
        return (substring == null || a2 == null) ? str : com.bytedance.sdk.component.c.a.b(str.substring(49), substring, a2);
    }

    public static String a() {
        String a2 = a(16);
        if (a2 == null || a2.length() != 32) {
            return null;
        }
        return a2;
    }

    public static String a(String str, int i2) {
        if (str == null || str.length() != i2) {
            return null;
        }
        int i3 = i2 / 2;
        return str.substring(i3, i2) + str.substring(0, i3);
    }

    public static String b() {
        String a2 = a(8);
        if (a2 == null || a2.length() != 16) {
            return null;
        }
        return a2;
    }

    public static String a(int i2) {
        try {
            byte[] bArr = new byte[i2];
            C0128a.f4008a.nextBytes(bArr);
            return e.a(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Random c() {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                return SecureRandom.getInstanceStrong();
            } catch (Throwable unused) {
                return new SecureRandom();
            }
        }
        return new SecureRandom();
    }
}
