package com.applovin.impl.mediation.p081d;

import com.applovin.impl.mediation.p077b.C1563c;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p102b.C1706c;
import com.applovin.impl.sdk.p105e.AbstractC1750y;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.d.g */
/* loaded from: classes.dex */
public class C1586g extends AbstractC1750y {
    private final C1563c aut;

    @Override // com.applovin.impl.sdk.p105e.AbstractC1723aa
    /* renamed from: zL */
    protected String mo7746zL() {
        return "2.0/mcr";
    }

    public C1586g(C1563c c1563c, C1760n c1760n) {
        super("TaskReportMaxReward", c1760n);
        this.aut = c1563c;
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1723aa
    /* renamed from: x */
    protected void mo7743x(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "ad_unit_id", this.aut.getAdUnitId());
        JsonUtils.putString(jSONObject, "placement", this.aut.getPlacement());
        JsonUtils.putString(jSONObject, "custom_data", this.aut.m7489yG());
        String m7446ye = this.aut.m7446ye();
        if (!StringUtils.isValidString(m7446ye)) {
            m7446ye = "NO_MCODE";
        }
        JsonUtils.putString(jSONObject, "mcode", m7446ye);
        String xs = this.aut.m7422xs();
        if (!StringUtils.isValidString(xs)) {
            xs = "NO_BCODE";
        }
        JsonUtils.putString(jSONObject, "bcode", xs);
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1750y
    /* renamed from: yh */
    protected C1706c mo7745yh() {
        return this.aut.m7449yh();
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1750y
    /* renamed from: y */
    protected void mo7744y(JSONObject jSONObject) {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Reported reward successfully for mediated ad: " + this.aut);
        }
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1723aa
    /* renamed from: gu */
    protected void mo7742gu(int i2) {
        super.mo7742gu(i2);
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Failed to report reward for mediated ad: " + this.aut + " - error code: " + i2);
        }
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1750y
    /* renamed from: zM */
    protected void mo7747zM() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10036i(this.tag, "No reward result was found for mediated ad: " + this.aut);
        }
    }
}
