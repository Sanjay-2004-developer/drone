package com.applovin.impl.sdk.p105e;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p101ad.C1693d;
import com.applovin.impl.sdk.p101ad.InterfaceC1698i;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.e.n */
/* loaded from: classes.dex */
public class C1739n extends AbstractC1736k {
    private final AppLovinAdLoadListener agz;

    public C1739n(C1693d c1693d, AppLovinAdLoadListener appLovinAdLoadListener, C1760n c1760n) {
        this(c1693d, appLovinAdLoadListener, "TaskFetchNextAd", c1760n);
    }

    public C1739n(C1693d c1693d, AppLovinAdLoadListener appLovinAdLoadListener, String str, C1760n c1760n) {
        super(c1693d, str, c1760n);
        this.agz = appLovinAdLoadListener;
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1736k
    /* renamed from: zC */
    protected String mo8898zC() {
        return C1800i.m9687b(this.sdk);
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1736k
    /* renamed from: zD */
    protected String mo8899zD() {
        return C1800i.m9689c(this.sdk);
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1736k
    /* renamed from: I */
    protected AbstractRunnableC1729d mo8895I(JSONObject jSONObject) {
        return new C1743r(jSONObject, this.azA, getSource(), this.agz, this.sdk);
    }

    @Override // com.applovin.impl.sdk.p105e.AbstractC1736k
    /* renamed from: e */
    protected void mo8896e(int i2, String str) {
        super.mo8896e(i2, str);
        AppLovinAdLoadListener appLovinAdLoadListener = this.agz;
        if (appLovinAdLoadListener instanceof InterfaceC1698i) {
            ((InterfaceC1698i) this.agz).failedToReceiveAdV2(new AppLovinError(i2, str));
        } else {
            appLovinAdLoadListener.failedToReceiveAd(i2);
        }
    }
}
