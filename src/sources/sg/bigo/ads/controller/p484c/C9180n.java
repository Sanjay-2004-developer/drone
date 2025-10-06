package sg.bigo.ads.controller.p484c;

import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.api.core.InterfaceC9007c;

/* renamed from: sg.bigo.ads.controller.c.n */
/* loaded from: classes4.dex */
public final class C9180n implements InterfaceC9007c.d {

    /* renamed from: a */
    String f26882a;

    /* renamed from: b */
    String f26883b;

    /* renamed from: c */
    String f26884c;

    /* renamed from: d */
    String f26885d;

    /* renamed from: e */
    String f26886e;

    /* renamed from: f */
    String f26887f;

    /* renamed from: g */
    String[] f26888g;

    /* renamed from: h */
    String[] f26889h;

    /* renamed from: i */
    String f26890i;

    public C9180n(JSONObject jSONObject) {
        this.f26882a = jSONObject.optString("icon");
        this.f26883b = jSONObject.optString("title");
        this.f26884c = jSONObject.optString("rate");
        this.f26885d = jSONObject.optString("comments");
        this.f26886e = jSONObject.optString("downloads");
        this.f26887f = jSONObject.optString("description");
        JSONArray optJSONArray = jSONObject.optJSONArray("genre");
        if (optJSONArray != null && optJSONArray.length() > 0) {
            this.f26888g = new String[optJSONArray.length()];
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                this.f26888g[i2] = optJSONArray.optString(i2);
            }
        }
        JSONArray optJSONArray2 = jSONObject.optJSONArray("img");
        if (optJSONArray2 != null && optJSONArray2.length() > 0) {
            this.f26889h = new String[optJSONArray2.length()];
            for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                this.f26889h[i3] = optJSONArray2.optString(i3);
            }
        }
        this.f26890i = jSONObject.optString("name");
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.d
    /* renamed from: a */
    public final String mo30145a() {
        return this.f26882a;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.d
    /* renamed from: b */
    public final String mo30146b() {
        return this.f26883b;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.d
    /* renamed from: c */
    public final String mo30147c() {
        return this.f26887f;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.d
    /* renamed from: d */
    public final String[] mo30148d() {
        return this.f26888g;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.d
    /* renamed from: e */
    public final String[] mo30149e() {
        return this.f26889h;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.d
    /* renamed from: f */
    public final String mo30150f() {
        return this.f26890i;
    }
}
