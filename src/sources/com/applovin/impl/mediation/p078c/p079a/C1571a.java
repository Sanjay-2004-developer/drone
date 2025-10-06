package com.applovin.impl.mediation.p078c.p079a;

import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.applovin.impl.mediation.p078c.AbstractC1573b;
import com.applovin.impl.mediation.p078c.C1577c;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p105e.AbstractC1748w;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.sdk.constants.C7198a;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.c.a.a */
/* loaded from: classes.dex */
public class C1571a extends AbstractC1573b {
    private final String avO;
    private final String avP;
    private final String avQ;
    private String avR;

    public C1571a(String str, String str2, String str3, C1760n c1760n) {
        super("NimbusApiService", c1760n);
        this.avO = str;
        this.avR = UUID.randomUUID().toString().toLowerCase(Locale.US);
        c1760n.m9105BN();
        if (C1820x.m10022Fn()) {
            c1760n.m9105BN().m10033f(this.tag, "Initializing Nimbus with apiKey=" + str + ", pubId=" + str2 + ", sessionId=" + this.avR);
        }
        this.avP = DtbConstants.HTTPS + str2 + "." + (StringUtils.isValidString(str3) ? str3 : "adsbynimbus.com/rta/v1");
        String str4 = (String) c1760n.m9177b(C1577c.avG, null, this.avw);
        if (TextUtils.isEmpty(str4)) {
            str4 = UUID.randomUUID().toString();
            c1760n.m9170a(C1577c.avG, (C1577c<String>) str4, this.avw);
        }
        this.avQ = str4;
        c1760n.m9105BN();
        if (C1820x.m10022Fn()) {
            c1760n.m9105BN().m10033f(this.tag, "Setting Nimbus instanceId=" + str4);
        }
    }

    /* renamed from: a */
    public void m7540a(MaxAdapterInitializationParameters maxAdapterInitializationParameters) {
        m7539a((MaxAdapterParameters) maxAdapterInitializationParameters);
    }

    /* renamed from: a */
    public void m7541a(final MaxAdapterResponseParameters maxAdapterResponseParameters, final MaxAdFormat maxAdFormat, final AppLovinAdLoadListener appLovinAdLoadListener) {
        Map<String, Object> m9438CV;
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f(this.tag, "Loading Nimbus " + maxAdFormat.getLabel() + " ad with position: " + maxAdapterResponseParameters.getThirdPartyAdPlacementId());
        }
        m7539a(maxAdapterResponseParameters);
        if (this.sdk.m9112BV() != null) {
            m9438CV = this.sdk.m9112BV().m9458CV();
        } else {
            m9438CV = this.sdk.m9110BS().m9438CV();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("x-openrtb-version", "2.5");
        hashMap.put("Nimbus-Api-Key", this.avO);
        hashMap.put("Nimbus-Sdkv", "2.0.0");
        hashMap.put("Nimbus-Instance-Id", this.avQ);
        hashMap.put("User-Agent", String.valueOf(m9438CV.get(C6894a.f14633R)));
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "session_id", this.avR);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putString(jSONObject2, C7198a.h.f17569L, maxAdapterResponseParameters.getThirdPartyAdPlacementId());
        this.sdk.m9106BO().m8932b(new AbstractC1748w<JSONObject>(m7557a(this.avP, UUID.randomUUID().toString().toLowerCase(Locale.US), maxAdapterResponseParameters, maxAdFormat, AbstractC1573b.a.m7583zt().m7588k(jSONObject).m7591n(m7558zq()).m7589l(jSONObject2).m7590m(m7559zr()).m7592zu(), hashMap, true, this.sdk), this.sdk) { // from class: com.applovin.impl.mediation.c.a.a.1
            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7545d(JSONObject jSONObject3, int i2) {
                if (i2 == 200 && jSONObject3 != null) {
                    this.sdk.m9106BO().m8932b(new C1572b(jSONObject3, maxAdapterResponseParameters, maxAdFormat, C1571a.this.avR, appLovinAdLoadListener, this.sdk));
                    return;
                }
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i(this.tag, "Unable to fetch " + maxAdapterResponseParameters.getThirdPartyAdPlacementId() + " Nimbus ad: server returned " + i2);
                }
                appLovinAdLoadListener.failedToReceiveAd(i2);
            }

            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7542a(int i2, String str, JSONObject jSONObject3) {
                if (jSONObject3 != null && "No Bid".equalsIgnoreCase(JsonUtils.getString(jSONObject3, "message", null))) {
                    Object object = JsonUtils.getObject(jSONObject3, "nbr", null);
                    C1820x c1820x = this.logger;
                    if (C1820x.m10022Fn()) {
                        this.logger.m10036i(this.tag, "Nimbus request for " + maxAdapterResponseParameters.getThirdPartyAdPlacementId() + " returned with no fill code: " + object);
                    }
                    appLovinAdLoadListener.failedToReceiveAd(204);
                }
                C1820x c1820x2 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i(this.tag, "Unable to fetch " + maxAdapterResponseParameters.getThirdPartyAdPlacementId() + " Nimbus ad: server returned " + i2);
                }
                appLovinAdLoadListener.failedToReceiveAd(i2);
            }
        });
    }

    /* renamed from: a */
    private void m7539a(MaxAdapterParameters maxAdapterParameters) {
        Object obj = maxAdapterParameters.getLocalExtraParameters().get("session_id");
        if (obj instanceof String) {
            String str = (String) obj;
            if (StringUtils.isValidString(str)) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10033f(this.tag, "Updating Nimbus sessionId to " + obj);
                }
                this.avR = str;
            }
        }
    }
}
