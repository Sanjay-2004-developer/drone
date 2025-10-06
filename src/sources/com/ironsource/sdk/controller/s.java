package com.ironsource.sdk.controller;

import com.ironsource.sdk.constants.a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    private String f11622a;

    /* renamed from: b, reason: collision with root package name */
    private JSONObject f11623b;

    /* renamed from: c, reason: collision with root package name */
    private String f11624c;

    /* renamed from: d, reason: collision with root package name */
    private String f11625d;

    public s(JSONObject jSONObject) {
        this.f11622a = jSONObject.optString(a.f.f11130b);
        this.f11623b = jSONObject.optJSONObject(a.f.f11131c);
        this.f11624c = jSONObject.optString("success");
        this.f11625d = jSONObject.optString(a.f.f11133e);
    }

    public String a() {
        return this.f11625d;
    }

    public String b() {
        return this.f11622a;
    }

    public JSONObject c() {
        return this.f11623b;
    }

    public String d() {
        return this.f11624c;
    }

    public JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(a.f.f11130b, this.f11622a);
            jSONObject.put(a.f.f11131c, this.f11623b);
            jSONObject.put("success", this.f11624c);
            jSONObject.put(a.f.f11133e, this.f11625d);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }
}
