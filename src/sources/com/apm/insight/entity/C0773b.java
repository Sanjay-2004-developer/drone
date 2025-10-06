package com.apm.insight.entity;

import android.text.TextUtils;
import com.apm.insight.C0786h;
import com.apm.insight.CrashType;
import com.apm.insight.p020l.C0820i;
import com.apm.insight.p020l.C0823l;
import com.apm.insight.p020l.C0828q;
import com.apm.insight.p020l.C0833v;
import com.apm.insight.runtime.C0845a;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.apm.insight.entity.b */
/* loaded from: classes.dex */
public final class C0773b {

    /* renamed from: a */
    private static ConcurrentLinkedQueue<C0786h> f1122a = new ConcurrentLinkedQueue<>();

    /* renamed from: b */
    private static ConcurrentHashMap<Integer, C0786h> f1123b = new ConcurrentHashMap<>();

    /* renamed from: com.apm.insight.entity.b$a */
    public interface a {
        /* renamed from: a */
        void mo1187a(JSONObject jSONObject);
    }

    /* renamed from: a */
    public static File m1345a(File file) {
        return new File(file, "all_data.json");
    }

    /* renamed from: a */
    public static JSONArray m1346a() {
        C0786h next;
        JSONArray jSONArray = new JSONArray();
        Iterator<C0786h> it = f1122a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            jSONArray.put(next.m1445c());
        }
        return jSONArray;
    }

    /* renamed from: a */
    public static JSONArray m1347a(Object obj) {
        JSONArray jSONArray = new JSONArray();
        Iterator<C0786h> it = f1122a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C0786h next = it.next();
            if (next != null && next.m1442a(obj)) {
                jSONArray.put(next.m1441a(CrashType.JAVA, (JSONArray) null));
                break;
            }
        }
        return jSONArray;
    }

    /* renamed from: a */
    public static JSONArray m1348a(Object obj, Throwable th, StackTraceElement[] stackTraceElementArr) {
        Iterator<C0786h> it = f1122a.iterator();
        while (it.hasNext()) {
            C0786h next = it.next();
            if (next != null && next.m1442a(obj)) {
                JSONArray m1437a = next.m1437a(stackTraceElementArr, th);
                JSONArray jSONArray = new JSONArray();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("aid", next.m1444b());
                    jSONObject.put("lines", m1437a);
                    jSONArray.put(jSONObject);
                } catch (Throwable unused) {
                }
                return jSONArray;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static JSONArray m1349a(String str) {
        C0786h next;
        JSONArray jSONArray = new JSONArray();
        String[] split = str.split("\n");
        Iterator<C0786h> it = f1122a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            if (C0845a.m1943b(next.m1444b())) {
                JSONArray m1439a = next.m1439a(split);
                if (!C0823l.m1706a(m1439a)) {
                    jSONArray.put(next.m1441a(CrashType.ANR, m1439a));
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: a */
    public static JSONArray m1350a(String str, String str2, JSONArray jSONArray) {
        JSONObject optJSONObject;
        JSONArray jSONArray2 = new JSONArray();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject optJSONObject2 = jSONArray.optJSONObject(i2);
            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("header")) != null && C0845a.m1945c(String.valueOf(optJSONObject.opt("aid"))) && (TextUtils.isEmpty(optJSONObject.optString("package")) || m1354a(str, optJSONObject.optJSONArray("so_list"), str2, optJSONObject.optJSONArray("so_list")))) {
                jSONArray2.put(optJSONObject2);
            }
        }
        return jSONArray2;
    }

    /* renamed from: a */
    public static JSONArray m1351a(Throwable th, Thread thread, File file) {
        C0786h next;
        JSONArray jSONArray = new JSONArray();
        StackTraceElement[] m1823b = C0833v.m1823b(th);
        Iterator<C0786h> it = f1122a.iterator();
        while (true) {
            if (!it.hasNext() || (next = it.next()) == null) {
                break;
            }
            if (C0845a.m1941a(next.m1444b())) {
                JSONArray m1438a = next.m1438a(m1823b, th, thread != null ? thread.getName() : null);
                if (!C0823l.m1706a(m1438a)) {
                    jSONArray.put(next.m1441a(CrashType.JAVA, m1438a));
                }
            } else {
                C0828q.m1772a((Object) ("not enable javaCrash aid: " + next.m1444b()));
            }
        }
        if (C0823l.m1706a(jSONArray)) {
            return null;
        }
        if (file != null) {
            try {
                C0820i.m1674a(new File(file, "all_data.json"), jSONArray, false);
            } catch (IOException unused) {
            }
        }
        return jSONArray;
    }

    /* renamed from: a */
    public static void m1352a(C0786h c0786h) {
        f1122a.add(c0786h);
        if (c0786h.m1446d()) {
            f1123b.put(4444, c0786h);
        }
    }

    /* renamed from: a */
    public static void m1353a(JSONObject jSONObject, JSONArray jSONArray, a aVar) {
        JSONObject optJSONObject;
        C0828q.m1772a((Object) ("uploadFromFile with allData " + jSONArray));
        JSONArray jSONArray2 = new JSONArray();
        for (int i2 = 0; i2 < jSONArray.length() && (optJSONObject = jSONArray.optJSONObject(i2)) != null; i2++) {
            if (C0823l.m1701a(optJSONObject, 0, "header", "single_upload") == 1) {
                JSONObject jSONObject2 = new JSONObject();
                C0772a.m1316b(jSONObject2, jSONObject);
                C0772a.m1316b(jSONObject2, optJSONObject);
                aVar.mo1187a(jSONObject2);
            } else {
                jSONArray2.put(optJSONObject);
            }
        }
        if (jSONArray2.length() == 0) {
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        C0772a.m1316b(jSONObject3, jSONObject);
        try {
            jSONObject3.put("all_data", jSONArray2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        aVar.mo1187a(jSONObject3);
    }

    /* renamed from: a */
    public static boolean m1354a(String str, JSONArray jSONArray, String str2, JSONArray jSONArray2) {
        if (!C0823l.m1706a(jSONArray)) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                if (str.contains(jSONArray.optString(i2))) {
                    return true;
                }
            }
        }
        if (!C0823l.m1706a(jSONArray2)) {
            for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                String optString = jSONArray2.optString(i3);
                if (optString != null && optString.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public static String m1355b(Object obj) {
        Iterator<C0786h> it = f1122a.iterator();
        while (it.hasNext()) {
            C0786h next = it.next();
            if (next != null && next.m1442a(obj)) {
                return next.m1444b();
            }
        }
        return null;
    }

    /* renamed from: b */
    public static JSONArray m1356b() {
        C0786h next;
        JSONArray jSONArray = new JSONArray();
        Iterator<C0786h> it = f1122a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            jSONArray.put(next.m1440a((CrashType) null));
        }
        return jSONArray;
    }

    /* renamed from: c */
    public static int m1357c() {
        return f1122a.size();
    }

    /* renamed from: d */
    public static List<String> m1358d() {
        C0786h next;
        ArrayList arrayList = new ArrayList();
        Iterator<C0786h> it = f1122a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            arrayList.add(next.m1444b());
        }
        return arrayList;
    }
}
