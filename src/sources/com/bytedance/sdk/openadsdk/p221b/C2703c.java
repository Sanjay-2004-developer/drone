package com.bytedance.sdk.openadsdk.p221b;

import android.text.TextUtils;
import android.util.Log;
import com.bykv.p106vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.p211g.C2511f;
import com.bytedance.sdk.component.utils.C2524h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.C2855b;
import com.bytedance.sdk.openadsdk.core.C2924j;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.C2988r;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2936i;
import com.bytedance.sdk.openadsdk.core.p243d.C2890c;
import com.bytedance.sdk.openadsdk.core.p244e.C2894c;
import com.bytedance.sdk.openadsdk.core.p246g.p249b.C2909c;
import com.bytedance.sdk.openadsdk.p221b.C2686a;
import com.bytedance.sdk.openadsdk.p221b.p222a.C2690d;
import com.bytedance.sdk.openadsdk.p221b.p223b.InterfaceC2700a;
import com.bytedance.sdk.openadsdk.p257d.C3050b;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.p278n.C3146a;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3163ab;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3178m;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.ironsource.mediationsdk.C7098p;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AdEventManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.c */
/* loaded from: classes2.dex */
public class C2703c {
    /* renamed from: a */
    public static void m14199a() {
        try {
            Class.forName(C2703c.class.getName());
        } catch (ClassNotFoundException unused) {
        }
    }

    /* renamed from: a */
    public static void m14208a(AbstractC2944q abstractC2944q, String str, int i2) {
        if (abstractC2944q == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("render_type", "h5");
            jSONObject2.putOpt("render_type_2", 0);
            jSONObject2.putOpt("preload_status", Integer.valueOf(i2));
            jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
        } catch (Exception unused) {
        }
        m14245c(abstractC2944q, str, "open_url_h5", jSONObject);
    }

    /* renamed from: a */
    public static void m14207a(AbstractC2944q abstractC2944q, String str) {
        if (abstractC2944q == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("url", abstractC2944q.mo16236K().m10566l());
            jSONObject2.putOpt("style_id", abstractC2944q.mo16352bs());
            jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
        } catch (Exception e2) {
            C2528l.m13485d(e2.getMessage());
        }
        m14245c(abstractC2944q, str, "endcard_load_start", jSONObject);
    }

    /* renamed from: a */
    public static void m14213a(AbstractC2944q abstractC2944q, String str, long j2) {
        if (abstractC2944q == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("url", abstractC2944q.mo16236K().m10566l());
            jSONObject2.putOpt("style_id", abstractC2944q.mo16352bs());
            jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, j2);
        } catch (Exception e2) {
            C2528l.m13485d(e2.getMessage());
        }
        m14245c(abstractC2944q, str, "endcard_load_finish", jSONObject);
    }

    /* renamed from: a */
    public static void m14215a(AbstractC2944q abstractC2944q, String str, long j2, int i2, String str2) {
        if (abstractC2944q == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("url", abstractC2944q.mo16236K().m10566l());
            jSONObject2.putOpt("style_id", abstractC2944q.mo16352bs());
            jSONObject2.put("error_code", i2);
            jSONObject2.put("error_msg", str2);
            jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, j2);
        } catch (Exception e2) {
            C2528l.m13485d(e2.getMessage());
        }
        m14245c(abstractC2944q, str, "endcard_load_fail", jSONObject);
    }

    /* renamed from: a */
    public static void m14214a(AbstractC2944q abstractC2944q, String str, long j2, int i2, int i3) {
        if (abstractC2944q == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("render_type", "h5");
            jSONObject2.putOpt("render_type_2", 0);
            jSONObject2.putOpt("interaction_method", Integer.valueOf(abstractC2944q.mo16401p()));
            jSONObject2.put("first_page", i3);
            if (i2 >= 0) {
                jSONObject2.putOpt("preload_status", Integer.valueOf(i2));
            }
            jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, Math.min(j2, TTAdConstant.AD_MAX_EVENT_TIME));
        } catch (Exception unused) {
        }
        m14245c(abstractC2944q, str, "load", jSONObject);
    }

    /* renamed from: a */
    public static void m14232a(String str, AbstractC2944q abstractC2944q, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception unused) {
            }
        }
        m14234b(System.currentTimeMillis(), abstractC2944q, str2, str, jSONObject);
    }

    /* renamed from: a */
    public static void m14203a(long j2, AbstractC2944q abstractC2944q, String str, String str2, JSONObject jSONObject, C2729g c2729g, InterfaceC2700a interfaceC2700a) {
        if (abstractC2944q == null) {
            return;
        }
        new C2686a.a(j2, abstractC2944q).m14150f(abstractC2944q.mo16250Y()).m14152h(abstractC2944q.mo16336bc()).m14149e(abstractC2944q.mo16303ac()).m14143a(abstractC2944q.mo16251Z()).m14146b(str).m14147c(str2).m14144a(jSONObject).m14145a(interfaceC2700a);
    }

    @JProtect
    /* renamed from: a */
    public static void m14226a(final AbstractC2944q abstractC2944q, final String str, final JSONObject jSONObject) {
        if (abstractC2944q == null) {
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        m14204a(new AbstractRunnableC2513h("onShow") { // from class: com.bytedance.sdk.openadsdk.b.c.1
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2;
                Object obj;
                try {
                    C2988r.m16780b(abstractC2944q);
                    jSONObject2 = new JSONObject();
                    try {
                        JSONObject jSONObject3 = jSONObject;
                        if (jSONObject3 != null) {
                            jSONObject3.put("interaction_method", abstractC2944q.mo16401p());
                            jSONObject.put("real_interaction_method", abstractC2944q.mo16398o());
                            jSONObject.put("video_skip_result", C2985o.m16727d().mo16899l(String.valueOf(abstractC2944q.mo16300aZ())));
                            jSONObject2.put("ad_extra_data", jSONObject.toString());
                        } else {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("interaction_method", abstractC2944q.mo16401p());
                            jSONObject4.put("real_interaction_method", abstractC2944q.mo16398o());
                            jSONObject4.put("video_skip_result", C2985o.m16727d().mo16899l(String.valueOf(abstractC2944q.mo16300aZ())));
                            jSONObject2.put("ad_extra_data", jSONObject4.toString());
                        }
                        jSONObject2.putOpt("log_extra", abstractC2944q.mo16303ac());
                        float floatValue = Double.valueOf((System.currentTimeMillis() / 1000) - abstractC2944q.mo16334ba()).floatValue();
                        if (floatValue <= 0.0f) {
                            floatValue = 0.0f;
                        }
                        jSONObject2.putOpt("show_time", Float.valueOf(floatValue));
                        jSONObject2.putOpt("ua_policy", Integer.valueOf(abstractC2944q.mo16230H()));
                        String mo16431z = abstractC2944q.mo16431z();
                        if (!TextUtils.isEmpty(mo16431z) && !TextUtils.isEmpty(mo16431z)) {
                            try {
                                jSONObject2.put("ttdsp_price", Math.round(Float.parseFloat(mo16431z) * 100000.0f));
                            } catch (Throwable th) {
                                jSONObject2.put("ttdsp_price", 0);
                                C2528l.m13490e("TTAD.AdEvent", th.getMessage());
                            }
                        }
                        if (abstractC2944q.mo16309ai() != null) {
                            try {
                                Object obj2 = abstractC2944q.mo16309ai().get("sdk_bidding_type");
                                if (obj2 != null && Integer.parseInt(obj2.toString()) == 2 && (obj = abstractC2944q.mo16309ai().get("price")) != null) {
                                    jSONObject2.put("ttdsp_price", Math.round(Double.parseDouble(obj.toString()) * 100000.0d));
                                }
                            } catch (Throwable th2) {
                                C2528l.m13483c("TTAD.AdEvent", "client bidding price error: ", th2);
                            }
                        }
                        C2733k.m14418a(abstractC2944q, str);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    jSONObject2 = null;
                }
                new C2686a.a(currentTimeMillis, abstractC2944q).m14146b(str).m14147c(C7098p.f16391u).m14150f(abstractC2944q.mo16250Y()).m14143a(abstractC2944q.mo16251Z()).m14144a(jSONObject2).m14152h(abstractC2944q.mo16336bc()).m14145a((InterfaceC2700a) null);
                if (!abstractC2944q.mo16326az()) {
                    if (abstractC2944q.mo16337bd()) {
                        C2909c.m15757a(abstractC2944q.mo16244S(), new C2909c.b("show_urls", abstractC2944q));
                    } else {
                        C2703c.m14206a(abstractC2944q);
                    }
                }
                C2894c.m15653b();
            }
        });
    }

    /* renamed from: a */
    public static void m14206a(AbstractC2944q abstractC2944q) {
        if (TextUtils.isEmpty(C2924j.m15949a(C2985o.m16723a()))) {
            return;
        }
        C2690d.m14171a(C3146a.m18149a(abstractC2944q.mo16244S(), true));
    }

    @JProtect
    /* renamed from: a */
    public static void m14231a(final String str, final AbstractC2944q abstractC2944q, final String str2, final C2729g c2729g) {
        if (abstractC2944q == null || c2729g == null || !c2729g.m14375a()) {
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        m14204a(new AbstractRunnableC2513h("adShowTimeReport") { // from class: com.bytedance.sdk.openadsdk.b.c.8
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, str);
                    C2729g c2729g2 = c2729g;
                    if (c2729g2 != null && c2729g2.m14376b() != null) {
                        JSONObject m14376b = c2729g.m14376b();
                        if (str2.equals("open_ad")) {
                            m14376b.put("is_icon_only", abstractC2944q.mo16351br() ? 1 : 0);
                        }
                        jSONObject.put("ad_extra_data", m14376b.toString());
                    }
                } catch (Throwable unused) {
                }
                C2703c.m14234b(currentTimeMillis, abstractC2944q, str2, "ad_show_time", jSONObject);
            }
        });
    }

    /* renamed from: a */
    public static void m14218a(final AbstractC2944q abstractC2944q, final String str, final C3163ab c3163ab) {
        if (abstractC2944q == null) {
            return;
        }
        final long m18268c = c3163ab.m18268c();
        m14204a(new AbstractRunnableC2513h("adBackShowTimeReport") { // from class: com.bytedance.sdk.openadsdk.b.c.9
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("click_stay_time", m18268c);
                    jSONObject.put("click_time", c3163ab.f13032a);
                    if (str.equals("open_ad")) {
                        jSONObject.put("is_icon_only", abstractC2944q.mo16351br() ? 1 : 0);
                    }
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable unused) {
                }
                C2703c.m14234b(System.currentTimeMillis(), abstractC2944q, str, "stay_duration", jSONObject2);
            }
        });
    }

    /* renamed from: b */
    public static void m14237b(final AbstractC2944q abstractC2944q, final String str, final long j2) {
        if (abstractC2944q == null) {
            return;
        }
        m14204a(new AbstractRunnableC2513h("adClickShowTimeReport") { // from class: com.bytedance.sdk.openadsdk.b.c.10
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("video_click_duration_time", j2);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable unused) {
                }
                long j3 = j2;
                if (j3 <= 0 || j3 >= 200000) {
                    return;
                }
                C2703c.m14234b(System.currentTimeMillis(), abstractC2944q, str, "video_click_duration", jSONObject2);
            }
        });
    }

    /* renamed from: a */
    public static void m14217a(final AbstractC2944q abstractC2944q, final String str, final long j2, final boolean z) {
        m14204a(new AbstractRunnableC2513h("onLpLoading") { // from class: com.bytedance.sdk.openadsdk.b.c.11
            @Override // java.lang.Runnable
            public void run() {
                if (abstractC2944q == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("if_lp_loading_success", z ? 1 : 2);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j2);
                } catch (Throwable th) {
                    C2528l.m13485d(th.toString());
                }
                C2703c.m14234b(System.currentTimeMillis(), abstractC2944q, str, "lp_loading", jSONObject2);
            }
        });
    }

    /* renamed from: b */
    public static void m14235b(final AbstractC2944q abstractC2944q, final String str) {
        m14204a(new AbstractRunnableC2513h("pictureClick") { // from class: com.bytedance.sdk.openadsdk.b.c.12
            @Override // java.lang.Runnable
            public void run() {
                if (abstractC2944q == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("ad_slot_type", abstractC2944q.mo16222D().getNativeAdType());
                    jSONObject.put("interaction_method", abstractC2944q.mo16401p());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    C2528l.m13485d(th.toString());
                }
                C2703c.m14234b(System.currentTimeMillis(), abstractC2944q, str, "picture_click", jSONObject2);
            }
        });
    }

    @JProtect
    /* renamed from: a */
    public static void m14230a(final String str, final AbstractC2944q abstractC2944q, final C2936i c2936i, final String str2, final boolean z, final Map<String, Object> map, final int i2) {
        final long currentTimeMillis = System.currentTimeMillis();
        m14204a(new AbstractRunnableC2513h("onClick") { // from class: com.bytedance.sdk.openadsdk.b.c.13
            @Override // java.lang.Runnable
            public void run() {
                if (abstractC2944q == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    C2936i c2936i2 = c2936i;
                    if (c2936i2 != null) {
                        JSONObject m16045a = c2936i2.m16045a();
                        m16045a.put("is_valid", z);
                        int i3 = i2;
                        if (i3 >= 1 && i3 <= 2) {
                            m16045a.put("user_behavior_type", i3);
                        }
                        Map map2 = map;
                        if (map2 != null) {
                            if (map2.containsKey(IronSourceConstants.EVENTS_DURATION)) {
                                jSONObject.put(IronSourceConstants.EVENTS_DURATION, map.get(IronSourceConstants.EVENTS_DURATION));
                            }
                            for (Map.Entry entry : map.entrySet()) {
                                if (!IronSourceConstants.EVENTS_DURATION.equals(entry.getKey())) {
                                    m16045a.put((String) entry.getKey(), entry.getValue());
                                }
                            }
                        }
                        m16045a.put("interaction_method", abstractC2944q.mo16401p());
                        if (str2.equals("open_ad")) {
                            m16045a.put("is_icon_only", abstractC2944q.mo16351br() ? 1 : 0);
                        }
                        jSONObject.put("ad_extra_data", m16045a.toString());
                    }
                    jSONObject.putOpt("log_extra", abstractC2944q.mo16303ac());
                    float floatValue = Double.valueOf((System.currentTimeMillis() / 1000) - abstractC2944q.mo16334ba()).floatValue();
                    if (floatValue <= 0.0f) {
                        floatValue = 0.0f;
                    }
                    jSONObject.putOpt("show_time", Float.valueOf(floatValue));
                    jSONObject.putOpt("ua_policy", Integer.valueOf(abstractC2944q.mo16230H()));
                } catch (Exception unused) {
                }
                new C2686a.a(currentTimeMillis, abstractC2944q).m14146b(str2).m14147c(str).m14150f(abstractC2944q.mo16250Y()).m14143a(abstractC2944q.mo16251Z()).m14144a(jSONObject).m14152h(abstractC2944q.mo16336bc()).m14145a((InterfaceC2700a) null);
                if (!TextUtils.isEmpty(C2924j.m15949a(C2985o.m16723a())) && CampaignEx.JSON_NATIVE_VIDEO_CLICK.equals(str)) {
                    C2690d.m14171a(C3146a.m18149a(abstractC2944q.mo16245T(), true));
                }
                if (CampaignEx.JSON_NATIVE_VIDEO_CLICK.equals(str)) {
                    C2988r.m16782c(abstractC2944q);
                }
            }
        });
    }

    /* renamed from: a */
    public static void m14224a(AbstractC2944q abstractC2944q, String str, String str2, JSONObject jSONObject) {
        if (abstractC2944q == null) {
            return;
        }
        if (jSONObject != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("ad_extra_data", jSONObject.toString());
                if (jSONObject.has(IronSourceConstants.EVENTS_DURATION)) {
                    jSONObject2.put(IronSourceConstants.EVENTS_DURATION, jSONObject.get(IronSourceConstants.EVENTS_DURATION));
                }
            } catch (Exception e2) {
                C2528l.m13490e("TTAD.AdEvent", e2.getMessage());
            }
            m14234b(System.currentTimeMillis(), abstractC2944q, str, str2, jSONObject2);
        } else {
            m14201a(System.currentTimeMillis(), abstractC2944q, str, str2);
        }
        if (CampaignEx.JSON_NATIVE_VIDEO_CLICK.equals(str2)) {
            C2988r.m16782c(abstractC2944q);
        }
    }

    /* renamed from: a */
    public static void m14211a(AbstractC2944q abstractC2944q, String str, int i2, long j2) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("video_choose", i2);
            jSONObject2.put("video_choose_duration", j2);
            jSONObject.put("ad_extra_data", jSONObject2.toString());
        } catch (Throwable th) {
            C2528l.m13485d(th.toString());
        }
        m14234b(System.currentTimeMillis(), abstractC2944q, str, "video_choose", jSONObject);
    }

    /* renamed from: a */
    public static void m14220a(AbstractC2944q abstractC2944q, String str, String str2, long j2, int i2, JSONObject jSONObject, C2729g c2729g) {
        if (abstractC2944q == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j2);
            jSONObject2.put("percent", i2);
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            if (("feed_break".equals(str2) || "feed_over".equals(str2)) && c2729g != null) {
                c2729g.m14372a(jSONObject);
            }
            jSONObject2.put("ad_extra_data", jSONObject.toString());
        } catch (Throwable unused) {
        }
        m14234b(System.currentTimeMillis(), abstractC2944q, str, str2, jSONObject2);
    }

    /* renamed from: b */
    public static void m14240b(AbstractC2944q abstractC2944q, String str, String str2, JSONObject jSONObject) {
        if (abstractC2944q == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            try {
                jSONObject2.put("ad_extra_data", jSONObject.toString());
            } catch (Exception unused) {
            }
        }
        m14234b(System.currentTimeMillis(), abstractC2944q, str, str2, jSONObject2);
    }

    /* renamed from: a */
    public static void m14225a(AbstractC2944q abstractC2944q, String str, String str2, JSONObject jSONObject, long j2) {
        if (abstractC2944q == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            try {
                jSONObject2.put("ad_extra_data", jSONObject.toString());
            } catch (Exception unused) {
            }
        }
        jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j2);
        m14234b(System.currentTimeMillis(), abstractC2944q, str, str2, jSONObject2);
    }

    /* renamed from: a */
    public static void m14223a(AbstractC2944q abstractC2944q, String str, String str2, Map<String, Object> map) {
        if (abstractC2944q == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject2.put("dp_creative_type", abstractC2944q.mo16338be());
            jSONObject.put("ad_extra_data", jSONObject2.toString());
        } catch (Exception unused) {
        }
        m14234b(System.currentTimeMillis(), abstractC2944q, str, str2, jSONObject);
    }

    @JProtect
    /* renamed from: a */
    private static void m14201a(long j2, AbstractC2944q abstractC2944q, String str, String str2) {
        m14234b(j2, abstractC2944q, str, str2, new JSONObject());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JProtect
    /* renamed from: b */
    public static void m14234b(final long j2, final AbstractC2944q abstractC2944q, final String str, final String str2, final JSONObject jSONObject) {
        if (abstractC2944q == null) {
            return;
        }
        m14204a(new AbstractRunnableC2513h("sendEvent") { // from class: com.bytedance.sdk.openadsdk.b.c.14
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 != null) {
                        jSONObject2.putOpt("log_extra", abstractC2944q.mo16303ac());
                        jSONObject.putOpt("ua_policy", Integer.valueOf(abstractC2944q.mo16230H()));
                    } else {
                        C2528l.m13482c("TTAD.AdEvent", "ccr log, log_extra is empty");
                    }
                } catch (Exception unused) {
                }
                new C2686a.a(j2, abstractC2944q).m14146b(str).m14147c(str2).m14150f(abstractC2944q.mo16250Y()).m14143a(abstractC2944q.mo16251Z()).m14144a(jSONObject).m14152h(abstractC2944q.mo16336bc()).m14145a((InterfaceC2700a) null);
            }
        });
    }

    /* renamed from: a */
    public static void m14219a(AbstractC2944q abstractC2944q, String str, String str2) {
        if (abstractC2944q == null) {
            return;
        }
        m14201a(System.currentTimeMillis(), abstractC2944q, str, str2);
    }

    /* renamed from: c */
    public static void m14243c(AbstractC2944q abstractC2944q, String str) {
        if (abstractC2944q == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("reveice_ts", System.currentTimeMillis());
            if (str.equals("open_ad")) {
                jSONObject2.put("is_icon_only", abstractC2944q.mo16351br() ? 1 : 0);
            }
            jSONObject.put("ad_extra_data", jSONObject2.toString());
        } catch (Exception unused) {
        }
        m14234b(System.currentTimeMillis(), abstractC2944q, str, "bidding_receive", jSONObject);
    }

    /* renamed from: c */
    public static void m14244c(AbstractC2944q abstractC2944q, String str, long j2) {
        if (abstractC2944q == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, j2);
        } catch (Exception unused) {
        }
        m14234b(System.currentTimeMillis(), abstractC2944q, str, "bidding_load", jSONObject);
    }

    /* renamed from: a */
    public static void m14200a(long j2, AbstractC2944q abstractC2944q, String str) {
        if (abstractC2944q == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, j2);
            jSONObject2.put("url", abstractC2944q.mo16236K().m10566l());
            jSONObject2.put("style_id", abstractC2944q.mo16352bs());
            jSONObject.put("ad_extra_data", jSONObject2.toString());
        } catch (Exception e2) {
            C2528l.m13485d(e2.getMessage());
        }
        m14234b(System.currentTimeMillis(), abstractC2944q, str, "endcard_feeling_duraion", jSONObject);
    }

    /* renamed from: b */
    public static void m14239b(AbstractC2944q abstractC2944q, String str, String str2) {
        if (abstractC2944q == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("error_msg", str2);
            jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
        } catch (Exception unused) {
        }
        m14234b(System.currentTimeMillis(), abstractC2944q, str, "show_error", jSONObject);
    }

    @JProtect
    /* renamed from: b */
    public static void m14238b(final AbstractC2944q abstractC2944q, final String str, C3163ab c3163ab) {
        if (abstractC2944q == null) {
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        final long m18268c = c3163ab.m18268c();
        m14204a(new AbstractRunnableC2513h("sendLoadDuration") { // from class: com.bytedance.sdk.openadsdk.b.c.15
            @Override // java.lang.Runnable
            public void run() {
                String str2;
                if (C2985o.m16727d().mo16855W()) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, m18268c);
                    } catch (Throwable th) {
                        C2528l.m13490e("TTAD.AdEvent", th.getMessage());
                    }
                    String str3 = str;
                    str3.hashCode();
                    switch (str3) {
                        case "banner_ad":
                            str2 = "banner_ad_loadtime";
                            break;
                        case "rewarded_video":
                            str2 = "rewarded_video_loadtime";
                            break;
                        case "fullscreen_interstitial_ad":
                            str2 = "fullscreen_interstitial_ad_loadtime";
                            break;
                        case "embeded_ad":
                            str2 = "embeded_ad_loadtime";
                            break;
                        case "interaction":
                            str2 = "interaction_loadtime";
                            break;
                        default:
                            str2 = "";
                            break;
                    }
                    C2703c.m14234b(currentTimeMillis, abstractC2944q, str, str2, jSONObject);
                }
            }
        });
    }

    /* renamed from: a */
    public static void m14221a(AbstractC2944q abstractC2944q, String str, String str2, long j2, JSONObject jSONObject) {
        if (abstractC2944q == null || jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j2);
            jSONObject2.put("ad_extra_data", jSONObject.toString());
        } catch (Exception e2) {
            C2528l.m13490e("TTAD.AdEvent", e2.getMessage());
        }
        m14234b(System.currentTimeMillis(), abstractC2944q, str, str2, jSONObject2);
    }

    /* renamed from: b */
    public static void m14241b(AbstractC2944q abstractC2944q, String str, String str2, JSONObject jSONObject, long j2) {
        if (abstractC2944q == null || jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ad_extra_data", jSONObject.toString());
            jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j2);
        } catch (Throwable unused) {
        }
        m14234b(System.currentTimeMillis(), abstractC2944q, str, str2, jSONObject2);
    }

    /* renamed from: a */
    public static void m14229a(String str, long j2) {
        C2890c.m15626a(str, j2);
    }

    @JProtect
    /* renamed from: a */
    public static void m14222a(final AbstractC2944q abstractC2944q, final String str, final String str2, final String str3, final long j2, final long j3, final JSONObject jSONObject) {
        if (abstractC2944q == null) {
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        m14204a(new AbstractRunnableC2513h("sendJsAdEvent") { // from class: com.bytedance.sdk.openadsdk.b.c.2
            @Override // java.lang.Runnable
            public void run() {
                AbstractC2944q abstractC2944q2;
                if (jSONObject != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        String optString = jSONObject.optString("ad_extra_data", null);
                        if (optString != null) {
                            jSONObject2 = new JSONObject(optString);
                        }
                        if (!CampaignEx.JSON_NATIVE_VIDEO_CLICK.equals(str3)) {
                            jSONObject2.put(C7198a.h.f17559G, DeviceUtils.m18208d(C2985o.m16723a()).toString());
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                        jSONObject.put("tag", str2);
                        if (CampaignEx.JSON_NATIVE_VIDEO_CLICK.equals(str3)) {
                            C2988r.m16782c(abstractC2944q);
                            float floatValue = Double.valueOf((System.currentTimeMillis() / 1000) - AbstractC2944q.m16208b(jSONObject.optString("log_extra"))).floatValue();
                            JSONObject jSONObject3 = jSONObject;
                            if (floatValue <= 0.0f) {
                                floatValue = 0.0f;
                            }
                            jSONObject3.putOpt("show_time", Float.valueOf(floatValue));
                            if (!TextUtils.isEmpty(C2924j.m15949a(C2985o.m16723a())) && (abstractC2944q2 = abstractC2944q) != null) {
                                C2690d.m14171a(C3146a.m18149a(abstractC2944q2.mo16245T(), true));
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                new C2686a.a(currentTimeMillis, abstractC2944q).m14148d(str).m14146b(str2).m14147c(str3).m14150f(String.valueOf(j2)).m14151g(String.valueOf(j3)).m14143a(abstractC2944q.mo16251Z()).m14144a(jSONObject).m14152h(abstractC2944q.mo16336bc()).m14145a((InterfaceC2700a) null);
            }
        });
    }

    @JProtect
    /* renamed from: c */
    public static void m14245c(AbstractC2944q abstractC2944q, String str, String str2, JSONObject jSONObject) {
        if (abstractC2944q == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        m14234b(System.currentTimeMillis(), abstractC2944q, str, str2, jSONObject);
    }

    /* renamed from: b */
    public static void m14242b(AbstractC2944q abstractC2944q, String str, JSONObject jSONObject) {
        if (abstractC2944q == null) {
            return;
        }
        m14216a(abstractC2944q, str, -1L, jSONObject);
    }

    /* renamed from: a */
    public static void m14216a(final AbstractC2944q abstractC2944q, final String str, final long j2, final JSONObject jSONObject) {
        if (abstractC2944q == null) {
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        m14204a(new AbstractRunnableC2513h("onAppOpenAd") { // from class: com.bytedance.sdk.openadsdk.b.c.3
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    long j3 = j2;
                    if (j3 != -1) {
                        jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j3);
                    }
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    } else {
                        jSONObject2.put("ad_extra_data", new JSONObject().toString());
                    }
                } catch (Exception e2) {
                    C2528l.m13490e("TTAD.AdEvent", e2.getMessage());
                }
                C2703c.m14203a(currentTimeMillis, abstractC2944q, "open_ad", str, jSONObject2, (C2729g) null, (InterfaceC2700a) null);
            }
        });
    }

    /* renamed from: a */
    public static void m14205a(AdSlot adSlot) {
        if (adSlot == null) {
            m14228a("");
        } else if (TextUtils.isEmpty(adSlot.getBidAdm())) {
            m14228a(adSlot.getCodeId());
        }
    }

    /* renamed from: a */
    public static void m14228a(final String str) {
        final long currentTimeMillis = System.currentTimeMillis();
        m14204a(new AbstractRunnableC2513h("sendLastShowAd") { // from class: com.bytedance.sdk.openadsdk.b.c.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("slot", str);
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                    long currentTimeMillis2 = System.currentTimeMillis() - C3178m.m18439d();
                    if (currentTimeMillis2 <= TTAdConstant.AD_MAX_EVENT_TIME && currentTimeMillis2 >= 0) {
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, currentTimeMillis2);
                        AbstractC2944q m15447a = C2855b.m15447a(new JSONObject(C3178m.m18437b()));
                        if (m15447a == null) {
                        } else {
                            C2703c.m14203a(currentTimeMillis, m15447a, C3178m.m18438c(), "next_load_stats", jSONObject, (C2729g) null, (InterfaceC2700a) null);
                        }
                    } else {
                        C3178m.m18440e();
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* renamed from: a */
    public static void m14204a(final AbstractRunnableC2513h abstractRunnableC2513h) {
        if (abstractRunnableC2513h == null) {
            return;
        }
        if (C3162aa.m18262e()) {
            C2524h.m13459a().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.b.c.5
                @Override // java.lang.Runnable
                public void run() {
                    C3162aa.m18256b(AbstractRunnableC2513h.this, 10);
                }
            });
        } else if (!C3162aa.m18263f()) {
            C3162aa.m18256b(abstractRunnableC2513h, 10);
        } else {
            abstractRunnableC2513h.run();
        }
    }

    /* renamed from: b */
    public static void m14233b() {
        C2511f.m13401b(new AbstractRunnableC2513h("showFailLog") { // from class: com.bytedance.sdk.openadsdk.b.c.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C3095b.m17787a().m17799a("show_fail_log", new JSONObject());
                } catch (Throwable th) {
                    C2528l.m13490e("TTAD.AdEvent", th.getMessage());
                }
            }
        });
    }

    /* renamed from: a */
    public static void m14209a(AbstractC2944q abstractC2944q, String str, int i2, int i3, boolean z) {
        m14210a(abstractC2944q, str, i2, i3, z, "");
    }

    /* renamed from: a */
    public static void m14210a(AbstractC2944q abstractC2944q, String str, int i2, int i3, boolean z, String str2) {
        if (abstractC2944q == null || abstractC2944q.mo16238M() != 2) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("count", i2);
            jSONObject2.put("interceptor", i3);
            jSONObject2.put("success", z);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject2.put("exception_msg", str2);
            }
            if (i3 == 2 || i3 == 5) {
                jSONObject2.put("meta", abstractC2944q.mo16315ao().toString());
            }
            jSONObject.put("ad_extra_data", jSONObject2.toString());
        } catch (Exception unused) {
        }
        m14234b(System.currentTimeMillis(), abstractC2944q, str, "open_browser", jSONObject);
    }

    /* compiled from: AdEventManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.b.c$a */
    public static class a {
        /* renamed from: a */
        public static void m14255a(final String str, final JSONObject jSONObject, final AbstractC2944q abstractC2944q) {
            C2703c.m14204a(new AbstractRunnableC2513h("res_hit") { // from class: com.bytedance.sdk.openadsdk.b.c.a.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String m18276a = C3164ac.m18276a(abstractC2944q);
                        if (m18276a == null) {
                            return;
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                        C2703c.m14234b(System.currentTimeMillis(), abstractC2944q, m18276a + "_landingpage", str, jSONObject2);
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.loadEvent error", th);
                    }
                }
            });
        }

        /* renamed from: a */
        public static void m14251a(final int i2, final int i3, final AbstractC2944q abstractC2944q) {
            C2703c.m14204a(new AbstractRunnableC2513h("res_hit") { // from class: com.bytedance.sdk.openadsdk.b.c.a.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String m18276a = C3164ac.m18276a(abstractC2944q);
                        if (m18276a == null) {
                            return;
                        }
                        String str = m18276a + "_landingpage";
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("all_times", i3);
                        jSONObject.put("hit_times", i2);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                        C2703c.m14234b(System.currentTimeMillis(), abstractC2944q, str, "local_res_hit_rate", jSONObject2);
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    }
                }
            });
        }

        /* renamed from: a */
        public static void m14252a(final long j2, final AbstractC2944q abstractC2944q, final String str, final ILoader iLoader, final String str2) {
            C2703c.m14204a(new AbstractRunnableC2513h("page_init") { // from class: com.bytedance.sdk.openadsdk.b.c.a.3
                @Override // java.lang.Runnable
                public void run() {
                    int i2;
                    try {
                        if (str == null) {
                            return;
                        }
                        int m17633a = C3050b.m17628a().m17633a(iLoader, str2);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("url", abstractC2944q.mo16241P());
                        jSONObject.put("channel_name", abstractC2944q.mo16306af());
                        if (!TextUtils.isEmpty(abstractC2944q.mo16306af()) && m17633a > 0) {
                            i2 = 1;
                            jSONObject.put("interceptor_status", i2);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("resource_count", m17633a);
                            jSONObject.put("resource_info", jSONObject2);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("ad_extra_data", jSONObject.toString());
                            jSONObject3.put(IronSourceConstants.EVENTS_DURATION, j2);
                            C2703c.m14234b(System.currentTimeMillis(), abstractC2944q, str, "landingpage_init", jSONObject3);
                        }
                        i2 = 0;
                        jSONObject.put("interceptor_status", i2);
                        JSONObject jSONObject22 = new JSONObject();
                        jSONObject22.put("resource_count", m17633a);
                        jSONObject.put("resource_info", jSONObject22);
                        JSONObject jSONObject32 = new JSONObject();
                        jSONObject32.put("ad_extra_data", jSONObject.toString());
                        jSONObject32.put(IronSourceConstants.EVENTS_DURATION, j2);
                        C2703c.m14234b(System.currentTimeMillis(), abstractC2944q, str, "landingpage_init", jSONObject32);
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    }
                }
            });
        }

        /* renamed from: a */
        public static void m14250a(final int i2, final int i3, final int i4, final int i5, final AbstractC2944q abstractC2944q, final String str, final int i6) {
            C2703c.m14204a(new AbstractRunnableC2513h("resource_detail") { // from class: com.bytedance.sdk.openadsdk.b.c.a.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (str != null && !TextUtils.isEmpty(abstractC2944q.mo16306af())) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("next_url", abstractC2944q.mo16241P());
                            jSONObject.put("channel_name", abstractC2944q.mo16306af());
                            jSONObject.put("preload_status", i2 <= 0 ? 0 : 2);
                            jSONObject.put("first_page", i6);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("channel_response", i2);
                            jSONObject2.put("failResourceCount", i3);
                            jSONObject2.put("successCount", i4);
                            jSONObject2.put("failCount", i5);
                            jSONObject.put("resource_info", jSONObject2);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("ad_extra_data", jSONObject.toString());
                            C2703c.m14234b(System.currentTimeMillis(), abstractC2944q, str, "landing_page_resource_detail", jSONObject3);
                        }
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    }
                }
            });
        }

        /* renamed from: a */
        public static void m14253a(final AbstractC2944q abstractC2944q) {
            C2703c.m14204a(new AbstractRunnableC2513h("download_gecko_start") { // from class: com.bytedance.sdk.openadsdk.b.c.a.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String m18276a = C3164ac.m18276a(abstractC2944q);
                        if (m18276a != null && !TextUtils.isEmpty(abstractC2944q.mo16306af())) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("url", abstractC2944q.mo16241P());
                            jSONObject.put("channel_name", abstractC2944q.mo16306af());
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("ad_extra_data", jSONObject.toString());
                            C2703c.m14234b(System.currentTimeMillis(), abstractC2944q, m18276a, "download_gecko_start", jSONObject2);
                        }
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.downloadGeckoStart error", th);
                    }
                }
            });
        }

        /* renamed from: a */
        public static void m14254a(final AbstractC2944q abstractC2944q, final JSONObject jSONObject) {
            C2703c.m14204a(new AbstractRunnableC2513h("download_gecko_end") { // from class: com.bytedance.sdk.openadsdk.b.c.a.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String m18276a = C3164ac.m18276a(abstractC2944q);
                        if (m18276a != null && !TextUtils.isEmpty(abstractC2944q.mo16306af())) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("url", abstractC2944q.mo16241P());
                            jSONObject2.put("channel_name", abstractC2944q.mo16306af());
                            jSONObject2.put("data", jSONObject);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("ad_extra_data", jSONObject2.toString());
                            C2703c.m14234b(System.currentTimeMillis(), abstractC2944q, m18276a, "download_gecko_end", jSONObject3);
                        }
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.downloadGeckoEnd error", th);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public static void m14212a(AbstractC2944q abstractC2944q, String str, int i2, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i2);
        } catch (JSONException unused) {
        }
        m14240b(abstractC2944q, str, "open_ad_land_page_links", jSONObject);
    }

    /* renamed from: b */
    public static void m14236b(AbstractC2944q abstractC2944q, String str, int i2, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i2);
        } catch (JSONException unused) {
        }
        m14240b(abstractC2944q, str, "download_app_ad_track", jSONObject);
    }

    /* renamed from: a */
    public static void m14227a(final AbstractC2944q abstractC2944q, final String str, final boolean z, final boolean z2, final boolean z3, final boolean z4, final int i2) {
        m14204a(new AbstractRunnableC2513h("start_show_endcard") { // from class: com.bytedance.sdk.openadsdk.b.c.7
            @Override // java.lang.Runnable
            public void run() {
                if (abstractC2944q == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("isSkip", z);
                    jSONObject2.put("force", z2);
                    jSONObject2.put("isFromLandingPage", z3);
                    jSONObject2.put("finishing", z4);
                    jSONObject2.put("from", i2);
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable unused) {
                }
                C2703c.m14234b(System.currentTimeMillis(), abstractC2944q, str, "start_show_endcard", jSONObject);
            }
        });
    }
}
