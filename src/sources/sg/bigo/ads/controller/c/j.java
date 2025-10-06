package sg.bigo.ads.controller.c;

import org.json.JSONObject;
import sg.bigo.ads.api.core.n;

/* loaded from: classes4.dex */
public final class j implements n.b {

    /* renamed from: a, reason: collision with root package name */
    private final int f19002a;

    /* renamed from: b, reason: collision with root package name */
    private final long f19003b;

    /* renamed from: c, reason: collision with root package name */
    private final int f19004c;

    /* renamed from: d, reason: collision with root package name */
    private final long f19005d;

    public j(JSONObject jSONObject) {
        this.f19002a = jSONObject.optInt("video_impression_area_rate", 0);
        this.f19003b = jSONObject.optLong("video_impression_time", 0L);
        this.f19004c = jSONObject.optInt("image_impression_area_rate", 0);
        this.f19005d = jSONObject.optLong("image_impression_time", 0L);
    }

    @Override // sg.bigo.ads.api.core.n.b
    public final int a() {
        return this.f19002a;
    }

    @Override // sg.bigo.ads.api.core.n.b
    public final long b() {
        return this.f19003b;
    }

    @Override // sg.bigo.ads.api.core.n.b
    public final int c() {
        return this.f19004c;
    }

    @Override // sg.bigo.ads.api.core.n.b
    public final long d() {
        return this.f19005d;
    }
}
