package com.applovin.impl.sdk.p105e;

import android.app.ActivityManager;
import com.applovin.impl.mediation.p096e.C1637c;
import com.applovin.impl.privacy.C1645a;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1784o;
import com.applovin.impl.sdk.C1786q;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.network.C1777c;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.C1795d;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.C1807p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.google.android.gms.security.ProviderInstaller;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.e.l */
/* loaded from: classes.dex */
public class C1737l extends AbstractRunnableC1729d {
    private static final AtomicBoolean aUf = new AtomicBoolean();
    private final int aCS;
    private final Object aUg;
    private a aUh;

    /* renamed from: com.applovin.impl.sdk.e.l$a */
    public interface a {
        /* renamed from: G */
        void mo8911G(JSONObject jSONObject);
    }

    public C1737l(int i2, C1760n c1760n, a aVar) {
        super("TaskFetchBasicSettings", c1760n, true);
        this.aUg = new Object();
        this.aCS = i2;
        this.aUh = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!C1799h.m9656Lc() && aUf.compareAndSet(false, true)) {
            try {
                ProviderInstaller.installIfNeeded(C1760n.getApplicationContext());
            } catch (Throwable th) {
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10032c(this.tag, "Cannot update security provider", th);
                }
            }
        }
        final C1777c mo9249Ig = C1777c.m9227D(this.sdk).mo9259cW(m8902KD()).mo9261cY(m8903KE()).mo9265k(m8907EU()).mo9250K(m8908vS()).mo9257aU(((Boolean) this.sdk.m9165a(C1709b.aQk)).booleanValue()).mo9260cX("POST").mo9258ad(new JSONObject()).mo9262gE(((Integer) this.sdk.m9165a(C1709b.aNV)).intValue()).mo9264gG(((Integer) this.sdk.m9165a(C1709b.aNY)).intValue()).mo9263gF(((Integer) this.sdk.m9165a(C1709b.aNU)).intValue()).m9254aR(((Boolean) this.sdk.m9165a(C1709b.aOh)).booleanValue()).mo9251a(C1807p.a.m9843gW(((Integer) this.sdk.m9165a(C1709b.aPQ)).intValue())).m9256aT(true).mo9249Ig();
        this.sdk.m9106BO().m8930a(new b(this.sdk), C1742q.b.TIMEOUT, ((Integer) this.sdk.m9165a(C1709b.aNU)).intValue() + 250);
        AbstractC1748w<JSONObject> abstractC1748w = new AbstractC1748w<JSONObject>(mo9249Ig, this.sdk, m8831Kh()) { // from class: com.applovin.impl.sdk.e.l.1
            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7545d(JSONObject jSONObject, int i2) {
                C1737l.this.m8904Q(jSONObject);
                this.sdk.m9156Cs().m9561b(mo9249Ig.m9248zL(), "fetchBasicSettings", i2);
            }

            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7542a(int i2, String str, JSONObject jSONObject) {
                C1820x c1820x2 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i(this.tag, "Unable to fetch basic SDK settings: server returned " + i2);
                }
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                C1737l.this.m8904Q(jSONObject);
                this.sdk.m9156Cs().m9561b(mo9249Ig.m9248zL(), "fetchBasicSettings", i2);
            }
        };
        abstractC1748w.m8957e(C1709b.aLs);
        abstractC1748w.m8958f(C1709b.aLt);
        this.sdk.m9106BO().m8932b(abstractC1748w);
    }

    /* renamed from: EU */
    protected Map<String, String> m8907EU() {
        HashMap hashMap = new HashMap();
        if (!((Boolean) this.sdk.m9165a(C1709b.aPZ)).booleanValue() && !((Boolean) this.sdk.m9165a(C1709b.aPY)).booleanValue()) {
            hashMap.put("rid", UUID.randomUUID().toString());
        }
        if (!((Boolean) this.sdk.m9165a(C1709b.aPL)).booleanValue()) {
            hashMap.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.sdk.getSdkKey());
        }
        Boolean m8252B = C1645a.m8249zP().m8252B(m8835rQ());
        if (m8252B != null) {
            hashMap.put(AppLovinSdkExtraParameterKey.HAS_USER_CONSENT, m8252B.toString());
        }
        Boolean m8252B2 = C1645a.m8248zO().m8252B(m8835rQ());
        if (m8252B2 != null) {
            hashMap.put(AppLovinSdkExtraParameterKey.AGE_RESTRICTED_USER, m8252B2.toString());
        }
        Boolean m8252B3 = C1645a.m8250zQ().m8252B(m8835rQ());
        if (m8252B3 != null) {
            hashMap.put(AppLovinSdkExtraParameterKey.DO_NOT_SELL, m8252B3.toString());
        }
        return hashMap;
    }

    /* renamed from: vS */
    protected JSONObject m8908vS() {
        Map<String, Object> m9443Db;
        Map<String, Object> m9436CT;
        JSONObject jSONObject = new JSONObject();
        try {
            if (((Boolean) this.sdk.m9165a(C1709b.aPY)).booleanValue() || ((Boolean) this.sdk.m9165a(C1709b.aPY)).booleanValue()) {
                jSONObject.put("rid", UUID.randomUUID().toString());
            }
            jSONObject.put("sdk_version", AppLovinSdk.VERSION);
            jSONObject.put("is_cross_promo", this.sdk.m9120Bq());
            jSONObject.put("init_count", this.aCS);
            jSONObject.put("server_installed_at", this.sdk.m9165a(C1709b.aKu));
            if (this.sdk.m9136CK()) {
                jSONObject.put("first_install", true);
            }
            if (!this.sdk.m9103BL()) {
                jSONObject.put("first_install_v2", true);
            }
            JsonUtils.putStringIfValid(jSONObject, "plugin_version", (String) this.sdk.m9165a(C1709b.aOD));
            JsonUtils.putStringIfValid(jSONObject, "mediation_provider", this.sdk.getMediationProvider());
            JsonUtils.putStringIfValid(jSONObject, "mediation_provider_v2", this.sdk.m9137CL());
            jSONObject.put("installed_mediation_adapters", C1637c.m8117f(this.sdk));
            if (this.sdk.m9112BV() != null) {
                m9443Db = this.sdk.m9112BV().m9460DI();
            } else {
                m9443Db = this.sdk.m9110BS().m9443Db();
            }
            jSONObject.put("package_name", m9443Db.get("package_name"));
            jSONObject.put("app_version", m9443Db.get("app_version"));
            jSONObject.put("test_ads", m9443Db.get("test_ads"));
            jSONObject.put("debug", m9443Db.get("debug"));
            jSONObject.put("tg", m9443Db.get("tg"));
            jSONObject.put("target_sdk", m9443Db.get("target_sdk"));
            List<String> initializationAdUnitIds = this.sdk.getSettings().getInitializationAdUnitIds();
            if (initializationAdUnitIds != null && initializationAdUnitIds.size() > 0) {
                List<String> removeTrimmedEmptyStrings = CollectionUtils.removeTrimmedEmptyStrings(initializationAdUnitIds);
                jSONObject.put("ad_unit_ids", CollectionUtils.implode(removeTrimmedEmptyStrings, removeTrimmedEmptyStrings.size()));
            }
            jSONObject.put("IABTCF_TCString", m9443Db.get("IABTCF_TCString"));
            jSONObject.put("IABTCF_gdprApplies", m9443Db.get("IABTCF_gdprApplies"));
            Object obj = m9443Db.get("IABTCF_AddtlConsent");
            if (obj instanceof String) {
                JsonUtils.putStringIfValid(jSONObject, "IABTCF_AddtlConsent", (String) obj);
            }
            jSONObject.put("consent_flow_info", this.sdk.m9149Cl().m8271Ab());
            if (this.sdk.m9112BV() != null) {
                m9436CT = this.sdk.m9112BV().m9456CT();
            } else {
                m9436CT = this.sdk.m9110BS().m9436CT();
            }
            jSONObject.put("platform", m9436CT.get("platform"));
            jSONObject.put("os", m9436CT.get("os"));
            jSONObject.put("locale", m9436CT.get("locale"));
            jSONObject.put("brand", m9436CT.get("brand"));
            jSONObject.put("brand_name", m9436CT.get("brand_name"));
            jSONObject.put("hardware", m9436CT.get("hardware"));
            jSONObject.put("model", m9436CT.get("model"));
            jSONObject.put("revision", m9436CT.get("revision"));
            jSONObject.put("is_tablet", m9436CT.get("is_tablet"));
            jSONObject.put("screen_size_in", m9436CT.get("screen_size_in"));
            jSONObject.put("supported_abis", m9436CT.get("supported_abis"));
            if (((Boolean) this.sdk.m9165a(C1709b.aOM)).booleanValue()) {
                jSONObject.put("mtl", this.sdk.m9142Ce().getLastTrimMemoryLevel());
            }
            try {
                ActivityManager activityManager = (ActivityManager) C1760n.getApplicationContext().getSystemService("activity");
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                if (activityManager != null) {
                    activityManager.getMemoryInfo(memoryInfo);
                    jSONObject.put("fm", memoryInfo.availMem);
                    jSONObject.put("tm", memoryInfo.totalMem);
                    jSONObject.put("lmt", memoryInfo.threshold);
                    jSONObject.put("lm", memoryInfo.lowMemory);
                }
            } catch (Throwable unused) {
            }
            Map<String, String> allData = this.sdk.m9095BC().getAllData();
            if (!allData.isEmpty()) {
                jSONObject.put("targeting_data", new JSONObject(allData));
            }
            if (this.sdk.m9112BV() != null) {
                C1795d.a m9487DM = this.sdk.m9111BU().m9487DM();
                jSONObject.put("dnt", m9487DM.m9632KQ());
                jSONObject.put("dnt_code", m9487DM.m9634KS().m9638KT());
                Boolean m8252B = C1645a.m8248zO().m8252B(m8835rQ());
                if (((Boolean) this.sdk.m9165a(C1709b.aOz)).booleanValue() && StringUtils.isValidString(m9487DM.m9633KR()) && !Boolean.TRUE.equals(m8252B)) {
                    jSONObject.put("idfa", m9487DM.m9633KR());
                }
                C1786q.b m9484DJ = this.sdk.m9111BU().m9484DJ();
                if (((Boolean) this.sdk.m9165a(C1709b.aOs)).booleanValue() && m9484DJ != null && !Boolean.TRUE.equals(m8252B)) {
                    jSONObject.put("idfv", m9484DJ.m9522mQ());
                    jSONObject.put("idfv_scope", m9484DJ.m9521Et());
                }
            } else {
                C1795d.a m9447Di = this.sdk.m9110BS().m9447Di();
                jSONObject.put("dnt", m9447Di.m9632KQ());
                jSONObject.put("dnt_code", m9447Di.m9634KS().m9638KT());
                Boolean m8252B2 = C1645a.m8248zO().m8252B(m8835rQ());
                if (((Boolean) this.sdk.m9165a(C1709b.aOz)).booleanValue() && StringUtils.isValidString(m9447Di.m9633KR()) && !Boolean.TRUE.equals(m8252B2)) {
                    jSONObject.put("idfa", m9447Di.m9633KR());
                }
                C1784o.a m9448Dj = this.sdk.m9110BS().m9448Dj();
                if (((Boolean) this.sdk.m9165a(C1709b.aOs)).booleanValue() && m9448Dj != null && !Boolean.TRUE.equals(m8252B2)) {
                    jSONObject.put("idfv", m9448Dj.f5626do);
                    jSONObject.put("idfv_scope", m9448Dj.aDh);
                }
            }
            String name = this.sdk.getUserSegment().getName();
            if (StringUtils.isValidString(name)) {
                jSONObject.put("user_segment_name", StringUtils.encodeUriString(name));
            }
            if (((Boolean) this.sdk.m9165a(C1709b.aOv)).booleanValue()) {
                jSONObject.put("compass_random_token", this.sdk.m9093BA());
            }
            if (((Boolean) this.sdk.m9165a(C1709b.aOx)).booleanValue()) {
                jSONObject.put("applovin_random_token", this.sdk.m9094BB());
            }
            if (this.sdk.m9133CE().isEnabled()) {
                jSONObject.put("test_mode", true);
            }
            List<String> m8092xk = this.sdk.m9133CE().m8092xk();
            if (m8092xk != null && !m8092xk.isEmpty()) {
                jSONObject.put("test_mode_networks", m8092xk);
            }
            jSONObject.put("sdk_extra_parameters", new JSONObject(this.sdk.getSettings().getExtraParameters()));
            if (this.aCS > 1) {
                ArrayService m9155Cr = this.sdk.m9155Cr();
                if (m9155Cr.getIsDirectDownloadEnabled() != null) {
                    jSONObject.put("ah_dd_enabled", m9155Cr.getIsDirectDownloadEnabled());
                }
                jSONObject.put("ah_sdk_version_code", m9155Cr.getAppHubVersionCode());
                jSONObject.put("ah_random_user_token", StringUtils.emptyIfNull(m9155Cr.getRandomUserToken()));
                jSONObject.put("ah_sdk_package_name", StringUtils.emptyIfNull(m9155Cr.getAppHubPackageName()));
            }
        } catch (JSONException e2) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10032c(this.tag, "Failed to create JSON body", e2);
            }
            this.sdk.m9156Cs().m9562d(this.tag, "createJSONBody", e2);
        }
        return jSONObject;
    }

    /* renamed from: KD */
    private String m8902KD() {
        return C1800i.m9681a((String) this.sdk.m9165a(C1709b.aLs), "5.0/i", getSdk());
    }

    /* renamed from: KE */
    private String m8903KE() {
        return C1800i.m9681a((String) this.sdk.m9165a(C1709b.aLt), "5.0/i", getSdk());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public void m8904Q(JSONObject jSONObject) {
        a aVar;
        synchronized (this.aUg) {
            aVar = this.aUh;
            this.aUh = null;
        }
        if (aVar != null) {
            aVar.mo8911G(jSONObject);
        }
    }

    /* renamed from: com.applovin.impl.sdk.e.l$b */
    private class b extends AbstractRunnableC1729d {
        public b(C1760n c1760n) {
            super("TaskTimeoutFetchBasicSettings", c1760n, true);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C1737l.this.aUh != null) {
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i(this.tag, "Timing out fetch basic settings...");
                }
                C1737l.this.m8904Q(new JSONObject());
            }
        }
    }
}
