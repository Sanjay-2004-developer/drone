package com.applovin.impl.sdk;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.Base64;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.amazon.device.ads.DtbConstants;
import com.applovin.impl.privacy.C1645a;
import com.applovin.impl.sdk.C1786q;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.network.C1776b;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p103c.C1711d;
import com.applovin.impl.sdk.p104d.C1719f;
import com.applovin.impl.sdk.p104d.C1720g;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.C1795d;
import com.applovin.impl.sdk.utils.C1807p;
import com.applovin.impl.sdk.utils.C1811t;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.ironsource.environment.globaldata.C6894a;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.applovin.impl.sdk.p */
/* loaded from: classes.dex */
public class C1785p {
    private final C1786q aBm;
    private final C1760n sdk;
    private final Object aDb = new Object();
    private final Object aDk = new Object();

    /* renamed from: E */
    private final Context f5627E = C1760n.getApplicationContext();
    private final Map<String, Object> aDa = m9452CY();
    private final Map<String, Object> awb = m9454Dc();

    /* renamed from: CT */
    public Map<String, Object> m9456CT() {
        return this.aDa;
    }

    /* renamed from: CU */
    public Map<String, Object> m9457CU() {
        return this.awb;
    }

    protected C1785p(C1760n c1760n) {
        this.sdk = c1760n;
        this.aBm = c1760n.m9111BU();
    }

    protected String getBidToken() {
        String encodeToString = Base64.encodeToString(new JSONObject(m9451CS()).toString().getBytes(Charset.defaultCharset()), 2);
        return ((Boolean) this.sdk.m9165a(C1709b.aPN)).booleanValue() ? C1807p.m9830a(encodeToString, AbstractC1812u.m9887N(this.sdk), C1807p.a.m9843gW(((Integer) this.sdk.m9165a(C1709b.aPO)).intValue()), this.sdk.getSdkKey(), this.sdk) : encodeToString;
    }

    /* renamed from: CS */
    private Map<String, String> m9451CS() {
        return AbstractC1812u.m9971s(m9463a(null, true, false));
    }

    /* renamed from: a */
    public Map<String, Object> m9463a(Map<String, String> map, boolean z, boolean z2) {
        HashMap hashMap;
        Map<String, Object> m9464aL = m9464aL(z);
        Map<String, Object> m9460DI = m9460DI();
        Map<String, Object> m9462Df = m9462Df();
        Map<String, Object> m9453DH = m9453DH();
        Map<String, String> allData = this.sdk.m9095BC().getAllData();
        Map<String, Object> m9461De = m9461De();
        if (z2) {
            hashMap = new HashMap(m9461De.size() + 19);
            hashMap.put("device_info", m9464aL);
            hashMap.put("app_info", m9460DI);
            if (m9462Df != null) {
                hashMap.put("connection_info", m9462Df);
            }
            if (map != null) {
                hashMap.put("ad_info", map);
            }
            if (m9453DH != null) {
                hashMap.put("location_info", m9453DH);
            }
            if (allData != null) {
                hashMap.put("targeting_data", allData);
            }
        } else {
            hashMap = new HashMap(m9464aL.size() + 14 + m9460DI.size() + (map != null ? map.size() : 0) + (m9453DH != null ? m9453DH.size() : 0) + allData.size() + m9461De.size());
            hashMap.putAll(m9464aL);
            hashMap.putAll(m9460DI);
            if (m9462Df != null) {
                hashMap.putAll(m9462Df);
            }
            if (map != null) {
                hashMap.putAll(map);
            }
            if (m9453DH != null) {
                hashMap.putAll(m9453DH);
            }
            if (!allData.isEmpty()) {
                hashMap.putAll(allData);
            }
        }
        hashMap.putAll(m9461De);
        hashMap.put("accept", "custom_size,launch_app,video");
        hashMap.put(IjkMediaMeta.IJKM_KEY_FORMAT, "json");
        CollectionUtils.putStringIfValid("mediation_provider", this.sdk.getMediationProvider(), hashMap);
        CollectionUtils.putStringIfValid("mediation_provider_v2", this.sdk.m9137CL(), hashMap);
        CollectionUtils.putStringIfValid("plugin_version", (String) this.sdk.m9165a(C1709b.aOD), hashMap);
        CollectionUtils.putLongIfValid("tssf_ms", Long.valueOf(this.sdk.m9127By()), hashMap);
        CollectionUtils.putStringIfValid("rid", UUID.randomUUID().toString(), hashMap);
        if (!((Boolean) this.sdk.m9165a(C1709b.aPL)).booleanValue()) {
            CollectionUtils.putStringIfValid(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.sdk.getSdkKey(), hashMap);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aPn)).booleanValue()) {
            C1720g m9109BR = this.sdk.m9109BR();
            CollectionUtils.putLongIfValid("li", Long.valueOf(m9109BR.m8785b(C1719f.aST)), hashMap);
            CollectionUtils.putLongIfValid("si", Long.valueOf(m9109BR.m8785b(C1719f.aSW)), hashMap);
            CollectionUtils.putLongIfValid("mad", Long.valueOf(m9109BR.m8785b(C1719f.aSU)), hashMap);
            CollectionUtils.putLongIfValid("msad", Long.valueOf(m9109BR.m8785b(C1719f.aSX)), hashMap);
            CollectionUtils.putLongIfValid("pf", Long.valueOf(m9109BR.m8785b(C1719f.aTb)), hashMap);
            CollectionUtils.putLongIfValid("mpf", Long.valueOf(m9109BR.m8785b(C1719f.aTi)), hashMap);
            CollectionUtils.putLongIfValid("gpf", Long.valueOf(m9109BR.m8785b(C1719f.aTc)), hashMap);
            CollectionUtils.putLongIfValid("asoac", Long.valueOf(m9109BR.m8785b(C1719f.aTg)), hashMap);
        }
        return hashMap;
    }

    /* renamed from: CV */
    public Map<String, Object> m9458CV() {
        return m9464aL(false);
    }

    /* renamed from: aL */
    public Map<String, Object> m9464aL(boolean z) {
        Map<String, Object> map;
        C1795d.a m9487DM;
        synchronized (this.aDb) {
            map = CollectionUtils.map(this.aDa);
        }
        if (z) {
            m9487DM = this.aBm.m9485DK();
            if (m9487DM != null) {
                this.aBm.m9488DN();
            } else if (AbstractC1812u.m9882Lx()) {
                m9487DM = new C1795d.a();
                map.put("inc", true);
            } else {
                m9487DM = this.sdk.m9111BU().m9487DM();
            }
        } else {
            m9487DM = this.sdk.m9111BU().m9487DM();
        }
        CollectionUtils.putBooleanIfValid(AppLovinSdkExtraParameterKey.HAS_USER_CONSENT, C1645a.m8249zP().m8252B(this.f5627E), map);
        CollectionUtils.putBooleanIfValid(AppLovinSdkExtraParameterKey.AGE_RESTRICTED_USER, C1645a.m8248zO().m8252B(this.f5627E), map);
        CollectionUtils.putBooleanIfValid(AppLovinSdkExtraParameterKey.DO_NOT_SELL, C1645a.m8250zQ().m8252B(this.f5627E), map);
        CollectionUtils.putBooleanIfValid("dnt", Boolean.valueOf(m9487DM.m9632KQ()), map);
        CollectionUtils.putStringIfValid("dnt_code", m9487DM.m9634KS().m9638KT(), map);
        CollectionUtils.putStringIfValid("idfa", m9487DM.m9633KR(), map);
        C1786q.b m9484DJ = this.aBm.m9484DJ();
        if (m9484DJ != null) {
            CollectionUtils.putStringIfValid("idfv", m9484DJ.m9522mQ(), map);
            CollectionUtils.putIntegerIfValid("idfv_scope", Integer.valueOf(m9484DJ.m9521Et()), map);
        }
        CollectionUtils.putIntegerIfValid("volume", z ? this.aBm.m9486DL() : this.aBm.m9500DZ().m9524Ev(), map);
        CollectionUtils.putIntegerIfValid("lpm", this.aBm.m9498DX().m9546EP(), map);
        CollectionUtils.putIntegerIfValid("sb", this.aBm.m9493DS(), map);
        CollectionUtils.putIntegerIfValid("mute_switch", Integer.valueOf(this.aBm.m9500DZ().m9523Eu()), map);
        CollectionUtils.putLongIfValid(C6894a.f14690u0, this.aBm.m9490DP(), map);
        CollectionUtils.putStringIfValid("network", this.aBm.m9489DO(), map);
        CollectionUtils.putBooleanIfValid("ma", this.aBm.m9500DZ().m9526Ex(), map);
        CollectionUtils.putBooleanIfValid("spo", this.aBm.m9500DZ().m9527Ey(), map);
        CollectionUtils.putBooleanIfValid("aif", Boolean.valueOf(true ^ this.sdk.m9142Ce().isApplicationPaused()), map);
        CollectionUtils.putLongIfValid("af_ts_ms", Long.valueOf(this.sdk.m9142Ce().getAppEnteredForegroundTimeMillis()), map);
        CollectionUtils.putLongIfValid("ab_ts_ms", Long.valueOf(this.sdk.m9142Ce().getAppEnteredBackgroundTimeMillis()), map);
        if (((Boolean) this.sdk.m9165a(C1709b.aOH)).booleanValue()) {
            CollectionUtils.putLongIfValid("fm", this.aBm.m9506Ec().m9542EL(), map);
            CollectionUtils.putLongIfValid("lmt", this.aBm.m9506Ec().m9543EM(), map);
            CollectionUtils.putBooleanIfValid("lm", this.aBm.m9506Ec().m9544EN(), map);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOI)).booleanValue()) {
            CollectionUtils.putIntegerIfValid("rat", this.aBm.m9499DY().m9547EQ(), map);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOF)).booleanValue()) {
            CollectionUtils.putStringIfValid("so", this.aBm.m9500DZ().m9525Ew(), map);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOJ)).booleanValue()) {
            CollectionUtils.putBooleanIfValid("vs", Boolean.valueOf(this.aBm.m9496DV()), map);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOT)).booleanValue()) {
            CollectionUtils.putFloatIfValid("da", this.aBm.m9491DQ(), map);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOU)).booleanValue()) {
            CollectionUtils.putFloatIfValid(ApsMetricsDataMap.APSMETRICS_FIELD_MANUFACTURER, this.aBm.m9492DR(), map);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOE)).booleanValue()) {
            CollectionUtils.putIntegerIfValid("act", this.aBm.m9504Ea().m9528EA(), map);
            CollectionUtils.putIntegerIfValid("acm", this.aBm.m9504Ea().m9530Ez(), map);
            CollectionUtils.putBooleanIfValid("sowpie", this.aBm.m9504Ea().m9529EB(), map);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOP)).booleanValue()) {
            CollectionUtils.putBooleanIfValid("adr", Boolean.valueOf(this.aBm.m9503Dy()), map);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOM)).booleanValue()) {
            CollectionUtils.putIntegerIfValid("mtl", Integer.valueOf(this.sdk.m9142Ce().getLastTrimMemoryLevel()), map);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOS)).booleanValue() && AbstractC1812u.m9892Q(this.sdk)) {
            C1700af.m8648A(this.sdk);
            CollectionUtils.putStringIfValid(C6894a.f14633R, C1700af.m8651Fy(), map);
        }
        ArrayService m9155Cr = this.sdk.m9155Cr();
        if (m9155Cr.isAppHubInstalled()) {
            if (m9155Cr.getIsDirectDownloadEnabled() != null) {
                CollectionUtils.putBooleanIfValid("ah_dd_enabled", m9155Cr.getIsDirectDownloadEnabled(), map);
            }
            CollectionUtils.putLongIfValid("ah_sdk_version_code", Long.valueOf(m9155Cr.getAppHubVersionCode()), map);
            CollectionUtils.putStringIfValid("ah_random_user_token", StringUtils.emptyIfNull(m9155Cr.getRandomUserToken()), map);
            CollectionUtils.putStringIfValid("ah_sdk_package_name", StringUtils.emptyIfNull(m9155Cr.getAppHubPackageName()), map);
        }
        return map;
    }

    /* renamed from: DG */
    public void m9459DG() {
        synchronized (this.aDb) {
            m9455h(this.aDa);
        }
    }

    /* renamed from: CY */
    private Map<String, Object> m9452CY() {
        HashMap hashMap = new HashMap(36);
        CollectionUtils.putStringIfValid("kb", this.aBm.m9511Eh(), hashMap);
        CollectionUtils.putBooleanIfValid("gy", Boolean.valueOf(this.aBm.m9510Eg()), hashMap);
        CollectionUtils.putDoubleIfValid("tz_offset", Double.valueOf(this.aBm.m9509Ef()), hashMap);
        CollectionUtils.putLongIfValid("tm", Long.valueOf(this.aBm.m9506Ec().m9545EO()), hashMap);
        CollectionUtils.putLongIfValid("tds", Long.valueOf(this.aBm.m9512Ei()), hashMap);
        CollectionUtils.putStringIfValid("country_code", this.aBm.m9499DY().getCountryCode(), hashMap);
        CollectionUtils.putStringIfValid(C6894a.f14686s0, this.aBm.m9499DY().m9548ER(), hashMap);
        CollectionUtils.putStringIfValid("mcc", this.aBm.m9499DY().m9549ES(), hashMap);
        CollectionUtils.putStringIfValid("mnc", this.aBm.m9499DY().m9550ET(), hashMap);
        CollectionUtils.putIntegerIfValid("adnsd", Integer.valueOf(this.aBm.m9505Eb().m9536EF()), hashMap);
        CollectionUtils.putIntegerIfValid("dx", Integer.valueOf(this.aBm.m9505Eb().m9534ED()), hashMap);
        CollectionUtils.putIntegerIfValid("dy", Integer.valueOf(this.aBm.m9505Eb().m9535EE()), hashMap);
        CollectionUtils.putFloatIfValid("adns", Float.valueOf(this.aBm.m9505Eb().m9539EI()), hashMap);
        CollectionUtils.putFloatIfValid("xdpi", Float.valueOf(this.aBm.m9505Eb().m9537EG()), hashMap);
        CollectionUtils.putFloatIfValid("ydpi", Float.valueOf(this.aBm.m9505Eb().m9538EH()), hashMap);
        CollectionUtils.putDoubleIfValid("screen_size_in", Double.valueOf(this.aBm.m9505Eb().m9540EJ()), hashMap);
        CollectionUtils.putBooleanIfValid("hdr", this.aBm.m9505Eb().m9541EK(), hashMap);
        CollectionUtils.putStringIfValid("orientation_lock", this.aBm.m9508Ee(), hashMap);
        CollectionUtils.putIntegerIfValid("api_level", Integer.valueOf(Build.VERSION.SDK_INT), hashMap);
        CollectionUtils.putStringIfValid("brand", Build.MANUFACTURER, hashMap);
        CollectionUtils.putStringIfValid("brand_name", Build.BRAND, hashMap);
        CollectionUtils.putStringIfValid("hardware", Build.HARDWARE, hashMap);
        CollectionUtils.putStringIfValid("locale", Locale.getDefault().toString(), hashMap);
        CollectionUtils.putStringIfValid("model", Build.MODEL, hashMap);
        CollectionUtils.putStringIfValid("os", Build.VERSION.RELEASE, hashMap);
        CollectionUtils.putStringIfValid("revision", Build.DEVICE, hashMap);
        CollectionUtils.putStringIfValid("platform", AppLovinSdkUtils.isFireOS(this.f5627E) ? "fireos" : DtbConstants.NATIVE_OS_NAME, hashMap);
        CollectionUtils.putBooleanIfValid("sim", Boolean.valueOf(AppLovinSdkUtils.isEmulator()), hashMap);
        CollectionUtils.putBooleanIfValid("aida", Boolean.valueOf(C1795d.m9628KP()), hashMap);
        CollectionUtils.putBooleanIfValid("is_tablet", Boolean.valueOf(AppLovinSdkUtils.isTablet(this.f5627E)), hashMap);
        CollectionUtils.putBooleanIfValid("tv", Boolean.valueOf(AppLovinSdkUtils.isTv(this.f5627E)), hashMap);
        CollectionUtils.putLongIfValid("bt_ms", Long.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()), hashMap);
        CollectionUtils.putLongIfValid("tbalsi_ms", Long.valueOf(this.sdk.m9135CJ() - C1760n.m9060CH()), hashMap);
        CollectionUtils.putIntegerIfValid(ApsMetricsDataMap.APSMETRICS_FIELD_PLATFORMCATEGORY, Integer.valueOf(Runtime.getRuntime().availableProcessors()), hashMap);
        CollectionUtils.putStringArrayIfValid("supported_abis", this.aBm.m9483DA(), hashMap);
        CollectionUtils.putBooleanIfValid("psase", Boolean.valueOf(C1686aa.m8475M(this.f5627E)), hashMap);
        m9455h(hashMap);
        return hashMap;
    }

    /* renamed from: h */
    private void m9455h(Map<String, Object> map) {
        if (((Boolean) this.sdk.m9165a(C1709b.aOS)).booleanValue() && AbstractC1812u.m9892Q(this.sdk)) {
            C1700af.m8648A(this.sdk);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOK)).booleanValue() && !map.containsKey(ApsMetricsDataMap.APSMETRICS_FIELD_ADFORMAT)) {
            CollectionUtils.putLongIfValid(ApsMetricsDataMap.APSMETRICS_FIELD_ADFORMAT, Long.valueOf(this.aBm.m9494DT()), map);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOL)).booleanValue() && !map.containsKey("font")) {
            CollectionUtils.putFloatIfValid("font", Float.valueOf(this.aBm.m9495DU()), map);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOR)).booleanValue() && !map.containsKey("sua")) {
            CollectionUtils.putStringIfValid("sua", System.getProperty("http.agent"), map);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aON)).booleanValue() && !map.containsKey("network_restricted")) {
            CollectionUtils.putBooleanIfValid("network_restricted", Boolean.valueOf(this.aBm.m9502Dh()), map);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOV)).booleanValue()) {
            CollectionUtils.putBooleanIfValid("is_pc", Boolean.valueOf(this.aBm.m9497DW()), map);
        }
    }

    /* renamed from: Df */
    public Map<String, Object> m9462Df() {
        C1776b.c m9215HK = this.sdk.m9108BQ().m9215HK();
        if (m9215HK == null) {
            return null;
        }
        HashMap hashMap = new HashMap(4);
        hashMap.put("lrm_ts_ms", String.valueOf(m9215HK.m9223HM()));
        hashMap.put("lrm_url", m9215HK.m9224HN());
        hashMap.put("lrm_ct_ms", String.valueOf(m9215HK.m9226HP()));
        hashMap.put("lrm_rs", String.valueOf(m9215HK.m9225HO()));
        return hashMap;
    }

    /* renamed from: DH */
    private Map<String, Object> m9453DH() {
        if (!this.sdk.getSettings().isLocationCollectionEnabled() || !((Boolean) this.sdk.m9165a(C1709b.aPk)).booleanValue()) {
            return null;
        }
        HashMap hashMap = new HashMap(4);
        C1819w m9154Cq = this.sdk.m9154Cq();
        boolean m10015Fi = m9154Cq.m10015Fi();
        CollectionUtils.putBooleanIfValid("loc_services_enabled", Boolean.valueOf(m10015Fi), hashMap);
        if (!m10015Fi) {
            return hashMap;
        }
        CollectionUtils.putBooleanIfValid("loc_auth", Boolean.valueOf(m9154Cq.m10014Fh()), hashMap);
        if (!this.sdk.m9154Cq().m10016Fj()) {
            return hashMap;
        }
        CollectionUtils.putStringIfValid("loc_lat", AbstractC1812u.m9903a(m9154Cq.m10017Fl(), ((Integer) this.sdk.m9165a(C1709b.aPm)).intValue()), hashMap);
        CollectionUtils.putStringIfValid("loc_long", AbstractC1812u.m9903a(m9154Cq.m10018Fm(), ((Integer) this.sdk.m9165a(C1709b.aPm)).intValue()), hashMap);
        return hashMap;
    }

    /* renamed from: DI */
    public Map<String, Object> m9460DI() {
        Map<String, Object> map;
        synchronized (this.aDk) {
            map = CollectionUtils.map(this.awb);
        }
        CollectionUtils.putBooleanIfValid("first_install", Boolean.valueOf(this.sdk.m9136CK()), map);
        CollectionUtils.putBooleanIfValid("first_install_v2", Boolean.valueOf(!this.sdk.m9103BL()), map);
        CollectionUtils.putBooleanIfValid("test_ads", Boolean.valueOf(this.aBm.m9501Da()), map);
        CollectionUtils.putBooleanIfValid("muted", Boolean.valueOf(this.sdk.getSettings().isMuted()), map);
        CollectionUtils.putStringIfValid("user_segment_name", this.sdk.getUserSegment().getName(), map);
        CollectionUtils.putIntegerIfValid("IABTCF_gdprApplies", this.sdk.m9150Cm().m8332Ar(), map);
        CollectionUtils.putStringIfValid("IABTCF_TCString", this.sdk.m9150Cm().m8333As(), map);
        CollectionUtils.putStringIfValid("IABTCF_AddtlConsent", this.sdk.m9150Cm().m8334At(), map);
        if (((Boolean) this.sdk.m9165a(C1709b.aOt)).booleanValue()) {
            CollectionUtils.putStringIfValid("cuid", this.sdk.m9128Bz(), map);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOw)).booleanValue()) {
            CollectionUtils.putStringIfValid("compass_random_token", this.sdk.m9093BA(), map);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOy)).booleanValue()) {
            CollectionUtils.putStringIfValid("applovin_random_token", this.sdk.m9094BB(), map);
        }
        if (this.sdk.m9113BW() != null) {
            CollectionUtils.putJsonArrayIfValid("ps_topics", this.sdk.m9113BW().m8486Ft(), map);
        }
        return map;
    }

    /* renamed from: Dc */
    private Map<String, Object> m9454Dc() {
        HashMap hashMap = new HashMap(21);
        CollectionUtils.putStringIfValid("app_name", this.aBm.m9513Ej().getName(), hashMap);
        CollectionUtils.putStringIfValid("app_version", this.aBm.m9513Ej().getVersion(), hashMap);
        CollectionUtils.putStringIfValid("package_name", this.aBm.m9513Ej().m9515En(), hashMap);
        CollectionUtils.putStringIfValid("vz", this.aBm.m9513Ej().m9516Eo(), hashMap);
        CollectionUtils.putStringIfValid("installer_name", this.aBm.m9513Ej().m9517Ep(), hashMap);
        CollectionUtils.putIntegerIfValid("app_version_code", Integer.valueOf(this.aBm.m9513Ej().getVersionCode()), hashMap);
        CollectionUtils.putIntegerIfValid("target_sdk", Integer.valueOf(this.aBm.m9513Ej().m9520Es()), hashMap);
        CollectionUtils.putLongIfValid("first_install_v3_ms", this.aBm.m9513Ej().m9518Eq(), hashMap);
        CollectionUtils.putLongIfValid("ia", Long.valueOf(this.aBm.m9513Ej().m9519Er()), hashMap);
        CollectionUtils.putLongIfValid("ia_v2", this.aBm.m9513Ej().m9514Em(), hashMap);
        CollectionUtils.putStringIfValid("tg", C1811t.m9863M(this.sdk), hashMap);
        CollectionUtils.putStringIfValid("sdk_version", AppLovinSdk.VERSION, hashMap);
        CollectionUtils.putStringIfValid("omid_sdk_version", this.sdk.m9153Cp().getSdkVersion(), hashMap);
        CollectionUtils.putStringIfValid("api_did", (String) this.sdk.m9165a(C1709b.aKl), hashMap);
        CollectionUtils.putBooleanIfValid("debug", Boolean.valueOf(AbstractC1812u.m9946b(this.f5627E, this.sdk)), hashMap);
        CollectionUtils.putBooleanIfValid("j8", Boolean.valueOf(C1760n.m9061CI()), hashMap);
        CollectionUtils.putIntegerIfValid("epv", Integer.valueOf(AbstractC1812u.m9876LC()), hashMap);
        CollectionUtils.putLongIfValid("alts_ms", Long.valueOf(C1760n.m9060CH()), hashMap);
        CollectionUtils.putBooleanIfValid("ps_tpg", Boolean.valueOf(C1686aa.m8477O(this.f5627E)), hashMap);
        CollectionUtils.putBooleanIfValid("ps_apg", Boolean.valueOf(C1686aa.m8478P(this.f5627E)), hashMap);
        CollectionUtils.putBooleanIfValid("ps_capg", Boolean.valueOf(C1686aa.m8479Q(this.f5627E)), hashMap);
        CollectionUtils.putBooleanIfValid("ps_aipg", Boolean.valueOf(C1686aa.m8480R(this.f5627E)), hashMap);
        return hashMap;
    }

    /* renamed from: De */
    public Map<String, Object> m9461De() {
        HashMap hashMap = new HashMap(5);
        CollectionUtils.putStringIfValid("sc", (String) this.sdk.m9165a(C1709b.aKr), hashMap);
        CollectionUtils.putStringIfValid("sc2", (String) this.sdk.m9165a(C1709b.aKs), hashMap);
        CollectionUtils.putStringIfValid("sc3", (String) this.sdk.m9165a(C1709b.aKt), hashMap);
        CollectionUtils.putStringIfValid("server_installed_at", (String) this.sdk.m9165a(C1709b.aKu), hashMap);
        CollectionUtils.putStringIfValid("persisted_data", (String) this.sdk.m9166a(C1711d.aRM), hashMap);
        return hashMap;
    }
}
