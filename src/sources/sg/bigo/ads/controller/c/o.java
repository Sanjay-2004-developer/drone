package sg.bigo.ads.controller.c;

import org.json.JSONObject;
import sg.bigo.ads.api.core.c;

/* loaded from: classes4.dex */
public final class o implements c.e {

    /* renamed from: a, reason: collision with root package name */
    private final String f19029a;

    /* renamed from: b, reason: collision with root package name */
    private final String f19030b;

    /* renamed from: c, reason: collision with root package name */
    private final String f19031c;

    public o(JSONObject jSONObject) {
        this.f19029a = jSONObject.optString("imageurl");
        this.f19030b = jSONObject.optString("clickurl");
        this.f19031c = jSONObject.optString("longlegaltext");
    }

    @Override // sg.bigo.ads.api.core.c.e
    public final String a() {
        return this.f19029a;
    }

    @Override // sg.bigo.ads.api.core.c.e
    public final String b() {
        return this.f19030b;
    }

    @Override // sg.bigo.ads.api.core.c.e
    public final String c() {
        return this.f19031c;
    }
}
