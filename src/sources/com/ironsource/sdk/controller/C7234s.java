package com.ironsource.sdk.controller;

import com.ironsource.sdk.constants.C7198a;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.controller.s */
/* loaded from: classes3.dex */
public class C7234s {

    /* renamed from: a */
    private String f18198a;

    /* renamed from: b */
    private JSONObject f18199b;

    /* renamed from: c */
    private String f18200c;

    /* renamed from: d */
    private String f18201d;

    public C7234s(JSONObject jSONObject) {
        this.f18198a = jSONObject.optString(C7198a.f.f17480b);
        this.f18199b = jSONObject.optJSONObject(C7198a.f.f17481c);
        this.f18200c = jSONObject.optString("success");
        this.f18201d = jSONObject.optString(C7198a.f.f17483e);
    }

    /* renamed from: a */
    public String m23435a() {
        return this.f18201d;
    }

    /* renamed from: b */
    public String m23436b() {
        return this.f18198a;
    }

    /* renamed from: c */
    public JSONObject m23437c() {
        return this.f18199b;
    }

    /* renamed from: d */
    public String m23438d() {
        return this.f18200c;
    }

    /* renamed from: e */
    public JSONObject m23439e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C7198a.f.f17480b, this.f18198a);
            jSONObject.put(C7198a.f.f17481c, this.f18199b);
            jSONObject.put("success", this.f18200c);
            jSONObject.put(C7198a.f.f17483e, this.f18201d);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }
}
