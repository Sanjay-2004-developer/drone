package com.bytedance.sdk.openadsdk.core.p244e;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C2521e;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SecSdkHelperUtil.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.e.c */
/* loaded from: classes2.dex */
public class C2894c {

    /* renamed from: a */
    private static boolean f10969a = false;

    /* renamed from: a */
    public static void m15650a() {
        if (!f10969a && C2985o.m16727d().mo16851S()) {
            C2893b.m15641a();
            f10969a = C2893b.m15641a().m15645b();
        }
    }

    /* renamed from: a */
    public static void m15651a(String str) {
        if (TextUtils.isEmpty(str) && C2985o.m16727d().mo16851S()) {
            C2893b.m15641a().m15643a(str);
        }
    }

    /* renamed from: b */
    public static void m15654b(String str) {
        if (TextUtils.isEmpty(str) || !C2985o.m16727d().mo16851S()) {
            return;
        }
        C2893b.m15641a().m15644b(str);
    }

    /* renamed from: b */
    public static void m15653b() {
        if (C2985o.m16727d().mo16851S()) {
            C2893b.m15641a().m15647c("AdShow");
        }
    }

    /* renamed from: a */
    public static Map<String, String> m15649a(String str, String str2) {
        if (C2985o.m16727d().mo16851S()) {
            return C2893b.m15641a().m15642a(str, str2 != null ? str2.getBytes() : new byte[0]);
        }
        return new HashMap();
    }

    /* renamed from: a */
    public static void m15652a(JSONObject jSONObject) {
        if (jSONObject != null && C2985o.m16727d().mo16851S()) {
            try {
                jSONObject.put("sec_did", C2893b.m15641a().m15646c());
                String m13443a = C2521e.m13443a(jSONObject.toString());
                Map<String, String> m15642a = C2893b.m15641a().m15642a("https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250", m13443a != null ? m13443a.getBytes() : new byte[0]);
                if (m15642a == null || m15642a.size() <= 0) {
                    return;
                }
                for (String str : m15642a.keySet()) {
                    jSONObject.put(str, m15642a.get(str));
                }
                jSONObject.put("url", "https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250");
                jSONObject.put("pangle_m", m13443a);
            } catch (JSONException e2) {
                C2528l.m13490e("SecSdkHelperUtil", e2.getMessage());
            }
        }
    }

    /* renamed from: c */
    public static String m15655c() {
        if (C2985o.m16727d().mo16851S()) {
            return C2893b.m15641a().m15646c();
        }
        return null;
    }
}
