package com.bytedance.sdk.openadsdk.core.p246g;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.utils.C2524h;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.p246g.p247a.EnumC2899a;
import com.bytedance.sdk.openadsdk.core.p246g.p249b.C2907a;
import com.bytedance.sdk.openadsdk.core.p246g.p249b.C2908b;
import com.bytedance.sdk.openadsdk.core.p246g.p249b.C2909c;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: VideoTrackers.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.d */
/* loaded from: classes2.dex */
public class C2915d {

    /* renamed from: m */
    private final C2898a f11100m;

    /* renamed from: p */
    private long f11103p;

    /* renamed from: q */
    private AbstractC2944q f11104q;

    /* renamed from: r */
    private boolean f11105r;

    /* renamed from: s */
    private boolean f11106s;

    /* renamed from: t */
    private boolean f11107t;

    /* renamed from: u */
    private String f11108u;

    /* renamed from: a */
    public List<C2909c> f11088a = new ArrayList();

    /* renamed from: b */
    public List<C2909c> f11089b = new ArrayList();

    /* renamed from: c */
    public List<C2909c> f11090c = new ArrayList();

    /* renamed from: d */
    public List<C2909c> f11091d = new ArrayList();

    /* renamed from: e */
    public List<C2909c> f11092e = new ArrayList();

    /* renamed from: f */
    public List<C2909c> f11093f = new ArrayList();

    /* renamed from: g */
    public List<C2909c> f11094g = new ArrayList();

    /* renamed from: h */
    public List<C2909c> f11095h = new ArrayList();

    /* renamed from: i */
    public List<C2909c> f11096i = new ArrayList();

    /* renamed from: j */
    public List<C2909c> f11097j = new ArrayList();

    /* renamed from: k */
    public List<C2908b> f11098k = new ArrayList();

    /* renamed from: l */
    public List<C2907a> f11099l = new ArrayList();

    /* renamed from: n */
    private final AtomicBoolean f11101n = new AtomicBoolean(false);

    /* renamed from: o */
    private final AtomicBoolean f11102o = new AtomicBoolean(false);

    public C2915d(C2898a c2898a) {
        this.f11100m = c2898a;
    }

    /* renamed from: a */
    public void m15804a(EnumC2899a enumC2899a) {
        m15794a(-1L, this.f11088a, enumC2899a);
    }

    /* renamed from: a */
    public void m15802a(long j2) {
        if (this.f11101n.compareAndSet(false, true)) {
            m15795a(j2, this.f11089b, null, new C2909c.b("show_impression", this.f11104q));
        }
    }

    /* renamed from: b */
    public void m15812b(long j2) {
        m15794a(j2, this.f11090c, (EnumC2899a) null);
    }

    /* renamed from: c */
    public void m15814c(long j2) {
        m15794a(j2, this.f11091d, (EnumC2899a) null);
    }

    /* renamed from: d */
    public void m15816d(long j2) {
        m15795a(j2, this.f11092e, null, new C2909c.b("video_progress", this.f11104q, 1.0f));
    }

    /* renamed from: e */
    public void m15818e(long j2) {
        if (this.f11102o.compareAndSet(false, true)) {
            m15794a(j2, this.f11093f, (EnumC2899a) null);
        }
    }

    /* renamed from: f */
    public void m15820f(long j2) {
        m15794a(j2, this.f11094g, (EnumC2899a) null);
    }

    /* renamed from: g */
    public void m15822g(long j2) {
        m15795a(j2, this.f11095h, null, new C2909c.b(CampaignEx.JSON_NATIVE_VIDEO_CLICK, this.f11104q));
    }

    /* renamed from: h */
    public void m15824h(long j2) {
        m15794a(j2, this.f11096i, (EnumC2899a) null);
    }

    /* renamed from: i */
    public void m15826i(long j2) {
        m15794a(j2, this.f11097j, (EnumC2899a) null);
    }

    /* renamed from: a */
    public void m15803a(long j2, long j3, C2917f c2917f) {
        if (System.currentTimeMillis() - this.f11103p >= 1000 && j2 >= 0 && j3 > 0) {
            this.f11103p = System.currentTimeMillis();
            float f2 = j2 / j3;
            List<C2909c> m15800a = m15800a(j2, f2);
            if (f2 >= 0.25f && !this.f11105r) {
                m15798b("firstQuartile");
                this.f11105r = true;
                if (c2917f != null) {
                    m15796a(c2917f, 6);
                }
                f2 = 0.25f;
            } else if (f2 >= 0.5f && !this.f11106s) {
                m15798b(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
                this.f11106s = true;
                if (c2917f != null) {
                    m15796a(c2917f, 7);
                }
                f2 = 0.5f;
            } else if (f2 >= 0.75f && !this.f11107t) {
                m15798b("thirdQuartile");
                this.f11107t = true;
                if (c2917f != null) {
                    m15796a(c2917f, 8);
                }
                f2 = 0.75f;
            }
            if (f2 < 0.03f) {
                f2 = 0.0f;
            }
            m15795a(j2, m15800a, null, new C2909c.b("video_progress", this.f11104q, f2));
        }
    }

    /* renamed from: a */
    private void m15796a(final C2917f c2917f, final int i2) {
        C2524h.m13460b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.d.1
            @Override // java.lang.Runnable
            public void run() {
                C2917f c2917f2 = c2917f;
                if (c2917f2 != null) {
                    c2917f2.m15859a(i2);
                }
            }
        });
    }

    /* renamed from: b */
    private void m15798b(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, str);
            C2703c.m14240b(this.f11104q, this.f11108u, "vast_play_track", jSONObject);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m15795a(long j2, List<C2909c> list, EnumC2899a enumC2899a, C2909c.b bVar) {
        C2898a c2898a = this.f11100m;
        C2909c.m15756a(list, enumC2899a, j2, c2898a != null ? c2898a.m15699g() : null, bVar);
    }

    /* renamed from: a */
    private void m15794a(long j2, List<C2909c> list, EnumC2899a enumC2899a) {
        m15795a(j2, list, enumC2899a, null);
    }

    /* renamed from: a */
    public List<C2909c> m15800a(long j2, float f2) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.f11098k.size(); i2++) {
            C2908b c2908b = this.f11098k.get(i2);
            if (c2908b.m15747a(f2)) {
                arrayList.add(c2908b);
            }
        }
        for (int i3 = 0; i3 < this.f11099l.size(); i3++) {
            C2907a c2907a = this.f11099l.get(i3);
            if (c2907a.m15744a(j2)) {
                arrayList.add(c2907a);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m15810a(List<C2909c> list) {
        this.f11089b.addAll(list);
    }

    /* renamed from: b */
    public void m15813b(List<C2909c> list) {
        this.f11090c.addAll(list);
    }

    /* renamed from: c */
    public void m15815c(List<C2909c> list) {
        this.f11091d.addAll(list);
    }

    /* renamed from: d */
    public void m15817d(List<C2909c> list) {
        this.f11092e.addAll(list);
    }

    /* renamed from: e */
    public void m15819e(List<C2909c> list) {
        this.f11093f.addAll(list);
    }

    /* renamed from: f */
    public void m15821f(List<C2909c> list) {
        this.f11094g.addAll(list);
    }

    /* renamed from: g */
    public void m15823g(List<C2909c> list) {
        this.f11095h.addAll(list);
    }

    /* renamed from: h */
    public void m15825h(List<C2908b> list) {
        this.f11098k.addAll(list);
        Collections.sort(this.f11098k);
    }

    /* renamed from: i */
    public void m15827i(List<C2907a> list) {
        this.f11099l.addAll(list);
        Collections.sort(this.f11099l);
    }

    /* renamed from: j */
    public void m15828j(List<C2909c> list) {
        this.f11088a.addAll(list);
    }

    /* renamed from: k */
    public void m15829k(List<C2909c> list) {
        this.f11096i.addAll(list);
    }

    /* renamed from: l */
    public void m15830l(List<C2909c> list) {
        this.f11097j.addAll(list);
    }

    /* renamed from: a */
    public JSONObject m15801a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorTrackers", C2909c.m15754a(this.f11088a));
        jSONObject.put("impressionTrackers", C2909c.m15754a(this.f11089b));
        jSONObject.put("pauseTrackers", C2909c.m15754a(this.f11090c));
        jSONObject.put("resumeTrackers", C2909c.m15754a(this.f11091d));
        jSONObject.put("completeTrackers", C2909c.m15754a(this.f11092e));
        jSONObject.put("closeTrackers", C2909c.m15754a(this.f11093f));
        jSONObject.put("skipTrackers", C2909c.m15754a(this.f11094g));
        jSONObject.put("clickTrackers", C2909c.m15754a(this.f11095h));
        jSONObject.put("muteTrackers", C2909c.m15754a(this.f11096i));
        jSONObject.put("unMuteTrackers", C2909c.m15754a(this.f11097j));
        jSONObject.put("fractionalTrackers", m15797b());
        jSONObject.put("absoluteTrackers", m15799c());
        return jSONObject;
    }

    /* renamed from: b */
    private JSONArray m15797b() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator<C2908b> it = this.f11098k.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m15748b());
        }
        return jSONArray;
    }

    /* renamed from: c */
    private JSONArray m15799c() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator<C2907a> it = this.f11099l.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m15743a());
        }
        return jSONArray;
    }

    /* renamed from: a */
    public void m15811a(JSONObject jSONObject) {
        m15828j(C2909c.m15752a(jSONObject.optJSONArray("errorTrackers")));
        m15810a(C2909c.m15752a(jSONObject.optJSONArray("impressionTrackers")));
        m15813b(C2909c.m15753a(jSONObject.optJSONArray("pauseTrackers"), true));
        m15815c(C2909c.m15753a(jSONObject.optJSONArray("resumeTrackers"), true));
        m15817d(C2909c.m15752a(jSONObject.optJSONArray("completeTrackers")));
        m15819e(C2909c.m15752a(jSONObject.optJSONArray("closeTrackers")));
        m15821f(C2909c.m15752a(jSONObject.optJSONArray("skipTrackers")));
        m15823g(C2909c.m15752a(jSONObject.optJSONArray("clickTrackers")));
        m15829k(C2909c.m15753a(jSONObject.optJSONArray("muteTrackers"), true));
        m15830l(C2909c.m15753a(jSONObject.optJSONArray("unMuteTrackers"), true));
        m15825h(C2909c.m15759b(jSONObject.optJSONArray("fractionalTrackers")));
        m15827i(C2909c.m15763c(jSONObject.optJSONArray("absoluteTrackers")));
    }

    /* renamed from: a */
    public void m15806a(AbstractC2944q abstractC2944q) {
        this.f11104q = abstractC2944q;
    }

    /* renamed from: a */
    public void m15807a(String str) {
        this.f11108u = str;
    }

    /* renamed from: a */
    public void m15809a(String str, long j2) {
        if (TextUtils.isEmpty(str) || j2 < 0) {
            return;
        }
        m15827i(Collections.singletonList(new C2907a.a(str, j2).m15745a()));
    }

    /* renamed from: a */
    public void m15808a(String str, float f2) {
        if (TextUtils.isEmpty(str) || f2 < 0.0f) {
            return;
        }
        m15825h(Collections.singletonList(new C2908b.a(str, f2).m15750a()));
    }

    /* renamed from: a */
    public void m15805a(C2915d c2915d) {
        m15828j(c2915d.f11088a);
        m15810a(c2915d.f11089b);
        m15813b(c2915d.f11090c);
        m15815c(c2915d.f11091d);
        m15817d(c2915d.f11092e);
        m15819e(c2915d.f11093f);
        m15821f(c2915d.f11094g);
        m15823g(c2915d.f11095h);
        m15829k(c2915d.f11096i);
        m15830l(c2915d.f11097j);
        m15825h(c2915d.f11098k);
        m15827i(c2915d.f11099l);
    }
}
