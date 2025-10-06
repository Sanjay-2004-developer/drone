package com.bytedance.sdk.openadsdk.component.reward.p237a;

import android.R;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2787d;
import com.bytedance.sdk.openadsdk.component.reward.view.C2842e;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2936i;
import com.bytedance.sdk.openadsdk.core.model.C2942o;
import com.bytedance.sdk.openadsdk.core.model.C2945r;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractC2860e;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;
import com.bytedance.sdk.openadsdk.core.p240b.C2856a;
import com.bytedance.sdk.openadsdk.core.p240b.C2857b;
import com.bytedance.sdk.openadsdk.core.video.p254c.InterfaceC3015b;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.p264j.p265a.C3093b;
import com.bytedance.sdk.openadsdk.p278n.p279a.C3151e;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RewardFullReportManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.h */
/* loaded from: classes2.dex */
public class C2791h {

    /* renamed from: a */
    private final C2784a f10177a;

    /* renamed from: b */
    private final View.OnClickListener f10178b;

    /* renamed from: c */
    private final AbstractC2860e f10179c;

    public C2791h(C2784a c2784a) {
        this.f10177a = c2784a;
        this.f10179c = new AbstractC2860e(c2784a.f10090V, c2784a.f10094a, c2784a.f10100g, c2784a.f10099f ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.h.1
            @Override // com.bytedance.sdk.openadsdk.core.p240b.AbstractC2860e
            /* renamed from: a */
            public void mo14823a(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, int i2, int i3, int i4, boolean z) {
                C2528l.m13477b("TTAD.RFReportManager", "onRewardBarClick , x = " + f2);
                if (C2791h.this.f10177a.f10094a.mo16320at() && view != null) {
                    Object tag = view.getTag(570425345);
                    if (tag instanceof String) {
                        m15486a((String) tag);
                    }
                }
                HashMap hashMap = new HashMap();
                hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(C2791h.this.f10177a.f10075G.m14901g()));
                if (!C2791h.this.f10177a.f10114u.get()) {
                    if (C2947t.m16469k(C2791h.this.f10177a.f10094a)) {
                        hashMap.put("click_scence", 3);
                    } else {
                        hashMap.put("click_scence", 1);
                    }
                } else {
                    hashMap.put("click_scence", 2);
                }
                m15487a(hashMap);
                C2791h.this.f10177a.f10090V.onRewardBarClick(view);
                if (view.getId() == C3174i.f13170bf && C2947t.m16469k(C2791h.this.f10177a.f10094a)) {
                    JSONObject jSONObject = new JSONObject();
                    if (C2791h.this.f10177a.f10094a.mo16236K() != null) {
                        try {
                            jSONObject.put("playable_url", C2791h.this.f10177a.f10094a.mo16236K().m10566l());
                        } catch (JSONException e2) {
                            C2528l.m13483c("TTAD.RFReportManager", "onRewardBarClick json error", e2);
                        }
                    }
                    C2703c.m14240b(C2791h.this.f10177a.f10094a, C2791h.this.f10177a.f10100g, "click_playable_download_button_loading", jSONObject);
                }
                C2791h.this.f10177a.f10076H.m14732a(view, f2, f3, f4, f5, sparseArray, i2, i3, i4, new C2787d.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.h.1.1
                    @Override // com.bytedance.sdk.openadsdk.component.reward.p237a.C2787d.a
                    /* renamed from: a */
                    public void mo14736a(String str, JSONObject jSONObject2) {
                        C2791h.this.m14809a(str, jSONObject2);
                    }

                    @Override // com.bytedance.sdk.openadsdk.component.reward.p237a.C2787d.a
                    /* renamed from: a */
                    public void mo14735a(View view2, float f6, float f7, float f8, float f9, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray2, int i5, int i6, int i7) {
                        C2791h.this.m14806a(view2, f6, f7, f8, f9, sparseArray2, i5, i6, i7);
                    }
                });
                C3151e.m18175a(C2791h.this.f10177a.f10094a, 9);
            }
        };
        this.f10178b = new C2857b(c2784a.f10090V, c2784a.f10094a, c2784a.f10100g, c2784a.f10099f ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.h.2
            @Override // com.bytedance.sdk.openadsdk.core.p240b.C2857b, com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c
            /* renamed from: a */
            public void mo13882a(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, boolean z) {
                try {
                    C2791h.this.m14806a(view, f2, f3, f4, f5, sparseArray, this.f10803B, this.f10815z, this.f10802A);
                } catch (Exception e2) {
                    C2528l.m13490e("TTAD.RFReportManager", "onClickReport error :" + e2.getMessage());
                }
                C3151e.m18175a(C2791h.this.f10177a.f10094a, 9);
            }
        };
    }

    /* renamed from: a */
    public void m14813a() {
        JSONObject jSONObject = new JSONObject();
        AbstractC2944q abstractC2944q = this.f10177a.f10094a;
        if ((abstractC2944q instanceof C2945r) && ((C2945r) abstractC2944q).m16458bz()) {
            try {
                jSONObject.put("choose_one_ad_real_show", true);
            } catch (JSONException e2) {
                C2528l.m13483c("TTAD.RFReportManager", "reportShow json error", e2);
            }
        }
        if (this.f10177a.f10117x.get() && C2942o.m16152c(abstractC2944q)) {
            return;
        }
        this.f10177a.f10117x.set(true);
        C2703c.m14226a(abstractC2944q, this.f10177a.f10100g, jSONObject);
        if (this.f10177a.f10090V instanceof InterfaceC3015b) {
            this.f10177a.f10090V.mo13760g();
        }
        C3151e.m18173a(this.f10177a.f10090V.findViewById(R.id.content), abstractC2944q, -1);
    }

    /* renamed from: b */
    public void m14816b() {
        boolean z;
        try {
            JSONObject jSONObject = new JSONObject();
            if (!this.f10177a.f10090V.mo13769p() || this.f10177a.f10078J == null) {
                z = false;
            } else {
                jSONObject.put("dynamic_show_type", this.f10177a.f10078J.m15350i());
                z = true;
            }
            AbstractC2944q abstractC2944q = this.f10177a.f10094a;
            if ((abstractC2944q instanceof C2945r) && ((C2945r) abstractC2944q).m16458bz()) {
                jSONObject.put("choose_one_ad_real_show", true);
            }
            View findViewById = this.f10177a.f10090V.findViewById(R.id.content);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("width", findViewById.getWidth());
                jSONObject2.put("height", findViewById.getHeight());
                jSONObject2.put("alpha", findViewById.getAlpha());
            } catch (Throwable unused) {
            }
            jSONObject.put("root_view", jSONObject2.toString());
            this.f10177a.f10117x.set(true);
            C2703c.m14226a(abstractC2944q, this.f10177a.f10100g, jSONObject);
            if (this.f10177a.f10090V instanceof InterfaceC3015b) {
                this.f10177a.f10090V.mo13760g();
            }
            C3151e.m18173a(this.f10177a.f10090V.findViewById(R.id.content), abstractC2944q, z ? this.f10177a.f10078J.m15350i() : -1);
        } catch (JSONException e2) {
            C2528l.m13483c("TTAD.RFReportManager", "reportShowWhenBindVideoAd error", e2);
        }
    }

    /* renamed from: a */
    public void m14814a(final Map<String, Object> map) {
        this.f10177a.f10117x.set(true);
        final View findViewById = this.f10177a.f10090V.findViewById(R.id.content);
        if (findViewById == null) {
            findViewById = this.f10177a.f10090V.getWindow().getDecorView();
        }
        findViewById.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.h.3
            @Override // java.lang.Runnable
            public void run() {
                Map map2;
                JSONObject jSONObject;
                if (C2791h.this.f10177a.f10118y.getAndSet(true)) {
                    return;
                }
                AbstractC2944q abstractC2944q = C2791h.this.f10177a.f10094a;
                JSONObject jSONObject2 = null;
                try {
                    if (map != null) {
                        jSONObject = new JSONObject(map);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    jSONObject2 = jSONObject;
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("width", findViewById.getWidth());
                    jSONObject3.put("height", findViewById.getHeight());
                    jSONObject3.put("alpha", findViewById.getAlpha());
                    jSONObject2.put("root_view", jSONObject3.toString());
                    if ((abstractC2944q instanceof C2945r) && ((C2945r) abstractC2944q).m16458bz()) {
                        jSONObject2.put("choose_one_ad_real_show", true);
                    }
                } catch (Throwable th) {
                    C2528l.m13483c("TTAD.RFReportManager", "run: ", th);
                }
                C2703c.m14226a(abstractC2944q, C2791h.this.f10177a.f10100g, jSONObject2);
                if (C2791h.this.f10177a.f10090V instanceof InterfaceC3015b) {
                    C2791h.this.f10177a.f10090V.mo13760g();
                }
                C3151e.m18173a(C2791h.this.f10177a.f10090V.findViewById(R.id.content), abstractC2944q, (C2791h.this.f10177a.f10078J == null || (map2 = map) == null || !map2.containsKey("dynamic_show_type")) ? false : true ? C2791h.this.f10177a.f10078J.m15350i() : -1);
            }
        });
    }

    /* renamed from: a */
    public void m14815a(boolean z) {
        if (this.f10177a.f10094a == null) {
            return;
        }
        C3093b m17762e = C3093b.m17751b().m17754a(z ? 7 : 8).m17758c(String.valueOf(this.f10177a.f10094a.mo16300aZ())).m17762e(this.f10177a.f10094a.mo16336bc());
        m17762e.m17756b(this.f10177a.f10085Q.m15016t()).m17764f(this.f10177a.f10085Q.m15017u());
        m17762e.m17766g(this.f10177a.f10094a.mo16303ac()).m17760d(this.f10177a.f10094a.mo16250Y());
        C3095b.m17787a().m17804c(m17762e);
    }

    /* renamed from: c */
    public AbstractC2860e m14818c() {
        this.f10179c.m15479a(this.f10177a.f10090V.findViewById(R.id.content));
        this.f10179c.m15492b(this.f10177a.f10090V.findViewById(520093713));
        if (this.f10177a.f10076H.m14734c() != null) {
            this.f10179c.m15485a(this.f10177a.f10076H.m14734c());
        }
        this.f10177a.f10077I.m14773a(this.f10179c);
        this.f10179c.m15467a(new C2856a.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.h.4
            @Override // com.bytedance.sdk.openadsdk.core.p240b.C2856a.a
            public long getVideoProgress() {
                return C2791h.this.f10177a.f10075G.m14901g();
            }
        });
        C2842e c2842e = this.f10177a.f10088T;
        AbstractC2860e abstractC2860e = this.f10179c;
        c2842e.m15365a(abstractC2860e, abstractC2860e, this.f10178b);
        this.f10177a.f10087S.m14740a(this.f10179c);
        return this.f10179c;
    }

    /* renamed from: d */
    public View.OnClickListener m14820d() {
        return this.f10178b;
    }

    /* renamed from: e */
    public AbstractC2860e m14821e() {
        return this.f10179c;
    }

    /* renamed from: b */
    public void m14817b(boolean z) {
        C2784a c2784a = this.f10177a;
        if (c2784a == null) {
            return;
        }
        if (!z && c2784a.f10117x.get() && this.f10177a.f10111r > 0) {
            C2703c.m14231a(String.valueOf(SystemClock.elapsedRealtime() - this.f10177a.f10111r), this.f10177a.f10094a, this.f10177a.f10090V.f8924a, this.f10177a.f10075G.m14878a());
            this.f10177a.f10111r = 0L;
        } else {
            this.f10177a.f10111r = SystemClock.elapsedRealtime();
        }
        C3151e.m18175a(this.f10177a.f10094a, z ? 4 : 8);
    }

    /* renamed from: f */
    public void m14822f() {
        JSONObject jSONObject = new JSONObject();
        if (C2947t.m16469k(this.f10177a.f10094a)) {
            this.f10177a.f10077I.m14776a(jSONObject);
        }
        int i2 = 1;
        try {
            if (this.f10177a.f10114u.get()) {
                if (!this.f10177a.f10085Q.m14998c()) {
                    i2 = this.f10177a.f10085Q.m15000d() ? 2 : 0;
                }
                jSONObject.put("endcard_content", i2);
            } else {
                jSONObject.put("endCardNotShow", 1);
            }
        } catch (JSONException unused) {
        }
        C2703c.m14240b(this.f10177a.f10094a, this.f10177a.f10090V.f8924a, "click_close", jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14806a(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, int i2, int i3, int i4) {
        if (view == null) {
            return;
        }
        TTBaseVideoActivity tTBaseVideoActivity = this.f10177a.f10090V;
        if (view.getId() == C3174i.f13193e) {
            m14809a("click_play_star_level", null);
        } else if (view.getId() == C3174i.f13192d || view.getId() == C3174i.f13195g) {
            m14809a("click_play_star_nums", null);
        } else if (view.getId() == C3174i.f13191c) {
            m14809a("click_play_source", null);
        } else if (view.getId() == C3174i.f13164b) {
            m14809a("click_play_logo", null);
        } else if (view.getId() == C3174i.f13200l || view.getId() == C3174i.f13154aq || view.getId() == C3174i.f13204p) {
            m14809a("click_start_play_bar", m14812h());
        } else if (view.getId() == 520093705) {
            m14809a("click_start_play", m14812h());
        } else if (view.getId() == C3174i.f13199k) {
            m14809a("click_video", m14812h());
        } else if (view.getId() == 520093707 || view.getId() == C3174i.f13196h) {
            m14809a("fallback_endcard_click", m14812h());
        }
        m14810b(view, f2, f3, f4, f5, sparseArray, i2, i3, i4);
    }

    /* renamed from: b */
    private void m14810b(View view, float f2, float f3, float f4, float f5, SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, int i2, int i3, int i4) {
        if (!m14811g() || this.f10177a.f10094a == null || view == null) {
            return;
        }
        TTBaseVideoActivity tTBaseVideoActivity = this.f10177a.f10090V;
        int id = view.getId();
        if (id == C3174i.f13193e || id == C3174i.f13192d || id == C3174i.f13191c || id == C3174i.f13164b || id == C3174i.f13200l || id == C3174i.f13154aq || id == C3174i.f13204p || id == 520093705 || id == C3174i.f13199k || id == 520093707 || id == C3174i.f13195g) {
            int m18394g = C3165ad.m18394g(C2985o.m16723a());
            C2936i m16071a = new C2936i.a().m16084f(f2).m16082e(f3).m16079d(f4).m16076c(f5).m16074b(System.currentTimeMillis()).m16066a(0L).m16075b(C3165ad.m18371a(this.f10177a.f10088T.m15382k())).m16070a(C3165ad.m18371a((View) null)).m16078c(C3165ad.m18386c(this.f10177a.f10088T.m15382k())).m16081d(C3165ad.m18386c((View) null)).m16080d(i3).m16083e(i4).m16085f(i2).m16067a(sparseArray).m16073b(C2922h.m15900b().m15915a() ? 1 : 2).m16077c(m18394g).m16064a(C3165ad.m18390e(C2985o.m16723a())).m16072b(C3165ad.m18392f(C2985o.m16723a())).m16071a();
            HashMap hashMap = new HashMap();
            hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(this.f10177a.f10075G.m14901g()));
            C2703c.m14230a("click_other", this.f10177a.f10094a, m16071a, this.f10177a.f10100g, true, (Map<String, Object>) hashMap, -1);
        }
    }

    /* renamed from: g */
    private boolean m14811g() {
        return this.f10177a.f10094a != null && this.f10177a.f10094a.mo16234J() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14809a(String str, JSONObject jSONObject) {
        AbstractC2944q abstractC2944q = this.f10177a.f10094a;
        String str2 = this.f10177a.f10100g;
        if (!this.f10177a.f10099f) {
            jSONObject = null;
        }
        C2703c.m14224a(abstractC2944q, str2, str, jSONObject);
    }

    /* renamed from: h */
    private JSONObject m14812h() {
        try {
            long m14910p = this.f10177a.f10075G.m14910p();
            int m14911q = this.f10177a.f10075G.m14911q();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, m14910p);
                jSONObject.put("percent", m14911q);
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: c */
    public void m14819c(boolean z) {
        C2784a c2784a = this.f10177a;
        if (c2784a != null && z && c2784a.f10094a.mo16343bj() && !this.f10177a.f10094a.mo16348bo()) {
            this.f10177a.f10094a.mo16373f(true);
            C2703c.m14218a(this.f10177a.f10094a, this.f10177a.f10100g, this.f10177a.f10094a.mo16344bk());
        }
    }
}
