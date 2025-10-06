package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    static int f17128a = 504;

    /* renamed from: b, reason: collision with root package name */
    static String f17129b = null;

    /* renamed from: c, reason: collision with root package name */
    static String f17130c = "";

    /* renamed from: d, reason: collision with root package name */
    private static Context f17131d;

    public static String a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("os", "Android");
            jSONObject.put("version", "1.0.0.3.overseas-rc.4");
            String str = f17130c;
            if (str == null || str.length() <= 0) {
                try {
                    jSONObject.put("token_id", com.pgl.ssdk.ces.a.meta(303, f17131d, null));
                } catch (Throwable unused) {
                    jSONObject.put("token_id", "");
                }
            } else {
                jSONObject.put("token_id", f17130c);
            }
            jSONObject.put("code", f17128a);
            return Base64.encodeToString(jSONObject.toString().getBytes(), 2);
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static void a(Context context, String str, D d2) {
        if (f17131d == null) {
            f17131d = context;
        }
        int i2 = f17128a;
        if (i2 == 102 || i2 == 202 || i2 == 200) {
            return;
        }
        System.currentTimeMillis();
        f17129b = str;
        f17128a = 102;
        r b2 = u.a().b();
        if (b2 != null) {
            b2.post(new B(context, d2));
        }
    }

    public static String b() {
        if (TextUtils.isEmpty(f17130c)) {
            f17130c = (String) com.pgl.ssdk.ces.a.meta(303, f17131d, null);
        }
        return f17130c;
    }

    public static void c() {
        if (f17131d != null) {
            f17128a = 102;
            u.a().b().post(new B(f17131d, null));
        }
    }
}
