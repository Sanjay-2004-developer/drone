package com.bytedance.sdk.openadsdk.core.g;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.core.g.b.a;
import com.bytedance.sdk.openadsdk.core.g.b.b;
import com.bytedance.sdk.openadsdk.core.g.b.c;
import com.bytedance.sdk.openadsdk.core.model.q;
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
/* loaded from: classes2.dex */
public class d {

    /* renamed from: m, reason: collision with root package name */
    private final a f6146m;

    /* renamed from: p, reason: collision with root package name */
    private long f6149p;

    /* renamed from: q, reason: collision with root package name */
    private q f6150q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f6151r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f6152s;
    private boolean t;
    private String u;

    /* renamed from: a, reason: collision with root package name */
    public List<com.bytedance.sdk.openadsdk.core.g.b.c> f6134a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public List<com.bytedance.sdk.openadsdk.core.g.b.c> f6135b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public List<com.bytedance.sdk.openadsdk.core.g.b.c> f6136c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public List<com.bytedance.sdk.openadsdk.core.g.b.c> f6137d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public List<com.bytedance.sdk.openadsdk.core.g.b.c> f6138e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public List<com.bytedance.sdk.openadsdk.core.g.b.c> f6139f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public List<com.bytedance.sdk.openadsdk.core.g.b.c> f6140g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public List<com.bytedance.sdk.openadsdk.core.g.b.c> f6141h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public List<com.bytedance.sdk.openadsdk.core.g.b.c> f6142i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    public List<com.bytedance.sdk.openadsdk.core.g.b.c> f6143j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public List<com.bytedance.sdk.openadsdk.core.g.b.b> f6144k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    public List<com.bytedance.sdk.openadsdk.core.g.b.a> f6145l = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    private final AtomicBoolean f6147n = new AtomicBoolean(false);

    /* renamed from: o, reason: collision with root package name */
    private final AtomicBoolean f6148o = new AtomicBoolean(false);

    public d(a aVar) {
        this.f6146m = aVar;
    }

    public void a(com.bytedance.sdk.openadsdk.core.g.a.a aVar) {
        a(-1L, this.f6134a, aVar);
    }

    public void a(long j2) {
        if (this.f6147n.compareAndSet(false, true)) {
            a(j2, this.f6135b, null, new c.b("show_impression", this.f6150q));
        }
    }

    public void b(long j2) {
        a(j2, this.f6136c, (com.bytedance.sdk.openadsdk.core.g.a.a) null);
    }

    public void c(long j2) {
        a(j2, this.f6137d, (com.bytedance.sdk.openadsdk.core.g.a.a) null);
    }

    public void d(long j2) {
        a(j2, this.f6138e, null, new c.b("video_progress", this.f6150q, 1.0f));
    }

    public void e(long j2) {
        if (this.f6148o.compareAndSet(false, true)) {
            a(j2, this.f6139f, (com.bytedance.sdk.openadsdk.core.g.a.a) null);
        }
    }

    public void f(long j2) {
        a(j2, this.f6140g, (com.bytedance.sdk.openadsdk.core.g.a.a) null);
    }

    public void g(long j2) {
        a(j2, this.f6141h, null, new c.b(CampaignEx.JSON_NATIVE_VIDEO_CLICK, this.f6150q));
    }

    public void h(long j2) {
        a(j2, this.f6142i, (com.bytedance.sdk.openadsdk.core.g.a.a) null);
    }

    public void i(long j2) {
        a(j2, this.f6143j, (com.bytedance.sdk.openadsdk.core.g.a.a) null);
    }

    public void a(long j2, long j3, f fVar) {
        if (System.currentTimeMillis() - this.f6149p >= 1000 && j2 >= 0 && j3 > 0) {
            this.f6149p = System.currentTimeMillis();
            float f2 = j2 / j3;
            List<com.bytedance.sdk.openadsdk.core.g.b.c> a2 = a(j2, f2);
            if (f2 >= 0.25f && !this.f6151r) {
                b("firstQuartile");
                this.f6151r = true;
                if (fVar != null) {
                    a(fVar, 6);
                }
                f2 = 0.25f;
            } else if (f2 >= 0.5f && !this.f6152s) {
                b(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
                this.f6152s = true;
                if (fVar != null) {
                    a(fVar, 7);
                }
                f2 = 0.5f;
            } else if (f2 >= 0.75f && !this.t) {
                b("thirdQuartile");
                this.t = true;
                if (fVar != null) {
                    a(fVar, 8);
                }
                f2 = 0.75f;
            }
            if (f2 < 0.03f) {
                f2 = 0.0f;
            }
            a(j2, a2, null, new c.b("video_progress", this.f6150q, f2));
        }
    }

    private void a(final f fVar, final int i2) {
        com.bytedance.sdk.component.utils.h.b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.g.d.1
            @Override // java.lang.Runnable
            public void run() {
                f fVar2 = fVar;
                if (fVar2 != null) {
                    fVar2.a(i2);
                }
            }
        });
    }

    private void b(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, str);
            com.bytedance.sdk.openadsdk.b.c.b(this.f6150q, this.u, "vast_play_track", jSONObject);
        } catch (Throwable unused) {
        }
    }

    private void a(long j2, List<com.bytedance.sdk.openadsdk.core.g.b.c> list, com.bytedance.sdk.openadsdk.core.g.a.a aVar, c.b bVar) {
        a aVar2 = this.f6146m;
        com.bytedance.sdk.openadsdk.core.g.b.c.a(list, aVar, j2, aVar2 != null ? aVar2.g() : null, bVar);
    }

    private void a(long j2, List<com.bytedance.sdk.openadsdk.core.g.b.c> list, com.bytedance.sdk.openadsdk.core.g.a.a aVar) {
        a(j2, list, aVar, null);
    }

    public List<com.bytedance.sdk.openadsdk.core.g.b.c> a(long j2, float f2) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.f6144k.size(); i2++) {
            com.bytedance.sdk.openadsdk.core.g.b.b bVar = this.f6144k.get(i2);
            if (bVar.a(f2)) {
                arrayList.add(bVar);
            }
        }
        for (int i3 = 0; i3 < this.f6145l.size(); i3++) {
            com.bytedance.sdk.openadsdk.core.g.b.a aVar = this.f6145l.get(i3);
            if (aVar.a(j2)) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public void a(List<com.bytedance.sdk.openadsdk.core.g.b.c> list) {
        this.f6135b.addAll(list);
    }

    public void b(List<com.bytedance.sdk.openadsdk.core.g.b.c> list) {
        this.f6136c.addAll(list);
    }

    public void c(List<com.bytedance.sdk.openadsdk.core.g.b.c> list) {
        this.f6137d.addAll(list);
    }

    public void d(List<com.bytedance.sdk.openadsdk.core.g.b.c> list) {
        this.f6138e.addAll(list);
    }

    public void e(List<com.bytedance.sdk.openadsdk.core.g.b.c> list) {
        this.f6139f.addAll(list);
    }

    public void f(List<com.bytedance.sdk.openadsdk.core.g.b.c> list) {
        this.f6140g.addAll(list);
    }

    public void g(List<com.bytedance.sdk.openadsdk.core.g.b.c> list) {
        this.f6141h.addAll(list);
    }

    public void h(List<com.bytedance.sdk.openadsdk.core.g.b.b> list) {
        this.f6144k.addAll(list);
        Collections.sort(this.f6144k);
    }

    public void i(List<com.bytedance.sdk.openadsdk.core.g.b.a> list) {
        this.f6145l.addAll(list);
        Collections.sort(this.f6145l);
    }

    public void j(List<com.bytedance.sdk.openadsdk.core.g.b.c> list) {
        this.f6134a.addAll(list);
    }

    public void k(List<com.bytedance.sdk.openadsdk.core.g.b.c> list) {
        this.f6142i.addAll(list);
    }

    public void l(List<com.bytedance.sdk.openadsdk.core.g.b.c> list) {
        this.f6143j.addAll(list);
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorTrackers", com.bytedance.sdk.openadsdk.core.g.b.c.a(this.f6134a));
        jSONObject.put("impressionTrackers", com.bytedance.sdk.openadsdk.core.g.b.c.a(this.f6135b));
        jSONObject.put("pauseTrackers", com.bytedance.sdk.openadsdk.core.g.b.c.a(this.f6136c));
        jSONObject.put("resumeTrackers", com.bytedance.sdk.openadsdk.core.g.b.c.a(this.f6137d));
        jSONObject.put("completeTrackers", com.bytedance.sdk.openadsdk.core.g.b.c.a(this.f6138e));
        jSONObject.put("closeTrackers", com.bytedance.sdk.openadsdk.core.g.b.c.a(this.f6139f));
        jSONObject.put("skipTrackers", com.bytedance.sdk.openadsdk.core.g.b.c.a(this.f6140g));
        jSONObject.put("clickTrackers", com.bytedance.sdk.openadsdk.core.g.b.c.a(this.f6141h));
        jSONObject.put("muteTrackers", com.bytedance.sdk.openadsdk.core.g.b.c.a(this.f6142i));
        jSONObject.put("unMuteTrackers", com.bytedance.sdk.openadsdk.core.g.b.c.a(this.f6143j));
        jSONObject.put("fractionalTrackers", b());
        jSONObject.put("absoluteTrackers", c());
        return jSONObject;
    }

    private JSONArray b() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator<com.bytedance.sdk.openadsdk.core.g.b.b> it = this.f6144k.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().b());
        }
        return jSONArray;
    }

    private JSONArray c() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator<com.bytedance.sdk.openadsdk.core.g.b.a> it = this.f6145l.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().a());
        }
        return jSONArray;
    }

    public void a(JSONObject jSONObject) {
        j(com.bytedance.sdk.openadsdk.core.g.b.c.a(jSONObject.optJSONArray("errorTrackers")));
        a(com.bytedance.sdk.openadsdk.core.g.b.c.a(jSONObject.optJSONArray("impressionTrackers")));
        b(com.bytedance.sdk.openadsdk.core.g.b.c.a(jSONObject.optJSONArray("pauseTrackers"), true));
        c(com.bytedance.sdk.openadsdk.core.g.b.c.a(jSONObject.optJSONArray("resumeTrackers"), true));
        d(com.bytedance.sdk.openadsdk.core.g.b.c.a(jSONObject.optJSONArray("completeTrackers")));
        e(com.bytedance.sdk.openadsdk.core.g.b.c.a(jSONObject.optJSONArray("closeTrackers")));
        f(com.bytedance.sdk.openadsdk.core.g.b.c.a(jSONObject.optJSONArray("skipTrackers")));
        g(com.bytedance.sdk.openadsdk.core.g.b.c.a(jSONObject.optJSONArray("clickTrackers")));
        k(com.bytedance.sdk.openadsdk.core.g.b.c.a(jSONObject.optJSONArray("muteTrackers"), true));
        l(com.bytedance.sdk.openadsdk.core.g.b.c.a(jSONObject.optJSONArray("unMuteTrackers"), true));
        h(com.bytedance.sdk.openadsdk.core.g.b.c.b(jSONObject.optJSONArray("fractionalTrackers")));
        i(com.bytedance.sdk.openadsdk.core.g.b.c.c(jSONObject.optJSONArray("absoluteTrackers")));
    }

    public void a(q qVar) {
        this.f6150q = qVar;
    }

    public void a(String str) {
        this.u = str;
    }

    public void a(String str, long j2) {
        if (TextUtils.isEmpty(str) || j2 < 0) {
            return;
        }
        i(Collections.singletonList(new a.C0140a(str, j2).a()));
    }

    public void a(String str, float f2) {
        if (TextUtils.isEmpty(str) || f2 < 0.0f) {
            return;
        }
        h(Collections.singletonList(new b.a(str, f2).a()));
    }

    public void a(d dVar) {
        j(dVar.f6134a);
        a(dVar.f6135b);
        b(dVar.f6136c);
        c(dVar.f6137d);
        d(dVar.f6138e);
        e(dVar.f6139f);
        f(dVar.f6140g);
        g(dVar.f6141h);
        k(dVar.f6142i);
        l(dVar.f6143j);
        h(dVar.f6144k);
        i(dVar.f6145l);
    }
}
