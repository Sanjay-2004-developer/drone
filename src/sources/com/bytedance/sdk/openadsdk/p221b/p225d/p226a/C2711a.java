package com.bytedance.sdk.openadsdk.p221b.p225d.p226a;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.p106vk.openvk.component.video.api.p122b.InterfaceC1923a;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1926b;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1927c;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.C2729g;
import com.bytedance.sdk.openadsdk.p221b.p223b.InterfaceC2700a;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2712a;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2713b;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2715d;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2716e;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2717f;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2718g;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2719h;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2720i;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2721j;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2722k;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2723l;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2724m;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2725n;
import com.bytedance.sdk.openadsdk.p221b.p225d.p227b.C2726o;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a;
import com.bytedance.sdk.openadsdk.p264j.p265a.C3093b;
import com.bytedance.sdk.openadsdk.p264j.p265a.InterfaceC3092a;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3183r;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: VideoEventManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.d.a.a */
/* loaded from: classes2.dex */
public class C2711a {

    /* renamed from: a */
    private static final Map<InterfaceC1923a, C2726o> f9588a = Collections.synchronizedMap(new WeakHashMap());

    /* renamed from: a */
    public static JSONObject m14283a(AbstractC2944q abstractC2944q, String str, int i2, C1927c c1927c) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("session_id", str);
            }
            if (i2 > 0) {
                jSONObject.put("play_type", String.valueOf(i2));
            }
            if (abstractC2944q != null) {
                C1926b mo16236K = abstractC2944q.mo16236K();
                if (mo16236K != null) {
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, mo16236K.m10561i());
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_SIZE, Long.valueOf(mo16236K.m10551e()));
                    jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, mo16236K.m10565k());
                    jSONObject.put("player_type", c1927c.m10607o());
                    jSONObject.put("video_encode_type", c1927c.m10603k() ? 1 : 0);
                }
                jSONObject.put("dp_creative_type", abstractC2944q.mo16338be());
            }
        } catch (JSONException e2) {
            C2528l.m13483c("TTAD.VideoEventManager", "", e2);
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static void m14287a(C2712a<C2722k> c2712a) {
        m14288a(c2712a, "load_video_start");
    }

    /* renamed from: b */
    public static void m14297b(C2712a<C2723l> c2712a) {
        m14288a(c2712a, "load_video_success");
    }

    /* renamed from: c */
    public static void m14300c(C2712a<C2721j> c2712a) {
        m14288a(c2712a, "load_video_error");
    }

    /* renamed from: d */
    public static void m14303d(C2712a<C2720i> c2712a) {
        m14288a(c2712a, "load_video_cancel");
    }

    /* renamed from: a */
    public static void m14292a(AbstractC2944q abstractC2944q, InterfaceC1923a interfaceC1923a, C1927c c1927c) {
        if (abstractC2944q == null || interfaceC1923a == null || c1927c == null) {
            return;
        }
        String m18451a = C3183r.m18451a();
        int i2 = CacheDirFactory.getICacheDir(abstractC2944q.mo16285aK()).mo10121a(c1927c) ? 1 : 2;
        f9588a.put(interfaceC1923a, new C2726o(SystemClock.elapsedRealtime(), m18451a, i2, c1927c, abstractC2944q));
        JSONObject m14283a = m14283a(abstractC2944q, m18451a, i2, c1927c);
        String m18276a = C3164ac.m18276a(abstractC2944q);
        if (c1927c.f6172d > 0) {
            try {
                m14283a.put("play_time", c1927c.f6172d);
            } catch (JSONException e2) {
                C2528l.m13483c("TTAD.VideoEventManager", "", e2);
            }
        }
        C2712a c2712a = new C2712a(abstractC2944q, m18276a, m14283a, null);
        c2712a.m14306a(c1927c.m10607o() == -1);
        m14288a(c2712a, "play_start");
    }

    /* renamed from: a */
    public static void m14284a(Context context, InterfaceC1923a interfaceC1923a, C2726o.a aVar, C2729g c2729g) {
        C2726o c2726o;
        if (context == null || interfaceC1923a == null || aVar == null || (c2726o = f9588a.get(interfaceC1923a)) == null) {
            return;
        }
        C1927c m14348d = c2726o.m14348d();
        AbstractC2944q m14349e = c2726o.m14349e();
        if (m14348d == null || m14349e == null) {
            return;
        }
        if (!aVar.m14369j()) {
            m14293a(m14349e, m14348d, aVar);
        }
        C2719h c2719h = new C2719h();
        c2719h.m14327a(aVar.m14370k() ? 1 : 0);
        c2719h.m14329b(CacheDirFactory.getICacheDir(m14349e.mo16285aK()).mo10122b(m14348d));
        c2719h.m14328a(SystemClock.elapsedRealtime() - c2726o.m14345a());
        JSONObject m14283a = m14283a(m14349e, c2726o.m14346b(), c2726o.m14347c(), m14348d);
        if (m14348d.f6172d > 0) {
            try {
                m14283a.put("play_time", m14348d.f6172d);
            } catch (JSONException e2) {
                C2528l.m13483c("TTAD.VideoEventManager", "", e2);
            }
        }
        C2712a c2712a = new C2712a(m14349e, C3164ac.m18276a(m14349e), m14283a, c2719h);
        c2712a.m14306a(aVar.m14369j());
        m14289a(c2712a, "feed_play", c2729g);
    }

    /* renamed from: a */
    public static void m14285a(InterfaceC1923a interfaceC1923a, C2726o.a aVar) {
        C2726o c2726o;
        if (interfaceC1923a == null || aVar == null || (c2726o = f9588a.get(interfaceC1923a)) == null) {
            return;
        }
        C1927c m14348d = c2726o.m14348d();
        AbstractC2944q m14349e = c2726o.m14349e();
        if (m14348d == null || m14349e == null) {
            return;
        }
        long m14351a = aVar.m14351a();
        long m14359c = aVar.m14359c();
        if (m14359c <= 0 || m14351a <= 0) {
            return;
        }
        C2718g c2718g = new C2718g();
        c2718g.m14325a(aVar.m14356b());
        c2718g.m14326b(m14359c);
        JSONObject m14283a = m14283a(m14349e, c2726o.m14346b(), c2726o.m14347c(), m14348d);
        if (m14348d.f6172d > 0) {
            try {
                m14283a.put("play_time", m14348d.f6172d);
            } catch (JSONException e2) {
                C2528l.m13483c("TTAD.VideoEventManager", "", e2);
            }
        }
        C2712a c2712a = new C2712a(m14349e, C3164ac.m18276a(m14349e), m14283a, c2718g);
        c2712a.m14306a(aVar.m14369j());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, m14351a);
            jSONObject.put("percent", aVar.m14365f());
            m14290a(c2712a, "feed_pause", jSONObject);
        } catch (JSONException e3) {
            C2528l.m13483c("TTAD.VideoEventManager", "", e3);
        }
    }

    /* renamed from: b */
    public static void m14295b(InterfaceC1923a interfaceC1923a, C2726o.a aVar) {
        C2726o c2726o;
        if (interfaceC1923a == null || aVar == null || (c2726o = f9588a.get(interfaceC1923a)) == null) {
            return;
        }
        C1927c m14348d = c2726o.m14348d();
        AbstractC2944q m14349e = c2726o.m14349e();
        if (m14348d == null || m14349e == null) {
            return;
        }
        long m14351a = aVar.m14351a();
        long m14359c = aVar.m14359c();
        if (m14359c <= 0 || m14351a <= 0) {
            return;
        }
        C2716e c2716e = new C2716e();
        c2716e.m14320a(aVar.m14356b());
        c2716e.m14321b(m14359c);
        JSONObject m14283a = m14283a(m14349e, c2726o.m14346b(), c2726o.m14347c(), m14348d);
        if (m14348d.f6172d > 0) {
            try {
                m14283a.put("play_time", m14348d.f6172d);
            } catch (JSONException e2) {
                C2528l.m13483c("TTAD.VideoEventManager", "", e2);
            }
        }
        C2712a c2712a = new C2712a(m14349e, C3164ac.m18276a(m14349e), m14283a, c2716e);
        c2712a.m14306a(aVar.m14369j());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, m14351a);
            jSONObject.put("percent", aVar.m14365f());
            m14290a(c2712a, "feed_continue", jSONObject);
        } catch (JSONException e3) {
            C2528l.m13483c("TTAD.VideoEventManager", "", e3);
        }
    }

    /* renamed from: c */
    public static void m14299c(InterfaceC1923a interfaceC1923a, C2726o.a aVar) {
        C2726o c2726o;
        if (interfaceC1923a == null || aVar == null || (c2726o = f9588a.get(interfaceC1923a)) == null) {
            return;
        }
        C1927c m14348d = c2726o.m14348d();
        AbstractC2944q m14349e = c2726o.m14349e();
        if (m14348d == null || m14349e == null) {
            return;
        }
        long m14351a = aVar.m14351a();
        long m14359c = aVar.m14359c();
        C2725n c2725n = new C2725n(aVar.m14371l());
        c2725n.m14343a(aVar.m14356b());
        c2725n.m14344b(m14359c);
        JSONObject m14283a = m14283a(m14349e, c2726o.m14346b(), c2726o.m14347c(), m14348d);
        if (m14348d.f6172d > 0) {
            try {
                m14283a.put("play_time", m14348d.f6172d);
            } catch (JSONException e2) {
                C2528l.m13483c("TTAD.VideoEventManager", "", e2);
            }
        }
        C2712a c2712a = new C2712a(m14349e, C3164ac.m18276a(m14349e), m14283a, c2725n);
        c2712a.m14306a(aVar.m14369j());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, m14351a);
            jSONObject.put("percent", aVar.m14365f());
            m14290a(c2712a, "play_error", jSONObject);
        } catch (JSONException e3) {
            C2528l.m13483c("TTAD.VideoEventManager", "", e3);
        }
        f9588a.remove(interfaceC1923a);
    }

    /* renamed from: d */
    public static void m14302d(InterfaceC1923a interfaceC1923a, C2726o.a aVar) {
        C2726o c2726o;
        if (interfaceC1923a == null || aVar == null || (c2726o = f9588a.get(interfaceC1923a)) == null) {
            return;
        }
        C1927c m14348d = c2726o.m14348d();
        AbstractC2944q m14349e = c2726o.m14349e();
        if (m14348d == null || m14349e == null) {
            return;
        }
        long m14351a = aVar.m14351a();
        long m14359c = aVar.m14359c();
        C2713b c2713b = new C2713b();
        c2713b.m14312a(aVar.m14356b());
        c2713b.m14315b(m14359c);
        c2713b.m14311a(aVar.m14362d());
        c2713b.m14314b(aVar.m14364e());
        C2712a c2712a = new C2712a(m14349e, C3164ac.m18276a(m14349e), m14283a(m14349e, c2726o.m14346b(), c2726o.m14347c(), m14348d), c2713b);
        c2712a.m14306a(aVar.m14369j());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, m14351a);
            jSONObject.put("percent", aVar.m14365f());
            m14290a(c2712a, "endcard_skip", jSONObject);
        } catch (JSONException e2) {
            C2528l.m13483c("TTAD.VideoEventManager", "", e2);
        }
    }

    /* renamed from: a */
    public static void m14286a(InterfaceC1923a interfaceC1923a, C2726o.a aVar, C2729g c2729g) {
        C2726o c2726o;
        if (interfaceC1923a == null || aVar == null || (c2726o = f9588a.get(interfaceC1923a)) == null) {
            return;
        }
        C1927c m14348d = c2726o.m14348d();
        AbstractC2944q m14349e = c2726o.m14349e();
        if (m14348d == null || m14349e == null) {
            return;
        }
        long m14351a = aVar.m14351a();
        long m14359c = aVar.m14359c();
        C2715d c2715d = new C2715d();
        c2715d.m14319b(aVar.m14356b());
        c2715d.m14317a(m14359c);
        c2715d.m14316a(aVar.m14366g());
        c2715d.m14318b(aVar.m14367h());
        JSONObject m14283a = m14283a(m14349e, c2726o.m14346b(), c2726o.m14347c(), m14348d);
        if (m14348d.f6172d > 0) {
            try {
                m14283a.put("play_time", m14348d.f6172d);
            } catch (JSONException e2) {
                C2528l.m13483c("TTAD.VideoEventManager", "", e2);
            }
        }
        C2712a c2712a = new C2712a(m14349e, C3164ac.m18276a(m14349e), m14283a, c2715d);
        c2712a.m14306a(aVar.m14369j());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, m14351a);
            jSONObject.put("percent", aVar.m14365f());
            m14291a(c2712a, "feed_break", jSONObject, c2729g);
        } catch (JSONException e3) {
            C2528l.m13483c("TTAD.VideoEventManager", "", e3);
        }
    }

    /* renamed from: b */
    public static void m14296b(InterfaceC1923a interfaceC1923a, C2726o.a aVar, C2729g c2729g) {
        if (interfaceC1923a == null || aVar == null) {
            return;
        }
        m14304e(interfaceC1923a, aVar);
        C2726o c2726o = f9588a.get(interfaceC1923a);
        if (c2726o == null) {
            return;
        }
        C1927c m14348d = c2726o.m14348d();
        AbstractC2944q m14349e = c2726o.m14349e();
        if (m14348d == null || m14349e == null) {
            return;
        }
        long m14351a = aVar.m14351a();
        long m14359c = aVar.m14359c();
        C2717f c2717f = new C2717f();
        c2717f.m14324b(aVar.m14356b());
        c2717f.m14323a(m14359c);
        c2717f.m14322a(aVar.m14367h());
        JSONObject m14283a = m14283a(m14349e, c2726o.m14346b(), c2726o.m14347c(), m14348d);
        if (m14348d.f6172d > 0) {
            try {
                m14283a.put("play_time", m14348d.f6172d);
            } catch (JSONException e2) {
                C2528l.m13483c("TTAD.VideoEventManager", "", e2);
            }
        }
        C2712a c2712a = new C2712a(m14349e, C3164ac.m18276a(m14349e), m14283a, c2717f);
        c2712a.m14306a(aVar.m14369j());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, m14351a);
            jSONObject.put("percent", aVar.m14365f());
            m14291a(c2712a, "feed_over", jSONObject, c2729g);
        } catch (JSONException e3) {
            C2528l.m13483c("TTAD.VideoEventManager", "", e3);
        }
        f9588a.remove(interfaceC1923a);
    }

    /* renamed from: e */
    public static void m14304e(InterfaceC1923a interfaceC1923a, C2726o.a aVar) {
        if (interfaceC1923a == null || aVar == null) {
            return;
        }
        if (aVar.m14368i() <= 0) {
            C2528l.m13482c("TTAD.VideoEventManager", "Cancel log report when buffer count is 0");
            return;
        }
        C2726o c2726o = f9588a.get(interfaceC1923a);
        if (c2726o == null) {
            return;
        }
        C1927c m14348d = c2726o.m14348d();
        AbstractC2944q m14349e = c2726o.m14349e();
        if (m14348d == null || m14349e == null) {
            return;
        }
        long m14359c = aVar.m14359c();
        C2724m c2724m = new C2724m();
        c2724m.m14341a(aVar.m14356b());
        c2724m.m14342b(m14359c);
        c2724m.m14340a(aVar.m14368i());
        JSONObject m14283a = m14283a(m14349e, c2726o.m14346b(), c2726o.m14347c(), m14348d);
        if (m14348d.f6172d > 0) {
            try {
                m14283a.put("play_time", m14348d.f6172d);
            } catch (JSONException e2) {
                C2528l.m13483c("TTAD.VideoEventManager", "", e2);
            }
        }
        C2712a c2712a = new C2712a(m14349e, C3164ac.m18276a(m14349e), m14283a, c2724m);
        c2712a.m14306a(aVar.m14369j());
        m14288a(c2712a, "play_buffer");
    }

    /* renamed from: a */
    private static void m14288a(C2712a c2712a, String str) {
        m14291a(c2712a, str, (JSONObject) null, (C2729g) null);
    }

    /* renamed from: a */
    private static void m14290a(C2712a c2712a, String str, JSONObject jSONObject) {
        m14291a(c2712a, str, jSONObject, (C2729g) null);
    }

    /* renamed from: a */
    private static void m14289a(C2712a c2712a, String str, C2729g c2729g) {
        m14291a(c2712a, str, (JSONObject) null, c2729g);
    }

    /* renamed from: a */
    private static void m14291a(final C2712a c2712a, String str, JSONObject jSONObject, final C2729g c2729g) {
        if (c2712a == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = jSONObject;
        if (c2712a.m14310e() && !TextUtils.isEmpty(c2712a.m14307b())) {
            String m14307b = c2712a.m14307b();
            m14307b.hashCode();
            if (m14307b.equals("stream") || m14307b.equals("embeded_ad")) {
                str = "customer_" + str;
            }
        }
        final String str2 = str;
        C2703c.m14203a(System.currentTimeMillis(), c2712a.m14305a(), c2712a.m14307b(), str2, jSONObject2, c2729g, new InterfaceC2700a() { // from class: com.bytedance.sdk.openadsdk.b.d.a.a.1
            @Override // com.bytedance.sdk.openadsdk.p221b.p223b.InterfaceC2700a
            /* renamed from: a */
            public void mo13662a(JSONObject jSONObject3) throws JSONException {
                C2729g c2729g2;
                JSONObject m14308c = C2712a.this.m14308c();
                if (C2712a.this.m14309d() != null) {
                    C2712a.this.m14309d().mo14313a(m14308c);
                }
                if (("feed_play".equals(str2) || "feed_over".equals(str2) || "feed_break".equals(str2)) && (c2729g2 = c2729g) != null) {
                    c2729g2.m14372a(m14308c);
                }
                jSONObject3.put("ad_extra_data", m14308c.toString());
            }
        });
    }

    /* renamed from: a */
    private static void m14293a(final AbstractC2944q abstractC2944q, final C1927c c1927c, final C2726o.a aVar) {
        C3095b.m17787a();
        C3095b.m17790a("pangle_video_play_state", false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.b.d.a.a.2
            @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
            public InterfaceC3092a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("service_duration", C2711a.m14298c(C1927c.this));
                jSONObject.put("player_duration", aVar.m14359c());
                jSONObject.put("cache_path_type", CacheDirFactory.getCacheType());
                jSONObject.put("url", C1927c.this.m10605m());
                jSONObject.put("path", C2711a.m14301d(C1927c.this));
                jSONObject.put("player_type", C1927c.this.m10607o());
                C3093b m17755a = C3093b.m17751b().m17755a("pangle_video_play_state");
                AbstractC2944q abstractC2944q2 = abstractC2944q;
                return m17755a.m17754a(abstractC2944q2 != null ? abstractC2944q2.mo16293aS() : 0).m17757b(jSONObject.toString());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static long m14298c(C1927c c1927c) {
        if (c1927c == null) {
            return 0L;
        }
        C1926b m10613u = c1927c.m10603k() ? c1927c.m10613u() : c1927c.m10612t();
        if (m10613u != null) {
            return Double.valueOf(m10613u.m10554f() * 1000.0d).longValue();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static String m14301d(C1927c c1927c) {
        return new File(c1927c.m10584b(), c1927c.m10606n()).getAbsolutePath();
    }
}
