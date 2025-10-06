package com.ironsource.sdk.utils;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.utils.d */
/* loaded from: classes3.dex */
public class C7294d {

    /* renamed from: a */
    public static final String f18603a = "errMsg";

    /* renamed from: a */
    public static JSONObject m23867a(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errMsg", str);
            jSONObject.put("adViewId", str2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }
}
