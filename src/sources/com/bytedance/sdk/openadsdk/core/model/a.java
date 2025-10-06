package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AdInfo.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private String f6247a;

    /* renamed from: b, reason: collision with root package name */
    private int f6248b;

    /* renamed from: c, reason: collision with root package name */
    private String f6249c;

    /* renamed from: d, reason: collision with root package name */
    private C0143a f6250d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f6251e;

    /* renamed from: h, reason: collision with root package name */
    private String f6254h;

    /* renamed from: i, reason: collision with root package name */
    private long f6255i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f6256j;

    /* renamed from: f, reason: collision with root package name */
    private List<q> f6252f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private List<g> f6253g = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    private volatile boolean f6257k = false;

    public String a() {
        q e2 = e();
        return e2 != null ? e2.bc() : "";
    }

    public void a(String str) {
        this.f6247a = str;
    }

    public int b() {
        return this.f6248b;
    }

    public void a(int i2) {
        this.f6248b = i2;
    }

    public void b(String str) {
        this.f6249c = str;
    }

    public List<q> c() {
        return this.f6252f;
    }

    public void a(q qVar) {
        this.f6252f.add(qVar);
    }

    public void a(List<q> list) {
        this.f6252f = list;
    }

    public void a(g gVar) {
        this.f6253g.add(gVar);
    }

    public void c(String str) {
        this.f6254h = str;
    }

    public void a(long j2) {
        this.f6255i = j2;
    }

    public static Map<String, q> a(a aVar) {
        if (aVar == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (q qVar : aVar.c()) {
            if (!TextUtils.isEmpty(qVar.af())) {
                hashMap.put(qVar.af(), qVar);
            }
        }
        if (hashMap.size() != 0) {
            return hashMap;
        }
        return null;
    }

    public boolean d() {
        List<q> list = this.f6252f;
        return list != null && list.size() > 0;
    }

    public q e() {
        if (this.f6252f.size() > 0) {
            return this.f6252f.get(0);
        }
        return null;
    }

    public boolean f() {
        if (h() != null && c() != null && c().size() > 1) {
            this.f6251e = true;
        } else {
            this.f6251e = false;
            a((C0143a) null);
        }
        return this.f6251e;
    }

    public boolean g() {
        return this.f6256j;
    }

    public void a(boolean z) {
        this.f6256j = z;
    }

    public C0143a h() {
        return this.f6250d;
    }

    public void a(C0143a c0143a) {
        this.f6250d = c0143a;
        if (c0143a == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.a.b.a.a(q.a.a(c0143a, ""));
    }

    public boolean i() {
        return this.f6257k;
    }

    public void j() {
        this.f6257k = false;
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        a(C0143a.a(jSONObject.optJSONObject("tpl_info")));
    }

    /* compiled from: AdInfo.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.model.a$a, reason: collision with other inner class name */
    public static class C0143a extends q.a {

        /* renamed from: a, reason: collision with root package name */
        private int f6258a;

        public void a(int i2) {
            this.f6258a = i2;
        }

        public int a() {
            return this.f6258a;
        }

        public JSONObject b() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", e());
                jSONObject.put("md5", f());
                jSONObject.put("url", g());
                jSONObject.put("data", h());
                jSONObject.put("diff_data", i());
                jSONObject.put("version", d());
                jSONObject.put("dynamic_creative", j());
                jSONObject.put("count_down_time", a());
                return jSONObject;
            } catch (Throwable unused) {
                return null;
            }
        }

        public static C0143a a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C0143a c0143a = new C0143a();
            c0143a.b(jSONObject.optString("id"));
            c0143a.c(jSONObject.optString("md5"));
            c0143a.d(jSONObject.optString("url"));
            c0143a.e(jSONObject.optString("data"));
            c0143a.f(jSONObject.optString("diff_data"));
            c0143a.a(jSONObject.optString("version"));
            c0143a.g(jSONObject.optString("dynamic_creative"));
            c0143a.a(jSONObject.optInt("count_down_time"));
            if (a(c0143a)) {
                return c0143a;
            }
            return null;
        }

        private static boolean a(C0143a c0143a) {
            if (c0143a == null || TextUtils.isEmpty(c0143a.e())) {
                return false;
            }
            return !TextUtils.isEmpty(c0143a.g());
        }
    }

    public JSONObject k() {
        try {
            JSONObject jSONObject = new JSONObject();
            C0143a h2 = h();
            if (h2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject b2 = h2.b();
                if (b2 != null) {
                    jSONObject2.put("tpl_info", b2);
                    jSONObject.put("choose_ui_data", jSONObject2);
                }
            }
            List<q> list = this.f6252f;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i2 = 0; i2 < this.f6252f.size(); i2++) {
                    jSONArray.put(this.f6252f.get(i2).ao());
                }
                jSONObject.put("creatives", jSONArray);
            }
            jSONObject.put("is_choose_ad_original", this.f6256j);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.c("AdInfo", "toJsonObj: ", th);
            return null;
        }
    }

    public static a b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            a aVar = new a();
            JSONObject optJSONObject = jSONObject.optJSONObject("choose_ui_data");
            if (optJSONObject != null) {
                aVar.a(optJSONObject);
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("creatives");
            if (optJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    arrayList.add(com.bytedance.sdk.openadsdk.core.b.a(optJSONArray.optJSONObject(i2)));
                }
                aVar.a(arrayList);
            }
            aVar.a(jSONObject.optBoolean("is_choose_ad_original", false));
            return aVar;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.c("AdInfo", "fromJson: ", th);
            return null;
        }
    }
}
