package com.applovin.impl.mediation.p078c;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.preference.PreferenceManager;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.amazon.device.ads.DtbConstants;
import com.applovin.impl.privacy.C1645a;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.network.C1777c;
import com.applovin.impl.sdk.p103c.C1711d;
import com.applovin.impl.sdk.p103c.C1712e;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.applovin.impl.mediation.c.b */
/* loaded from: classes.dex */
public abstract class AbstractC1573b {
    private static JSONObject avv;
    protected final SharedPreferences avw = PreferenceManager.getDefaultSharedPreferences(C1760n.getApplicationContext());
    protected final C1760n sdk;
    protected final String tag;

    protected AbstractC1573b(String str, C1760n c1760n) {
        this.tag = str;
        this.sdk = c1760n;
    }

    /* renamed from: a */
    public C1777c m7557a(String str, String str2, MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, a aVar, Map<String, String> map, boolean z, C1760n c1760n) {
        Map<String, Object> m9450aL;
        c1760n.m9105BN();
        if (C1820x.m10022Fn()) {
            c1760n.m9105BN().m10033f(this.tag, "Creating OpenRTB request with " + str2);
        }
        Bundle customParameters = maxAdapterResponseParameters.getCustomParameters();
        Context applicationContext = C1760n.getApplicationContext();
        if (c1760n.m9112BV() != null) {
            m9450aL = c1760n.m9112BV().m9458CV();
        } else {
            m9450aL = c1760n.m9110BS().m9450aL(false);
        }
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "id", str2);
        JsonUtils.putBoolean(jSONObject, "test", maxAdapterResponseParameters.isTesting());
        JsonUtils.putJsonArrayIfValid(jSONObject, "imp", m7549a(customParameters, maxAdFormat, aVar.avy));
        JsonUtils.putJSONObjectIfValid(jSONObject, MBridgeConstans.DYNAMIC_VIEW_WX_APP, m7550a(customParameters, aVar.avz, applicationContext));
        JsonUtils.putJSONObjectIfValid(jSONObject, C7198a.h.f17559G, m7552a(aVar.avA, m9450aL, c1760n));
        JsonUtils.putJSONObjectIfValid(jSONObject, "user", m7554i(aVar.avB));
        JsonUtils.putJSONObjectIfValid(jSONObject, "source", m7555j(aVar.avC));
        JsonUtils.putJSONObjectIfValid(jSONObject, "regs", m7551a(aVar.avD, applicationContext));
        JsonUtils.putJSONObjectIfValid(jSONObject, IjkMediaMeta.IJKM_KEY_FORMAT, m7553f(m9450aL));
        JsonUtils.putJSONObjectIfValid(jSONObject, ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, aVar.avx);
        return C1777c.m9227D(c1760n).mo9259cW(str).mo9260cX("POST").mo9266l(map).mo9250K(jSONObject).mo9258ad(new JSONObject()).mo9255aS(false).mo9257aU(z).mo9249Ig();
    }

    /* renamed from: a */
    private JSONArray m7549a(Bundle bundle, MaxAdFormat maxAdFormat, JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putDouble(jSONObject2, "bidfloor", bundle.getDouble("bidfloor", 0.0d));
        if (maxAdFormat.isAdViewAd()) {
            JSONObject jSONObject3 = new JSONObject();
            JsonUtils.putInt(jSONObject3, "w", bundle.getInt("width", maxAdFormat.getSize().getWidth()));
            JsonUtils.putInt(jSONObject3, ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, bundle.getInt("height", maxAdFormat.getSize().getHeight()));
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(3);
            jSONArray2.put(5);
            jSONArray2.put(6);
            JsonUtils.putJsonArray(jSONObject3, "api", jSONArray2);
            JsonUtils.putJSONObject(jSONObject2, "banner", jSONObject3);
        }
        JsonUtils.putJSONObjectIfValid(jSONObject2, ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, jSONObject);
        jSONArray.put(jSONObject2);
        return jSONArray;
    }

    /* renamed from: a */
    private JSONObject m7550a(Bundle bundle, JSONObject jSONObject, Context context) {
        JSONObject m7556z = m7556z(context);
        JsonUtils.putString(m7556z, C7198a.i.f17638C, bundle.getString(C7198a.i.f17638C, ""));
        JsonUtils.putString(m7556z, "storeurl", bundle.getString("storeurl", ""));
        JsonUtils.putJSONObjectIfValid(m7556z, ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, jSONObject);
        return m7556z;
    }

    /* renamed from: a */
    private JSONObject m7552a(JSONObject jSONObject, Map<String, Object> map, C1760n c1760n) {
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putString(jSONObject2, C6894a.f14633R, String.valueOf(map.get(C6894a.f14633R)));
        JsonUtils.putBoolean(jSONObject2, "dnt", ((Boolean) map.get("dnt")).booleanValue());
        JsonUtils.putBoolean(jSONObject2, "lmt", ((Boolean) map.get("dnt")).booleanValue());
        JsonUtils.putString(jSONObject2, "ifa", String.valueOf(map.get("idfa")));
        JsonUtils.putString(jSONObject2, C6894a.f14681q, String.valueOf(map.get("brand_name")));
        JsonUtils.putString(jSONObject2, "model", String.valueOf(map.get("model")));
        JsonUtils.putString(jSONObject2, "os", DtbConstants.NATIVE_OS_NAME);
        JsonUtils.putString(jSONObject2, C6894a.f14697y, String.valueOf(map.get("os")));
        JsonUtils.putInt(jSONObject2, "devicetype", 1);
        JsonUtils.putInt(jSONObject2, C7199b.f17728e, C1800i.m9677H(c1760n));
        JsonUtils.putInt(jSONObject2, "w", ((Integer) map.get("dx")).intValue());
        JsonUtils.putInt(jSONObject2, ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, ((Integer) map.get("dy")).intValue());
        JsonUtils.putJSONObjectIfValid(jSONObject2, ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, jSONObject);
        return jSONObject2;
    }

    /* renamed from: i */
    private JSONObject m7554i(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putJSONObjectIfValid(jSONObject2, ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, jSONObject);
        return jSONObject2;
    }

    /* renamed from: j */
    private JSONObject m7555j(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putJSONObjectIfValid(jSONObject2, ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, jSONObject);
        return jSONObject2;
    }

    /* renamed from: a */
    private JSONObject m7551a(JSONObject jSONObject, Context context) {
        JSONObject jSONObject2 = new JSONObject();
        Boolean m8252B = C1645a.m8248zO().m8252B(context);
        if (m8252B != null) {
            JsonUtils.putBoolean(jSONObject2, "coppa", m8252B.booleanValue());
        }
        JsonUtils.putJSONObjectIfValid(jSONObject2, ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, jSONObject);
        return jSONObject2;
    }

    /* renamed from: f */
    private JSONObject m7553f(Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putInt(jSONObject, "w", ((Integer) map.get("dx")).intValue());
        JsonUtils.putInt(jSONObject, ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, ((Integer) map.get("dy")).intValue());
        return jSONObject;
    }

    /* renamed from: zq */
    protected JSONObject m7558zq() {
        Map<String, Object> m9443Db;
        JSONObject jSONObject = new JSONObject();
        if (this.sdk.m9112BV() != null) {
            m9443Db = this.sdk.m9112BV().m9460DI();
        } else {
            m9443Db = this.sdk.m9110BS().m9443Db();
        }
        JsonUtils.putObject(jSONObject, "gdpr", m9443Db.get("IABTCF_gdprApplies"));
        Boolean m8252B = C1645a.m8250zQ().m8252B(C1760n.getApplicationContext());
        if (m8252B != null) {
            JsonUtils.putString(jSONObject, DtbConstants.APS_ADMOB_CONST_CCPA_US_PRIVACY, m8252B.booleanValue() ? "1YY-" : "1YN-");
        }
        return jSONObject;
    }

    /* renamed from: zr */
    protected JSONObject m7559zr() {
        JSONObject jSONObject = new JSONObject();
        Boolean m7560zs = m7560zs();
        if (m7560zs != null && m7560zs.booleanValue()) {
            JsonUtils.putBoolean(jSONObject, "did_consent", C1645a.m8249zP().m8252B(C1760n.getApplicationContext()).booleanValue());
            JsonUtils.putString(jSONObject, "consent", this.sdk.m9150Cm().m8333As());
        }
        return jSONObject;
    }

    /* renamed from: z */
    private static JSONObject m7556z(Context context) {
        PackageInfo packageInfo;
        JSONObject jSONObject = avv;
        if (jSONObject != null) {
            return jSONObject;
        }
        PackageManager packageManager = context.getPackageManager();
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        try {
            packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
        } catch (Throwable unused) {
            packageInfo = null;
        }
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putString(jSONObject2, "name", packageManager.getApplicationLabel(applicationInfo).toString());
        JsonUtils.putString(jSONObject2, "bundle", applicationInfo.packageName);
        JsonUtils.putString(jSONObject2, "ver", packageInfo != null ? packageInfo.versionName : "");
        avv = jSONObject2;
        return jSONObject2;
    }

    /* renamed from: zs */
    protected Boolean m7560zs() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(C1760n.getApplicationContext());
        String name = C1711d.aRw.getName();
        if (!defaultSharedPreferences.contains(name)) {
            return null;
        }
        String str = (String) C1712e.m8723a(name, "", String.class, defaultSharedPreferences, false);
        if (StringUtils.isValidString(str)) {
            return Boolean.valueOf(str.equals("1") || str.equalsIgnoreCase(C7069a.f16126e));
        }
        Integer num = (Integer) C1712e.m8723a(name, Integer.MAX_VALUE, Integer.class, defaultSharedPreferences, false);
        if (num != null && num.intValue() != Integer.MAX_VALUE) {
            return Boolean.valueOf(num.intValue() > 0);
        }
        Long l2 = (Long) C1712e.m8723a(name, Long.MAX_VALUE, Long.class, defaultSharedPreferences, false);
        if (l2 == null || l2.longValue() == Long.MAX_VALUE) {
            return (Boolean) C1712e.m8723a(name, false, Boolean.class, defaultSharedPreferences, false);
        }
        return Boolean.valueOf(l2.longValue() > 0);
    }

    /* renamed from: com.applovin.impl.mediation.c.b$a */
    public static class a {
        private final JSONObject avA;
        private final JSONObject avB;
        private final JSONObject avC;
        private final JSONObject avD;
        private final JSONObject avx;
        private final JSONObject avy;
        private final JSONObject avz;

        /* renamed from: com.applovin.impl.mediation.c.b$a$a, reason: collision with other inner class name */
        public static class C9419a {
            private JSONObject avA;
            private JSONObject avB;
            private JSONObject avC;
            private JSONObject avD;
            private JSONObject avx;
            private JSONObject avy;
            private JSONObject avz;

            C9419a() {
            }

            /* renamed from: k */
            public C9419a m7588k(JSONObject jSONObject) {
                this.avx = jSONObject;
                return this;
            }

            /* renamed from: l */
            public C9419a m7589l(JSONObject jSONObject) {
                this.avy = jSONObject;
                return this;
            }

            /* renamed from: m */
            public C9419a m7590m(JSONObject jSONObject) {
                this.avB = jSONObject;
                return this;
            }

            /* renamed from: n */
            public C9419a m7591n(JSONObject jSONObject) {
                this.avD = jSONObject;
                return this;
            }

            public String toString() {
                return "S2SApiService.Extensions.Builder(bidRequestExtObject=" + this.avx + ", impExtObject=" + this.avy + ", appExtObject=" + this.avz + ", deviceExtObject=" + this.avA + ", userExtObject=" + this.avB + ", sourceExtObject=" + this.avC + ", regsExtObject=" + this.avD + ")";
            }

            /* renamed from: zu */
            public a m7592zu() {
                return new a(this.avx, this.avy, this.avz, this.avA, this.avB, this.avC, this.avD);
            }
        }

        a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5, JSONObject jSONObject6, JSONObject jSONObject7) {
            this.avx = jSONObject;
            this.avy = jSONObject2;
            this.avz = jSONObject3;
            this.avA = jSONObject4;
            this.avB = jSONObject5;
            this.avC = jSONObject6;
            this.avD = jSONObject7;
        }

        /* renamed from: zt */
        public static C9419a m7583zt() {
            return new C9419a();
        }
    }
}
