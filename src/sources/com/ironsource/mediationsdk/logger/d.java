package com.ironsource.mediationsdk.logger;

import com.applovin.sdk.AppLovinEventTypes;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class d {

    /* renamed from: a, reason: collision with root package name */
    private IronSourceLogger.IronSourceTag f9994a;

    /* renamed from: b, reason: collision with root package name */
    private String f9995b;

    /* renamed from: c, reason: collision with root package name */
    private String f9996c;

    /* renamed from: d, reason: collision with root package name */
    private int f9997d;

    public d(IronSourceLogger.IronSourceTag ironSourceTag, String str, String str2, int i2) {
        this.f9994a = ironSourceTag;
        this.f9995b = str;
        this.f9996c = str2;
        this.f9997d = i2;
    }

    public int a() {
        return this.f9997d;
    }

    public JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timestamp", this.f9995b);
            jSONObject.put("tag", this.f9994a);
            jSONObject.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, this.f9997d);
            jSONObject.put("message", this.f9996c);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }
}
