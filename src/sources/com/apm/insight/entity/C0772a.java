package com.apm.insight.entity;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import com.apm.insight.C0790i;
import com.apm.insight.nativecrash.C0839c;
import com.apm.insight.nativecrash.C0840d;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.p020l.C0812a;
import com.apm.insight.p020l.C0823l;
import com.apm.insight.p020l.C0826o;
import com.apm.insight.p020l.C0828q;
import com.apm.insight.p020l.C0833v;
import com.apm.insight.runtime.p021a.C0847b;
import com.ironsource.sdk.constants.C7198a;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.apm.insight.entity.a */
/* loaded from: classes.dex */
public class C0772a {

    /* renamed from: a */
    protected JSONObject f1120a;

    /* renamed from: b */
    protected Header f1121b;

    public C0772a() {
        this.f1120a = new JSONObject();
    }

    public C0772a(JSONObject jSONObject) {
        this.f1120a = jSONObject;
    }

    /* renamed from: a */
    public static C0772a m1309a(long j2, Context context, String str) {
        C0772a c0772a = new C0772a();
        c0772a.m1329a("is_dart", (Object) 1);
        c0772a.m1329a("crash_time", Long.valueOf(j2));
        c0772a.m1329a("process_name", (Object) C0812a.m1632c(context));
        c0772a.m1329a("data", (Object) str);
        C0812a.m1625a(context, c0772a.m1343h());
        return c0772a;
    }

    /* renamed from: a */
    public static C0772a m1310a(long j2, Context context, Thread thread, Throwable th) {
        if (j2 == 0) {
            j2 = System.currentTimeMillis();
        }
        C0772a c0772a = new C0772a();
        c0772a.m1329a("isJava", (Object) 1);
        c0772a.m1329a("data", (Object) C0833v.m1805a(th));
        c0772a.m1329a("crash_time", Long.valueOf(j2));
        c0772a.m1329a("process_name", (Object) C0812a.m1632c(context));
        if (!C0812a.m1631b(context)) {
            c0772a.m1329a("remote_process", (Object) 1);
        }
        String name = thread == null ? null : thread.getName();
        if (name != null) {
            c0772a.m1329a("crash_thread_name", (Object) name);
        }
        return c0772a;
    }

    /* renamed from: a */
    public static void m1311a(JSONObject jSONObject, String str, String str2, String str3) {
        if (jSONObject == null) {
            return;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject(str);
        if (optJSONObject == null) {
            try {
                optJSONObject = new JSONObject();
                jSONObject.put(str, optJSONObject);
            } catch (Throwable unused) {
                return;
            }
        }
        optJSONObject.put(str2, str3);
    }

    /* renamed from: a */
    public static void m1312a(JSONObject jSONObject, Throwable th) {
        String str = "npth_err_info";
        if (jSONObject.opt("npth_err_info") != null) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (jSONObject.opt("npth_err_info" + i2) == null) {
                    try {
                        str = "npth_err_info" + i2;
                    } catch (Throwable unused) {
                        return;
                    }
                }
            }
            return;
        }
        jSONObject.put(str, C0833v.m1805a(th));
    }

    /* renamed from: a */
    public static void m1313a(JSONObject jSONObject, Map<? extends String, ? extends String> map) {
        if (map != null) {
            try {
                for (Map.Entry<? extends String, ? extends String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m1314a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            jSONObject.put(C7198a.a.f17412i, jSONObject2);
        } catch (Throwable unused) {
        }
        long optLong = jSONObject2.optLong("inner_free");
        long optLong2 = jSONObject2.optLong("sdcard_free");
        long optLong3 = jSONObject2.optLong("inner_free_real");
        String str = "1M - 64M";
        String str2 = optLong <= 1024 ? "0 - 1K" : optLong <= 65536 ? "1K - 64K" : optLong <= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED ? "64K - 512K" : optLong <= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED ? "512K - 1M" : optLong <= 67108864 ? "1M - 64M" : "64M - ";
        String str3 = optLong3 <= 1024 ? "0 - 1K" : optLong3 <= 65536 ? "1K - 64K" : optLong3 <= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED ? "64K - 512K" : optLong3 <= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED ? "512K - 1M" : optLong3 <= 67108864 ? "1M - 64M" : "64M - ";
        if (optLong2 <= 1024) {
            str = "0 - 1K";
        } else if (optLong2 <= 65536) {
            str = "1K - 64K";
        } else if (optLong2 <= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
            str = "64K - 512K";
        } else if (optLong2 <= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            str = "512K - 1M";
        } else if (optLong2 > 67108864) {
            str = "64M - ";
        }
        m1311a(jSONObject, "filters", "inner_free", str2);
        m1311a(jSONObject, "filters", "inner_free_real", str3);
        m1311a(jSONObject, "filters", "sdcard_free", str);
    }

    /* renamed from: a */
    public static boolean m1315a(String str) {
        return C0826o.m1747d(str).exists();
    }

    /* renamed from: b */
    public static void m1316b(JSONObject jSONObject, JSONObject jSONObject2) {
        Object opt;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        if (jSONObject == null || jSONObject2 == null || jSONObject2.length() <= 0) {
            return;
        }
        try {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object opt2 = jSONObject.opt(next);
                if (opt2 == null) {
                    opt = jSONObject2.opt(next);
                } else {
                    if (opt2 instanceof JSONObject) {
                        jSONObject3 = jSONObject.getJSONObject(next);
                        jSONObject4 = jSONObject2.getJSONObject(next);
                    } else if (opt2 instanceof JSONArray) {
                        JSONArray optJSONArray = jSONObject2.optJSONArray(next);
                        if (optJSONArray != null) {
                            JSONArray jSONArray = (JSONArray) opt2;
                            if (jSONArray.length() == 1 && (jSONArray.opt(0) instanceof JSONObject) && (optJSONArray.opt(0) instanceof JSONObject)) {
                                jSONObject3 = jSONArray.getJSONObject(0);
                                jSONObject4 = optJSONArray.getJSONObject(0);
                            } else {
                                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                                    jSONArray.put(optJSONArray.get(i2));
                                }
                            }
                        }
                    } else {
                        opt = jSONObject2.opt(next);
                    }
                    m1316b(jSONObject3, jSONObject4);
                }
                jSONObject.put(next, opt);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public static boolean m1317b(String str) {
        return ((long) C0840d.m1921c(str)) > C0839c.m1890i();
    }

    /* renamed from: c */
    public static boolean m1318c(String str) {
        return C0840d.m1918a(str) > 960;
    }

    /* renamed from: d */
    public static boolean m1319d(String str) {
        return C0840d.m1920b(str) > 350;
    }

    /* renamed from: a */
    public C0772a m1320a(int i2, String str) {
        try {
            this.f1120a.put("miniapp_id", i2);
            this.f1120a.put("miniapp_version", str);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return this;
    }

    /* renamed from: a */
    public C0772a m1321a(long j2) {
        try {
            m1329a("app_start_time", Long.valueOf(j2));
            m1329a("app_start_time_readable", (Object) new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss", Locale.getDefault()).format(new Date(j2)));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return this;
    }

    /* renamed from: a */
    public C0772a m1322a(Header header) {
        m1329a("header", header.m1308f());
        this.f1121b = header;
        return this;
    }

    /* renamed from: a */
    public C0772a m1323a(C0847b c0847b) {
        m1329a("activity_trace", c0847b.m2007g());
        m1325a("activity_track", c0847b.m2009i());
        return this;
    }

    /* renamed from: a */
    public C0772a m1324a(String str, String str2) {
        Object opt = m1343h().opt("data");
        m1311a(opt instanceof JSONArray ? ((JSONArray) opt).optJSONObject(0) : m1343h(), "filters", str, str2);
        return this;
    }

    /* renamed from: a */
    public C0772a m1325a(String str, JSONArray jSONArray) {
        JSONObject optJSONObject = m1343h().optJSONObject("custom_long");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
            m1329a("custom_long", optJSONObject);
        }
        try {
            optJSONObject.put(str, jSONArray);
        } catch (JSONException unused) {
        }
        return this;
    }

    /* renamed from: a */
    public C0772a m1326a(List<String> list) {
        JSONArray jSONArray = new JSONArray();
        if (list == null || list.isEmpty()) {
            m1329a("patch_info", (Object) jSONArray);
            return this;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        m1329a("patch_info", (Object) jSONArray);
        return this;
    }

    /* renamed from: a */
    public C0772a m1327a(Map<String, Integer> map) {
        JSONArray jSONArray = new JSONArray();
        if (map == null) {
            this.f1120a.put("plugin_info", jSONArray);
            return this;
        }
        for (String str : map.keySet()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("package_name", str);
            jSONObject.put("version_code", map.get(str));
            jSONArray.put(jSONObject);
        }
        this.f1120a.put("plugin_info", jSONArray);
        return this;
    }

    /* renamed from: a */
    public C0772a m1328a(JSONObject jSONObject) {
        m1329a("header", jSONObject);
        return this;
    }

    /* renamed from: a */
    public void m1329a(String str, Object obj) {
        try {
            this.f1120a.put(str, obj);
        } catch (Exception e2) {
            C0828q.m1779b((Throwable) e2);
        }
    }

    /* renamed from: a */
    public boolean m1330a() {
        return m1343h().opt("data") instanceof JSONArray ? !C0823l.m1708a(((JSONArray) r0).optJSONObject(0), "logcat") : !C0823l.m1708a(this.f1120a, "logcat");
    }

    /* renamed from: b */
    public C0772a m1331b(String str, String str2) {
        Object opt = m1343h().opt("data");
        m1311a(opt instanceof JSONArray ? ((JSONArray) opt).optJSONObject(0) : m1343h(), "custom", str, str2);
        return this;
    }

    /* renamed from: b */
    public C0772a m1332b(Map<Integer, String> map) {
        if (map != null && map.size() > 0) {
            JSONObject jSONObject = new JSONObject();
            for (Integer num : map.keySet()) {
                try {
                    jSONObject.put(String.valueOf(num), map.get(num));
                } catch (JSONException e2) {
                    C0828q.m1779b((Throwable) e2);
                }
            }
            try {
                this.f1120a.put("sdk_info", jSONObject);
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
        return this;
    }

    /* renamed from: b */
    public C0772a m1333b(JSONObject jSONObject) {
        m1314a(this.f1120a, jSONObject);
        return this;
    }

    /* renamed from: b */
    public void m1334b() {
        m1324a("has_logcat", String.valueOf(m1330a()));
    }

    /* renamed from: c */
    public C0772a m1335c(Map<? extends String, ? extends String> map) {
        if (map != null) {
            JSONObject m1339e = m1339e("filters");
            for (Map.Entry<? extends String, ? extends String> entry : map.entrySet()) {
                try {
                    m1339e.put(entry.getKey(), entry.getValue());
                } catch (JSONException unused) {
                }
            }
            m1329a("filters", m1339e);
        }
        return this;
    }

    /* renamed from: c */
    public void m1336c() {
        m1324a("is_64_devices", String.valueOf(Header.m1288a()));
        m1324a("is_64_runtime", String.valueOf(NativeImpl.m1860e()));
        m1324a("is_x86_devices", String.valueOf(Header.m1291b()));
    }

    /* renamed from: c */
    public void m1337c(JSONObject jSONObject) {
        m1316b(this.f1120a, jSONObject);
    }

    /* renamed from: d */
    public boolean m1338d() {
        return m1318c(C0790i.m1485f());
    }

    /* renamed from: e */
    public JSONObject m1339e(String str) {
        Object opt = m1343h().opt("data");
        JSONObject optJSONObject = opt instanceof JSONArray ? ((JSONArray) opt).optJSONObject(0) : m1343h();
        if (optJSONObject == null) {
            return new JSONObject();
        }
        JSONObject optJSONObject2 = optJSONObject.optJSONObject(str);
        if (optJSONObject2 != null) {
            return optJSONObject2;
        }
        JSONObject jSONObject = new JSONObject();
        m1329a(str, jSONObject);
        return jSONObject;
    }

    /* renamed from: e */
    public boolean m1340e() {
        return m1319d(C0790i.m1485f());
    }

    /* renamed from: f */
    public boolean m1341f() {
        return m1317b(C0790i.m1485f());
    }

    /* renamed from: g */
    public boolean m1342g() {
        return m1315a(C0790i.m1485f());
    }

    /* renamed from: h */
    public JSONObject m1343h() {
        return this.f1120a;
    }

    /* renamed from: i */
    public Header m1344i() {
        if (this.f1121b == null) {
            Header header = new Header(C0790i.m1486g());
            this.f1121b = header;
            m1322a(header);
        }
        return this.f1121b;
    }
}
