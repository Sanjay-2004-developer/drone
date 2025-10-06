package com.applovin.impl.mediation.p077b;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.applovin.impl.mediation.C1639g;
import com.applovin.impl.mediation.p076a.C1545c;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1708a;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.b.a */
/* loaded from: classes.dex */
public abstract class AbstractC1561a extends C1566f implements MaxAd {

    /* renamed from: Y */
    private final int f5590Y;
    private final String apj;
    private final AtomicBoolean auu;
    private final AtomicBoolean auv;
    protected C1639g auw;
    private String aux;
    private C1545c auy;
    private String loadTag;
    private long requestLatencyMillis;
    private MaxAdWaterfallInfo waterfall;

    /* renamed from: k */
    public abstract AbstractC1561a mo7405k(C1639g c1639g);

    /* renamed from: ah */
    public int m7401ah() {
        return this.f5590Y;
    }

    /* renamed from: a */
    public static AbstractC1561a m7398a(int i2, Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, C1760n c1760n) {
        String string = JsonUtils.getString(jSONObject2, "ad_format", null);
        MaxAdFormat formatFromString = MaxAdFormat.formatFromString(string);
        Objects.requireNonNull(formatFromString, "Invalid ad format for string: " + string);
        if (formatFromString.isAdViewAd()) {
            return new C1562b(i2, map, jSONObject, jSONObject2, c1760n);
        }
        if (formatFromString == MaxAdFormat.NATIVE) {
            return new C1564d(i2, map, jSONObject, jSONObject2, c1760n);
        }
        if (formatFromString.isFullscreenAd()) {
            return new C1563c(i2, map, jSONObject, jSONObject2, c1760n);
        }
        throw new IllegalArgumentException("Unsupported ad format: " + string);
    }

    protected AbstractC1561a(int i2, Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, C1639g c1639g, C1760n c1760n) {
        super(map, jSONObject, jSONObject2, c1760n);
        this.auu = new AtomicBoolean();
        this.auv = new AtomicBoolean();
        this.f5590Y = i2;
        this.auw = c1639g;
        this.apj = c1639g != null ? c1639g.getAdapterVersion() : null;
    }

    /* renamed from: xs */
    public String m7422xs() {
        return getStringFromAdObject("bcode", "");
    }

    /* renamed from: xt */
    public long m7423xt() {
        return getLongFromAdObject("bwt_ms", ((Long) this.sdk.m9165a(C1708a.aKc)).longValue());
    }

    /* renamed from: xu */
    public long m7424xu() {
        return getLongFromAdObject("twt_ms", ((Long) this.sdk.m9165a(C1708a.aKd)).longValue());
    }

    public void setWaterfall(MaxAdWaterfallInfo maxAdWaterfallInfo) {
        this.waterfall = maxAdWaterfallInfo;
    }

    @Override // com.applovin.mediation.MaxAd
    public MaxAdWaterfallInfo getWaterfall() {
        return this.waterfall;
    }

    public void setRequestLatencyMillis(long j2) {
        this.requestLatencyMillis = j2;
    }

    @Override // com.applovin.mediation.MaxAd
    public long getRequestLatencyMillis() {
        return this.requestLatencyMillis;
    }

    public void setLoadTag(String str) {
        this.loadTag = str;
    }

    public String getLoadTag() {
        return this.loadTag;
    }

    /* renamed from: bV */
    public void m7402bV(String str) {
        this.aux = str;
    }

    @Override // com.applovin.mediation.MaxAd
    public String getAdReviewCreativeId() {
        return this.aux;
    }

    @Override // com.applovin.mediation.MaxAd
    public MaxAdFormat getFormat() {
        return MaxAdFormat.formatFromString(getStringFromAdObject("ad_format", getStringFromFullResponse("ad_format", null)));
    }

    @Override // com.applovin.mediation.MaxAd
    public AppLovinSdkUtils.Size getSize() {
        int intFromAdObject = getIntFromAdObject("ad_width", -3);
        int intFromAdObject2 = getIntFromAdObject("ad_height", -3);
        if (intFromAdObject == -3 || intFromAdObject2 == -3) {
            return getFormat().getSize();
        }
        return new AppLovinSdkUtils.Size(intFromAdObject, intFromAdObject2);
    }

    @Override // com.applovin.mediation.MaxAd
    public String getNetworkName() {
        return getStringFromAdObject("network_name", "");
    }

    @Override // com.applovin.mediation.MaxAd
    public String getNetworkPlacement() {
        return StringUtils.emptyIfNull(getThirdPartyAdPlacementId());
    }

    @Override // com.applovin.mediation.MaxAd
    public String getCreativeId() {
        return getStringFromAdObject(CampaignEx.JSON_KEY_CREATIVE_ID, null);
    }

    @Override // com.applovin.mediation.MaxAd
    public double getRevenue() {
        if (((Boolean) this.sdk.m9165a(C1708a.aJZ)).booleanValue() && getFormat().isFullscreenAd() && !m7419xO().get()) {
            this.sdk.m9105BN();
            if (!C1820x.m10022Fn()) {
                return 0.0d;
            }
            this.sdk.m9105BN().m10036i("MediatedAd", "Attempting to retrieve revenue when not available yet");
            return 0.0d;
        }
        return JsonUtils.getDouble(getJsonObjectFromAdObject("revenue_parameters", null), ImpressionData.IMPRESSION_DATA_KEY_REVENUE, -1.0d);
    }

    @Override // com.applovin.mediation.MaxAd
    public String getRevenuePrecision() {
        return JsonUtils.getString(getJsonObjectFromAdObject("revenue_parameters", null), ImpressionData.IMPRESSION_DATA_KEY_PRECISION, "");
    }

    @Override // com.applovin.mediation.MaxAd
    public String getDspName() {
        return getStringFromAdObject("dsp_name", null);
    }

    @Override // com.applovin.mediation.MaxAd
    public String getDspId() {
        return getStringFromAdObject("dsp_id", null);
    }

    @Override // com.applovin.mediation.MaxAd
    public String getAdValue(String str) {
        return getAdValue(str, null);
    }

    @Override // com.applovin.mediation.MaxAd
    public String getAdValue(String str, String str2) {
        JSONObject m7426xw = m7426xw();
        if (m7426xw.has(str)) {
            return JsonUtils.getString(m7426xw, str, str2);
        }
        Bundle serverParameters = getServerParameters();
        if (serverParameters.containsKey(str)) {
            return serverParameters.getString(str);
        }
        JSONObject m7427xx = m7427xx();
        if (m7427xx.has(str)) {
            return JsonUtils.getString(m7427xx, str, str2);
        }
        return getStringFromAdObject(str, str2);
    }

    /* renamed from: xv */
    public double m7425xv() {
        return m7469a("price", -1.0f);
    }

    /* renamed from: g */
    public void m7403g(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        JSONObject m7426xw = m7426xw();
        JsonUtils.putAll(m7426xw, jSONObject);
        m7472a("ad_values", m7426xw);
    }

    /* renamed from: h */
    public void m7404h(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        JSONObject m7427xx = m7427xx();
        JsonUtils.putAll(m7427xx, jSONObject);
        m7472a("publisher_extra_info", m7427xx);
    }

    /* renamed from: xw */
    public JSONObject m7426xw() {
        return getJsonObjectFromAdObject("ad_values", new JSONObject());
    }

    /* renamed from: xx */
    public JSONObject m7427xx() {
        return getJsonObjectFromAdObject("publisher_extra_info", new JSONObject());
    }

    /* renamed from: xy */
    public JSONObject m7428xy() {
        return getJsonObjectFromAdObject("revenue_parameters", new JSONObject());
    }

    /* renamed from: xz */
    public String m7429xz() {
        return JsonUtils.getString(m7428xy(), "revenue_event", "");
    }

    /* renamed from: xA */
    public String m7406xA() {
        return getStringFromFullResponse("event_id", "");
    }

    /* renamed from: xB */
    public String m7407xB() {
        return getStringFromAdObject("adomain", null);
    }

    public boolean isReady() {
        C1639g c1639g = this.auw;
        return c1639g != null && c1639g.isEnabled() && this.auw.m8182ug();
    }

    /* renamed from: xC */
    public C1639g m7408xC() {
        return this.auw;
    }

    public String getAdapterVersion() {
        return this.apj;
    }

    public Bundle getCredentials() {
        JSONObject jsonObjectFromAdObject;
        if (m7476bX("credentials")) {
            jsonObjectFromAdObject = getJsonObjectFromAdObject("credentials", new JSONObject());
        } else {
            jsonObjectFromAdObject = getJsonObjectFromAdObject("server_parameters", new JSONObject());
            JsonUtils.putString(jsonObjectFromAdObject, FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER, getThirdPartyAdPlacementId());
        }
        return JsonUtils.toBundle(jsonObjectFromAdObject);
    }

    public String getBidResponse() {
        return getStringFromAdObject("bid_response", null);
    }

    public boolean isBidding() {
        return StringUtils.isValidString(getBidResponse());
    }

    public long getBidExpirationMillis() {
        return getLongFromAdObject("bid_expiration_ms", BundleUtils.getLong("bid_expiration_ms", -1L, getServerParameters()));
    }

    /* renamed from: xD */
    public boolean m7409xD() {
        return m7473b("is_js_tag_ad", (Boolean) false).booleanValue();
    }

    /* renamed from: xE */
    public MaxAdFormat m7410xE() {
        String stringFromAdObject = getStringFromAdObject("haf", null);
        if (StringUtils.isValidString(stringFromAdObject)) {
            return MaxAdFormat.formatFromString(stringFromAdObject);
        }
        return null;
    }

    /* renamed from: xF */
    public boolean m7411xF() {
        return m7410xE() != null;
    }

    /* renamed from: xG */
    public C1545c m7412xG() {
        C1545c c1545c = this.auy;
        if (c1545c != null) {
            return c1545c;
        }
        C1545c c1545c2 = new C1545c(getJsonObjectFromAdObject("hybrid_ad_config", null));
        this.auy = c1545c2;
        return c1545c2;
    }

    public View getAdView() {
        C1639g c1639g;
        if (!isReady() || (c1639g = this.auw) == null) {
            return null;
        }
        return c1639g.m8177ub();
    }

    @Override // com.applovin.mediation.MaxAd
    public MaxNativeAd getNativeAd() {
        C1639g c1639g = this.auw;
        if (c1639g != null) {
            return c1639g.m8178uc();
        }
        return null;
    }

    public String getThirdPartyAdPlacementId() {
        return getStringFromAdObject("third_party_ad_placement_id", null);
    }

    /* renamed from: xH */
    public String m7413xH() {
        return getStringFromFullResponse("waterfall_name", "");
    }

    /* renamed from: xI */
    public String m7414xI() {
        return getStringFromFullResponse("waterfall_test_name", "");
    }

    /* renamed from: xJ */
    public long m7415xJ() {
        if (m7399xK() > 0) {
            return m7417xM() - m7399xK();
        }
        return -1L;
    }

    /* renamed from: xK */
    private long m7399xK() {
        return getLongFromAdObject("load_started_time_ms", 0L);
    }

    /* renamed from: xL */
    public void m7416xL() {
        m7481e("load_started_time_ms", SystemClock.elapsedRealtime());
    }

    /* renamed from: xM */
    public long m7417xM() {
        return getLongFromAdObject("load_completed_time_ms", 0L);
    }

    /* renamed from: xN */
    public void m7418xN() {
        m7481e("load_completed_time_ms", SystemClock.elapsedRealtime());
    }

    /* renamed from: xO */
    public AtomicBoolean m7419xO() {
        return this.auu;
    }

    /* renamed from: xP */
    public AtomicBoolean m7420xP() {
        return this.auv;
    }

    /* renamed from: xQ */
    public void m7421xQ() {
        this.auw = null;
        this.waterfall = null;
    }

    /* renamed from: S */
    public void m7400S(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (bundle.containsKey("ad_values")) {
            m7403g(BundleUtils.toJSONObject(bundle.getBundle("ad_values")));
        }
        if (bundle.containsKey(CampaignEx.JSON_KEY_CREATIVE_ID) && !m7476bX(CampaignEx.JSON_KEY_CREATIVE_ID)) {
            m7483x(CampaignEx.JSON_KEY_CREATIVE_ID, BundleUtils.getString(CampaignEx.JSON_KEY_CREATIVE_ID, bundle));
        }
        if (bundle.containsKey("ad_width") && !m7476bX("ad_width") && bundle.containsKey("ad_height") && !m7476bX("ad_height")) {
            int i2 = BundleUtils.getInt("ad_width", bundle);
            int i3 = BundleUtils.getInt("ad_height", bundle);
            m7480d("ad_width", i2);
            m7480d("ad_height", i3);
        }
        if (bundle.containsKey("publisher_extra_info")) {
            m7404h(BundleUtils.toJSONObject(bundle.getBundle("publisher_extra_info")));
        }
    }

    @Override // com.applovin.impl.mediation.p077b.C1566f
    public String toString() {
        return "MediatedAd{thirdPartyAdPlacementId=" + getThirdPartyAdPlacementId() + ", adUnitId=" + getAdUnitId() + ", format=" + getFormat().getLabel() + ", networkName='" + getNetworkName() + "'}";
    }
}
