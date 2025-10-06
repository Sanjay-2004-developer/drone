package com.apm.insight.p020l;

import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.apm.insight.l.l */
/* loaded from: classes.dex */
public final class C0823l {
    /* renamed from: a */
    public static int m1701a(JSONObject jSONObject, int i2, String... strArr) {
        JSONObject m1711c = m1711c(jSONObject, strArr);
        if (m1711c == null) {
            return i2;
        }
        int optInt = m1711c.optInt(strArr[strArr.length - 1], i2);
        C0828q.m1774a("JSONUtil", "normal get jsonInt: " + strArr[strArr.length - 1] + " : " + optInt);
        return optInt;
    }

    /* renamed from: a */
    public static JSONArray m1702a(int i2, int i3, JSONArray jSONArray) {
        int i4 = i3 + i2;
        if (jSONArray.length() <= i4) {
            return jSONArray;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i5 = 0; i5 < i2; i5++) {
            jSONArray2.put(jSONArray.opt(i5));
        }
        while (i2 < i4) {
            jSONArray2.put(jSONArray.opt(jSONArray.length() - (i4 - i2)));
            i2++;
        }
        return jSONArray2;
    }

    /* renamed from: a */
    public static JSONArray m1703a(JSONObject jSONObject, String... strArr) {
        JSONObject m1711c = m1711c(jSONObject, strArr);
        if (m1711c == null) {
            return null;
        }
        JSONArray optJSONArray = m1711c.optJSONArray(strArr[strArr.length - 1]);
        C0828q.m1774a("ApmConfig", "normal get configArray: " + strArr[strArr.length - 1] + " : " + optJSONArray);
        return optJSONArray;
    }

    /* renamed from: a */
    public static JSONArray m1704a(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (String str : strArr) {
            jSONArray.put(str);
        }
        return jSONArray;
    }

    /* renamed from: a */
    public static void m1705a(JSONObject jSONObject, JSONObject jSONObject2) {
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            try {
                String next = keys.next();
                if (!jSONObject.has(next)) {
                    jSONObject.put(next, jSONObject2.opt(next));
                }
            } catch (Throwable unused) {
                return;
            }
        }
    }

    /* renamed from: a */
    public static boolean m1706a(JSONArray jSONArray) {
        return jSONArray == null || jSONArray.length() == 0;
    }

    /* renamed from: a */
    public static boolean m1707a(JSONObject jSONObject) {
        return jSONObject == null || jSONObject.length() == 0;
    }

    /* renamed from: a */
    public static boolean m1708a(JSONObject jSONObject, String str) {
        return m1707a(jSONObject) || m1706a(jSONObject.optJSONArray(str));
    }

    /* renamed from: b */
    public static String m1709b(JSONObject jSONObject, String... strArr) {
        JSONObject m1711c = m1711c(jSONObject, strArr);
        if (m1711c == null) {
            return null;
        }
        String optString = m1711c.optString(strArr[strArr.length - 1]);
        C0828q.m1774a("ApmConfig", "normal get configArray: " + strArr[strArr.length - 1] + " : " + optString);
        return optString;
    }

    /* renamed from: b */
    public static HashMap<String, Object> m1710b(JSONObject jSONObject) {
        HashMap<String, Object> hashMap = new HashMap<>();
        if (jSONObject == null) {
            return hashMap;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            hashMap.put(next, jSONObject.opt(next));
        }
        return hashMap;
    }

    /* renamed from: c */
    public static JSONObject m1711c(JSONObject jSONObject, String... strArr) {
        if (jSONObject == null) {
            C0828q.m1775a("JSONUtil", "err get JsonFromParent: null json", new RuntimeException());
            return null;
        }
        for (int i2 = 0; i2 < strArr.length - 1; i2++) {
            jSONObject = jSONObject.optJSONObject(strArr[i2]);
            if (jSONObject == null) {
                C0828q.m1774a("JSONUtil", "err get json: not found node:" + strArr[i2]);
                return null;
            }
        }
        return jSONObject;
    }
}
