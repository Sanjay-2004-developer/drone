package com.applovin.impl.mediation.p078c.p080b;

import android.net.Uri;
import android.webkit.URLUtil;
import com.amazon.device.ads.DTBMetricsConfiguration;
import com.applovin.impl.mediation.p078c.AbstractC1573b;
import com.applovin.impl.mediation.p078c.C1577c;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.network.C1777c;
import com.applovin.impl.sdk.p105e.AbstractC1748w;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.c.b.a */
/* loaded from: classes.dex */
public class C1574a extends AbstractC1573b {
    public static final Uri avZ = Uri.parse("https://api.taboola.com/");
    private final String avO;
    private String avR;
    private final Uri awa;
    private final Map<String, Object> awb;
    private String awc;

    public C1574a(String str, String str2, String str3, C1760n c1760n) {
        super("TaboolaApiService", c1760n);
        this.avR = C7198a.a.f17408e;
        this.awc = "";
        this.avO = str;
        this.awa = Uri.withAppendedPath(URLUtil.isValidUrl(str3) ? Uri.parse(str3) : avZ, "2.0/json/" + str2);
        HashMap hashMap = new HashMap(3);
        this.awb = hashMap;
        hashMap.put("type", DTBMetricsConfiguration.APSMETRICS_LEVEL2_KEY);
        hashMap.put(DTBMetricsConfiguration.APSMETRICS_APIKEY, str);
        hashMap.put("origin", "SERVER");
    }

    /* renamed from: a */
    public void m7574a(MaxAdapterInitializationParameters maxAdapterInitializationParameters, InterfaceC1575b interfaceC1575b) {
        String str = (String) this.sdk.m9177b(C1577c.avE, null, this.avw);
        Long l2 = (Long) this.sdk.m9177b(C1577c.avF, null, this.avw);
        if (!StringUtils.isValidString(str) || l2 == null) {
            m7566a(interfaceC1575b);
        } else if (maxAdapterInitializationParameters.getServerParameters().getLong("user_id_expiration_millis", TimeUnit.DAYS.toMillis(30L)) - (System.currentTimeMillis() - l2.longValue()) > TimeUnit.HOURS.toMillis(1L)) {
            this.awc = str;
            interfaceC1575b.onInitialized(true, null);
        } else {
            m7566a(interfaceC1575b);
        }
    }

    /* renamed from: a */
    public void m7575a(final MaxAdapterResponseParameters maxAdapterResponseParameters, final AppLovinNativeAdLoadListener appLovinNativeAdLoadListener) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putJSONObject(jSONObject, MBridgeConstans.DYNAMIC_VIEW_WX_APP, new JSONObject(this.awb));
        JsonUtils.putJSONObject(jSONObject, "consent", m7573zA());
        JsonUtils.putJSONObject(jSONObject, "user", m7565a(maxAdapterResponseParameters));
        JsonUtils.putJSONObject(jSONObject, "source", m7569b(maxAdapterResponseParameters));
        JsonUtils.putJSONObject(jSONObject, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, m7571c(maxAdapterResponseParameters));
        JsonUtils.putJsonArray(jSONObject, "placements", m7572d(maxAdapterResponseParameters));
        this.sdk.m9106BO().m8932b(new AbstractC1748w<JSONObject>(C1777c.m9227D(this.sdk).mo9259cW(this.awa.toString() + "/recommendations.get").mo9260cX("POST").mo9250K(jSONObject).mo9258ad(new JSONObject()).mo9255aS(false).mo9257aU(false).mo9249Ig(), this.sdk) { // from class: com.applovin.impl.mediation.c.b.a.1
            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7545d(JSONObject jSONObject2, int i2) {
                if (i2 == 200 && jSONObject2 != null) {
                    C1574a.this.avR = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject2, "user", new JSONObject()), "session", "");
                    this.sdk.m9106BO().m8932b(new C1576c(jSONObject2, maxAdapterResponseParameters, MaxAdFormat.NATIVE, appLovinNativeAdLoadListener, this.sdk));
                    return;
                }
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i(this.tag, "Unable to fetch " + maxAdapterResponseParameters.getThirdPartyAdPlacementId() + " Taboola ad: server returned " + i2);
                }
                appLovinNativeAdLoadListener.onNativeAdLoadFailed(new AppLovinError(i2, "Taboola server returned with code: " + jSONObject2));
            }

            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7542a(int i2, String str, JSONObject jSONObject2) {
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i(this.tag, "Unable to fetch " + maxAdapterResponseParameters.getThirdPartyAdPlacementId() + " Taboola ad: server returned " + i2);
                }
                appLovinNativeAdLoadListener.onNativeAdLoadFailed(new AppLovinError(i2, "Taboola server returned with code: " + jSONObject2));
            }
        });
    }

    /* renamed from: a */
    private void m7566a(final InterfaceC1575b interfaceC1575b) {
        HashMap hashMap = new HashMap(2);
        hashMap.put("app.type", DTBMetricsConfiguration.APSMETRICS_LEVEL2_KEY);
        hashMap.put("app.apikey", this.avO);
        this.sdk.m9106BO().m8932b(new AbstractC1748w<JSONObject>(C1777c.m9227D(this.sdk).mo9259cW(this.awa.toString() + "/user.sync").mo9260cX("GET").mo9265k(hashMap).mo9258ad(new JSONObject()).mo9255aS(false).mo9257aU(false).mo9249Ig(), this.sdk) { // from class: com.applovin.impl.mediation.c.b.a.2
            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7545d(JSONObject jSONObject, int i2) {
                if (i2 == 200 && jSONObject != null) {
                    C1574a.this.awc = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject, "user", new JSONObject()), "id", "");
                    this.sdk.m9170a(C1577c.avE, (C1577c<String>) C1574a.this.awc, C1574a.this.avw);
                    this.sdk.m9170a(C1577c.avF, (C1577c<Long>) Long.valueOf(System.currentTimeMillis()), C1574a.this.avw);
                    interfaceC1575b.onInitialized(true, null);
                    return;
                }
                String str = "Unable to fetch user id. Server returned " + i2;
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i(this.tag, str);
                }
                interfaceC1575b.onInitialized(false, str);
            }

            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7542a(int i2, String str, JSONObject jSONObject) {
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i(this.tag, "Unable to fetch user id. Server returned " + i2);
                }
                interfaceC1575b.onInitialized(false, str);
            }
        });
    }

    /* renamed from: zA */
    private JSONObject m7573zA() {
        Map<String, Object> m9443Db;
        JSONObject jSONObject = new JSONObject();
        if (this.sdk.m9112BV() != null) {
            m9443Db = this.sdk.m9112BV().m9460DI();
        } else {
            m9443Db = this.sdk.m9110BS().m9443Db();
        }
        Object obj = m9443Db.get("IABTCF_gdprApplies");
        if (obj != null) {
            JsonUtils.putObject(jSONObject, "gdpr_applies", obj);
            JsonUtils.putString(jSONObject, "daisyBit", String.valueOf(m9443Db.get("IABTCF_TCString")));
        }
        return jSONObject;
    }

    /* renamed from: a */
    private JSONObject m7565a(MaxAdapterResponseParameters maxAdapterResponseParameters) {
        Map<String, Object> m9438CV;
        if (this.sdk.m9112BV() != null) {
            m9438CV = this.sdk.m9112BV().m9458CV();
        } else {
            m9438CV = this.sdk.m9110BS().m9438CV();
        }
        String valueOf = String.valueOf(m9438CV.get(C6894a.f14633R));
        String valueOf2 = String.valueOf(m9438CV.get("idfa"));
        String str = this.avR;
        Map<String, Object> localExtraParameters = maxAdapterResponseParameters.getLocalExtraParameters();
        if (localExtraParameters.containsKey("taboola_session")) {
            Object obj = localExtraParameters.get("taboola_session");
            if (obj instanceof String) {
                str = (String) obj;
            }
        }
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "session", str);
        if (valueOf == null) {
            valueOf = "";
        }
        JsonUtils.putString(jSONObject, "agent", valueOf);
        if (valueOf2 == null) {
            valueOf2 = "";
        }
        JsonUtils.putString(jSONObject, C7198a.h.f17559G, valueOf2);
        JsonUtils.putString(jSONObject, "id", this.awc);
        JsonUtils.putString(jSONObject, "realip", maxAdapterResponseParameters.getServerParameters().getString("s2s_ip", ""));
        return jSONObject;
    }

    /* renamed from: b */
    private JSONObject m7569b(MaxAdapterResponseParameters maxAdapterResponseParameters) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "type", maxAdapterResponseParameters.getCustomParameters().getString("source_type", ""));
        JsonUtils.putString(jSONObject, "id", maxAdapterResponseParameters.getCustomParameters().getString("source_id", ""));
        JsonUtils.putString(jSONObject, "url", maxAdapterResponseParameters.getCustomParameters().getString("source_url", ""));
        return jSONObject;
    }

    /* renamed from: c */
    private JSONObject m7571c(MaxAdapterResponseParameters maxAdapterResponseParameters) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "id", m7564a(maxAdapterResponseParameters, "taboola_view_id", ""));
        return jSONObject;
    }

    /* renamed from: d */
    private JSONArray m7572d(MaxAdapterResponseParameters maxAdapterResponseParameters) {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "name", maxAdapterResponseParameters.getThirdPartyAdPlacementId());
        JsonUtils.putInt(jSONObject, "recCount", 1);
        JsonUtils.putString(jSONObject, "organicType", maxAdapterResponseParameters.getCustomParameters().getString("placement_type", "MIX"));
        Map<String, Object> localExtraParameters = maxAdapterResponseParameters.getLocalExtraParameters();
        if (localExtraParameters.containsKey("taboola_thumbnail_height") && localExtraParameters.containsKey("taboola_thumbnail_width")) {
            Integer m7561a = m7561a(maxAdapterResponseParameters, "taboola_thumbnail_height", (Integer) 0);
            Integer m7561a2 = m7561a(maxAdapterResponseParameters, "taboola_thumbnail_width", (Integer) 0);
            if (m7561a.intValue() > 0 && m7561a2.intValue() > 0) {
                JSONObject jSONObject2 = new JSONObject();
                JsonUtils.putInt(jSONObject2, "width", m7561a.intValue());
                JsonUtils.putInt(jSONObject2, "height", m7561a2.intValue());
                JsonUtils.putJSONObject(jSONObject, "thumbnail", jSONObject2);
            }
        }
        jSONArray.put(jSONObject);
        return jSONArray;
    }

    /* renamed from: a */
    private String m7564a(MaxAdapterResponseParameters maxAdapterResponseParameters, String str, String str2) {
        if (maxAdapterResponseParameters.getLocalExtraParameters().containsKey(str)) {
            Object obj = maxAdapterResponseParameters.getLocalExtraParameters().get(str);
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return maxAdapterResponseParameters.getCustomParameters().getString(str, str2);
    }

    /* renamed from: a */
    private Integer m7561a(MaxAdapterResponseParameters maxAdapterResponseParameters, String str, Integer num) {
        if (maxAdapterResponseParameters.getLocalExtraParameters().containsKey(str)) {
            Object obj = maxAdapterResponseParameters.getLocalExtraParameters().get(str);
            if (obj instanceof Integer) {
                return (Integer) obj;
            }
        }
        return Integer.valueOf(maxAdapterResponseParameters.getCustomParameters().getInt(str, num.intValue()));
    }
}
