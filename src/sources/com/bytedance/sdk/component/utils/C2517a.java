package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.p178c.C2348a;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

/* compiled from: AESUtils.java */
/* renamed from: com.bytedance.sdk.component.utils.a */
/* loaded from: classes2.dex */
public class C2517a {

    /* compiled from: AESUtils.java */
    /* renamed from: com.bytedance.sdk.component.utils.a$a */
    static class a {

        /* renamed from: a */
        static final Random f8706a = C2517a.m13430c();
    }

    /* renamed from: a */
    public static JSONObject m13426a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        return m13425a(jSONObject.toString());
    }

    /* renamed from: a */
    public static JSONObject m13425a(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            try {
                String m13428b = m13428b(str);
                if (!TextUtils.isEmpty(m13428b)) {
                    jSONObject.put("message", m13428b);
                    jSONObject.put("cypher", 3);
                } else {
                    jSONObject.put("message", str);
                    jSONObject.put("cypher", 0);
                }
            } catch (Throwable th) {
                C2528l.m13476b(th.getMessage());
            }
        } catch (Throwable unused) {
            jSONObject.put("message", str);
            jSONObject.put("cypher", 0);
        }
        return jSONObject;
    }

    /* renamed from: b */
    public static String m13428b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String m13422a = m13422a();
        String m13424a = m13424a(m13422a, 32);
        String m13427b = m13427b();
        return "3" + m13422a + m13427b + ((m13424a == null || m13427b == null) ? null : C2348a.m12477a(str, m13427b, m13424a));
    }

    /* renamed from: c */
    public static String m13429c(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String m13424a = m13424a(str.substring(1, 33), 32);
        String substring = str.substring(33, 49);
        return (substring == null || m13424a == null) ? str : C2348a.m12480b(str.substring(49), substring, m13424a);
    }

    /* renamed from: a */
    public static String m13422a() {
        String m13423a = m13423a(16);
        if (m13423a == null || m13423a.length() != 32) {
            return null;
        }
        return m13423a;
    }

    /* renamed from: a */
    public static String m13424a(String str, int i2) {
        if (str == null || str.length() != i2) {
            return null;
        }
        int i3 = i2 / 2;
        return str.substring(i3, i2) + str.substring(0, i3);
    }

    /* renamed from: b */
    public static String m13427b() {
        String m13423a = m13423a(8);
        if (m13423a == null || m13423a.length() != 16) {
            return null;
        }
        return m13423a;
    }

    /* renamed from: a */
    public static String m13423a(int i2) {
        try {
            byte[] bArr = new byte[i2];
            a.f8706a.nextBytes(bArr);
            return C2521e.m13444a(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static Random m13430c() {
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
