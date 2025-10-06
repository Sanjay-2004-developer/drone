package com.ironsource.environment.globaldata;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.environment.globaldata.d */
/* loaded from: classes3.dex */
public class C6897d {

    /* renamed from: a */
    private static C6897d f14714a = new C6897d();

    /* renamed from: a */
    public static C6897d m20591a() {
        return f14714a;
    }

    /* renamed from: a */
    public static HashMap<String, Object> m20592a(ConcurrentHashMap<String, Object> concurrentHashMap) throws JSONException {
        Object m20595a;
        HashMap<String, Object> hashMap = new HashMap<>();
        for (Map.Entry<String, Object> entry : concurrentHashMap.entrySet()) {
            if (entry.getValue() instanceof JSONObject) {
                m20595a = m20595a((JSONObject) entry.getValue());
            } else if (entry.getValue() instanceof JSONArray) {
                m20595a = m20594a((JSONArray) entry.getValue());
            } else if (entry.getValue() instanceof Map) {
                m20595a = m20593a((Map<String, Object>) entry.getValue());
            } else {
                hashMap.put(entry.getKey(), entry.getValue());
            }
            hashMap.put(entry.getKey(), m20595a);
        }
        return hashMap;
    }

    /* renamed from: a */
    public static Map<String, Object> m20593a(Map<String, Object> map) {
        HashMap hashMap = new HashMap();
        for (String str : map.keySet()) {
            hashMap.put(str, map.get(str));
        }
        return hashMap;
    }

    /* renamed from: a */
    public static JSONArray m20594a(JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            jSONArray2.put(jSONArray.opt(i2));
        }
        return jSONArray2;
    }

    /* renamed from: a */
    public static JSONObject m20595a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            jSONObject2.put(next, jSONObject.opt(next));
        }
        return jSONObject2;
    }

    /* renamed from: b */
    public static JSONObject m20596b(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object opt = jSONObject.opt(next);
                if (opt instanceof List) {
                    jSONObject.put(next, TextUtils.join(",", (List) opt));
                }
            }
        }
        return jSONObject;
    }
}
