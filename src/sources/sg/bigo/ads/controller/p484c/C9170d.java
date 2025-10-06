package sg.bigo.ads.controller.p484c;

import com.ironsource.sdk.constants.C7198a;
import org.json.JSONObject;
import sg.bigo.ads.api.core.InterfaceC9012h;
import sg.bigo.ads.api.core.InterfaceC9013i;
import sg.bigo.ads.api.p454a.InterfaceC8999i;

/* renamed from: sg.bigo.ads.controller.c.d */
/* loaded from: classes4.dex */
public final class C9170d extends C9168b implements InterfaceC9013i {

    /* renamed from: B */
    protected InterfaceC9013i.b f26819B;

    /* renamed from: C */
    protected final InterfaceC9013i.a f26820C;

    /* renamed from: D */
    private boolean f26821D;

    /* renamed from: E */
    private boolean f26822E;

    protected C9170d(long j2, InterfaceC9012h interfaceC9012h, InterfaceC8999i interfaceC8999i, JSONObject jSONObject) {
        super(j2, interfaceC9012h, interfaceC8999i, jSONObject);
        JSONObject optJSONObject = jSONObject.optJSONObject(C7198a.h.f17589d);
        if (optJSONObject != null) {
            this.f26819B = new C9174h(optJSONObject);
        }
        this.f26820C = new C9171e(jSONObject);
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9013i
    /* renamed from: ac */
    public final boolean mo30158ac() {
        return mo30099a(32);
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9013i
    /* renamed from: ad */
    public final InterfaceC9013i.b mo30159ad() {
        return this.f26819B;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9013i
    /* renamed from: ae */
    public final InterfaceC9013i.a mo30160ae() {
        return this.f26820C;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9013i
    /* renamed from: af */
    public final void mo30161af() {
        this.f26821D = true;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9013i
    /* renamed from: ag */
    public final boolean mo30162ag() {
        return this.f26821D;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9013i
    /* renamed from: ah */
    public final void mo30163ah() {
        this.f26822E = true;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9013i
    /* renamed from: ai */
    public final boolean mo30164ai() {
        return this.f26822E;
    }
}
