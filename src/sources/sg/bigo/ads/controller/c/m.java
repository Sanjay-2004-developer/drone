package sg.bigo.ads.controller.c;

import org.json.JSONObject;
import sg.bigo.ads.api.core.c;

/* loaded from: classes4.dex */
public final class m implements c.InterfaceC0339c {

    /* renamed from: a, reason: collision with root package name */
    private final String f19017a;

    /* renamed from: b, reason: collision with root package name */
    private final String f19018b;

    /* renamed from: c, reason: collision with root package name */
    private final String f19019c;

    public m(JSONObject jSONObject) {
        this.f19017a = jSONObject.optString("vendor_url");
        this.f19018b = jSONObject.optString("vendor_key");
        this.f19019c = jSONObject.optString("params");
    }

    @Override // sg.bigo.ads.api.core.c.InterfaceC0339c
    public final String a() {
        return this.f19017a;
    }

    @Override // sg.bigo.ads.api.core.c.InterfaceC0339c
    public final String b() {
        return this.f19018b;
    }

    @Override // sg.bigo.ads.api.core.c.InterfaceC0339c
    public final String c() {
        return this.f19019c;
    }
}
