package sg.bigo.ads.controller.p484c;

import org.json.JSONObject;
import sg.bigo.ads.api.core.InterfaceC9007c;

/* renamed from: sg.bigo.ads.controller.c.o */
/* loaded from: classes4.dex */
public final class C9181o implements InterfaceC9007c.e {

    /* renamed from: a */
    private final String f26891a;

    /* renamed from: b */
    private final String f26892b;

    /* renamed from: c */
    private final String f26893c;

    public C9181o(JSONObject jSONObject) {
        this.f26891a = jSONObject.optString("imageurl");
        this.f26892b = jSONObject.optString("clickurl");
        this.f26893c = jSONObject.optString("longlegaltext");
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.e
    /* renamed from: a */
    public final String mo30151a() {
        return this.f26891a;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.e
    /* renamed from: b */
    public final String mo30152b() {
        return this.f26892b;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.e
    /* renamed from: c */
    public final String mo30153c() {
        return this.f26893c;
    }
}
