package com.applovin.impl.sdk.nativeAd;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.e.k;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.i;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class c extends k {
    private final AppLovinNativeAdLoadListener awg;

    public c(com.applovin.impl.sdk.ad.d dVar, String str, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, n nVar) {
        super(dVar, str, nVar);
        this.awg = appLovinNativeAdLoadListener;
    }

    @Override // com.applovin.impl.sdk.e.k
    protected String zC() {
        return i.I(this.sdk);
    }

    @Override // com.applovin.impl.sdk.e.k
    protected String zD() {
        return i.J(this.sdk);
    }

    @Override // com.applovin.impl.sdk.e.k
    protected com.applovin.impl.sdk.e.d I(JSONObject jSONObject) {
        return new d(jSONObject, this.awg, this.sdk);
    }

    @Override // com.applovin.impl.sdk.e.k
    protected void e(int i2, String str) {
        super.e(i2, str);
        this.awg.onNativeAdLoadFailed(new AppLovinError(i2, str));
    }
}
