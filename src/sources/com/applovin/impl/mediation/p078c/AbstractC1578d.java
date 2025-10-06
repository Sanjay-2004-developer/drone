package com.applovin.impl.mediation.p078c;

import androidx.core.app.NotificationCompat;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p105e.AbstractRunnableC1729d;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.vungle.ads.internal.model.AdPayload;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.c.d */
/* loaded from: classes.dex */
public abstract class AbstractC1578d extends AbstractRunnableC1729d {
    private static JSONObject avH;
    private static JSONObject avI;
    private static JSONObject avJ;
    protected final JSONObject avK;
    private final AppLovinAdSize avL;
    private final AppLovinAdType avM;
    protected String avN;
    protected final MaxAdFormat format;
    protected final MaxAdapterResponseParameters parameters;
    protected final C1760n sdk;

    /* renamed from: zv */
    protected abstract JSONObject mo7548zv();

    public AbstractC1578d(String str, JSONObject jSONObject, MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, C1760n c1760n) {
        super(str, c1760n);
        this.avK = jSONObject;
        this.parameters = maxAdapterResponseParameters;
        this.format = maxAdFormat;
        this.sdk = c1760n;
        this.avL = m7599d(maxAdFormat);
        this.avM = m7601e(maxAdFormat);
    }

    /* renamed from: o */
    protected JSONObject m7608o(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putString(jSONObject2, "ad_size", this.avL.toString());
        JsonUtils.putString(jSONObject2, "ad_type", this.avM.toString());
        JsonUtils.putString(jSONObject2, "dsp_name", this.avN);
        JsonUtils.putInt(jSONObject2, "status", 200);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObject);
        JsonUtils.putJsonArray(jSONObject2, CampaignUnit.JSON_KEY_ADS, jSONArray);
        return jSONObject2;
    }

    /* renamed from: a */
    protected JSONObject m7607a(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject m7603zw = m7603zw();
        JsonUtils.putAll(m7603zw, JsonUtils.deserialize(this.parameters.getServerParameters().getString("ad_object")));
        JsonUtils.putString(m7603zw, "html", str);
        JsonUtils.putJSONObject(m7603zw, "click_tracking_urls", jSONObject);
        JsonUtils.putJSONObject(m7603zw, "imp_urls", jSONObject2);
        return m7603zw;
    }

    /* renamed from: a */
    protected JSONObject m7606a(C1570a c1570a) {
        JSONObject m7604zx = m7604zx();
        JsonUtils.putAll(m7604zx, JsonUtils.deserialize(this.parameters.getServerParameters().getString("ad_object")));
        JsonUtils.putJSONObject(m7604zx, "ortb_response", m7597b(c1570a));
        return m7604zx;
    }

    /* renamed from: zw */
    private JSONObject m7603zw() {
        JSONObject jSONObject = avH;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putInt(jSONObject2, "ad_id", 0);
        JsonUtils.putString(jSONObject2, "base_url", AdPayload.FILE_SCHEME);
        JsonUtils.putString(jSONObject2, "graphic_background_color", "#000000");
        JsonUtils.putBoolean(jSONObject2, "lock_current_orientation", true);
        JsonUtils.putBoolean(jSONObject2, "omsdk_enabled", false);
        JsonUtils.putBoolean(jSONObject2, "playback_requires_user_action", true);
        JsonUtils.putString(jSONObject2, "presentation_mode", "activity");
        JsonUtils.putBoolean(jSONObject2, "unhide_adview_on_render", true);
        JsonUtils.putJSONObject(jSONObject2, "web_view_settings", m7605zy());
        avH = jSONObject2;
        return jSONObject2;
    }

    /* renamed from: zx */
    private JSONObject m7604zx() {
        JSONObject jSONObject = avI;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putInt(jSONObject2, "ad_id", 0);
        JsonUtils.putBoolean(jSONObject2, "uerp", true);
        JsonUtils.putString(jSONObject2, "presentation_mode", "activity");
        JsonUtils.putJSONObject(jSONObject2, "web_view_settings", m7605zy());
        avI = jSONObject2;
        return jSONObject2;
    }

    /* renamed from: b */
    private JSONObject m7597b(C1570a c1570a) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putJsonArray(jSONObject, "assets", m7598c(c1570a));
        JsonUtils.putJSONObject(jSONObject, "link", m7600d(c1570a));
        JsonUtils.putJsonArray(jSONObject, "eventtrackers", m7602e(c1570a));
        JsonUtils.putString(jSONObject, "ver", c1570a.getVersion());
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putJSONObject(jSONObject2, "native", jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        JsonUtils.putString(jSONObject3, "version", c1570a.getVersion());
        JsonUtils.putJSONObject(jSONObject3, "value", jSONObject2);
        return jSONObject3;
    }

    /* renamed from: c */
    private JSONArray m7598c(C1570a c1570a) {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putInt(jSONObject, "id", 1);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putString(jSONObject2, "text", c1570a.getTitle());
        JsonUtils.putJSONObject(jSONObject, "title", jSONObject2);
        jSONArray.put(jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        JsonUtils.putInt(jSONObject3, "id", 8);
        JSONObject jSONObject4 = new JSONObject();
        JsonUtils.putString(jSONObject4, "value", c1570a.getAdvertiser());
        JsonUtils.putJSONObject(jSONObject3, "data", jSONObject4);
        jSONArray.put(jSONObject3);
        JSONObject jSONObject5 = new JSONObject();
        JsonUtils.putInt(jSONObject5, "id", 4);
        JSONObject jSONObject6 = new JSONObject();
        JsonUtils.putString(jSONObject6, "value", c1570a.getBody());
        JsonUtils.putJSONObject(jSONObject5, "data", jSONObject6);
        jSONArray.put(jSONObject5);
        if (StringUtils.isValidString(c1570a.m7519zb())) {
            JSONObject jSONObject7 = new JSONObject();
            JsonUtils.putInt(jSONObject7, "id", 2);
            JSONObject jSONObject8 = new JSONObject();
            JsonUtils.putString(jSONObject8, "url", c1570a.m7519zb());
            JsonUtils.putInt(jSONObject8, "w", c1570a.m7520zc());
            JsonUtils.putInt(jSONObject8, ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, c1570a.m7521zd());
            JsonUtils.putJSONObject(jSONObject7, "img", jSONObject8);
            jSONArray.put(jSONObject7);
        }
        return jSONArray;
    }

    /* renamed from: d */
    private JSONObject m7600d(C1570a c1570a) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "url", c1570a.m7522ze());
        JsonUtils.putJsonArray(jSONObject, "clicktrackers", c1570a.m7523zf());
        return jSONObject;
    }

    /* renamed from: e */
    private JSONArray m7602e(C1570a c1570a) {
        JSONArray jSONArray = new JSONArray();
        for (String str : c1570a.m7525zh()) {
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putString(jSONObject, "url", str);
            JsonUtils.putInt(jSONObject, NotificationCompat.CATEGORY_EVENT, 1);
            JsonUtils.putInt(jSONObject, "method", 1);
            jSONArray.put(jSONObject);
        }
        for (String str2 : c1570a.m7524zg()) {
            JSONObject jSONObject2 = new JSONObject();
            JsonUtils.putString(jSONObject2, "url", str2);
            JsonUtils.putInt(jSONObject2, "type", 1);
            JsonUtils.putInt(jSONObject2, "method", 2);
            jSONArray.put(jSONObject2);
        }
        return jSONArray;
    }

    /* renamed from: d */
    private static AppLovinAdSize m7599d(MaxAdFormat maxAdFormat) {
        if (maxAdFormat.isFullscreenAd()) {
            return AppLovinAdSize.INTERSTITIAL;
        }
        if (MaxAdFormat.BANNER == maxAdFormat) {
            return AppLovinAdSize.BANNER;
        }
        if (MaxAdFormat.LEADER == maxAdFormat) {
            return AppLovinAdSize.LEADER;
        }
        if (MaxAdFormat.MREC == maxAdFormat) {
            return AppLovinAdSize.MREC;
        }
        if (MaxAdFormat.NATIVE == maxAdFormat) {
            return AppLovinAdSize.NATIVE;
        }
        throw new IllegalArgumentException("Unsupported ad format: " + maxAdFormat);
    }

    /* renamed from: e */
    private static AppLovinAdType m7601e(MaxAdFormat maxAdFormat) {
        if (maxAdFormat.isAdViewAd() || MaxAdFormat.INTERSTITIAL == maxAdFormat) {
            return AppLovinAdType.REGULAR;
        }
        if (MaxAdFormat.NATIVE == maxAdFormat) {
            return AppLovinAdType.NATIVE;
        }
        if (MaxAdFormat.REWARDED == maxAdFormat) {
            return AppLovinAdType.INCENTIVIZED;
        }
        if (MaxAdFormat.REWARDED_INTERSTITIAL == maxAdFormat) {
            return AppLovinAdType.AUTO_INCENTIVIZED;
        }
        if (MaxAdFormat.APP_OPEN == maxAdFormat) {
            return AppLovinAdType.APP_OPEN;
        }
        throw new IllegalArgumentException("Unsupported ad format: " + maxAdFormat);
    }

    /* renamed from: zy */
    private static JSONObject m7605zy() {
        JSONObject jSONObject = avJ;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putBoolean(jSONObject2, "allow_file_access", true);
        avJ = jSONObject2;
        return jSONObject2;
    }
}
