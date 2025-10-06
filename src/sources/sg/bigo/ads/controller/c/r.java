package sg.bigo.ads.controller.c;

import org.json.JSONObject;
import sg.bigo.ads.api.core.n;

/* loaded from: classes4.dex */
public final class r implements n.d {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f19042a;

    /* renamed from: b, reason: collision with root package name */
    private final int f19043b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f19044c = false;

    /* renamed from: d, reason: collision with root package name */
    private final long f19045d;

    /* renamed from: e, reason: collision with root package name */
    private final long f19046e;

    /* renamed from: f, reason: collision with root package name */
    private long f19047f;

    public r(JSONObject jSONObject) {
        this.f19042a = jSONObject.optInt("play_ad_downloading", 0) == 1;
        this.f19043b = jSONObject.optInt("play_ad_threshold", 50);
        this.f19045d = jSONObject.optLong("play_ad_min_second", 6L) * 1000;
        this.f19046e = jSONObject.optLong("threshold_max_second", 15L) * 1000;
    }

    @Override // sg.bigo.ads.api.core.n.d
    public final long a() {
        return this.f19047f;
    }

    @Override // sg.bigo.ads.api.core.n.d
    public final void a(long j2) {
        this.f19047f = j2;
    }

    @Override // sg.bigo.ads.api.core.n.d
    public final void a(boolean z) {
        this.f19044c = z;
    }

    @Override // sg.bigo.ads.api.core.n.d
    public final boolean b() {
        return this.f19042a;
    }

    @Override // sg.bigo.ads.api.core.n.d
    public final int c() {
        if (!this.f19042a) {
            return 100;
        }
        long j2 = this.f19047f;
        if (j2 <= this.f19045d) {
            return 100;
        }
        long j3 = this.f19046e;
        return j2 <= j3 ? this.f19043b : j2 < (3 * j3) / 2 ? (int) ((this.f19043b * j3) / j2) : (this.f19043b * 2) / 3;
    }

    @Override // sg.bigo.ads.api.core.n.d
    public final boolean d() {
        return this.f19044c;
    }
}
