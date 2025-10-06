package sg.bigo.ads.controller.p484c;

import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.api.core.InterfaceC9007c;

/* renamed from: sg.bigo.ads.controller.c.p */
/* loaded from: classes4.dex */
public final class C9182p implements InterfaceC9007c.f {

    /* renamed from: a */
    private final JSONObject f26894a;

    /* renamed from: b */
    private final int f26895b;

    /* renamed from: c */
    private final String f26896c;

    /* renamed from: d */
    private final String f26897d;

    /* renamed from: e */
    private final String f26898e;

    /* renamed from: f */
    private final String[] f26899f;

    /* renamed from: g */
    private final String[] f26900g;

    public C9182p(JSONObject jSONObject) {
        this.f26894a = jSONObject;
        this.f26895b = jSONObject.optInt("type", 0);
        this.f26896c = jSONObject.optString("value", "");
        this.f26897d = jSONObject.optString("name", "");
        this.f26898e = jSONObject.optString("uuid", "");
        JSONArray optJSONArray = jSONObject.optJSONArray("reg");
        if (optJSONArray == null) {
            this.f26899f = new String[0];
            this.f26900g = new String[0];
            return;
        }
        this.f26899f = new String[optJSONArray.length()];
        this.f26900g = new String[optJSONArray.length()];
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
            if (optJSONObject != null) {
                this.f26899f[i2] = optJSONObject.optString("token", "");
                this.f26900g[i2] = optJSONObject.optString("value", "");
            }
        }
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.f
    /* renamed from: a */
    public final JSONObject mo30154a() {
        return this.f26894a;
    }
}
