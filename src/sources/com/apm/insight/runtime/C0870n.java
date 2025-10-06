package com.apm.insight.runtime;

import android.text.TextUtils;
import com.apm.insight.C0761c;
import com.apm.insight.C0790i;
import com.apm.insight.p020l.C0820i;
import com.apm.insight.p020l.C0823l;
import com.apm.insight.p020l.C0826o;
import com.apm.insight.p020l.C0828q;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.sdk.constants.C7198a;
import java.io.File;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.apm.insight.runtime.n */
/* loaded from: classes.dex */
public class C0870n {

    /* renamed from: a */
    protected static JSONObject f1488a = new JSONObject();

    /* renamed from: a */
    public static void m2090a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            String m1935a = C0845a.m1935a(jSONObject);
            File file = new File(C0826o.m1762j(C0790i.m1486g()), "apminsight/configCrash/configNative");
            if (m1935a != null) {
                JSONObject jSONObject2 = new JSONObject(m1935a);
                f1488a = jSONObject2;
                C0820i.m1675a(file, m2096b(jSONObject2), false);
            } else {
                f1488a = new JSONObject();
            }
        } catch (JSONException unused) {
        } catch (Throwable th) {
            C0761c.m1259a().m1267a("NPTH_CATCH", th);
        }
    }

    /* renamed from: a */
    public static boolean m2091a(String str, C0862f c0862f) {
        if (f1488a == null) {
            return false;
        }
        if (c0862f == null) {
            c0862f = new C0862f();
        }
        JSONObject optJSONObject = f1488a.optJSONObject(str);
        if (optJSONObject == null || m2092a(optJSONObject.optJSONArray("disable"), c0862f)) {
            return false;
        }
        return m2092a(optJSONObject.optJSONArray(C7069a.f16129h), c0862f);
    }

    /* renamed from: a */
    private static boolean m2092a(JSONArray jSONArray, C0862f c0862f) {
        if (C0823l.m1706a(jSONArray)) {
            return false;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i2);
            if (optJSONObject == null) {
                C0761c.m1259a().m1267a("NPTH_CATCH", new IllegalArgumentException("err config: " + jSONArray));
            } else if (m2093a(optJSONObject, c0862f)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m2093a(JSONObject jSONObject, C0862f c0862f) {
        StringBuilder sb;
        Iterator<String> keys = jSONObject.keys();
        boolean z = false;
        while (keys.hasNext()) {
            String next = keys.next();
            if (!TextUtils.isEmpty(next)) {
                if (next.startsWith("header_")) {
                    if (!m2094a(jSONObject.optJSONObject(next), c0862f.mo2067b(next.substring(7)))) {
                        sb = new StringBuilder("not match ");
                        sb.append(next);
                        C0828q.m1772a((Object) sb.toString());
                        return false;
                    }
                    z = true;
                } else {
                    if (!next.startsWith("java_")) {
                        C0828q.m1772a((Object) ("no rules match " + next));
                    } else if (!m2094a(jSONObject.optJSONObject(next), c0862f.mo1932a(next.substring(5)))) {
                        sb = new StringBuilder("not match ");
                        sb.append(next);
                        C0828q.m1772a((Object) sb.toString());
                        return false;
                    }
                    z = true;
                }
            }
        }
        return z;
    }

    /* renamed from: a */
    private static boolean m2094a(JSONObject jSONObject, Object obj) {
        JSONArray optJSONArray = jSONObject.optJSONArray("values");
        if (optJSONArray.length() == 0) {
            return false;
        }
        String optString = jSONObject.optString("op");
        String valueOf = String.valueOf(obj);
        if (optString.equals(C7198a.i.f17663b)) {
            return valueOf.equals(String.valueOf(optJSONArray.opt(0)));
        }
        if (optString.equals("in")) {
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                if (String.valueOf(optJSONArray.opt(i2)).equals(valueOf)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    private static JSONArray m2095b(JSONArray jSONArray, C0862f c0862f) {
        JSONArray jSONArray2 = new JSONArray();
        if (C0823l.m1706a(jSONArray)) {
            return jSONArray2;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i2);
            if (optJSONObject == null) {
                C0761c.m1259a().m1267a("NPTH_CATCH", new IllegalArgumentException("err config: " + jSONArray));
            } else if (m2093a(optJSONObject, c0862f)) {
                jSONArray2.put(optJSONObject);
            }
        }
        return jSONArray2;
    }

    /* renamed from: b */
    public static JSONObject m2096b(JSONObject jSONObject) {
        StringBuilder sb;
        Iterator<String> keys = jSONObject.keys();
        C0862f c0862f = new C0862f();
        JSONObject jSONObject2 = new JSONObject();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!"configType".equals(next)) {
                JSONObject optJSONObject = jSONObject.optJSONObject(next);
                if (optJSONObject == null) {
                    C0761c.m1259a().m1267a("NPTH_CATCH", new IllegalArgumentException("err config with key: " + next));
                } else {
                    if (m2092a(optJSONObject.optJSONArray("disable"), c0862f)) {
                        sb = new StringBuilder("match diable ");
                    } else {
                        JSONArray m2095b = m2095b(optJSONObject.optJSONArray(C7069a.f16129h), c0862f);
                        if (C0823l.m1706a(m2095b)) {
                            sb = new StringBuilder("not match ");
                        } else {
                            try {
                                jSONObject2.put(next, new JSONObject().put(C7069a.f16129h, m2095b));
                            } catch (JSONException unused) {
                            }
                        }
                    }
                    sb.append(next);
                    C0828q.m1772a((Object) sb.toString());
                }
            }
        }
        return jSONObject2;
    }
}
