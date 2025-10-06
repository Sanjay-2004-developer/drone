package com.applovin.impl.sdk.p100a;

import android.webkit.WebView;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.CreativeType;
import com.iab.omid.library.applovin.adsession.ImpressionType;
import com.iab.omid.library.applovin.adsession.Owner;

/* renamed from: com.applovin.impl.sdk.a.e */
/* loaded from: classes.dex */
public class C1683e extends AbstractC1680b {
    public C1683e(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        super(appLovinNativeAdImpl);
    }

    @Override // com.applovin.impl.sdk.p100a.AbstractC1680b
    /* renamed from: h */
    protected AdSessionContext mo8438h(WebView webView) {
        try {
            return AdSessionContext.createNativeAdSessionContext(this.sdk.m9153Cp().getPartner(), this.sdk.m9153Cp().m8447IT(), this.aIy.getOpenMeasurementVerificationScriptResources(), this.aIy.getOpenMeasurementContentUrl(), this.aIy.getOpenMeasurementCustomReferenceData());
        } catch (Throwable th) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10032c(this.tag, "Failed to create ad session context", th);
            }
            return null;
        }
    }

    @Override // com.applovin.impl.sdk.p100a.AbstractC1680b
    /* renamed from: II */
    protected AdSessionConfiguration mo8429II() {
        try {
            return AdSessionConfiguration.createAdSessionConfiguration(CreativeType.NATIVE_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false);
        } catch (Throwable th) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10032c(this.tag, "Failed to create ad session configuration", th);
            }
            return null;
        }
    }
}
