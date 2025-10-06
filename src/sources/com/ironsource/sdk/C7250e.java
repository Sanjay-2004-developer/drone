package com.ironsource.sdk;

import com.ironsource.sdk.data.C7246d;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.e */
/* loaded from: classes3.dex */
public class C7250e {

    /* renamed from: a */
    static String f18358a = "ManRewInst_";

    /* renamed from: a */
    public static String m23551a() {
        return String.valueOf(System.currentTimeMillis());
    }

    /* renamed from: a */
    public static String m23552a(C7196b c7196b) {
        return (c7196b.m23056g() ? C7246d.e.Banner : c7196b.m23060k() ? C7246d.e.RewardedVideo : C7246d.e.Interstitial).toString();
    }

    /* renamed from: a */
    public static String m23553a(JSONObject jSONObject) {
        if (!jSONObject.optBoolean("rewarded")) {
            return jSONObject.optString("name");
        }
        return f18358a + jSONObject.optString("name");
    }
}
