package sg.bigo.ads.controller.p484c;

import org.json.JSONObject;
import sg.bigo.ads.api.core.InterfaceC9018n;

/* renamed from: sg.bigo.ads.controller.c.j */
/* loaded from: classes4.dex */
public final class C9176j implements InterfaceC9018n.b {

    /* renamed from: a */
    private final int f26836a;

    /* renamed from: b */
    private final long f26837b;

    /* renamed from: c */
    private final int f26838c;

    /* renamed from: d */
    private final long f26839d;

    public C9176j(JSONObject jSONObject) {
        this.f26836a = jSONObject.optInt("video_impression_area_rate", 0);
        this.f26837b = jSONObject.optLong("video_impression_time", 0L);
        this.f26838c = jSONObject.optInt("image_impression_area_rate", 0);
        this.f26839d = jSONObject.optLong("image_impression_time", 0L);
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n.b
    /* renamed from: a */
    public final int mo30227a() {
        return this.f26836a;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n.b
    /* renamed from: b */
    public final long mo30228b() {
        return this.f26837b;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n.b
    /* renamed from: c */
    public final int mo30229c() {
        return this.f26838c;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n.b
    /* renamed from: d */
    public final long mo30230d() {
        return this.f26839d;
    }
}
