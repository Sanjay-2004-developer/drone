package com.applovin.impl.sdk.nativeAd;

import android.text.TextUtils;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.C1692c;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.C1804m;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AppLovinNativeAdService {
    private static final String TAG = "AppLovinNativeAdService";
    private final C1820x logger;
    private final C1760n sdk;

    public AppLovinNativeAdService(C1760n c1760n) {
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
    }

    public void loadNextAdForAdToken(String str, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener) {
        String trim = str != null ? str.trim() : null;
        if (TextUtils.isEmpty(trim)) {
            C1820x.m10024H(TAG, "Empty ad token");
            C1804m.m9711a(appLovinNativeAdLoadListener, new AppLovinError(-8, "Empty ad token"));
            return;
        }
        C1692c c1692c = new C1692c(trim, this.sdk);
        if (c1692c.m8520FP() == C1692c.a.REGULAR) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(TAG, "Loading next ad for token: " + c1692c);
            }
            this.sdk.m9106BO().m8929a(new C1771b(c1692c, appLovinNativeAdLoadListener, this.sdk), C1742q.b.MAIN);
            return;
        }
        if (c1692c.m8520FP() == C1692c.a.AD_RESPONSE_JSON) {
            JSONObject m8522FR = c1692c.m8522FR();
            if (m8522FR != null) {
                C1800i.m9693j(m8522FR, this.sdk);
                C1800i.m9692i(m8522FR, this.sdk);
                C1800i.m9694k(m8522FR, this.sdk);
                if (JsonUtils.getJSONArray(m8522FR, CampaignUnit.JSON_KEY_ADS, new JSONArray()).length() > 0) {
                    if (C1820x.m10022Fn()) {
                        this.logger.m10033f(TAG, "Rendering ad for token: " + c1692c);
                    }
                    this.sdk.m9106BO().m8929a(new C1773d(m8522FR, appLovinNativeAdLoadListener, this.sdk), C1742q.b.MAIN);
                    return;
                }
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i(TAG, "No ad returned from the server for token: " + c1692c);
                }
                C1804m.m9711a(appLovinNativeAdLoadListener, AppLovinError.NO_FILL);
                return;
            }
            String str2 = "Unable to retrieve ad response JSON from token: " + c1692c.m8523mQ();
            AppLovinError appLovinError = new AppLovinError(-8, str2);
            C1820x.m10024H(TAG, str2);
            C1804m.m9711a(appLovinNativeAdLoadListener, appLovinError);
            return;
        }
        AppLovinError appLovinError2 = new AppLovinError(-8, "Invalid token type");
        C1820x.m10024H(TAG, "Invalid token type");
        C1804m.m9711a(appLovinNativeAdLoadListener, appLovinError2);
    }
}
