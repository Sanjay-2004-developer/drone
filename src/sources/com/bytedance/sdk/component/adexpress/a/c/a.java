package com.bytedance.sdk.component.adexpress.a.c;

import android.text.TextUtils;
import android.util.Pair;
import com.applovin.sdk.AppLovinEventTypes;
import com.ironsource.sdk.constants.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: TempPkgModel.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private String f2413a;

    /* renamed from: b, reason: collision with root package name */
    private String f2414b;

    /* renamed from: c, reason: collision with root package name */
    private String f2415c;

    /* renamed from: d, reason: collision with root package name */
    private List<C0107a> f2416d;

    /* renamed from: e, reason: collision with root package name */
    private b f2417e;

    public String a() {
        return this.f2413a;
    }

    public void a(String str) {
        this.f2413a = str;
    }

    public String b() {
        return this.f2414b;
    }

    public void b(String str) {
        this.f2414b = str;
    }

    public String c() {
        return this.f2415c;
    }

    public void c(String str) {
        this.f2415c = str;
    }

    public void a(b bVar) {
        this.f2417e = bVar;
    }

    public b d() {
        return this.f2417e;
    }

    public List<C0107a> e() {
        if (this.f2416d == null) {
            this.f2416d = new ArrayList();
        }
        return this.f2416d;
    }

    public void a(List<C0107a> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f2416d = list;
    }

    public boolean f() {
        return (TextUtils.isEmpty(c()) || TextUtils.isEmpty(b()) || TextUtils.isEmpty(a())) ? false : true;
    }

    public String g() {
        if (!f()) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", a());
            jSONObject.putOpt("version", b());
            jSONObject.putOpt(a.h.Z, c());
            JSONArray jSONArray = new JSONArray();
            if (e() != null) {
                for (C0107a c0107a : e()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", c0107a.a());
                    jSONObject2.putOpt("md5", c0107a.b());
                    jSONObject2.putOpt(AppLovinEventTypes.USER_COMPLETED_LEVEL, Integer.valueOf(c0107a.c()));
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.putOpt("resources", jSONArray);
            b d2 = d();
            if (d2 != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("url", d2.f2421a);
                jSONObject3.put("md5", d2.f2422b);
                JSONObject jSONObject4 = new JSONObject();
                List<Pair<String, String>> b2 = d2.b();
                if (b2 != null) {
                    for (Pair<String, String> pair : b2) {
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
    /* renamed from: com.bytedance.sdk.component.adexpress.a.c.a$a, reason: collision with other inner class name */
    public static class C0107a {

        /* renamed from: a, reason: collision with root package name */
        private String f2418a;

        /* renamed from: b, reason: collision with root package name */
        private String f2419b;

        /* renamed from: c, reason: collision with root package name */
        private int f2420c;

        public boolean equals(Object obj) {
            if (obj instanceof C0107a) {
                String str = this.f2418a;
                return str != null && str.equals(((C0107a) obj).a());
            }
            return super.equals(obj);
        }

        public String a() {
            return this.f2418a;
        }

        public void a(String str) {
            this.f2418a = str;
        }

        public String b() {
            return this.f2419b;
        }

        public void b(String str) {
            this.f2419b = str;
        }

        public int c() {
            return this.f2420c;
        }

        public void a(int i2) {
            this.f2420c = i2;
        }
    }

    /* compiled from: TempPkgModel.java */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private String f2421a;

        /* renamed from: b, reason: collision with root package name */
        private String f2422b;

        /* renamed from: c, reason: collision with root package name */
        private List<Pair<String, String>> f2423c;

        public String a() {
            return this.f2421a;
        }

        public void a(String str) {
            this.f2421a = str;
        }

        public void b(String str) {
            this.f2422b = str;
        }

        public void a(List<Pair<String, String>> list) {
            this.f2423c = list;
        }

        public List<Pair<String, String>> b() {
            return this.f2423c;
        }
    }

    public static a d(String str) {
        if (str == null) {
            return null;
        }
        try {
            return a(new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public static a a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null) {
            return null;
        }
        a aVar = new a();
        aVar.a(jSONObject.optString("name"));
        aVar.b(jSONObject.optString("version"));
        aVar.c(jSONObject.optString(a.h.Z));
        JSONArray optJSONArray = jSONObject.optJSONArray("resources");
        ArrayList arrayList = new ArrayList();
        if (optJSONArray != null && optJSONArray.length() > 0) {
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i2);
                C0107a c0107a = new C0107a();
                c0107a.a(optJSONObject2.optString("url"));
                c0107a.b(optJSONObject2.optString("md5"));
                c0107a.a(optJSONObject2.optInt(AppLovinEventTypes.USER_COMPLETED_LEVEL));
                arrayList.add(c0107a);
            }
        }
        aVar.a(arrayList);
        if (jSONObject.has("resources_archive") && (optJSONObject = jSONObject.optJSONObject("resources_archive")) != null) {
            b bVar = new b();
            bVar.a(optJSONObject.optString("url"));
            bVar.b(optJSONObject.optString("md5"));
            JSONObject optJSONObject3 = optJSONObject.optJSONObject("map");
            if (optJSONObject3 != null) {
                Iterator<String> keys = optJSONObject3.keys();
                ArrayList arrayList2 = new ArrayList();
                while (keys.hasNext()) {
                    String next = keys.next();
                    arrayList2.add(new Pair<>(next, optJSONObject3.optString(next)));
                }
                bVar.a(arrayList2);
            }
            aVar.a(bVar);
        }
        if (aVar.f()) {
            return aVar;
        }
        return null;
    }
}
