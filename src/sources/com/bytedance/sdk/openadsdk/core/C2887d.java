package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ConvertTracker.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.d */
/* loaded from: classes2.dex */
public class C2887d {
    /* renamed from: a */
    public static void m15611a(AbstractC2944q abstractC2944q, String str, int i2, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i2);
        } catch (JSONException unused) {
        }
        C2703c.m14240b(abstractC2944q, str, "convert_track", jSONObject);
    }
}
