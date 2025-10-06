package com.applovin.impl.mediation.d;

import com.applovin.impl.sdk.e.ad;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class h extends ad {
    private final com.applovin.impl.mediation.b.c aut;

    @Override // com.applovin.impl.sdk.e.aa
    protected String zL() {
        return "2.0/mvr";
    }

    public h(com.applovin.impl.mediation.b.c cVar, n nVar) {
        super("TaskValidateMaxReward", nVar);
        this.aut = cVar;
    }

    @Override // com.applovin.impl.sdk.e.aa
    protected void x(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "ad_unit_id", this.aut.getAdUnitId());
        JsonUtils.putString(jSONObject, "placement", this.aut.getPlacement());
        JsonUtils.putString(jSONObject, "custom_data", this.aut.yG());
        JsonUtils.putString(jSONObject, "ad_format", this.aut.getFormat().getLabel());
        String ye = this.aut.ye();
        if (!StringUtils.isValidString(ye)) {
            ye = "NO_MCODE";
        }
        JsonUtils.putString(jSONObject, "mcode", ye);
        String xs = this.aut.xs();
        if (!StringUtils.isValidString(xs)) {
            xs = "NO_BCODE";
        }
        JsonUtils.putString(jSONObject, "bcode", xs);
    }

    @Override // com.applovin.impl.sdk.e.ad
    protected void b(com.applovin.impl.sdk.b.c cVar) {
        this.aut.a(cVar);
    }

    @Override // com.applovin.impl.sdk.e.aa
    protected void gu(int i2) {
        super.gu(i2);
        this.aut.a(com.applovin.impl.sdk.b.c.dn((i2 < 400 || i2 >= 500) ? "network_timeout" : "rejected"));
    }

    @Override // com.applovin.impl.sdk.e.ad
    protected boolean zN() {
        return this.aut.yf();
    }
}
