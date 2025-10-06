package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.pgl.ssdk.ces.C8581a;
import org.json.JSONObject;

/* renamed from: com.pgl.ssdk.y */
/* loaded from: classes4.dex */
public class C8608y {

    /* renamed from: a */
    static int f24698a = 504;

    /* renamed from: b */
    static String f24699b = null;

    /* renamed from: c */
    static String f24700c = "";

    /* renamed from: d */
    private static Context f24701d;

    /* renamed from: a */
    public static String m29097a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("os", "Android");
            jSONObject.put("version", "1.0.0.3.overseas-rc.4");
            String str = f24700c;
            if (str == null || str.length() <= 0) {
                try {
                    jSONObject.put("token_id", C8581a.meta(303, f24701d, null));
                } catch (Throwable unused) {
                    jSONObject.put("token_id", "");
                }
            } else {
                jSONObject.put("token_id", f24700c);
            }
            jSONObject.put("code", f24698a);
            return Base64.encodeToString(jSONObject.toString().getBytes(), 2);
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* renamed from: a */
    public static void m29098a(Context context, String str, InterfaceC8575D interfaceC8575D) {
        if (f24701d == null) {
            f24701d = context;
        }
        int i2 = f24698a;
        if (i2 == 102 || i2 == 202 || i2 == 200) {
            return;
        }
        System.currentTimeMillis();
        f24699b = str;
        f24698a = 102;
        HandlerC8601r m29092b = C8604u.m29091a().m29092b();
        if (m29092b != null) {
            m29092b.post(new RunnableC8573B(context, interfaceC8575D));
        }
    }

    /* renamed from: b */
    public static String m29099b() {
        if (TextUtils.isEmpty(f24700c)) {
            f24700c = (String) C8581a.meta(303, f24701d, null);
        }
        return f24700c;
    }

    /* renamed from: c */
    public static void m29100c() {
        if (f24701d != null) {
            f24698a = 102;
            C8604u.m29091a().m29092b().post(new RunnableC8573B(f24701d, null));
        }
    }
}
