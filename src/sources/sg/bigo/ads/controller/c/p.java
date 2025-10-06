package sg.bigo.ads.controller.c;

import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.api.core.c;

/* loaded from: classes4.dex */
public final class p implements c.f {

    /* renamed from: a, reason: collision with root package name */
    private final JSONObject f19032a;

    /* renamed from: b, reason: collision with root package name */
    private final int f19033b;

    /* renamed from: c, reason: collision with root package name */
    private final String f19034c;

    /* renamed from: d, reason: collision with root package name */
    private final String f19035d;

    /* renamed from: e, reason: collision with root package name */
    private final String f19036e;

    /* renamed from: f, reason: collision with root package name */
    private final String[] f19037f;

    /* renamed from: g, reason: collision with root package name */
    private final String[] f19038g;

    public p(JSONObject jSONObject) {
        this.f19032a = jSONObject;
        this.f19033b = jSONObject.optInt("type", 0);
        this.f19034c = jSONObject.optString("value", "");
        this.f19035d = jSONObject.optString("name", "");
        this.f19036e = jSONObject.optString("uuid", "");
        JSONArray optJSONArray = jSONObject.optJSONArray("reg");
        if (optJSONArray == null) {
            this.f19037f = new String[0];
            this.f19038g = new String[0];
            return;
        }
        this.f19037f = new String[optJSONArray.length()];
        this.f19038g = new String[optJSONArray.length()];
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
            if (optJSONObject != null) {
                this.f19037f[i2] = optJSONObject.optString("token", "");
                this.f19038g[i2] = optJSONObject.optString("value", "");
            }
        }
    }

    @Override // sg.bigo.ads.api.core.c.f
    public final JSONObject a() {
        return this.f19032a;
    }
}
