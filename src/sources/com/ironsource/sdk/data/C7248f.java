package com.ironsource.sdk.data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.data.f */
/* loaded from: classes3.dex */
public class C7248f {

    /* renamed from: a */
    private JSONObject f18354a;

    public C7248f() {
        this.f18354a = new JSONObject();
    }

    public C7248f(String str) {
        m23530f(str);
    }

    /* renamed from: a */
    private Object m23526a(Object obj) throws JSONException {
        if (obj == JSONObject.NULL) {
            return null;
        }
        return obj instanceof JSONObject ? m23529b((JSONObject) obj) : obj instanceof JSONArray ? m23533a((JSONArray) obj) : obj;
    }

    /* renamed from: a */
    public static boolean m23527a(JSONObject jSONObject) {
        return jSONObject.names() == null;
    }

    /* renamed from: b */
    public static Object m23528b(Object obj) throws JSONException {
        if (!(obj instanceof Map)) {
            if (!(obj instanceof Iterable)) {
                return obj;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            return jSONArray;
        }
        JSONObject jSONObject = new JSONObject();
        Map map = (Map) obj;
        for (Object obj2 : map.keySet()) {
            if (obj2 != null) {
                jSONObject.put(obj2.toString(), m23528b(map.get(obj2)));
            }
        }
        return jSONObject;
    }

    /* renamed from: b */
    private Map<String, Object> m23529b(JSONObject jSONObject) throws JSONException {
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            hashMap.put(next, m23526a(jSONObject.get(next)));
        }
        return hashMap;
    }

    /* renamed from: f */
    private void m23530f(String str) {
        try {
            this.f18354a = new JSONObject(str);
        } catch (Exception unused) {
            this.f18354a = new JSONObject();
        }
    }

    /* renamed from: a */
    public int m23531a(String str, int i2) {
        return this.f18354a.optInt(str, i2);
    }

    /* renamed from: a */
    public String m23532a(String str, String str2) {
        return this.f18354a.optString(str, str2);
    }

    /* renamed from: a */
    public List m23533a(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            arrayList.add(m23526a(jSONArray.get(i2)));
        }
        return arrayList;
    }

    /* renamed from: a */
    public JSONObject m23534a() {
        return this.f18354a;
    }

    /* renamed from: a */
    public void m23535a(String str, JSONObject jSONObject) {
        try {
            this.f18354a.put(str, jSONObject);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public boolean m23536a(String str) {
        return m23534a().has(str);
    }

    /* renamed from: b */
    public Object m23537b(String str) {
        try {
            return m23534a().get(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public void m23538b(String str, String str2) {
        try {
            this.f18354a.put(str, str2);
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public boolean m23539c(String str) {
        try {
            return this.f18354a.getBoolean(str);
        } catch (JSONException unused) {
            return false;
        }
    }

    /* renamed from: d */
    public String m23540d(String str) {
        try {
            return this.f18354a.getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: e */
    public boolean m23541e(String str) {
        return m23534a().isNull(str);
    }

    public String toString() {
        JSONObject jSONObject = this.f18354a;
        return jSONObject == null ? "" : jSONObject.toString();
    }
}
