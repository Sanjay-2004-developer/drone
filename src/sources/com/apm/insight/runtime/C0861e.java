package com.apm.insight.runtime;

import com.apm.insight.p020l.C0823l;
import com.apm.insight.p020l.C0828q;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: com.apm.insight.runtime.e */
/* loaded from: classes.dex */
public class C0861e {

    /* renamed from: a */
    private static HashMap<String, C0861e> f1460a = new HashMap<>();

    /* renamed from: b */
    private JSONObject f1461b = null;

    /* renamed from: c */
    private JSONObject f1462c = null;

    /* renamed from: d */
    private boolean f1463d = false;

    /* renamed from: e */
    private String f1464e;

    public C0861e(JSONObject jSONObject, String str) {
        this.f1464e = str;
        m2054a(jSONObject);
        f1460a.put(this.f1464e, this);
        C0828q.m1772a((Object) ("after update aid " + str));
    }

    /* renamed from: a */
    public static void m2053a(String str, JSONObject jSONObject) {
        C0861e c0861e = f1460a.get(str);
        if (c0861e != null) {
            c0861e.m2054a(jSONObject);
        } else {
            new C0861e(jSONObject, str);
        }
    }

    /* renamed from: a */
    private void m2054a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        this.f1461b = jSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("error_module")) == null) {
            return;
        }
        this.f1463d = optJSONObject.optInt("switcher") == 1 && optJSONObject.optInt("err_sampling_rate") == 1;
    }

    /* renamed from: b */
    public static boolean m2055b(String str) {
        return f1460a.get(str) != null;
    }

    /* renamed from: c */
    public static JSONObject m2056c(String str) {
        C0861e c0861e = f1460a.get(str);
        if (c0861e != null) {
            return c0861e.m2062a();
        }
        return null;
    }

    /* renamed from: d */
    public static C0861e m2057d(String str) {
        return f1460a.get(str);
    }

    /* renamed from: e */
    public static long m2058e(String str) {
        C0861e c0861e = f1460a.get(str);
        if (c0861e == null) {
            return 3600000L;
        }
        try {
            return Long.decode(C0823l.m1709b(c0861e.m2062a(), "over_all", "get_settings_interval")).longValue() * 1000;
        } catch (Throwable unused) {
            return 3600000L;
        }
    }

    /* renamed from: f */
    public static boolean m2059f(String str) {
        C0861e c0861e = f1460a.get(str);
        return c0861e != null && c0861e.m2064b();
    }

    /* renamed from: g */
    public static boolean m2060g(String str) {
        C0861e c0861e = f1460a.get(str);
        return c0861e != null && c0861e.m2065c();
    }

    /* renamed from: h */
    public static boolean m2061h(String str) {
        C0861e c0861e = f1460a.get(str);
        return c0861e != null && c0861e.m2066d();
    }

    /* renamed from: a */
    public JSONObject m2062a() {
        return this.f1461b;
    }

    /* renamed from: a */
    public boolean m2063a(String str) {
        if (this.f1461b == null) {
            return false;
        }
        return this.f1463d;
    }

    /* renamed from: b */
    public boolean m2064b() {
        JSONObject jSONObject = this.f1461b;
        return jSONObject != null && 1 == C0823l.m1701a(jSONObject, 0, "crash_module", "switcher");
    }

    /* renamed from: c */
    public boolean m2065c() {
        JSONObject jSONObject = this.f1461b;
        return jSONObject != null && 1 == C0823l.m1701a(jSONObject, 0, "crash_module", "switcher");
    }

    /* renamed from: d */
    public boolean m2066d() {
        JSONObject jSONObject = this.f1461b;
        return jSONObject != null && 1 == C0823l.m1701a(jSONObject, 0, "crash_module", "switcher");
    }
}
