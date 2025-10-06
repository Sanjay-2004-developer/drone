package sg.bigo.ads.controller.c;

import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.api.core.c;

/* loaded from: classes4.dex */
public final class n implements c.d {

    /* renamed from: a, reason: collision with root package name */
    String f19020a;

    /* renamed from: b, reason: collision with root package name */
    String f19021b;

    /* renamed from: c, reason: collision with root package name */
    String f19022c;

    /* renamed from: d, reason: collision with root package name */
    String f19023d;

    /* renamed from: e, reason: collision with root package name */
    String f19024e;

    /* renamed from: f, reason: collision with root package name */
    String f19025f;

    /* renamed from: g, reason: collision with root package name */
    String[] f19026g;

    /* renamed from: h, reason: collision with root package name */
    String[] f19027h;

    /* renamed from: i, reason: collision with root package name */
    String f19028i;

    public n(JSONObject jSONObject) {
        this.f19020a = jSONObject.optString("icon");
        this.f19021b = jSONObject.optString("title");
        this.f19022c = jSONObject.optString("rate");
        this.f19023d = jSONObject.optString("comments");
        this.f19024e = jSONObject.optString("downloads");
        this.f19025f = jSONObject.optString("description");
        JSONArray optJSONArray = jSONObject.optJSONArray("genre");
        if (optJSONArray != null && optJSONArray.length() > 0) {
            this.f19026g = new String[optJSONArray.length()];
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                this.f19026g[i2] = optJSONArray.optString(i2);
            }
        }
        JSONArray optJSONArray2 = jSONObject.optJSONArray("img");
        if (optJSONArray2 != null && optJSONArray2.length() > 0) {
            this.f19027h = new String[optJSONArray2.length()];
            for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                this.f19027h[i3] = optJSONArray2.optString(i3);
            }
        }
        this.f19028i = jSONObject.optString("name");
    }

    @Override // sg.bigo.ads.api.core.c.d
    public final String a() {
        return this.f19020a;
    }

    @Override // sg.bigo.ads.api.core.c.d
    public final String b() {
        return this.f19021b;
    }

    @Override // sg.bigo.ads.api.core.c.d
    public final String c() {
        return this.f19025f;
    }

    @Override // sg.bigo.ads.api.core.c.d
    public final String[] d() {
        return this.f19026g;
    }

    @Override // sg.bigo.ads.api.core.c.d
    public final String[] e() {
        return this.f19027h;
    }

    @Override // sg.bigo.ads.api.core.c.d
    public final String f() {
        return this.f19028i;
    }
}
