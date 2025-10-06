package com.applovin.impl.mediation.p081d;

import android.content.Context;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.ads.AbstractC1558a;
import com.applovin.impl.mediation.p096e.C1636b;
import com.applovin.impl.mediation.p096e.C1637c;
import com.applovin.impl.sdk.C1753g;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1787r;
import com.applovin.impl.sdk.C1818v;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.C1821y;
import com.applovin.impl.sdk.network.C1777c;
import com.applovin.impl.sdk.p103c.C1708a;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p104d.C1719f;
import com.applovin.impl.sdk.p104d.C1720g;
import com.applovin.impl.sdk.p105e.AbstractC1748w;
import com.applovin.impl.sdk.p105e.AbstractRunnableC1729d;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.C1804m;
import com.applovin.impl.sdk.utils.C1807p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinWebViewActivity;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.UByte$$ExternalSyntheticBackport0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.d.c */
/* loaded from: classes.dex */
public class C1582c extends AbstractRunnableC1729d {

    /* renamed from: E */
    private final Context f5594E;
    private final String adUnitId;
    private final Map<String, Object> alR;
    private final AbstractC1558a.a amL;
    private final JSONArray aws;
    private final Map<String, Object> extraParameters;
    private final MaxAdFormat format;
    private final Map<String, Object> localExtraParameters;

    public C1582c(String str, MaxAdFormat maxAdFormat, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3, JSONArray jSONArray, Context context, C1760n c1760n, AbstractC1558a.a aVar) {
        super("TaskFetchMediatedAd", c1760n, str);
        this.adUnitId = str;
        this.format = maxAdFormat;
        this.localExtraParameters = map;
        this.extraParameters = map2;
        this.alR = map3;
        this.aws = jSONArray;
        this.f5594E = context;
        this.amL = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Fetching next ad for " + this.format.getLabel() + " ad unit " + this.adUnitId);
        }
        C1818v.m10009Fg();
        if (((Boolean) this.sdk.m9165a(C1709b.aOJ)).booleanValue() && AbstractC1812u.m9884Lz()) {
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f(this.tag, "User is connected to a VPN");
            }
        }
        C1720g m9109BR = this.sdk.m9109BR();
        m9109BR.m8783a(C1719f.aTh);
        if (m9109BR.m8785b(C1719f.aSV) == 0) {
            m9109BR.m8786b(C1719f.aSV, System.currentTimeMillis());
        }
        try {
            JSONObject m7658zF = m7658zF();
            HashMap hashMap = new HashMap();
            if (!((Boolean) this.sdk.m9165a(C1709b.aQa)).booleanValue() && !((Boolean) this.sdk.m9165a(C1709b.aPY)).booleanValue()) {
                hashMap.put("rid", UUID.randomUUID().toString());
            }
            if (!((Boolean) this.sdk.m9165a(C1709b.aPL)).booleanValue()) {
                hashMap.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.sdk.getSdkKey());
            }
            if (this.sdk.m9133CE().isEnabled()) {
                hashMap.put("test_mode", "1");
            }
            List<String> m8092xk = this.sdk.m9133CE().m8092xk();
            String str = this.sdk.getSettings().getExtraParameters().get(AppLovinSdkExtraParameterKey.FILTER_AD_NETWORK);
            if (m8092xk != null && !m8092xk.isEmpty()) {
                String m29342m = UByte$$ExternalSyntheticBackport0.m29342m(",", m8092xk);
                hashMap.put("filter_ad_network", m29342m);
                if (!this.sdk.m9133CE().isEnabled()) {
                    hashMap.put("fhkZsVqYC7", "1");
                }
                if (this.sdk.m9133CE().m8091xj()) {
                    hashMap.put("force_ad_network", m29342m);
                }
            } else if (StringUtils.isValidString(str)) {
                hashMap.put("filter_ad_network", str);
            }
            m7646a(m9109BR);
            final C1777c mo9249Ig = C1777c.m9227D(this.sdk).mo9260cX("POST").mo9266l(m7657zE()).mo9259cW(m7655zC()).mo9261cY(m7656zD()).mo9265k(hashMap).mo9250K(m7658zF).mo9257aU(((Boolean) this.sdk.m9165a(C1708a.aKf)).booleanValue()).mo9258ad(new JSONObject()).mo9263gF(((Long) this.sdk.m9165a(C1708a.aJj)).intValue()).mo9262gE(((Integer) this.sdk.m9165a(C1709b.aNP)).intValue()).mo9264gG(((Long) this.sdk.m9165a(C1708a.aJi)).intValue()).mo9251a(C1807p.a.m9843gW(((Integer) this.sdk.m9165a(C1709b.aPR)).intValue())).m9256aT(true).mo9249Ig();
            AbstractC1748w<JSONObject> abstractC1748w = new AbstractC1748w<JSONObject>(mo9249Ig, this.sdk) { // from class: com.applovin.impl.mediation.d.c.1
                @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void mo7545d(JSONObject jSONObject, int i2) {
                    if (i2 != 200) {
                        C1582c.this.m7647e(i2, null);
                        this.sdk.m9156Cs().m9561b(mo9249Ig.m9248zL(), "fetchMediatedAd", i2);
                    } else {
                        JsonUtils.putLong(jSONObject, "ad_fetch_latency_millis", this.aHv.getLatencyMillis());
                        JsonUtils.putLong(jSONObject, "ad_fetch_response_size", this.aHv.m9221HL());
                        C1582c.this.m7648q(jSONObject);
                    }
                }

                @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void mo7542a(int i2, String str2, JSONObject jSONObject) {
                    C1582c.this.m7647e(i2, str2);
                    this.sdk.m9156Cs().m9561b(mo9249Ig.m9248zL(), "fetchMediatedAd", i2);
                }
            };
            abstractC1748w.m8957e(C1708a.aJg);
            abstractC1748w.m8958f(C1708a.aJh);
            this.sdk.m9106BO().m8932b(abstractC1748w);
        } catch (Throwable th) {
            C1820x c1820x3 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10032c(this.tag, "Unable to fetch ad for ad unit " + this.adUnitId, th);
            }
            throw new RuntimeException("Unable to fetch ad: " + th);
        }
    }

    /* renamed from: zC */
    private String m7655zC() {
        return C1636b.m8103b(this.sdk);
    }

    /* renamed from: zD */
    private String m7656zD() {
        return C1636b.m8104c(this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m7648q(JSONObject jSONObject) {
        String label;
        try {
            C1800i.m9693j(jSONObject, this.sdk);
            C1800i.m9692i(jSONObject, this.sdk);
            C1800i.m9694k(jSONObject, this.sdk);
            C1636b.m8106d(jSONObject, this.sdk);
            C1636b.m8108e(jSONObject, this.sdk);
            C1636b.m8109f(jSONObject, this.sdk);
            C1636b.m8110z(jSONObject);
            C1753g.m8987o(this.sdk);
            MaxAdFormat formatFromString = MaxAdFormat.formatFromString(JsonUtils.getString(jSONObject, "ad_format", null));
            if (((Boolean) this.sdk.m9165a(C1709b.aQR)).booleanValue()) {
                if (AbstractC1812u.m9927a(this.format, formatFromString)) {
                    m7649r(jSONObject);
                    return;
                }
                label = formatFromString != null ? formatFromString.getLabel() : "UNKNOWN";
                String str = "Requested ad format " + this.format.getLabel() + " is not compatible with received ad format " + label;
                C1820x.m10024H(this.tag, str);
                this.amL.onAdLoadFailed(this.adUnitId, new MaxAdapterError(MaxAdapterError.INVALID_CONFIGURATION, 0, str));
                this.sdk.m9156Cs().m9558a(C1787r.a.INTEGRATION_ERROR, "incompatible_ad_format", "pubId=" + ((Long) this.sdk.m9165a(C1709b.aKp)) + ",adUnitId=" + this.adUnitId + ",adInstanceFormat=" + this.format.getLabel() + ",adResponseFormat=" + label);
                return;
            }
            if (this.format != formatFromString) {
                label = formatFromString != null ? formatFromString.getLabel() : "UNKNOWN";
                C1820x.m10024H(this.tag, "Ad format requested (" + this.format.getLabel() + ") does not match ad format for ad unit id " + this.adUnitId + " (" + label + ")");
            }
            m7649r(jSONObject);
        } catch (Throwable th) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10032c(this.tag, "Unable to process mediated ad response for ad unit " + this.adUnitId, th);
            }
            throw new RuntimeException("Unable to process ad: " + th);
        }
    }

    /* renamed from: r */
    private void m7649r(JSONObject jSONObject) {
        AbstractRunnableC1729d c1585f;
        if (this.sdk.m9174a(C1708a.aKb, this.format)) {
            c1585f = new C1584e(this.adUnitId, this.format, this.localExtraParameters, jSONObject, this.f5594E, this.sdk, this.amL);
        } else {
            c1585f = new C1585f(this.adUnitId, this.format, this.localExtraParameters, jSONObject, this.f5594E, this.sdk, this.amL);
        }
        this.sdk.m9106BO().m8932b(c1585f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m7647e(int i2, String str) {
        MaxErrorImpl maxErrorImpl;
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10036i(this.tag, "Unable to fetch ad for ad unit " + this.adUnitId + ": server returned " + i2);
        }
        if (i2 == -800) {
            this.sdk.m9109BR().m8783a(C1719f.aTi);
        }
        if (i2 == -1009) {
            maxErrorImpl = new MaxErrorImpl(-1009, str);
        } else if (i2 == -1001) {
            maxErrorImpl = new MaxErrorImpl(-1001, str);
        } else if (StringUtils.isValidString(str)) {
            maxErrorImpl = new MaxErrorImpl(-1000, str);
        } else {
            maxErrorImpl = new MaxErrorImpl(-1);
        }
        C1804m.m9720a(this.amL, this.adUnitId, maxErrorImpl);
    }

    /* renamed from: a */
    private void m7646a(C1720g c1720g) {
        long m8785b = c1720g.m8785b(C1719f.aSV);
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - m8785b > TimeUnit.MINUTES.toMillis(((Integer) this.sdk.m9165a(C1709b.aOk)).intValue())) {
            c1720g.m8786b(C1719f.aSV, currentTimeMillis);
            c1720g.m8787c(C1719f.aSW);
            c1720g.m8787c(C1719f.aSX);
        }
    }

    /* renamed from: zE */
    private Map<String, String> m7657zE() {
        HashMap hashMap = new HashMap(2);
        hashMap.put("AppLovin-Ad-Unit-Id", this.adUnitId);
        hashMap.put("AppLovin-Ad-Format", this.format.getLabel());
        CollectionUtils.putObjectToStringIfValid("AppLovin-Retry-Attempt", this.extraParameters.get("retry_attempt"), hashMap);
        CollectionUtils.putObjectToStringIfValid("AppLovin-Retry-Delay-Sec", this.extraParameters.get("retry_delay_sec"), hashMap);
        return hashMap;
    }

    /* renamed from: zF */
    private JSONObject m7658zF() throws JSONException {
        Map<String, Object> m9449a;
        if (this.sdk.m9112BV() != null) {
            m9449a = this.sdk.m9112BV().m9463a(null, false, true);
        } else {
            m9449a = this.sdk.m9110BS().m9449a(null, false, true);
        }
        m9449a.putAll(this.alR);
        JSONObject jSONObject = new JSONObject(m9449a);
        m7652u(jSONObject);
        m7651t(jSONObject);
        m7650s(jSONObject);
        m7653v(jSONObject);
        m7654w(jSONObject);
        return jSONObject;
    }

    /* renamed from: s */
    private void m7650s(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("disabled", new JSONArray((Collection) this.sdk.m9160Cw().m8126tZ()));
            jSONObject2.put("installed", C1637c.m8117f(this.sdk));
            jSONObject2.put("initialized", this.sdk.m9161Cx().m8102tW());
            jSONObject2.put("initialized_classnames", new JSONArray((Collection) this.sdk.m9161Cx().m8101tV().keySet()));
            jSONObject2.put("loaded_classnames", new JSONArray((Collection) this.sdk.m9160Cw().m8124tX()));
            jSONObject2.put("failed_classnames", new JSONArray((Collection) this.sdk.m9160Cw().m8125tY()));
            jSONObject.put("adapters_info", jSONObject2);
        } catch (Exception e2) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10032c(this.tag, "Failed to populate adapter classNames", e2);
            }
            throw new RuntimeException("Failed to populate classNames: " + e2);
        }
    }

    /* renamed from: t */
    private void m7651t(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = this.aws;
        if (jSONArray != null) {
            jSONObject.put("signal_data", jSONArray);
        }
    }

    /* renamed from: u */
    private void m7652u(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ad_unit_id", this.adUnitId);
        jSONObject2.put("ad_format", this.format.getLabel());
        Map map = CollectionUtils.map(this.extraParameters);
        C1821y.a m10038cK = this.sdk.m9131CC().m10038cK(this.adUnitId);
        if (m10038cK != null) {
            if (Boolean.parseBoolean(this.sdk.getSettings().getExtraParameters().get(AppLovinSdkExtraParameterKey.ENABLE_SEQUENTIAL_CACHING))) {
                map.put("previous_winning_network", "APPLOVIN_NETWORK");
                map.put("previous_winning_network_name", "AppLovin");
            } else {
                map.put("previous_winning_network", m10038cK.m10046yA());
                map.put("previous_winning_network_name", m10038cK.getNetworkName());
                CollectionUtils.putStringIfValid("second_previous_winning_network", m10038cK.m10043Fo(), map);
                CollectionUtils.putStringIfValid("second_previous_winning_network_name", m10038cK.m10044Fp(), map);
            }
        }
        jSONObject2.put("extra_parameters", CollectionUtils.toJson(map));
        jSONObject.put("ad_info", jSONObject2);
    }

    /* renamed from: v */
    private void m7653v(JSONObject jSONObject) {
        JSONObject andResetCustomPostBodyData = this.sdk.m9162Cy().getAndResetCustomPostBodyData();
        if (andResetCustomPostBodyData == null || !AbstractC1812u.m9936ak(C1760n.getApplicationContext())) {
            return;
        }
        JsonUtils.putAll(jSONObject, andResetCustomPostBodyData);
    }

    /* renamed from: w */
    private void m7654w(JSONObject jSONObject) {
        JsonUtils.putObject(jSONObject, "sdk_extra_parameters", new JSONObject(this.sdk.getSettings().getExtraParameters()));
    }
}
