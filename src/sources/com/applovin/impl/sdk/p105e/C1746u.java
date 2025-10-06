package com.applovin.impl.sdk.p105e;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.C1690a;
import com.applovin.impl.sdk.p101ad.EnumC1691b;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.e.u */
/* loaded from: classes.dex */
public class C1746u extends AbstractRunnableC1729d {
    private final AppLovinAdLoadListener aTG;
    private final JSONObject adObject;
    private final JSONObject awB;
    private final EnumC1691b source;

    public C1746u(JSONObject jSONObject, JSONObject jSONObject2, EnumC1691b enumC1691b, AppLovinAdLoadListener appLovinAdLoadListener, C1760n c1760n) {
        super("TaskRenderAppLovinAd", c1760n);
        this.adObject = jSONObject;
        this.awB = jSONObject2;
        this.source = enumC1691b;
        this.aTG = appLovinAdLoadListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Rendering ad...");
        }
        C1690a c1690a = new C1690a(this.adObject, this.awB, this.source, this.sdk);
        boolean booleanValue = JsonUtils.getBoolean(this.adObject, "gs_load_immediately", false).booleanValue();
        boolean booleanValue2 = JsonUtils.getBoolean(this.adObject, "vs_load_immediately", true).booleanValue();
        C1732g c1732g = new C1732g(c1690a, this.sdk, this.aTG);
        c1732g.m8875bg(booleanValue2);
        c1732g.m8876bh(booleanValue);
        C1742q.b bVar = C1742q.b.CACHING_OTHER;
        if (((Boolean) this.sdk.m9165a(C1709b.aLH)).booleanValue()) {
            if (c1690a.getSize() == AppLovinAdSize.INTERSTITIAL && c1690a.getType() == AppLovinAdType.REGULAR) {
                bVar = C1742q.b.CACHING_INTERSTITIAL;
            } else if (c1690a.getSize() == AppLovinAdSize.INTERSTITIAL && c1690a.getType() == AppLovinAdType.INCENTIVIZED) {
                bVar = C1742q.b.CACHING_INCENTIVIZED;
            } else if (c1690a.getSize() == AppLovinAdSize.NATIVE && c1690a.getType() == AppLovinAdType.NATIVE) {
                bVar = C1742q.b.CACHING_NATIVE;
            }
        }
        this.sdk.m9106BO().m8929a(c1732g, bVar);
    }
}
