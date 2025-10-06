package com.ironsource.mediationsdk.logger;

import com.applovin.sdk.AppLovinEventTypes;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.logger.d */
/* loaded from: classes3.dex */
class C7065d {

    /* renamed from: a */
    private IronSourceLogger.IronSourceTag f16111a;

    /* renamed from: b */
    private String f16112b;

    /* renamed from: c */
    private String f16113c;

    /* renamed from: d */
    private int f16114d;

    public C7065d(IronSourceLogger.IronSourceTag ironSourceTag, String str, String str2, int i2) {
        this.f16111a = ironSourceTag;
        this.f16112b = str;
        this.f16113c = str2;
        this.f16114d = i2;
    }

    /* renamed from: a */
    public int m21873a() {
        return this.f16114d;
    }

    /* renamed from: b */
    public JSONObject m21874b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timestamp", this.f16112b);
            jSONObject.put("tag", this.f16111a);
            jSONObject.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, this.f16114d);
            jSONObject.put("message", this.f16113c);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }
}
