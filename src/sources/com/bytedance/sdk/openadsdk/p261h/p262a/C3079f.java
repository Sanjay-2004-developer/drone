package com.bytedance.sdk.openadsdk.p261h.p262a;

import com.bytedance.sdk.component.p159a.AbstractC2112e;
import com.bytedance.sdk.component.p159a.C2113f;
import com.bytedance.sdk.component.p159a.C2125r;
import com.bytedance.sdk.openadsdk.core.C3046x;
import org.json.JSONObject;

/* compiled from: PlayableEndCardOverlayMethod.java */
/* renamed from: com.bytedance.sdk.openadsdk.h.a.f */
/* loaded from: classes2.dex */
public class C3079f extends AbstractC2112e<JSONObject, JSONObject> {

    /* renamed from: a */
    private final C3046x f12577a;

    public C3079f(C3046x c3046x) {
        this.f12577a = c3046x;
    }

    /* renamed from: a */
    public static void m17741a(C2125r c2125r, C3046x c3046x) {
        c2125r.m11174a("overlayRenderFinish", new C3079f(c3046x));
    }

    @Override // com.bytedance.sdk.component.p159a.AbstractC2112e
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo11106a(JSONObject jSONObject, C2113f c2113f) throws Exception {
        this.f12577a.m17608n();
        return null;
    }
}
