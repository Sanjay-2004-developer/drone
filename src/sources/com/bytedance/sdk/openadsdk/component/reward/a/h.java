package com.bytedance.sdk.openadsdk.component.reward.a;

import android.R;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.component.reward.a.d;
import com.bytedance.sdk.openadsdk.core.b.a;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.model.i;
import com.bytedance.sdk.openadsdk.core.model.o;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.r;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RewardFullReportManager.java */
/* loaded from: classes2.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private final a f5288a;

    /* renamed from: b, reason: collision with root package name */
    private final View.OnClickListener f5289b;

    /* renamed from: c, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.core.b.e f5290c;

    public h(a aVar) {
        this.f5288a = aVar;
        this.f5290c = new com.bytedance.sdk.openadsdk.core.b.e(aVar.V, aVar.f5216a, aVar.f5222g, aVar.f5221f ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.h.1
            @Override // com.bytedance.sdk.openadsdk.core.b.e
            public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, int i2, int i3, int i4, boolean z) {
                com.bytedance.sdk.component.utils.l.b("TTAD.RFReportManager", "onRewardBarClick , x = " + f2);
                if (h.this.f5288a.f5216a.at() && view != null) {
                    Object tag = view.getTag(570425345);
                    if (tag instanceof String) {
                        a((String) tag);
                    }
                }
                HashMap hashMap = new HashMap();
                hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(h.this.f5288a.G.g()));
                if (!h.this.f5288a.u.get()) {
                    if (t.k(h.this.f5288a.f5216a)) {
                        hashMap.put("click_scence", 3);
                    } else {
                        hashMap.put("click_scence", 1);
                    }
                } else {
                    hashMap.put("click_scence", 2);
                }
                a(hashMap);
                h.this.f5288a.V.onRewardBarClick(view);
                if (view.getId() == com.bytedance.sdk.openadsdk.utils.i.bf && t.k(h.this.f5288a.f5216a)) {
                    JSONObject jSONObject = new JSONObject();
                    if (h.this.f5288a.f5216a.K() != null) {
                        try {
                            jSONObject.put("playable_url", h.this.f5288a.f5216a.K().l());
                        } catch (JSONException e2) {
                            com.bytedance.sdk.component.utils.l.c("TTAD.RFReportManager", "onRewardBarClick json error", e2);
                        }
                    }
                    com.bytedance.sdk.openadsdk.b.c.b(h.this.f5288a.f5216a, h.this.f5288a.f5222g, "click_playable_download_button_loading", jSONObject);
                }
                h.this.f5288a.H.a(view, f2, f3, f4, f5, sparseArray, i2, i3, i4, new d.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.h.1.1
                    @Override // com.bytedance.sdk.openadsdk.component.reward.a.d.a
                    public void a(String str, JSONObject jSONObject2) {
                        h.this.a(str, jSONObject2);
                    }

                    @Override // com.bytedance.sdk.openadsdk.component.reward.a.d.a
                    public void a(View view2, float f6, float f7, float f8, float f9, SparseArray<c.a> sparseArray2, int i5, int i6, int i7) {
                        h.this.a(view2, f6, f7, f8, f9, sparseArray2, i5, i6, i7);
                    }
                });
                com.bytedance.sdk.openadsdk.n.a.e.a(h.this.f5288a.f5216a, 9);
            }
        };
        this.f5289b = new com.bytedance.sdk.openadsdk.core.b.b(aVar.V, aVar.f5216a, aVar.f5222g, aVar.f5221f ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.h.2
            @Override // com.bytedance.sdk.openadsdk.core.b.b, com.bytedance.sdk.openadsdk.core.b.c
            public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean z) {
                try {
                    h.this.a(view, f2, f3, f4, f5, sparseArray, this.B, this.z, this.A);
                } catch (Exception e2) {
                    com.bytedance.sdk.component.utils.l.e("TTAD.RFReportManager", "onClickReport error :" + e2.getMessage());
                }
                com.bytedance.sdk.openadsdk.n.a.e.a(h.this.f5288a.f5216a, 9);
            }
        };
    }

    public void a() {
        JSONObject jSONObject = new JSONObject();
        q qVar = this.f5288a.f5216a;
        if ((qVar instanceof r) && ((r) qVar).bz()) {
            try {
                jSONObject.put("choose_one_ad_real_show", true);
            } catch (JSONException e2) {
                com.bytedance.sdk.component.utils.l.c("TTAD.RFReportManager", "reportShow json error", e2);
            }
        }
        if (this.f5288a.x.get() && o.c(qVar)) {
            return;
        }
        this.f5288a.x.set(true);
        com.bytedance.sdk.openadsdk.b.c.a(qVar, this.f5288a.f5222g, jSONObject);
        if (this.f5288a.V instanceof com.bytedance.sdk.openadsdk.core.video.c.b) {
            this.f5288a.V.g();
        }
        com.bytedance.sdk.openadsdk.n.a.e.a(this.f5288a.V.findViewById(R.id.content), qVar, -1);
    }

    public void b() {
        boolean z;
        try {
            JSONObject jSONObject = new JSONObject();
            if (!this.f5288a.V.p() || this.f5288a.J == null) {
                z = false;
            } else {
                jSONObject.put("dynamic_show_type", this.f5288a.J.i());
                z = true;
            }
            q qVar = this.f5288a.f5216a;
            if ((qVar instanceof r) && ((r) qVar).bz()) {
                jSONObject.put("choose_one_ad_real_show", true);
            }
            View findViewById = this.f5288a.V.findViewById(R.id.content);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("width", findViewById.getWidth());
                jSONObject2.put("height", findViewById.getHeight());
                jSONObject2.put("alpha", findViewById.getAlpha());
            } catch (Throwable unused) {
            }
            jSONObject.put("root_view", jSONObject2.toString());
            this.f5288a.x.set(true);
            com.bytedance.sdk.openadsdk.b.c.a(qVar, this.f5288a.f5222g, jSONObject);
            if (this.f5288a.V instanceof com.bytedance.sdk.openadsdk.core.video.c.b) {
                this.f5288a.V.g();
            }
            com.bytedance.sdk.openadsdk.n.a.e.a(this.f5288a.V.findViewById(R.id.content), qVar, z ? this.f5288a.J.i() : -1);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.l.c("TTAD.RFReportManager", "reportShowWhenBindVideoAd error", e2);
        }
    }

    public void a(final Map<String, Object> map) {
        this.f5288a.x.set(true);
        final View findViewById = this.f5288a.V.findViewById(R.id.content);
        if (findViewById == null) {
            findViewById = this.f5288a.V.getWindow().getDecorView();
        }
        findViewById.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.h.3
            @Override // java.lang.Runnable
            public void run() {
                Map map2;
                JSONObject jSONObject;
                if (h.this.f5288a.y.getAndSet(true)) {
                    return;
                }
                q qVar = h.this.f5288a.f5216a;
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
                    if ((qVar instanceof r) && ((r) qVar).bz()) {
                        jSONObject2.put("choose_one_ad_real_show", true);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.l.c("TTAD.RFReportManager", "run: ", th);
                }
                com.bytedance.sdk.openadsdk.b.c.a(qVar, h.this.f5288a.f5222g, jSONObject2);
                if (h.this.f5288a.V instanceof com.bytedance.sdk.openadsdk.core.video.c.b) {
                    h.this.f5288a.V.g();
                }
                com.bytedance.sdk.openadsdk.n.a.e.a(h.this.f5288a.V.findViewById(R.id.content), qVar, (h.this.f5288a.J == null || (map2 = map) == null || !map2.containsKey("dynamic_show_type")) ? false : true ? h.this.f5288a.J.i() : -1);
            }
        });
    }

    public void a(boolean z) {
        if (this.f5288a.f5216a == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.j.a.b e2 = com.bytedance.sdk.openadsdk.j.a.b.b().a(z ? 7 : 8).c(String.valueOf(this.f5288a.f5216a.aZ())).e(this.f5288a.f5216a.bc());
        e2.b(this.f5288a.Q.t()).f(this.f5288a.Q.u());
        e2.g(this.f5288a.f5216a.ac()).d(this.f5288a.f5216a.Y());
        com.bytedance.sdk.openadsdk.j.b.a().c(e2);
    }

    public com.bytedance.sdk.openadsdk.core.b.e c() {
        this.f5290c.a(this.f5288a.V.findViewById(R.id.content));
        this.f5290c.b(this.f5288a.V.findViewById(520093713));
        if (this.f5288a.H.c() != null) {
            this.f5290c.a(this.f5288a.H.c());
        }
        this.f5288a.I.a(this.f5290c);
        this.f5290c.a(new a.InterfaceC0137a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.h.4
            @Override // com.bytedance.sdk.openadsdk.core.b.a.InterfaceC0137a
            public long getVideoProgress() {
                return h.this.f5288a.G.g();
            }
        });
        com.bytedance.sdk.openadsdk.component.reward.view.e eVar = this.f5288a.T;
        com.bytedance.sdk.openadsdk.core.b.e eVar2 = this.f5290c;
        eVar.a(eVar2, eVar2, this.f5289b);
        this.f5288a.S.a(this.f5290c);
        return this.f5290c;
    }

    public View.OnClickListener d() {
        return this.f5289b;
    }

    public com.bytedance.sdk.openadsdk.core.b.e e() {
        return this.f5290c;
    }

    public void b(boolean z) {
        a aVar = this.f5288a;
        if (aVar == null) {
            return;
        }
        if (!z && aVar.x.get() && this.f5288a.f5233r > 0) {
            com.bytedance.sdk.openadsdk.b.c.a(String.valueOf(SystemClock.elapsedRealtime() - this.f5288a.f5233r), this.f5288a.f5216a, this.f5288a.V.f4195a, this.f5288a.G.a());
            this.f5288a.f5233r = 0L;
        } else {
            this.f5288a.f5233r = SystemClock.elapsedRealtime();
        }
        com.bytedance.sdk.openadsdk.n.a.e.a(this.f5288a.f5216a, z ? 4 : 8);
    }

    public void f() {
        JSONObject jSONObject = new JSONObject();
        if (t.k(this.f5288a.f5216a)) {
            this.f5288a.I.a(jSONObject);
        }
        int i2 = 1;
        try {
            if (this.f5288a.u.get()) {
                if (!this.f5288a.Q.c()) {
                    i2 = this.f5288a.Q.d() ? 2 : 0;
                }
                jSONObject.put("endcard_content", i2);
            } else {
                jSONObject.put("endCardNotShow", 1);
            }
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.b.c.b(this.f5288a.f5216a, this.f5288a.V.f4195a, "click_close", jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, int i2, int i3, int i4) {
        if (view == null) {
            return;
        }
        TTBaseVideoActivity tTBaseVideoActivity = this.f5288a.V;
        if (view.getId() == com.bytedance.sdk.openadsdk.utils.i.f7721e) {
            a("click_play_star_level", null);
        } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.i.f7720d || view.getId() == com.bytedance.sdk.openadsdk.utils.i.f7723g) {
            a("click_play_star_nums", null);
        } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.i.f7719c) {
            a("click_play_source", null);
        } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.i.f7718b) {
            a("click_play_logo", null);
        } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.i.f7728l || view.getId() == com.bytedance.sdk.openadsdk.utils.i.aq || view.getId() == com.bytedance.sdk.openadsdk.utils.i.f7732p) {
            a("click_start_play_bar", h());
        } else if (view.getId() == 520093705) {
            a("click_start_play", h());
        } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.i.f7727k) {
            a("click_video", h());
        } else if (view.getId() == 520093707 || view.getId() == com.bytedance.sdk.openadsdk.utils.i.f7724h) {
            a("fallback_endcard_click", h());
        }
        b(view, f2, f3, f4, f5, sparseArray, i2, i3, i4);
    }

    private void b(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, int i2, int i3, int i4) {
        if (!g() || this.f5288a.f5216a == null || view == null) {
            return;
        }
        TTBaseVideoActivity tTBaseVideoActivity = this.f5288a.V;
        int id = view.getId();
        if (id == com.bytedance.sdk.openadsdk.utils.i.f7721e || id == com.bytedance.sdk.openadsdk.utils.i.f7720d || id == com.bytedance.sdk.openadsdk.utils.i.f7719c || id == com.bytedance.sdk.openadsdk.utils.i.f7718b || id == com.bytedance.sdk.openadsdk.utils.i.f7728l || id == com.bytedance.sdk.openadsdk.utils.i.aq || id == com.bytedance.sdk.openadsdk.utils.i.f7732p || id == 520093705 || id == com.bytedance.sdk.openadsdk.utils.i.f7727k || id == 520093707 || id == com.bytedance.sdk.openadsdk.utils.i.f7723g) {
            int g2 = ad.g(com.bytedance.sdk.openadsdk.core.o.a());
            com.bytedance.sdk.openadsdk.core.model.i a2 = new i.a().f(f2).e(f3).d(f4).c(f5).b(System.currentTimeMillis()).a(0L).b(ad.a(this.f5288a.T.k())).a(ad.a((View) null)).c(ad.c(this.f5288a.T.k())).d(ad.c((View) null)).d(i3).e(i4).f(i2).a(sparseArray).b(com.bytedance.sdk.openadsdk.core.h.b().a() ? 1 : 2).c(g2).a(ad.e(com.bytedance.sdk.openadsdk.core.o.a())).b(ad.f(com.bytedance.sdk.openadsdk.core.o.a())).a();
            HashMap hashMap = new HashMap();
            hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(this.f5288a.G.g()));
            com.bytedance.sdk.openadsdk.b.c.a("click_other", this.f5288a.f5216a, a2, this.f5288a.f5222g, true, (Map<String, Object>) hashMap, -1);
        }
    }

    private boolean g() {
        return this.f5288a.f5216a != null && this.f5288a.f5216a.J() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, JSONObject jSONObject) {
        q qVar = this.f5288a.f5216a;
        String str2 = this.f5288a.f5222g;
        if (!this.f5288a.f5221f) {
            jSONObject = null;
        }
        com.bytedance.sdk.openadsdk.b.c.a(qVar, str2, str, jSONObject);
    }

    private JSONObject h() {
        try {
            long p2 = this.f5288a.G.p();
            int q2 = this.f5288a.G.q();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, p2);
                jSONObject.put("percent", q2);
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public void c(boolean z) {
        a aVar = this.f5288a;
        if (aVar != null && z && aVar.f5216a.bj() && !this.f5288a.f5216a.bo()) {
            this.f5288a.f5216a.f(true);
            com.bytedance.sdk.openadsdk.b.c.a(this.f5288a.f5216a, this.f5288a.f5222g, this.f5288a.f5216a.bk());
        }
    }
}
