package com.apm.insight.entity;

import android.os.Environment;
import com.apm.insight.C0790i;
import com.apm.insight.p020l.C0820i;
import com.apm.insight.p020l.C0823l;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.apm.insight.entity.d */
/* loaded from: classes.dex */
public class C0775d {

    /* renamed from: a */
    private static String f1125a;

    /* renamed from: b */
    private static JSONObject f1126b;

    /* renamed from: a */
    private static void m1360a() {
        JSONObject jSONObject;
        if (f1125a == null) {
            f1125a = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data/" + C0790i.m1486g().getPackageName() + "/AutomationTestInfo.json";
        }
        if (f1126b == null) {
            try {
                f1126b = new JSONObject(C0820i.m1688c(f1125a));
            } catch (IOException unused) {
                jSONObject = new JSONObject();
                f1126b = jSONObject;
            } catch (JSONException unused2) {
                jSONObject = new JSONObject();
                f1126b = jSONObject;
            }
        }
    }

    /* renamed from: a */
    public static void m1361a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            m1363c(jSONObject);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static void m1362b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            m1364d(jSONObject);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    private static void m1363c(JSONObject jSONObject) {
        Object opt;
        m1360a();
        JSONObject jSONObject2 = f1126b;
        if (jSONObject2 == null) {
            return;
        }
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!"slardar_filter".equals(next) && (opt = f1126b.opt(next)) != null) {
                try {
                    jSONObject.put(next, opt);
                } catch (JSONException unused) {
                }
            }
        }
    }

    /* renamed from: d */
    private static void m1364d(JSONObject jSONObject) {
        m1360a();
        JSONObject jSONObject2 = f1126b;
        if (jSONObject2 == null) {
            return;
        }
        JSONObject optJSONObject = jSONObject2.optJSONObject("slardar_filter");
        if (C0823l.m1707a(optJSONObject)) {
            return;
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("filters");
        if (optJSONObject2 == null) {
            optJSONObject2 = new JSONObject();
            try {
                jSONObject.put("filters", optJSONObject2);
            } catch (JSONException unused) {
            }
        }
        C0772a.m1316b(optJSONObject2, optJSONObject);
    }
}
