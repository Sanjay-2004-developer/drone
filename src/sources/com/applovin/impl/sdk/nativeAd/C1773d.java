package com.applovin.impl.sdk.nativeAd;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p105e.AbstractRunnableC1729d;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.nativeAd.d */
/* loaded from: classes.dex */
public class C1773d extends AbstractRunnableC1729d {
    private final AppLovinNativeAdLoadListener awg;
    private final JSONObject fullResponse;

    public C1773d(JSONObject jSONObject, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, C1760n c1760n) {
        super("TaskProcessNativeAdResponse", c1760n);
        this.fullResponse = jSONObject;
        this.awg = appLovinNativeAdLoadListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray jSONArray = JsonUtils.getJSONArray(this.fullResponse, CampaignUnit.JSON_KEY_ADS, new JSONArray());
        if (jSONArray.length() > 0) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Processing ad...");
            }
            this.sdk.m9106BO().m8932b(new C1774e(JsonUtils.getJSONObject(jSONArray, 0, new JSONObject()), this.fullResponse, this.awg, this.sdk));
            return;
        }
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10035h(this.tag, "No ads were returned from the server");
        }
        AbstractC1812u.m9919a("native_native", MaxAdFormat.NATIVE, this.fullResponse, this.sdk);
        this.awg.onNativeAdLoadFailed(AppLovinError.NO_FILL);
    }
}
