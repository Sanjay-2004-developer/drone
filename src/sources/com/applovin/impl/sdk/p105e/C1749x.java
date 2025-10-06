package com.applovin.impl.sdk.p105e;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p102b.C1706c;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.e.x */
/* loaded from: classes.dex */
public class C1749x extends AbstractC1750y {
    private final AbstractC1694e aiL;

    @Override // com.applovin.impl.sdk.p105e.AbstractC1723aa
    /* renamed from: zL */
    protected String mo7746zL() {
        return "2.0/cr";
    }

    public C1749x(AbstractC1694e abstractC1694e, C1760n c1760n) {
        super("TaskReportAppLovinReward", c1760n);
        this.aiL = abstractC1694e;
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1723aa
    /* renamed from: x */
    protected void mo7743x(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, AdColonyAdapterUtils.KEY_ZONE_ID, this.aiL.getAdZone().m8539mQ());
        JsonUtils.putInt(jSONObject, "fire_percent", this.aiL.m8567GU());
        String clCode = this.aiL.getClCode();
        if (!StringUtils.isValidString(clCode)) {
            clCode = "NO_CLCODE";
        }
        JsonUtils.putString(jSONObject, "clcode", clCode);
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1750y
    /* renamed from: yh */
    protected C1706c mo7745yh() {
        return this.aiL.m8634yh();
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1750y
    /* renamed from: y */
    protected void mo7744y(JSONObject jSONObject) {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Reported reward successfully for ad: " + this.aiL);
        }
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1723aa
    /* renamed from: gu */
    protected void mo7742gu(int i2) {
        super.mo7742gu(i2);
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10036i(this.tag, "Failed to report reward for ad: " + this.aiL + " - error code: " + i2);
        }
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1750y
    /* renamed from: zM */
    protected void mo7747zM() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10036i(this.tag, "No reward result was found for ad: " + this.aiL);
        }
    }
}
