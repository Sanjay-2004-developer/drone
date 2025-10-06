package com.bytedance.sdk.openadsdk.component.p232d;

import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2949v;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a;
import com.bytedance.sdk.openadsdk.p264j.p265a.C3093b;
import com.bytedance.sdk.openadsdk.p264j.p265a.InterfaceC3092a;
import com.bytedance.sdk.openadsdk.utils.C3163ab;
import com.ironsource.mediationsdk.C7098p;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TTAppOpenAdReport.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.d.a */
/* loaded from: classes2.dex */
public class C2771a {
    /* renamed from: a */
    public static void m14609a(final int i2, final int i3) {
        C3095b.m17790a("openad_load_ad_timeout", false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.component.d.a.1
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timeout_type", i2);
                jSONObject.put("user_timeout_time", i3);
                return C3093b.m17751b().m17755a("openad_load_ad_timeout").m17757b(jSONObject.toString());
            }
        });
    }

    /* renamed from: a */
    public static void m14611a(AbstractC2944q abstractC2944q, int i2, int i3, float f2) {
        JSONObject jSONObject = new JSONObject();
        try {
            m14616a(jSONObject, abstractC2944q);
            jSONObject.put("openad_creative_type", AbstractC2944q.m16212c(abstractC2944q) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("skip_time", i2);
            jSONObject.put("skip_show_time", i3);
            jSONObject.put("total_time", f2);
        } catch (JSONException e2) {
            C2528l.m13483c("TTAppOpenAdReport", "reportSkip json error", e2);
        }
        C2703c.m14216a(abstractC2944q, "skip", i2, jSONObject);
    }

    /* renamed from: a */
    public static void m14614a(AbstractC2944q abstractC2944q, long j2, float f2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            m14616a(jSONObject, abstractC2944q);
            jSONObject.put("openad_creative_type", AbstractC2944q.m16212c(abstractC2944q) ? "video_normal_ad" : "image_normal_ad");
            if (z) {
                double d2 = f2;
                jSONObject.put("video_duration", d2);
                jSONObject.put("video_percent", (int) (((j2 * 1.0d) / 10.0d) / d2));
            } else {
                jSONObject.put("image_duration", f2);
            }
        } catch (JSONException e2) {
            C2528l.m13483c("TTAppOpenAdReport", "reportDestroy json error", e2);
        }
        C2703c.m14242b(abstractC2944q, "destroy", jSONObject);
    }

    /* renamed from: a */
    public static void m14610a(AbstractC2944q abstractC2944q) {
        C2703c.m14242b(abstractC2944q, "cache_expire", (JSONObject) null);
    }

    /* renamed from: b */
    public static void m14617b(AbstractC2944q abstractC2944q) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("openad_creative_type", AbstractC2944q.m16212c(abstractC2944q) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException e2) {
            C2528l.m13483c("TTAppOpenAdReport", "reportCacheLoss json error", e2);
        }
        C2703c.m14242b(abstractC2944q, "cache_loss", jSONObject);
    }

    /* renamed from: a */
    public static void m14615a(AbstractC2944q abstractC2944q, long j2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C7098p.f16390t, z ? 1 : 2);
        } catch (JSONException unused) {
        }
        C2703c.m14216a(abstractC2944q, "download_image_duration", j2, jSONObject);
    }

    /* renamed from: b */
    public static void m14618b(AbstractC2944q abstractC2944q, long j2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("size", abstractC2944q.mo16236K().m10551e());
            jSONObject.put("video_duration", abstractC2944q.mo16236K().m10554f());
            jSONObject.put(C7098p.f16390t, z ? 1 : 2);
        } catch (JSONException unused) {
        }
        C2703c.m14216a(abstractC2944q, "download_video_duration", j2, jSONObject);
    }

    /* renamed from: a */
    public static void m14612a(AbstractC2944q abstractC2944q, int i2, C2949v c2949v) {
        JSONObject jSONObject = new JSONObject();
        long j2 = 0;
        try {
            jSONObject.put("openad_creative_type", AbstractC2944q.m16212c(abstractC2944q) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("open_ad_cache_type", i2);
            if (c2949v != null) {
                c2949v.m16494b(C3163ab.m18265a());
                m14616a(jSONObject, abstractC2944q);
                jSONObject.put("client_start_time", c2949v.m16493b());
                jSONObject.put("sever_time", c2949v.m16496d());
                jSONObject.put("network_time", c2949v.m16495c());
                jSONObject.put("client_end_time", c2949v.m16497e());
                jSONObject.put("download_resource_duration", c2949v.m16499g());
                jSONObject.put("resource_source", c2949v.m16500h());
                jSONObject.put("is_bidding", c2949v.f11528a ? 1 : 0);
                if (c2949v.f11528a) {
                    jSONObject.put("load_wait_time", c2949v.f11529b);
                }
                j2 = c2949v.m16498f();
            }
        } catch (JSONException e2) {
            C2528l.m13483c("TTAppOpenAdReport", "reportLoadNetDuration json error", e2);
        }
        C2703c.m14216a(abstractC2944q, "load_net_duration", j2, jSONObject);
    }

    /* renamed from: a */
    public static void m14613a(AbstractC2944q abstractC2944q, long j2) {
        JSONObject jSONObject = new JSONObject();
        try {
            m14616a(jSONObject, abstractC2944q);
            jSONObject.put("openad_creative_type", AbstractC2944q.m16212c(abstractC2944q) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException unused) {
            C2528l.m13490e("TTAppOpenAdReport", "reportLoadCacheDuration json error");
        }
        C2703c.m14216a(abstractC2944q, "load_cache_duration", j2, jSONObject);
    }

    /* renamed from: a */
    private static void m14616a(JSONObject jSONObject, AbstractC2944q abstractC2944q) {
        int i2;
        if (abstractC2944q != null) {
            try {
                if (abstractC2944q.mo16351br()) {
                    i2 = 1;
                    jSONObject.put("is_icon_only", i2);
                }
            } catch (JSONException e2) {
                C2528l.m13490e("TTAppOpenAdReport", e2.getMessage());
                return;
            }
        }
        i2 = 0;
        jSONObject.put("is_icon_only", i2);
    }
}
