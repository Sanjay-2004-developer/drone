package com.apm.insight.runtime;

import com.apm.insight.C0790i;
import com.apm.insight.entity.C0773b;
import com.apm.insight.p019k.C0799a;
import com.apm.insight.p019k.C0809k;
import com.apm.insight.p020l.C0823l;
import com.apm.insight.p020l.C0828q;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.apm.insight.runtime.a */
/* loaded from: classes.dex */
public class C0845a {

    /* renamed from: a */
    private static ConcurrentLinkedQueue<Object> f1401a = new ConcurrentLinkedQueue<>();

    /* renamed from: a */
    public static int m1933a(int i2, String... strArr) {
        return C0823l.m1701a(m1936a(), i2, strArr);
    }

    /* renamed from: a */
    public static int m1934a(String... strArr) {
        return C0823l.m1701a(m1936a(), -1, strArr);
    }

    /* renamed from: a */
    public static String m1935a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("exception_modules")) == null) {
            return null;
        }
        return optJSONObject.optString("npth");
    }

    /* renamed from: a */
    public static JSONObject m1936a() {
        return C0861e.m2056c(C0790i.m1466a().m2051e());
    }

    /* renamed from: a */
    public static JSONObject m1937a(JSONArray jSONArray, String str) {
        if (jSONArray != null && jSONArray.length() != 0) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i2).optJSONObject(str);
                if (optJSONObject != null) {
                    return optJSONObject;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public static void m1938a(JSONArray jSONArray, boolean z) {
        if (jSONArray == null) {
            return;
        }
        C0828q.m1774a("apmconfig", "fromnet " + z + " : " + jSONArray);
        if (z) {
            C0809k.m1616f();
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                String next = optJSONObject.keys().next();
                JSONObject optJSONObject2 = optJSONObject.optJSONObject(next);
                C0828q.m1772a((Object) ("update config " + next + " : " + optJSONObject2));
                C0861e.m2053a(next, optJSONObject2);
                if (z) {
                    C0809k.m1608a(next);
                }
            } catch (Throwable unused) {
            }
        }
        C0870n.m2090a(m1937a(jSONArray, String.valueOf(C0790i.m1466a().m2051e())));
        if (z) {
            C0809k.m1609a(false, jSONArray);
        }
    }

    /* renamed from: a */
    public static boolean m1939a(Object obj) {
        String m1355b = C0773b.m1355b(obj);
        if (m1355b != null) {
            return C0861e.m2055b(m1355b);
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m1940a(Object obj, String str) {
        C0861e m2057d;
        String m1355b = C0773b.m1355b(obj);
        if (m1355b == null || (m2057d = C0861e.m2057d(m1355b)) == null) {
            return false;
        }
        return m2057d.m2063a(str);
    }

    /* renamed from: a */
    public static boolean m1941a(String str) {
        if (!C0861e.m2055b(str)) {
            C0799a.m1516b();
        }
        return C0861e.m2059f(str);
    }

    /* renamed from: b */
    public static boolean m1942b() {
        return C0871o.m2127e();
    }

    /* renamed from: b */
    public static boolean m1943b(String str) {
        if (!C0861e.m2055b(str)) {
            C0799a.m1516b();
        }
        return C0861e.m2061h(str);
    }

    /* renamed from: c */
    public static JSONArray m1944c() {
        return C0823l.m1703a(m1936a(), "custom_event_settings", "npth_simple_setting", "max_utm_thread_ignore");
    }

    /* renamed from: c */
    public static boolean m1945c(String str) {
        if (!C0861e.m2055b(str)) {
            C0799a.m1516b();
        }
        return C0861e.m2060g(str);
    }

    /* renamed from: d */
    public static boolean m1946d() {
        return m1934a("custom_event_settings", "npth_simple_setting", "disable_looper_monitor") == 1;
    }

    /* renamed from: e */
    public static boolean m1947e() {
        return m1934a("custom_event_settings", "npth_simple_setting", "enable_all_thread_stack_native") == 1;
    }

    /* renamed from: f */
    public static boolean m1948f() {
        return m1934a("custom_event_settings", "npth_simple_setting", "anr_with_traces_txt") == 1;
    }

    /* renamed from: g */
    public static boolean m1949g() {
        return m1934a("custom_event_settings", "npth_simple_setting", "upload_crash_crash") == 1;
    }

    /* renamed from: h */
    public static boolean m1950h() {
        return m1934a("custom_event_settings", "npth_simple_setting", "force_apm_crash") == 1;
    }

    /* renamed from: i */
    public static boolean m1951i() {
        return m1934a("custom_event_settings", "npth_simple_setting", "enable_killed_anr") == 1;
    }

    /* renamed from: j */
    public static boolean m1952j() {
        return m1934a("custom_event_settings", "npth_simple_setting", "enable_anr_all_process_trace") == 1;
    }
}
