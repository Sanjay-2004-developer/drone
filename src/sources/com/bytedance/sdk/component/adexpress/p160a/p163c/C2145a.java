package com.bytedance.sdk.component.adexpress.p160a.p163c;

import android.text.TextUtils;
import android.util.Pair;
import com.applovin.sdk.AppLovinEventTypes;
import com.ironsource.sdk.constants.C7198a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: TempPkgModel.java */
/* renamed from: com.bytedance.sdk.component.adexpress.a.c.a */
/* loaded from: classes2.dex */
public class C2145a {

    /* renamed from: a */
    private String f6947a;

    /* renamed from: b */
    private String f6948b;

    /* renamed from: c */
    private String f6949c;

    /* renamed from: d */
    private List<a> f6950d;

    /* renamed from: e */
    private b f6951e;

    /* renamed from: a */
    public String m11301a() {
        return this.f6947a;
    }

    /* renamed from: a */
    public void m11303a(String str) {
        this.f6947a = str;
    }

    /* renamed from: b */
    public String m11305b() {
        return this.f6948b;
    }

    /* renamed from: b */
    public void m11306b(String str) {
        this.f6948b = str;
    }

    /* renamed from: c */
    public String m11307c() {
        return this.f6949c;
    }

    /* renamed from: c */
    public void m11308c(String str) {
        this.f6949c = str;
    }

    /* renamed from: a */
    public void m11302a(b bVar) {
        this.f6951e = bVar;
    }

    /* renamed from: d */
    public b m11309d() {
        return this.f6951e;
    }

    /* renamed from: e */
    public List<a> m11310e() {
        if (this.f6950d == null) {
            this.f6950d = new ArrayList();
        }
        return this.f6950d;
    }

    /* renamed from: a */
    public void m11304a(List<a> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f6950d = list;
    }

    /* renamed from: f */
    public boolean m11311f() {
        return (TextUtils.isEmpty(m11307c()) || TextUtils.isEmpty(m11305b()) || TextUtils.isEmpty(m11301a())) ? false : true;
    }

    /* renamed from: g */
    public String m11312g() {
        if (!m11311f()) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", m11301a());
            jSONObject.putOpt("version", m11305b());
            jSONObject.putOpt(C7198a.h.f17583Z, m11307c());
            JSONArray jSONArray = new JSONArray();
            if (m11310e() != null) {
                for (a aVar : m11310e()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", aVar.m11313a());
                    jSONObject2.putOpt("md5", aVar.m11316b());
                    jSONObject2.putOpt(AppLovinEventTypes.USER_COMPLETED_LEVEL, Integer.valueOf(aVar.m11318c()));
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.putOpt("resources", jSONArray);
            b m11309d = m11309d();
            if (m11309d != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("url", m11309d.f6955a);
                jSONObject3.put("md5", m11309d.f6956b);
                JSONObject jSONObject4 = new JSONObject();
                List<Pair<String, String>> m11324b = m11309d.m11324b();
                if (m11324b != null) {
                    for (Pair<String, String> pair : m11324b) {
                        jSONObject4.put((String) pair.first, pair.second);
                    }
                }
                jSONObject3.put("map", jSONObject4);
                jSONObject.putOpt("resources_archive", jSONObject3);
            }
            return jSONObject.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* compiled from: TempPkgModel.java */
    /* renamed from: com.bytedance.sdk.component.adexpress.a.c.a$a */
    public static class a {

        /* renamed from: a */
        private String f6952a;

        /* renamed from: b */
        private String f6953b;

        /* renamed from: c */
        private int f6954c;

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                String str = this.f6952a;
                return str != null && str.equals(((a) obj).m11313a());
            }
            return super.equals(obj);
        }

        /* renamed from: a */
        public String m11313a() {
            return this.f6952a;
        }

        /* renamed from: a */
        public void m11315a(String str) {
            this.f6952a = str;
        }

        /* renamed from: b */
        public String m11316b() {
            return this.f6953b;
        }

        /* renamed from: b */
        public void m11317b(String str) {
            this.f6953b = str;
        }

        /* renamed from: c */
        public int m11318c() {
            return this.f6954c;
        }

        /* renamed from: a */
        public void m11314a(int i2) {
            this.f6954c = i2;
        }
    }

    /* compiled from: TempPkgModel.java */
    /* renamed from: com.bytedance.sdk.component.adexpress.a.c.a$b */
    public static class b {

        /* renamed from: a */
        private String f6955a;

        /* renamed from: b */
        private String f6956b;

        /* renamed from: c */
        private List<Pair<String, String>> f6957c;

        /* renamed from: a */
        public String m11321a() {
            return this.f6955a;
        }

        /* renamed from: a */
        public void m11322a(String str) {
            this.f6955a = str;
        }

        /* renamed from: b */
        public void m11325b(String str) {
            this.f6956b = str;
        }

        /* renamed from: a */
        public void m11323a(List<Pair<String, String>> list) {
            this.f6957c = list;
        }

        /* renamed from: b */
        public List<Pair<String, String>> m11324b() {
            return this.f6957c;
        }
    }

    /* renamed from: d */
    public static C2145a m11300d(String str) {
        if (str == null) {
            return null;
        }
        try {
            return m11299a(new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static C2145a m11299a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null) {
            return null;
        }
        C2145a c2145a = new C2145a();
        c2145a.m11303a(jSONObject.optString("name"));
        c2145a.m11306b(jSONObject.optString("version"));
        c2145a.m11308c(jSONObject.optString(C7198a.h.f17583Z));
        JSONArray optJSONArray = jSONObject.optJSONArray("resources");
        ArrayList arrayList = new ArrayList();
        if (optJSONArray != null && optJSONArray.length() > 0) {
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i2);
                a aVar = new a();
                aVar.m11315a(optJSONObject2.optString("url"));
                aVar.m11317b(optJSONObject2.optString("md5"));
                aVar.m11314a(optJSONObject2.optInt(AppLovinEventTypes.USER_COMPLETED_LEVEL));
                arrayList.add(aVar);
            }
        }
        c2145a.m11304a(arrayList);
        if (jSONObject.has("resources_archive") && (optJSONObject = jSONObject.optJSONObject("resources_archive")) != null) {
            b bVar = new b();
            bVar.m11322a(optJSONObject.optString("url"));
            bVar.m11325b(optJSONObject.optString("md5"));
            JSONObject optJSONObject3 = optJSONObject.optJSONObject("map");
            if (optJSONObject3 != null) {
                Iterator<String> keys = optJSONObject3.keys();
                ArrayList arrayList2 = new ArrayList();
                while (keys.hasNext()) {
                    String next = keys.next();
                    arrayList2.add(new Pair<>(next, optJSONObject3.optString(next)));
                }
                bVar.m11323a(arrayList2);
            }
            c2145a.m11302a(bVar);
        }
        if (c2145a.m11311f()) {
            return c2145a;
        }
        return null;
    }
}
