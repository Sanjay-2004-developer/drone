package com.bytedance.sdk.component.adexpress.dynamic.p170c;

import com.bytedance.sdk.component.adexpress.C2148b;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DynamicParserUtils.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.c.h */
/* loaded from: classes2.dex */
public class C2216h {
    /* renamed from: a */
    public static void m12031a(String str, JSONObject jSONObject) {
        JSONObject m11382ai = C2148b.m11382ai(str);
        if (m11382ai == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject optJSONObject = m11382ai.optJSONObject("values");
        if (optJSONObject == null) {
            return;
        }
        m12032a(optJSONObject, jSONObject);
    }

    /* renamed from: a */
    public static JSONObject m12028a(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject m11382ai = C2148b.m11382ai(str);
        if (m11382ai == null) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return m12030a(jSONObject2, m11382ai.optJSONObject("themeValues"), jSONObject);
    }

    /* renamed from: a */
    private static void m12032a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        if (jSONObject == null) {
            return;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!jSONObject2.has(next)) {
                try {
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    public static JSONObject m12030a(JSONObject... jSONObjectArr) {
        JSONObject jSONObject = new JSONObject();
        for (JSONObject jSONObject2 : jSONObjectArr) {
            if (jSONObject2 != null) {
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    try {
                        jSONObject.put(next, jSONObject2.opt(next));
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static String m12026a(String str) {
        JSONObject optJSONObject;
        JSONObject m11382ai = C2148b.m11382ai(str);
        if (m11382ai == null || (optJSONObject = m11382ai.optJSONObject("values")) == null) {
            return null;
        }
        return optJSONObject.optString("data");
    }

    /* renamed from: a */
    public static String m12027a(String str, String str2) {
        JSONObject optJSONObject;
        JSONObject m11382ai = C2148b.m11382ai(str);
        if (m11382ai == null || (optJSONObject = m11382ai.optJSONObject("values")) == null) {
            return null;
        }
        return optJSONObject.optString(str2);
    }

    /* renamed from: a */
    public static JSONObject m12029a(JSONArray jSONArray) {
        JSONObject optJSONObject;
        if (jSONArray == null || jSONArray.length() <= 0 || (optJSONObject = jSONArray.optJSONObject(0)) == null) {
            return null;
        }
        return optJSONObject.optJSONObject("values");
    }

    /* renamed from: b */
    public static String m12033b(String str) {
        if (str.indexOf(46) < 0) {
            str = str + ".png";
        }
        return "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-sg/static/images/" + str;
    }
}
