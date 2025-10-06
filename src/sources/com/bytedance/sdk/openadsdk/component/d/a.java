package com.bytedance.sdk.openadsdk.component.d;

import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.v;
import com.bytedance.sdk.openadsdk.j.b;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.ironsource.mediationsdk.p;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TTAppOpenAdReport.java */
/* loaded from: classes2.dex */
public class a {
    public static void a(final int i2, final int i3) {
        b.a("openad_load_ad_timeout", false, new com.bytedance.sdk.openadsdk.j.a() { // from class: com.bytedance.sdk.openadsdk.component.d.a.1
            @Override // com.bytedance.sdk.openadsdk.j.a
            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timeout_type", i2);
                jSONObject.put("user_timeout_time", i3);
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("openad_load_ad_timeout").b(jSONObject.toString());
            }
        });
    }

    public static void a(q qVar, int i2, int i3, float f2) {
        JSONObject jSONObject = new JSONObject();
        try {
            a(jSONObject, qVar);
            jSONObject.put("openad_creative_type", q.c(qVar) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("skip_time", i2);
            jSONObject.put("skip_show_time", i3);
            jSONObject.put("total_time", f2);
        } catch (JSONException e2) {
            l.c("TTAppOpenAdReport", "reportSkip json error", e2);
        }
        c.a(qVar, "skip", i2, jSONObject);
    }

    public static void a(q qVar, long j2, float f2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            a(jSONObject, qVar);
            jSONObject.put("openad_creative_type", q.c(qVar) ? "video_normal_ad" : "image_normal_ad");
            if (z) {
                double d2 = f2;
                jSONObject.put("video_duration", d2);
                jSONObject.put("video_percent", (int) (((j2 * 1.0d) / 10.0d) / d2));
            } else {
                jSONObject.put("image_duration", f2);
            }
        } catch (JSONException e2) {
            l.c("TTAppOpenAdReport", "reportDestroy json error", e2);
        }
        c.b(qVar, "destroy", jSONObject);
    }

    public static void a(q qVar) {
        c.b(qVar, "cache_expire", (JSONObject) null);
    }

    public static void b(q qVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("openad_creative_type", q.c(qVar) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException e2) {
            l.c("TTAppOpenAdReport", "reportCacheLoss json error", e2);
        }
        c.b(qVar, "cache_loss", jSONObject);
    }

    public static void a(q qVar, long j2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(p.t, z ? 1 : 2);
        } catch (JSONException unused) {
        }
        c.a(qVar, "download_image_duration", j2, jSONObject);
    }

    public static void b(q qVar, long j2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("size", qVar.K().e());
            jSONObject.put("video_duration", qVar.K().f());
            jSONObject.put(p.t, z ? 1 : 2);
        } catch (JSONException unused) {
        }
        c.a(qVar, "download_video_duration", j2, jSONObject);
    }

    public static void a(q qVar, int i2, v vVar) {
        JSONObject jSONObject = new JSONObject();
        long j2 = 0;
        try {
            jSONObject.put("openad_creative_type", q.c(qVar) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("open_ad_cache_type", i2);
            if (vVar != null) {
                vVar.b(ab.a());
                a(jSONObject, qVar);
                jSONObject.put("client_start_time", vVar.b());
                jSONObject.put("sever_time", vVar.d());
                jSONObject.put("network_time", vVar.c());
                jSONObject.put("client_end_time", vVar.e());
                jSONObject.put("download_resource_duration", vVar.g());
                jSONObject.put("resource_source", vVar.h());
                jSONObject.put("is_bidding", vVar.f6460a ? 1 : 0);
                if (vVar.f6460a) {
                    jSONObject.put("load_wait_time", vVar.f6461b);
                }
                j2 = vVar.f();
            }
        } catch (JSONException e2) {
            l.c("TTAppOpenAdReport", "reportLoadNetDuration json error", e2);
        }
        c.a(qVar, "load_net_duration", j2, jSONObject);
    }

    public static void a(q qVar, long j2) {
        JSONObject jSONObject = new JSONObject();
        try {
            a(jSONObject, qVar);
            jSONObject.put("openad_creative_type", q.c(qVar) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException unused) {
            l.e("TTAppOpenAdReport", "reportLoadCacheDuration json error");
        }
        c.a(qVar, "load_cache_duration", j2, jSONObject);
    }

    private static void a(JSONObject jSONObject, q qVar) {
        int i2;
        if (qVar != null) {
            try {
                if (qVar.br()) {
                    i2 = 1;
                    jSONObject.put("is_icon_only", i2);
                }
            } catch (JSONException e2) {
                l.e("TTAppOpenAdReport", e2.getMessage());
                return;
            }
        }
        i2 = 0;
        jSONObject.put("is_icon_only", i2);
    }
}
