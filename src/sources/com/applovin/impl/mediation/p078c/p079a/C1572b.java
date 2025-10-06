package com.applovin.impl.mediation.p078c.p079a;

import android.text.TextUtils;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.mediation.p078c.AbstractC1578d;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p101ad.EnumC1691b;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.p105e.C1746u;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.c.a.b */
/* loaded from: classes.dex */
public class C1572b extends AbstractC1578d implements AppLovinAdLoadListener {
    private final String avR;
    private final AppLovinAdLoadListener avU;
    private String avV;
    private JSONObject avW;
    private JSONObject avX;
    private String avY;

    public C1572b(JSONObject jSONObject, MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, String str, AppLovinAdLoadListener appLovinAdLoadListener, C1760n c1760n) {
        super("TaskProcessNimbusAd", jSONObject, maxAdapterResponseParameters, maxAdFormat, c1760n);
        this.avR = str;
        this.avU = appLovinAdLoadListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        String string = JsonUtils.getString(this.avK, "markup", "");
        this.avV = string;
        if (TextUtils.isEmpty(string)) {
            this.avU.failedToReceiveAd(204);
            return;
        }
        String string2 = JsonUtils.getString(this.avK, C7198a.h.f17569L, "");
        String string3 = JsonUtils.getString(this.avK, FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER, "");
        String string4 = JsonUtils.getString(this.avK, "auction_id", "");
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("TaskProcessNimbusAd", "Processing Nimbus ad (" + string2 + ") for placement: " + string3 + " with auction id: " + string4 + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        this.avN = JsonUtils.getString(this.avK, "network", "");
        this.avY = JsonUtils.getString(this.avK, "crid", null);
        JSONObject jSONObject = JsonUtils.getJSONObject(this.avK, "trackers", new JSONObject());
        this.avX = m7546c(JsonUtils.getJSONArray(jSONObject, "click_trackers", null));
        this.avW = m7546c(JsonUtils.getJSONArray(jSONObject, "impression_trackers", null));
        JSONObject mo7548zv = mo7548zv();
        JSONObject o2 = m7608o(mo7548zv);
        C1820x c1820x2 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("TaskProcessNimbusAd", "Starting render task for Nimbus ad: " + string2 + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        this.sdk.m9106BO().m8929a(new C1746u(mo7548zv, o2, EnumC1691b.UNKNOWN, this.avU, this.sdk), C1742q.b.MAIN);
    }

    @Override // com.applovin.impl.mediation.p078c.AbstractC1578d
    /* renamed from: zv */
    protected JSONObject mo7548zv() {
        JSONObject a2 = m7607a(this.avV, this.avX, this.avW);
        JsonUtils.putString(a2, "cache_prefix", "nimbus");
        JsonUtils.putString(a2, "type", "nimbus");
        JsonUtils.putJSONObject(a2, "http_headers_for_postbacks", m7547zz());
        return a2;
    }

    /* renamed from: c */
    private JSONObject m7546c(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                String string = jSONArray.getString(i2);
                if (!TextUtils.isEmpty(string)) {
                    jSONObject.put(string, "");
                }
            } catch (JSONException e2) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10032c(this.tag, "Failed to retrieve tracking url with a non-String value.", e2);
                }
            }
        }
        return jSONObject;
    }

    /* renamed from: zz */
    private JSONObject m7547zz() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "Nimbus-Session-Id", this.avR);
        return jSONObject;
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        ((AppLovinAdImpl) appLovinAd).setMaxAdValue(CampaignEx.JSON_KEY_CREATIVE_ID, this.avY);
        this.avU.adReceived(appLovinAd);
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i2) {
        this.avU.failedToReceiveAd(i2);
    }
}
