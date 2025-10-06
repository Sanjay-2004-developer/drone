package sg.bigo.ads.controller.c;

import com.ironsource.sdk.constants.a;
import org.json.JSONObject;
import sg.bigo.ads.api.core.i;

/* loaded from: classes4.dex */
public final class d extends b implements sg.bigo.ads.api.core.i {
    protected i.b B;
    protected final i.a C;
    private boolean D;
    private boolean E;

    protected d(long j2, sg.bigo.ads.api.core.h hVar, sg.bigo.ads.api.a.i iVar, JSONObject jSONObject) {
        super(j2, hVar, iVar, jSONObject);
        JSONObject optJSONObject = jSONObject.optJSONObject(a.h.f11156d);
        if (optJSONObject != null) {
            this.B = new h(optJSONObject);
        }
        this.C = new e(jSONObject);
    }

    @Override // sg.bigo.ads.api.core.i
    public final boolean ac() {
        return a(32);
    }

    @Override // sg.bigo.ads.api.core.i
    public final i.b ad() {
        return this.B;
    }

    @Override // sg.bigo.ads.api.core.i
    public final i.a ae() {
        return this.C;
    }

    @Override // sg.bigo.ads.api.core.i
    public final void af() {
        this.D = true;
    }

    @Override // sg.bigo.ads.api.core.i
    public final boolean ag() {
        return this.D;
    }

    @Override // sg.bigo.ads.api.core.i
    public final void ah() {
        this.E = true;
    }

    @Override // sg.bigo.ads.api.core.i
    public final boolean ai() {
        return this.E;
    }
}
