package sg.bigo.ads.controller.p484c;

import org.json.JSONObject;
import sg.bigo.ads.api.core.InterfaceC9007c;

/* renamed from: sg.bigo.ads.controller.c.m */
/* loaded from: classes4.dex */
public final class C9179m implements InterfaceC9007c.c {

    /* renamed from: a */
    private final String f26879a;

    /* renamed from: b */
    private final String f26880b;

    /* renamed from: c */
    private final String f26881c;

    public C9179m(JSONObject jSONObject) {
        this.f26879a = jSONObject.optString("vendor_url");
        this.f26880b = jSONObject.optString("vendor_key");
        this.f26881c = jSONObject.optString("params");
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.c
    /* renamed from: a */
    public final String mo30142a() {
        return this.f26879a;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.c
    /* renamed from: b */
    public final String mo30143b() {
        return this.f26880b;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.c
    /* renamed from: c */
    public final String mo30144c() {
        return this.f26881c;
    }
}
