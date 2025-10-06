package com.bytedance.sdk.openadsdk.core.video.p253b;

import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PlayableEvent.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.video.b.b */
/* loaded from: classes2.dex */
public class C3012b {
    /* renamed from: a */
    public static void m17062a(AbstractC2944q abstractC2944q) {
        if (C2947t.m16460b(abstractC2944q)) {
            C2703c.m14240b(abstractC2944q, "playable_preload", "preload_start", (JSONObject) null);
        }
    }

    /* renamed from: a */
    public static void m17064a(AbstractC2944q abstractC2944q, long j2, long j3) {
        if (abstractC2944q != null) {
            if (C2947t.m16469k(abstractC2944q) || C2947t.m16460b(abstractC2944q)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("loadzip_success_time", j2);
                    jSONObject.put("unzip_success_time", j3);
                } catch (JSONException e2) {
                    C2528l.m13483c("PlayableEvent", "onSuccess json error", e2);
                }
                C2703c.m14240b(abstractC2944q, "playable_preload", "preload_success", jSONObject);
            }
        }
    }

    /* renamed from: a */
    public static void m17063a(AbstractC2944q abstractC2944q, int i2, String str) {
        if (abstractC2944q != null) {
            if (C2947t.m16469k(abstractC2944q) || C2947t.m16460b(abstractC2944q)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", i2);
                    jSONObject.put("error_reason", str);
                } catch (JSONException e2) {
                    C2528l.m13483c("PlayableEvent", "onFail json error", e2);
                }
                C2703c.m14240b(abstractC2944q, "playable_preload", "preload_fail", jSONObject);
            }
        }
    }
}
