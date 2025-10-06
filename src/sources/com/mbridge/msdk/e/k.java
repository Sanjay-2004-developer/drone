package com.mbridge.msdk.e;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.e.w;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: Global.java */
/* loaded from: classes3.dex */
class k {

    /* renamed from: a, reason: collision with root package name */
    private static x f13182a = null;

    /* renamed from: o, reason: collision with root package name */
    private static String f13183o = "";

    /* renamed from: b, reason: collision with root package name */
    private final String f13184b;

    /* renamed from: c, reason: collision with root package name */
    private final m f13185c;

    /* renamed from: d, reason: collision with root package name */
    private Context f13186d;

    /* renamed from: e, reason: collision with root package name */
    private w f13187e;

    /* renamed from: f, reason: collision with root package name */
    private JSONObject f13188f;

    /* renamed from: g, reason: collision with root package name */
    private List<String> f13189g;

    /* renamed from: h, reason: collision with root package name */
    private List<String> f13190h;

    /* renamed from: i, reason: collision with root package name */
    private volatile c f13191i;

    /* renamed from: j, reason: collision with root package name */
    private volatile l f13192j;

    /* renamed from: k, reason: collision with root package name */
    private volatile d f13193k;

    /* renamed from: l, reason: collision with root package name */
    private volatile j f13194l;

    /* renamed from: m, reason: collision with root package name */
    private volatile r f13195m;

    /* renamed from: n, reason: collision with root package name */
    private volatile boolean f13196n = true;

    /* renamed from: p, reason: collision with root package name */
    private n f13197p;

    k(String str, m mVar) {
        this.f13184b = str;
        this.f13185c = mVar;
    }

    final String a() {
        if (!y.a((Object) this.f13186d) && !y.a(this.f13187e)) {
            try {
                o().a();
                this.f13196n = false;
                if (TextUtils.isEmpty(f13183o)) {
                    f13183o = UUID.randomUUID().toString();
                }
                if (!y.a(f13182a)) {
                    try {
                        f13182a.a(b(), this.f13184b, this.f13185c);
                        t.a().b();
                    } catch (Exception e2) {
                        if (a.f13036a) {
                            Log.e("TrackManager", "track manager start exception", e2);
                        }
                    }
                }
                return f13183o;
            } catch (Exception e3) {
                if (a.f13036a) {
                    Log.e("TrackManager", "start error", e3);
                }
                this.f13196n = true;
            }
        }
        return "";
    }

    final String b() {
        if (!TextUtils.isEmpty(f13183o)) {
            return f13183o;
        }
        String uuid = UUID.randomUUID().toString();
        f13183o = uuid;
        return uuid;
    }

    final String c() {
        return this.f13184b;
    }

    final void a(Context context) {
        this.f13186d = context;
    }

    final void a(w wVar) {
        this.f13187e = wVar;
    }

    final w d() {
        w wVar = this.f13187e;
        if (wVar != null) {
            return wVar;
        }
        w a2 = new w.a().a();
        this.f13187e = a2;
        return a2;
    }

    final Context e() {
        return this.f13186d;
    }

    final void a(JSONObject jSONObject) {
        this.f13188f = jSONObject;
    }

    final JSONObject f() {
        JSONObject jSONObject = this.f13188f;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        this.f13188f = jSONObject2;
        return jSONObject2;
    }

    final c g() {
        String format;
        if (y.a(this.f13191i)) {
            synchronized (k.class) {
                if (y.a(this.f13191i)) {
                    Context context = this.f13186d;
                    if (TextUtils.isEmpty(this.f13184b)) {
                        format = String.format("track_manager_%s.db", "default");
                    } else {
                        format = String.format("track_manager_%s.db", this.f13184b);
                    }
                    this.f13191i = new c(new b(context, format, "event_table"), "event_table");
                }
            }
        }
        return this.f13191i;
    }

    final l h() {
        if (y.a(this.f13192j)) {
            synchronized (k.class) {
                if (y.a(this.f13192j)) {
                    this.f13192j = new p(new g(g(), o(), i()));
                }
            }
        }
        return this.f13192j;
    }

    final j i() {
        if (y.a(this.f13194l)) {
            synchronized (k.class) {
                if (y.a(this.f13194l)) {
                    this.f13194l = new j();
                }
            }
        }
        return this.f13194l;
    }

    final d j() {
        if (y.a(this.f13193k)) {
            this.f13193k = d().f13256h;
        }
        return this.f13193k;
    }

    final m k() {
        return this.f13185c;
    }

    final int l() {
        if (d().f13249a < 0) {
            return 50;
        }
        return d().f13249a;
    }

    final int m() {
        return Math.max(d().f13250b, 0);
    }

    final int n() {
        return Math.max(d().f13253e, 0);
    }

    final r o() {
        if (y.a(this.f13195m)) {
            synchronized (k.class) {
                if (y.a(this.f13195m)) {
                    this.f13195m = new r(this);
                }
            }
        }
        return this.f13195m;
    }

    final boolean a(e eVar) {
        if (y.a(eVar)) {
            return false;
        }
        f fVar = d().f13258j;
        if (y.b(fVar)) {
            try {
                return fVar.a(eVar);
            } catch (Exception e2) {
                if (a.f13036a) {
                    Log.e("TrackManager", "event filter apply exception", e2);
                }
            }
        }
        String a2 = eVar.a();
        if (TextUtils.isEmpty(a2)) {
            return false;
        }
        if (this.f13190h != null) {
            try {
                return !r0.contains(a2);
            } catch (Exception e3) {
                if (a.f13036a) {
                    Log.e("TrackManager", "disallowTrackEventNames contains exception", e3);
                }
            }
        }
        List<String> list = this.f13189g;
        if (list != null) {
            try {
                return list.contains(a2);
            } catch (Exception e4) {
                if (a.f13036a) {
                    Log.e("TrackManager", "allowTrackEventNames contains exception", e4);
                }
            }
        }
        return true;
    }

    final boolean p() throws IllegalStateException {
        if (y.a(d())) {
            throw new IllegalStateException("config can not be null");
        }
        if (y.a(j())) {
            throw new IllegalStateException("decorate can not be null");
        }
        if (y.a(d().f13257i)) {
            throw new IllegalStateException("responseHandler can not be null");
        }
        if (y.a(d().f13255g) || y.a(d().f13255g.c())) {
            throw new IllegalStateException("networkStackConfig or stack can not be null");
        }
        if (TextUtils.isEmpty(d().f13255g.b())) {
            throw new IllegalStateException("report url is null");
        }
        return true;
    }

    final n q() {
        if (y.a(this.f13197p)) {
            synchronized (k.class) {
                if (y.a(this.f13197p)) {
                    this.f13197p = new n(d().f13252d <= 0 ? 2 : d().f13252d, d().f13255g, d().f13257i, d().f13251c);
                }
            }
        }
        return this.f13197p;
    }

    final boolean r() {
        return this.f13196n;
    }
}
