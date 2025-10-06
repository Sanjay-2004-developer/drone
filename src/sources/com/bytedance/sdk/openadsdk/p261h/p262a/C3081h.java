package com.bytedance.sdk.openadsdk.p261h.p262a;

import com.bytedance.sdk.component.p159a.AbstractC2112e;
import com.bytedance.sdk.component.p159a.C2113f;
import com.bytedance.sdk.component.p159a.C2125r;
import com.bytedance.sdk.openadsdk.core.C3046x;
import org.json.JSONObject;

/* compiled from: SendCommerceLandingPageMeta.java */
/* renamed from: com.bytedance.sdk.openadsdk.h.a.h */
/* loaded from: classes2.dex */
public class C3081h extends AbstractC2112e<JSONObject, JSONObject> {

    /* renamed from: a */
    private final C3046x f12579a;

    public C3081h(C3046x c3046x) {
        this.f12579a = c3046x;
    }

    /* renamed from: a */
    public static void m17743a(C2125r c2125r, C3046x c3046x) {
        c2125r.m11174a("commonConvert", new C3081h(c3046x));
    }

    @Override // com.bytedance.sdk.component.p159a.AbstractC2112e
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo11106a(JSONObject jSONObject, C2113f c2113f) throws Exception {
        this.f12579a.m17591d(jSONObject);
        return null;
    }
}
