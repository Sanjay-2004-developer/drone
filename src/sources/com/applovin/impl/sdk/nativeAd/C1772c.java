package com.applovin.impl.sdk.nativeAd;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p101ad.C1693d;
import com.applovin.impl.sdk.p105e.AbstractC1736k;
import com.applovin.impl.sdk.p105e.AbstractRunnableC1729d;
import com.applovin.impl.sdk.utils.C1800i;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.nativeAd.c */
/* loaded from: classes.dex */
public class C1772c extends AbstractC1736k {
    private final AppLovinNativeAdLoadListener awg;

    public C1772c(C1693d c1693d, String str, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, C1760n c1760n) {
        super(c1693d, str, c1760n);
        this.awg = appLovinNativeAdLoadListener;
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1736k
    /* renamed from: zC */
    protected String mo8898zC() {
        return C1800i.m9678I(this.sdk);
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1736k
    /* renamed from: zD */
    protected String mo8899zD() {
        return C1800i.m9679J(this.sdk);
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1736k
    /* renamed from: I */
    protected AbstractRunnableC1729d mo8895I(JSONObject jSONObject) {
        return new C1773d(jSONObject, this.awg, this.sdk);
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1736k
    /* renamed from: e */
    protected void mo8896e(int i2, String str) {
        super.mo8896e(i2, str);
        this.awg.onNativeAdLoadFailed(new AppLovinError(i2, str));
    }
}
