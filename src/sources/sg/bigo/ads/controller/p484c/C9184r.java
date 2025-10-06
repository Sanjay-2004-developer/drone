package sg.bigo.ads.controller.p484c;

import org.json.JSONObject;
import sg.bigo.ads.api.core.InterfaceC9018n;

/* renamed from: sg.bigo.ads.controller.c.r */
/* loaded from: classes4.dex */
public final class C9184r implements InterfaceC9018n.d {

    /* renamed from: a */
    private final boolean f26904a;

    /* renamed from: b */
    private final int f26905b;

    /* renamed from: c */
    private boolean f26906c = false;

    /* renamed from: d */
    private final long f26907d;

    /* renamed from: e */
    private final long f26908e;

    /* renamed from: f */
    private long f26909f;

    public C9184r(JSONObject jSONObject) {
        this.f26904a = jSONObject.optInt("play_ad_downloading", 0) == 1;
        this.f26905b = jSONObject.optInt("play_ad_threshold", 50);
        this.f26907d = jSONObject.optLong("play_ad_min_second", 6L) * 1000;
        this.f26908e = jSONObject.optLong("threshold_max_second", 15L) * 1000;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n.d
    /* renamed from: a */
    public final long mo30232a() {
        return this.f26909f;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n.d
    /* renamed from: a */
    public final void mo30233a(long j2) {
        this.f26909f = j2;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n.d
    /* renamed from: a */
    public final void mo30234a(boolean z) {
        this.f26906c = z;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n.d
    /* renamed from: b */
    public final boolean mo30235b() {
        return this.f26904a;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n.d
    /* renamed from: c */
    public final int mo30236c() {
        if (!this.f26904a) {
            return 100;
        }
        long j2 = this.f26909f;
        if (j2 <= this.f26907d) {
            return 100;
        }
        long j3 = this.f26908e;
        return j2 <= j3 ? this.f26905b : j2 < (3 * j3) / 2 ? (int) ((this.f26905b * j3) / j2) : (this.f26905b * 2) / 3;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n.d
    /* renamed from: d */
    public final boolean mo30237d() {
        return this.f26906c;
    }
}
