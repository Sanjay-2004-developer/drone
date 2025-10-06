package com.applovin.impl.mediation.d;

import com.applovin.impl.sdk.e.y;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.x;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g extends y {
    private final com.applovin.impl.mediation.b.c aut;

    @Override // com.applovin.impl.sdk.e.aa
    protected String zL() {
        return "2.0/mcr";
    }

    public g(com.applovin.impl.mediation.b.c cVar, n nVar) {
        super("TaskReportMaxReward", nVar);
        this.aut = cVar;
    }

    @Override // com.applovin.impl.sdk.e.aa
    protected void x(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "ad_unit_id", this.aut.getAdUnitId());
        JsonUtils.putString(jSONObject, "placement", this.aut.getPlacement());
        JsonUtils.putString(jSONObject, "custom_data", this.aut.yG());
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

    @Override // com.applovin.impl.sdk.e.y
    protected com.applovin.impl.sdk.b.c yh() {
        return this.aut.yh();
    }

    @Override // com.applovin.impl.sdk.e.y
    protected void y(JSONObject jSONObject) {
        x xVar = this.logger;
        if (x.Fn()) {
            this.logger.f(this.tag, "Reported reward successfully for mediated ad: " + this.aut);
        }
    }

    @Override // com.applovin.impl.sdk.e.aa
    protected void gu(int i2) {
        super.gu(i2);
        x xVar = this.logger;
        if (x.Fn()) {
            this.logger.f(this.tag, "Failed to report reward for mediated ad: " + this.aut + " - error code: " + i2);
        }
    }

    @Override // com.applovin.impl.sdk.e.y
    protected void zM() {
        x xVar = this.logger;
        if (x.Fn()) {
            this.logger.i(this.tag, "No reward result was found for mediated ad: " + this.aut);
        }
    }
}
