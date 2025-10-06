package com.applovin.impl.sdk.p105e;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.C1693d;
import com.applovin.impl.sdk.p101ad.EnumC1691b;
import com.applovin.impl.sdk.p101ad.InterfaceC1698i;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.google.android.gms.ads.AdError;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.e.r */
/* loaded from: classes.dex */
public class C1743r extends AbstractRunnableC1729d implements InterfaceC1698i {
    private final AppLovinAdLoadListener avU;
    private final JSONObject awB;
    private final C1693d azA;
    private final EnumC1691b source;

    public C1743r(JSONObject jSONObject, C1693d c1693d, EnumC1691b enumC1691b, AppLovinAdLoadListener appLovinAdLoadListener, C1760n c1760n) {
        super("TaskProcessAdResponse", c1760n);
        if (jSONObject == null) {
            throw new IllegalArgumentException("No response specified");
        }
        if (c1693d == null) {
            throw new IllegalArgumentException("No zone specified");
        }
        this.awB = jSONObject;
        this.azA = c1693d;
        this.source = enumC1691b;
        this.avU = appLovinAdLoadListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray jSONArray = JsonUtils.getJSONArray(this.awB, CampaignUnit.JSON_KEY_ADS, new JSONArray());
        if (jSONArray.length() > 0) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Processing ad...");
            }
            m8937R(JsonUtils.getJSONObject(jSONArray, 0, new JSONObject()));
            return;
        }
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10035h(this.tag, "No ads were returned from the server");
        }
        AbstractC1812u.m9919a(this.azA.m8539mQ(), this.azA.getFormat(), this.awB, this.sdk);
        failedToReceiveAdV2(AppLovinError.NO_FILL);
    }

    /* renamed from: R */
    private void m8937R(JSONObject jSONObject) {
        String string = JsonUtils.getString(jSONObject, "type", AdError.UNDEFINED_DOMAIN);
        if ("applovin".equalsIgnoreCase(string)) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Starting task for AppLovin ad...");
            }
            this.sdk.m9106BO().m8932b(new C1746u(jSONObject, this.awB, this.source, this, this.sdk));
            return;
        }
        if ("vast".equalsIgnoreCase(string)) {
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Starting task for VAST ad...");
            }
            this.sdk.m9106BO().m8932b(AbstractC1745t.m8945a(jSONObject, this.awB, this.source, this, this.sdk));
            return;
        }
        if ("js_tag".equalsIgnoreCase(string)) {
            C1820x c1820x3 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "Starting task for JS tag ad...");
            }
            this.sdk.m9106BO().m8932b(new C1744s(jSONObject, this.awB, this.source, this, this.sdk));
            return;
        }
        C1820x c1820x4 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10036i(this.tag, "Unable to process ad of unknown type: " + string);
        }
        failedToReceiveAdV2(new AppLovinError(AppLovinErrorCodes.INVALID_RESPONSE, "Unknown ad type: " + string));
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        AppLovinAdLoadListener appLovinAdLoadListener = this.avU;
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.adReceived(appLovinAd);
        }
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i2) {
        failedToReceiveAdV2(new AppLovinError(i2, ""));
    }

    @Override // com.applovin.impl.sdk.p101ad.InterfaceC1698i
    public void failedToReceiveAdV2(AppLovinError appLovinError) {
        AppLovinAdLoadListener appLovinAdLoadListener = this.avU;
        if (appLovinAdLoadListener == null) {
            return;
        }
        if (appLovinAdLoadListener instanceof InterfaceC1698i) {
            ((InterfaceC1698i) appLovinAdLoadListener).failedToReceiveAdV2(appLovinError);
        } else {
            appLovinAdLoadListener.failedToReceiveAd(appLovinError.getCode());
        }
    }
}
