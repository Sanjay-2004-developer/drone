package com.bytedance.sdk.openadsdk.core.g;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.q;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: VastAdConfig.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    b f6027b;

    /* renamed from: c, reason: collision with root package name */
    c f6028c;

    /* renamed from: d, reason: collision with root package name */
    private String f6029d;

    /* renamed from: e, reason: collision with root package name */
    private String f6030e;

    /* renamed from: f, reason: collision with root package name */
    private String f6031f;

    /* renamed from: g, reason: collision with root package name */
    private String f6032g;

    /* renamed from: h, reason: collision with root package name */
    private double f6033h;

    /* renamed from: i, reason: collision with root package name */
    private int f6034i;

    /* renamed from: j, reason: collision with root package name */
    private int f6035j;

    /* renamed from: k, reason: collision with root package name */
    private String f6036k;

    /* renamed from: o, reason: collision with root package name */
    private String f6040o;

    /* renamed from: a, reason: collision with root package name */
    d f6026a = new d(this);

    /* renamed from: l, reason: collision with root package name */
    private final Set<j> f6037l = new HashSet();

    /* renamed from: m, reason: collision with root package name */
    private String f6038m = "VAST_ACTION_BUTTON";

    /* renamed from: n, reason: collision with root package name */
    private boolean f6039n = false;

    public d a() {
        return this.f6026a;
    }

    public b b() {
        return this.f6027b;
    }

    public c c() {
        return this.f6028c;
    }

    public String d() {
        return this.f6029d;
    }

    public String e() {
        return this.f6030e;
    }

    public String f() {
        return this.f6031f;
    }

    public String g() {
        return this.f6032g;
    }

    public void a(b bVar) {
        if (bVar != null) {
            bVar.a(this.f6032g);
        }
        this.f6027b = bVar;
    }

    public void a(c cVar) {
        if (cVar != null) {
            cVar.a(this.f6032g);
        }
        this.f6028c = cVar;
    }

    public void a(String str) {
        this.f6029d = str;
    }

    public void b(String str) {
        this.f6030e = str;
    }

    public void c(String str) {
        this.f6031f = str;
    }

    public void d(String str) {
        this.f6032g = str;
    }

    public double h() {
        return this.f6033h;
    }

    public void a(double d2) {
        this.f6033h = d2;
    }

    public String i() {
        c cVar;
        String str = this.f6031f;
        if (!TextUtils.isEmpty(this.f6040o)) {
            String str2 = this.f6040o;
            this.f6040o = null;
            return str2;
        }
        String str3 = this.f6038m;
        str3.hashCode();
        if (str3.equals("VAST_ICON")) {
            b bVar = this.f6027b;
            if (bVar != null && !TextUtils.isEmpty(bVar.f6110h)) {
                str = this.f6027b.f6110h;
            }
        } else if (str3.equals("VAST_END_CARD") && (cVar = this.f6028c) != null && !TextUtils.isEmpty(cVar.f6110h)) {
            str = this.f6028c.f6110h;
        }
        this.f6038m = "VAST_ACTION_BUTTON";
        return str;
    }

    public void e(String str) {
        this.f6038m = str;
    }

    public JSONObject j() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("videoTrackers", this.f6026a.a());
        b bVar = this.f6027b;
        if (bVar != null) {
            jSONObject.put("vastIcon", bVar.a());
        }
        c cVar = this.f6028c;
        if (cVar != null) {
            jSONObject.put("endCard", cVar.a());
        }
        jSONObject.put("title", this.f6029d);
        jSONObject.put("description", this.f6030e);
        jSONObject.put("clickThroughUrl", this.f6031f);
        jSONObject.put("videoUrl", this.f6032g);
        jSONObject.put("videDuration", this.f6033h);
        jSONObject.put("tag", this.f6036k);
        jSONObject.put("videoWidth", this.f6034i);
        jSONObject.put("videoHeight", this.f6035j);
        jSONObject.put("viewabilityVendor", p());
        return jSONObject;
    }

    private JSONArray p() {
        JSONArray jSONArray = new JSONArray();
        for (j jVar : this.f6037l) {
            if (jVar != null) {
                jSONArray.put(jVar.d());
            }
        }
        return jSONArray;
    }

    public static a a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        a aVar = new a();
        aVar.f6026a.a(jSONObject.optJSONObject("videoTrackers"));
        aVar.f6027b = b.a(jSONObject.optJSONObject("vastIcon"));
        aVar.f6028c = c.b(jSONObject.optJSONObject("endCard"));
        aVar.f6029d = jSONObject.optString("title");
        aVar.f6030e = jSONObject.optString("description");
        aVar.f6031f = jSONObject.optString("clickThroughUrl");
        aVar.f6032g = jSONObject.optString("videoUrl");
        aVar.f6033h = jSONObject.optDouble("videDuration");
        aVar.f6036k = jSONObject.optString("tag");
        aVar.f6034i = jSONObject.optInt("videoWidth");
        aVar.f6034i = jSONObject.optInt("videoHeight");
        aVar.f6037l.addAll(j.a(jSONObject.optJSONArray("viewabilityVendor")));
        return aVar;
    }

    public void a(q qVar) {
        this.f6026a.a(qVar);
        b bVar = this.f6027b;
        if (bVar != null) {
            bVar.a(qVar);
        }
        c cVar = this.f6028c;
        if (cVar != null) {
            cVar.a(qVar);
        }
    }

    public String k() {
        return this.f6036k;
    }

    public void f(String str) {
        this.f6036k = str;
        this.f6026a.a(str);
    }

    public void a(int i2) {
        this.f6034i = i2;
    }

    public void b(int i2) {
        this.f6035j = i2;
    }

    public int l() {
        return this.f6034i;
    }

    public int m() {
        return this.f6035j;
    }

    public void a(Set<j> set) {
        if (set == null || set.size() <= 0) {
            return;
        }
        this.f6037l.addAll(set);
    }

    public Set<j> n() {
        return this.f6037l;
    }

    public void g(String str) {
        this.f6040o = str;
    }

    public void o() {
        this.f6039n = true;
    }
}
