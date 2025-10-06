package com.applovin.impl.sdk.p105e;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p102b.C1706c;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import java.util.Collections;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.e.ac */
/* loaded from: classes.dex */
public class C1725ac extends AbstractC1726ad {
    private final AppLovinAdRewardListener aIY;
    private final AbstractC1694e aiL;

    @Override // com.applovin.impl.sdk.p105e.AbstractC1723aa
    /* renamed from: zL */
    public String mo7746zL() {
        return "2.0/vr";
    }

    public C1725ac(AbstractC1694e abstractC1694e, AppLovinAdRewardListener appLovinAdRewardListener, C1760n c1760n) {
        super("TaskValidateAppLovinReward", c1760n);
        this.aiL = abstractC1694e;
        this.aIY = appLovinAdRewardListener;
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1723aa
    /* renamed from: x */
    protected void mo7743x(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, AdColonyAdapterUtils.KEY_ZONE_ID, this.aiL.getAdZone().m8539mQ());
        String clCode = this.aiL.getClCode();
        if (!StringUtils.isValidString(clCode)) {
            clCode = "NO_CLCODE";
        }
        JsonUtils.putString(jSONObject, "clcode", clCode);
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1726ad
    /* renamed from: b */
    protected void mo7748b(C1706c c1706c) {
        this.aiL.m8623a(c1706c);
        String m8697JC = c1706c.m8697JC();
        Map<String, String> m8696JB = c1706c.m8696JB();
        if (m8697JC.equals("accepted")) {
            this.aIY.userRewardVerified(this.aiL, m8696JB);
            return;
        }
        if (m8697JC.equals("quota_exceeded")) {
            this.aIY.userOverQuota(this.aiL, m8696JB);
        } else if (m8697JC.equals("rejected")) {
            this.aIY.userRewardRejected(this.aiL, m8696JB);
        } else {
            this.aIY.validationRequestFailed(this.aiL, AppLovinErrorCodes.INCENTIVIZED_UNKNOWN_SERVER_ERROR);
        }
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1723aa
    /* renamed from: gu */
    protected void mo7742gu(int i2) {
        String str;
        super.mo7742gu(i2);
        if (i2 >= 400 && i2 < 500) {
            this.aIY.userRewardRejected(this.aiL, Collections.emptyMap());
            str = "rejected";
        } else {
            this.aIY.validationRequestFailed(this.aiL, i2);
            str = "network_timeout";
        }
        this.aiL.m8623a(C1706c.m8694dn(str));
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1726ad
    /* renamed from: zN */
    protected boolean mo7749zN() {
        return this.aiL.m8632yf();
    }
}
