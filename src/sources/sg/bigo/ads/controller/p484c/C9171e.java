package sg.bigo.ads.controller.p484c;

import org.json.JSONObject;
import sg.bigo.ads.api.core.InterfaceC9013i;

/* renamed from: sg.bigo.ads.controller.c.e */
/* loaded from: classes4.dex */
public final class C9171e implements InterfaceC9013i.a {

    /* renamed from: a */
    private final boolean f26823a;

    public C9171e(JSONObject jSONObject) {
        this.f26823a = jSONObject.optInt("banner_pre_load", 0) == 1;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9013i.a
    /* renamed from: a */
    public final boolean mo30165a() {
        return this.f26823a;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9013i.a
    /* renamed from: b */
    public final String[] mo30166b() {
        return new String[0];
    }
}
