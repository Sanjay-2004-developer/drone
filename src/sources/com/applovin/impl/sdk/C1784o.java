package com.applovin.impl.sdk;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.hardware.SensorManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.amazon.device.ads.DtbConstants;
import com.applovin.impl.privacy.C1645a;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.network.C1776b;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p103c.C1711d;
import com.applovin.impl.sdk.p104d.C1719f;
import com.applovin.impl.sdk.p104d.C1720g;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1734i;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.C1795d;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.C1807p;
import com.applovin.impl.sdk.utils.C1811t;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinEventTypes;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.ironsource.environment.globaldata.C6894a;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.applovin.impl.sdk.o */
/* loaded from: classes.dex */
public class C1784o {
    private static final AtomicReference<C1795d.a> aDd = new AtomicReference<>();
    private static final AtomicReference<a> aDf = new AtomicReference<>();

    /* renamed from: E */
    private final Context f5625E;
    private final Map<String, Object> aDa;
    private boolean aDc;
    private final Map<String, Object> awb;
    private final C1820x logger;
    private final C1760n sdk;
    private final Object aDb = new Object();
    private final AtomicReference<Integer> aDe = new AtomicReference<>();

    /* renamed from: com.applovin.impl.sdk.o$b */
    public static class b {
        public int aDi = -1;
        public int adn = -1;
        public Boolean aDj = null;
    }

    protected C1784o(C1760n c1760n) {
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        this.f5625E = C1760n.getApplicationContext();
        this.aDa = m9403CY();
        this.awb = m9410Dc();
    }

    String getBidToken() {
        String encodeToString = Base64.encodeToString(new JSONObject(m9402CS()).toString().getBytes(Charset.defaultCharset()), 2);
        return ((Boolean) this.sdk.m9165a(C1709b.aPN)).booleanValue() ? C1807p.m9830a(encodeToString, AbstractC1812u.m9887N(this.sdk), C1807p.a.m9843gW(((Integer) this.sdk.m9165a(C1709b.aPO)).intValue()), this.sdk.getSdkKey(), this.sdk) : encodeToString;
    }

    /* renamed from: CS */
    private Map<String, String> m9402CS() {
        return AbstractC1812u.m9971s(m9449a(null, true, false));
    }

    /* renamed from: a */
    public Map<String, Object> m9449a(Map<String, String> map, boolean z, boolean z2) {
        HashMap hashMap = new HashMap(64);
        Map<String, Object> m9450aL = m9450aL(z);
        Map<String, Object> m9443Db = m9443Db();
        Map<String, Object> m9445Df = m9445Df();
        Map<String, Object> m9446Dg = m9446Dg();
        Map<String, String> allData = this.sdk.m9095BC().getAllData();
        if (z2) {
            hashMap.put("device_info", m9450aL);
            hashMap.put("app_info", m9443Db);
            if (m9445Df != null) {
                hashMap.put("connection_info", m9445Df);
            }
            if (map != null) {
                hashMap.put("ad_info", map);
            }
            if (m9446Dg != null) {
                hashMap.put("location_info", m9446Dg);
            }
            if (!allData.isEmpty()) {
                hashMap.put("targeting_data", allData);
            }
        } else {
            hashMap.putAll(m9450aL);
            hashMap.putAll(m9443Db);
            if (m9445Df != null) {
                hashMap.putAll(m9445Df);
            }
            if (map != null) {
                hashMap.putAll(map);
            }
            if (m9446Dg != null) {
                hashMap.putAll(m9446Dg);
            }
            if (!allData.isEmpty()) {
                hashMap.putAll(allData);
            }
        }
        hashMap.put("accept", "custom_size,launch_app,video");
        hashMap.put(IjkMediaMeta.IJKM_KEY_FORMAT, "json");
        CollectionUtils.putStringIfValid("mediation_provider", this.sdk.getMediationProvider(), hashMap);
        CollectionUtils.putStringIfValid("mediation_provider_v2", this.sdk.m9137CL(), hashMap);
        CollectionUtils.putStringIfValid("plugin_version", (String) this.sdk.m9165a(C1709b.aOD), hashMap);
        CollectionUtils.putLongIfValid("tssf_ms", Long.valueOf(this.sdk.m9127By()), hashMap);
        if (!((Boolean) this.sdk.m9165a(C1709b.aPL)).booleanValue()) {
            hashMap.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.sdk.getSdkKey());
        }
        hashMap.putAll(m9444De());
        if (((Boolean) this.sdk.m9165a(C1709b.aPn)).booleanValue()) {
            C1720g m9109BR = this.sdk.m9109BR();
            hashMap.put("li", Long.valueOf(m9109BR.m8785b(C1719f.aST)));
            hashMap.put("si", Long.valueOf(m9109BR.m8785b(C1719f.aSW)));
            hashMap.put("mad", Long.valueOf(m9109BR.m8785b(C1719f.aSU)));
            hashMap.put("msad", Long.valueOf(m9109BR.m8785b(C1719f.aSX)));
            hashMap.put("pf", Long.valueOf(m9109BR.m8785b(C1719f.aTb)));
            hashMap.put("mpf", Long.valueOf(m9109BR.m8785b(C1719f.aTi)));
            hashMap.put("gpf", Long.valueOf(m9109BR.m8785b(C1719f.aTc)));
            hashMap.put("asoac", Long.valueOf(m9109BR.m8785b(C1719f.aTg)));
        }
        hashMap.put("rid", UUID.randomUUID().toString());
        return hashMap;
    }

    /* renamed from: CT */
    public Map<String, Object> m9436CT() {
        return CollectionUtils.map(this.aDa);
    }

    /* renamed from: CU */
    public Map<String, Object> m9437CU() {
        return CollectionUtils.map(this.awb);
    }

    /* renamed from: CV */
    public Map<String, Object> m9438CV() {
        return m9450aL(false);
    }

    /* renamed from: aL */
    public Map<String, Object> m9450aL(boolean z) {
        Map<String, Object> map;
        synchronized (this.aDb) {
            map = CollectionUtils.map(this.aDa);
        }
        return m9429a(map, z);
    }

    /* renamed from: CW */
    public void m9439CW() {
        synchronized (this.aDb) {
            m9435g(this.aDa);
        }
    }

    /* renamed from: CX */
    public String m9440CX() {
        return AppLovinSdkUtils.isFireOS(this.f5625E) ? "fireos" : DtbConstants.NATIVE_OS_NAME;
    }

    /* renamed from: CY */
    private Map<String, Object> m9403CY() {
        HashMap hashMap = new HashMap(34);
        hashMap.put("api_level", Integer.valueOf(Build.VERSION.SDK_INT));
        hashMap.put("brand", Build.MANUFACTURER);
        hashMap.put("brand_name", Build.BRAND);
        hashMap.put("hardware", Build.HARDWARE);
        hashMap.put("sim", Boolean.valueOf(AppLovinSdkUtils.isEmulator()));
        hashMap.put("aida", Boolean.valueOf(C1795d.m9628KP()));
        hashMap.put("locale", Locale.getDefault().toString());
        hashMap.put("model", Build.MODEL);
        hashMap.put("os", Build.VERSION.RELEASE);
        hashMap.put("platform", m9440CX());
        hashMap.put("revision", Build.DEVICE);
        hashMap.put("tz_offset", Double.valueOf(m9421Ds()));
        hashMap.put("gy", Boolean.valueOf(m9422Dt()));
        hashMap.put("country_code", m9423Du());
        hashMap.put("mcc", m9424Dv());
        hashMap.put("mnc", m9425Dw());
        hashMap.put(C6894a.f14686s0, m9426Dx());
        hashMap.put("is_tablet", Boolean.valueOf(AppLovinSdkUtils.isTablet(this.f5625E)));
        hashMap.put("tv", Boolean.valueOf(AppLovinSdkUtils.isTv(this.f5625E)));
        hashMap.put(ApsMetricsDataMap.APSMETRICS_FIELD_PLATFORMCATEGORY, Integer.valueOf(Runtime.getRuntime().availableProcessors()));
        hashMap.put("hdr", m9428Dz());
        hashMap.put("supported_abis", m9405DA());
        DisplayMetrics displayMetrics = this.f5625E.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
            hashMap.put("adns", Float.valueOf(displayMetrics.density));
            hashMap.put("adnsd", Integer.valueOf(displayMetrics.densityDpi));
            hashMap.put("xdpi", Float.valueOf(displayMetrics.xdpi));
            hashMap.put("ydpi", Float.valueOf(displayMetrics.ydpi));
            Point m9661Y = C1799h.m9661Y(this.f5625E);
            hashMap.put("screen_size_in", Double.valueOf(Math.sqrt(Math.pow(m9661Y.x, 2.0d) + Math.pow(m9661Y.y, 2.0d)) / displayMetrics.xdpi));
            C1799h.a m9664a = C1799h.m9664a(this.f5625E, this.sdk);
            if (m9664a != null) {
                hashMap.put("tl_cr", Integer.valueOf(m9664a.m9666Lh()));
                hashMap.put("tr_cr", Integer.valueOf(m9664a.m9667Li()));
                hashMap.put("bl_cr", Integer.valueOf(m9664a.m9668Lj()));
                hashMap.put("br_cr", Integer.valueOf(m9664a.m9669Lk()));
            }
        }
        hashMap.put("bt_ms", Long.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
        hashMap.put("tbalsi_ms", Long.valueOf(this.sdk.m9135CJ() - C1760n.m9060CH()));
        CollectionUtils.putBooleanIfValid("psase", Boolean.valueOf(C1686aa.m8475M(this.f5625E)), hashMap);
        m9435g(hashMap);
        return hashMap;
    }

    /* renamed from: g */
    private void m9435g(Map<String, Object> map) {
        if (((Boolean) this.sdk.m9165a(C1709b.aOK)).booleanValue() && !map.containsKey(ApsMetricsDataMap.APSMETRICS_FIELD_ADFORMAT)) {
            map.put(ApsMetricsDataMap.APSMETRICS_FIELD_ADFORMAT, Long.valueOf(m9414Dl()));
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOL)).booleanValue() && !map.containsKey("font")) {
            map.put("font", Float.valueOf(m9415Dm()));
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOS)).booleanValue() && AbstractC1812u.m9892Q(this.sdk)) {
            C1700af.m8648A(this.sdk);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOR)).booleanValue() && !map.containsKey("sua")) {
            map.put("sua", System.getProperty("http.agent"));
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aON)).booleanValue() && !map.containsKey("network_restricted")) {
            map.put("network_restricted", Boolean.valueOf(m9412Dh()));
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOV)).booleanValue()) {
            boolean z = true;
            boolean z2 = this.f5625E.getResources().getConfiguration().keyboard == 2;
            boolean hasSystemFeature = this.f5625E.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE");
            boolean hasSystemFeature2 = this.f5625E.getPackageManager().hasSystemFeature("android.hardware.type.pc");
            if (!z2 || (!hasSystemFeature && !hasSystemFeature2)) {
                z = false;
            }
            map.put("is_pc", Boolean.valueOf(z));
        }
    }

    /* renamed from: a */
    private Map<String, Object> m9429a(Map<String, Object> map, boolean z) {
        C1795d.a m9447Di;
        PowerManager powerManager;
        Map<String, Object> map2 = CollectionUtils.map(map);
        Point m9661Y = C1799h.m9661Y(this.f5625E);
        map2.put("dx", Integer.valueOf(m9661Y.x));
        map2.put("dy", Integer.valueOf(m9661Y.y));
        if (z) {
            m9447Di = aDd.get();
            if (m9447Di != null) {
                m9441DD();
            } else if (AbstractC1812u.m9882Lx()) {
                m9447Di = new C1795d.a();
                map2.put("inc", true);
            } else {
                m9447Di = this.sdk.m9110BS().m9447Di();
            }
        } else {
            m9447Di = this.sdk.m9110BS().m9447Di();
        }
        String m9633KR = m9447Di.m9633KR();
        if (StringUtils.isValidString(m9633KR)) {
            map2.put("idfa", m9633KR);
        }
        map2.put("dnt", Boolean.valueOf(m9447Di.m9632KQ()));
        map2.put("dnt_code", m9447Di.m9634KS().m9638KT());
        a aVar = aDf.get();
        if (((Boolean) this.sdk.m9165a(C1709b.aOs)).booleanValue() && aVar != null) {
            map2.put("idfv", aVar.f5626do);
            map2.put("idfv_scope", Integer.valueOf(aVar.aDh));
        }
        Object m8252B = C1645a.m8249zP().m8252B(this.f5625E);
        if (m8252B != null) {
            map2.put(AppLovinSdkExtraParameterKey.HAS_USER_CONSENT, m8252B);
        }
        Object m8252B2 = C1645a.m8248zO().m8252B(this.f5625E);
        if (m8252B2 != null) {
            map2.put(AppLovinSdkExtraParameterKey.AGE_RESTRICTED_USER, m8252B2);
        }
        Object m8252B3 = C1645a.m8250zQ().m8252B(this.f5625E);
        if (m8252B3 != null) {
            map2.put(AppLovinSdkExtraParameterKey.DO_NOT_SELL, m8252B3);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOE)).booleanValue()) {
            b m9413Dk = m9413Dk();
            CollectionUtils.putIntegerIfValid("act", Integer.valueOf(m9413Dk.aDi), map2);
            CollectionUtils.putIntegerIfValid("acm", Integer.valueOf(m9413Dk.adn), map2);
            CollectionUtils.putBooleanIfValid("sowpie", m9413Dk.aDj, map2);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOM)).booleanValue()) {
            map2.put("mtl", Integer.valueOf(this.sdk.m9142Ce().getLastTrimMemoryLevel()));
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOP)).booleanValue()) {
            map2.put("adr", Boolean.valueOf(m9427Dy()));
        }
        Object m9418Dp = z ? (Integer) this.aDe.get() : m9418Dp();
        if (m9418Dp != null) {
            map2.put("volume", m9418Dp);
        }
        CollectionUtils.putBooleanIfValid("ma", m9419Dq(), map2);
        CollectionUtils.putBooleanIfValid("spo", m9420Dr(), map2);
        CollectionUtils.putBooleanIfValid("aif", Boolean.valueOf(!this.sdk.m9142Ce().isApplicationPaused()), map2);
        CollectionUtils.putLongIfValid("af_ts_ms", Long.valueOf(this.sdk.m9142Ce().getAppEnteredForegroundTimeMillis()), map2);
        CollectionUtils.putLongIfValid("ab_ts_ms", Long.valueOf(this.sdk.m9142Ce().getAppEnteredBackgroundTimeMillis()), map2);
        try {
            map2.put("sb", Integer.valueOf((int) ((Settings.System.getInt(this.f5625E.getContentResolver(), "screen_brightness") / 255.0f) * 100.0f)));
        } catch (Settings.SettingNotFoundException e2) {
            if (C1820x.m10022Fn()) {
                this.logger.m10032c("DataCollector", "Unable to collect screen brightness", e2);
            }
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOS)).booleanValue() && AbstractC1812u.m9892Q(this.sdk)) {
            C1700af.m8648A(this.sdk);
            String m8651Fy = C1700af.m8651Fy();
            if (StringUtils.isValidString(m8651Fy)) {
                map2.put(C6894a.f14633R, m8651Fy);
            }
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOG)).booleanValue()) {
            try {
                map2.put(C6894a.f14690u0, Long.valueOf(Environment.getDataDirectory().getFreeSpace()));
                map2.put("tds", Long.valueOf(Environment.getDataDirectory().getTotalSpace()));
            } catch (Throwable th) {
                map2.put(C6894a.f14690u0, -1);
                map2.put("tds", -1);
                if (C1820x.m10022Fn()) {
                    this.logger.m10032c("DataCollector", "Unable to collect total & free space.", th);
                }
            }
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOH)).booleanValue()) {
            ActivityManager activityManager = (ActivityManager) this.f5625E.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                try {
                    activityManager.getMemoryInfo(memoryInfo);
                    map2.put("fm", Long.valueOf(memoryInfo.availMem));
                    map2.put("tm", Long.valueOf(memoryInfo.totalMem));
                    map2.put("lmt", Long.valueOf(memoryInfo.threshold));
                    map2.put("lm", Boolean.valueOf(memoryInfo.lowMemory));
                } catch (Throwable th2) {
                    map2.put("fm", -1);
                    map2.put("tm", -1);
                    map2.put("lmt", -1);
                    if (C1820x.m10022Fn()) {
                        this.logger.m10032c("DataCollector", "Unable to collect memory info.", th2);
                    }
                }
            }
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOI)).booleanValue() && C1799h.m9665d("android.permission.READ_PHONE_STATE", this.f5625E) && C1799h.m9653KZ()) {
            map2.put("rat", Integer.valueOf(((TelephonyManager) this.f5625E.getSystemService("phone")).getDataNetworkType()));
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOF)).booleanValue()) {
            String m9416Dn = m9416Dn();
            if (!TextUtils.isEmpty(m9416Dn)) {
                map2.put("so", m9416Dn);
            }
        }
        map2.put("orientation_lock", m9404CZ());
        if (((Boolean) this.sdk.m9165a(C1709b.aOJ)).booleanValue()) {
            map2.put("vs", Boolean.valueOf(AbstractC1812u.m9884Lz()));
        }
        if (C1799h.m9651KX() && (powerManager = (PowerManager) this.f5625E.getSystemService("power")) != null) {
            map2.put("lpm", Integer.valueOf(powerManager.isPowerSaveMode() ? 1 : 0));
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOT)).booleanValue() && this.sdk.m9146Ci() != null) {
            map2.put("da", Float.valueOf(this.sdk.m9146Ci().m9847Ls()));
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOU)).booleanValue() && this.sdk.m9146Ci() != null) {
            map2.put(ApsMetricsDataMap.APSMETRICS_FIELD_MANUFACTURER, Float.valueOf(this.sdk.m9146Ci().m9846Lr()));
        }
        map2.put("mute_switch", Integer.valueOf(this.sdk.m9147Cj().m8993AV()));
        map2.put("network", C1800i.m9676G(this.sdk));
        String m9417Do = m9417Do();
        if (StringUtils.isValidString(m9417Do)) {
            map2.put("kb", m9417Do);
        }
        ArrayService m9155Cr = this.sdk.m9155Cr();
        if (m9155Cr.isAppHubInstalled()) {
            if (m9155Cr.getIsDirectDownloadEnabled() != null) {
                map2.put("ah_dd_enabled", m9155Cr.getIsDirectDownloadEnabled());
            }
            map2.put("ah_sdk_version_code", Long.valueOf(m9155Cr.getAppHubVersionCode()));
            map2.put("ah_random_user_token", StringUtils.emptyIfNull(m9155Cr.getRandomUserToken()));
            map2.put("ah_sdk_package_name", StringUtils.emptyIfNull(m9155Cr.getAppHubPackageName()));
        }
        return map2;
    }

    /* renamed from: CZ */
    private String m9404CZ() {
        int orientation = AppLovinSdkUtils.getOrientation(this.f5625E);
        return orientation == 1 ? "portrait" : orientation == 2 ? "landscape" : "none";
    }

    /* renamed from: Da */
    public boolean m9442Da() {
        return this.aDc;
    }

    /* renamed from: Db */
    public Map<String, Object> m9443Db() {
        Map<String, Object> map = CollectionUtils.map(this.awb);
        map.put("first_install", Boolean.valueOf(this.sdk.m9136CK()));
        map.put("first_install_v2", Boolean.valueOf(!this.sdk.m9103BL()));
        map.put("test_ads", Boolean.valueOf(this.aDc));
        map.put("muted", Boolean.valueOf(this.sdk.getSettings().isMuted()));
        if (((Boolean) this.sdk.m9165a(C1709b.aOt)).booleanValue()) {
            CollectionUtils.putStringIfValid("cuid", this.sdk.m9128Bz(), map);
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOw)).booleanValue()) {
            map.put("compass_random_token", this.sdk.m9093BA());
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOy)).booleanValue()) {
            map.put("applovin_random_token", this.sdk.m9094BB());
        }
        String name = this.sdk.getUserSegment().getName();
        if (StringUtils.isValidString(name)) {
            map.put("user_segment_name", name);
        }
        map.putAll(m9411Dd());
        if (this.sdk.m9113BW() != null) {
            CollectionUtils.putJsonArrayIfValid("ps_topics", this.sdk.m9113BW().m8486Ft(), map);
        }
        return map;
    }

    /* renamed from: Dc */
    private Map<String, Object> m9410Dc() {
        PackageInfo packageInfo;
        HashMap hashMap = new HashMap();
        PackageManager packageManager = this.f5625E.getPackageManager();
        ApplicationInfo applicationInfo = this.f5625E.getApplicationInfo();
        long lastModified = new File(applicationInfo.sourceDir).lastModified();
        String str = null;
        try {
            packageInfo = packageManager.getPackageInfo(this.f5625E.getPackageName(), 0);
            try {
                str = packageManager.getInstallerPackageName(applicationInfo.packageName);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            packageInfo = null;
        }
        hashMap.put("app_name", packageManager.getApplicationLabel(applicationInfo));
        hashMap.put("app_version", packageInfo != null ? packageInfo.versionName : "");
        hashMap.put("app_version_code", Integer.valueOf(packageInfo != null ? packageInfo.versionCode : -1));
        hashMap.put("package_name", applicationInfo.packageName);
        hashMap.put("vz", StringUtils.toShortSHA1Hash(applicationInfo.packageName));
        if (str == null) {
            str = "";
        }
        hashMap.put("installer_name", str);
        hashMap.put("tg", C1811t.m9863M(this.sdk));
        hashMap.put("debug", Boolean.valueOf(AbstractC1812u.m9946b(C1760n.getApplicationContext(), this.sdk)));
        hashMap.put("ia", Long.valueOf(lastModified));
        hashMap.put("alts_ms", Long.valueOf(C1760n.m9060CH()));
        hashMap.put("j8", Boolean.valueOf(C1760n.m9061CI()));
        hashMap.put("ps_tpg", Boolean.valueOf(C1686aa.m8477O(this.f5625E)));
        hashMap.put("ps_apg", Boolean.valueOf(C1686aa.m8478P(this.f5625E)));
        hashMap.put("ps_capg", Boolean.valueOf(C1686aa.m8479Q(this.f5625E)));
        hashMap.put("ps_aipg", Boolean.valueOf(C1686aa.m8480R(this.f5625E)));
        Long l2 = (Long) this.sdk.m9166a(C1711d.aRk);
        if (l2 != null) {
            hashMap.put("ia_v2", l2);
        } else {
            this.sdk.m9169a((C1711d<C1711d<Long>>) C1711d.aRk, (C1711d<Long>) Long.valueOf(lastModified));
        }
        hashMap.put("sdk_version", AppLovinSdk.VERSION);
        hashMap.put("omid_sdk_version", this.sdk.m9153Cp().getSdkVersion());
        hashMap.put("api_did", this.sdk.m9165a(C1709b.aKl));
        hashMap.put("first_install_v3_ms", packageInfo != null ? Long.valueOf(packageInfo.firstInstallTime) : "");
        hashMap.put("target_sdk", Integer.valueOf(applicationInfo.targetSdkVersion));
        hashMap.put("epv", Integer.valueOf(AbstractC1812u.m9876LC()));
        return hashMap;
    }

    /* renamed from: Dd */
    private Map<String, Object> m9411Dd() {
        HashMap hashMap = new HashMap();
        CollectionUtils.putIntegerIfValid("IABTCF_gdprApplies", this.sdk.m9150Cm().m8332Ar(), hashMap);
        CollectionUtils.putStringIfValid("IABTCF_TCString", this.sdk.m9150Cm().m8333As(), hashMap);
        CollectionUtils.putStringIfValid("IABTCF_AddtlConsent", this.sdk.m9150Cm().m8334At(), hashMap);
        return hashMap;
    }

    /* renamed from: De */
    public Map<String, Object> m9444De() {
        HashMap hashMap = new HashMap();
        hashMap.put("sc", this.sdk.m9165a(C1709b.aKr));
        hashMap.put("sc2", this.sdk.m9165a(C1709b.aKs));
        hashMap.put("sc3", this.sdk.m9165a(C1709b.aKt));
        hashMap.put("server_installed_at", this.sdk.m9165a(C1709b.aKu));
        CollectionUtils.putStringIfValid("persisted_data", (String) this.sdk.m9166a(C1711d.aRM), hashMap);
        return hashMap;
    }

    /* renamed from: Df */
    public Map<String, Object> m9445Df() {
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

    /* renamed from: Dg */
    public Map<String, Object> m9446Dg() {
        if (!this.sdk.getSettings().isLocationCollectionEnabled() || !((Boolean) this.sdk.m9165a(C1709b.aPk)).booleanValue()) {
            return null;
        }
        HashMap hashMap = new HashMap();
        C1819w m9154Cq = this.sdk.m9154Cq();
        boolean m10015Fi = m9154Cq.m10015Fi();
        hashMap.put("loc_services_enabled", Boolean.valueOf(m10015Fi));
        if (!m10015Fi) {
            return hashMap;
        }
        hashMap.put("loc_auth", Boolean.valueOf(m9154Cq.m10014Fh()));
        if (m9154Cq.m10016Fj()) {
            hashMap.put("loc_lat", AbstractC1812u.m9903a(m9154Cq.m10017Fl(), ((Integer) this.sdk.m9165a(C1709b.aPm)).intValue()));
            hashMap.put("loc_long", AbstractC1812u.m9903a(m9154Cq.m10018Fm(), ((Integer) this.sdk.m9165a(C1709b.aPm)).intValue()));
        }
        return hashMap;
    }

    /* renamed from: Dh */
    private boolean m9412Dh() {
        ConnectivityManager connectivityManager;
        if (C1799h.m9653KZ() && (connectivityManager = (ConnectivityManager) this.f5625E.getSystemService("connectivity")) != null) {
            try {
                return connectivityManager.getRestrictBackgroundStatus() == 3;
            } catch (Throwable th) {
                this.sdk.m9105BN();
                if (C1820x.m10022Fn()) {
                    this.sdk.m9105BN().m10032c("DataCollector", "Unable to collect constrained network info.", th);
                }
            }
        }
        return false;
    }

    /* renamed from: Di */
    public C1795d.a m9447Di() {
        C1795d.a m9629U = C1795d.m9629U(this.f5625E);
        if (m9629U == null) {
            return new C1795d.a();
        }
        if (((Boolean) this.sdk.m9165a(C1709b.aOr)).booleanValue()) {
            if (m9629U.m9632KQ() && !((Boolean) this.sdk.m9165a(C1709b.aOq)).booleanValue()) {
                m9629U.m9637dx("");
            }
            aDd.set(m9629U);
        } else {
            m9629U = new C1795d.a();
        }
        boolean z = false;
        if (StringUtils.isValidString(m9629U.m9633KR())) {
            List<String> testDeviceAdvertisingIds = this.sdk.getSettings().getTestDeviceAdvertisingIds();
            if (testDeviceAdvertisingIds != null && testDeviceAdvertisingIds.contains(m9629U.m9633KR())) {
                z = true;
            }
            this.aDc = z;
        } else {
            this.aDc = false;
        }
        return m9629U;
    }

    /* renamed from: a */
    public static void m9431a(C1795d.a aVar) {
        aDd.set(aVar);
    }

    /* renamed from: Dj */
    public a m9448Dj() {
        return aDf.get();
    }

    /* renamed from: a */
    public static void m9430a(a aVar) {
        aDf.set(aVar);
    }

    /* renamed from: Dk */
    private b m9413Dk() {
        b bVar = new b();
        Intent registerReceiver = this.f5625E.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = registerReceiver != null ? registerReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) : -1;
        int intExtra2 = registerReceiver != null ? registerReceiver.getIntExtra("scale", -1) : -1;
        if (intExtra > 0 && intExtra2 > 0) {
            bVar.adn = (int) ((intExtra / intExtra2) * 100.0f);
        } else {
            bVar.adn = -1;
        }
        bVar.aDi = registerReceiver != null ? registerReceiver.getIntExtra("status", -1) : -1;
        if (C1799h.m9649KV()) {
            bVar.aDj = Boolean.valueOf(Settings.Global.getInt(this.f5625E.getContentResolver(), "stay_on_while_plugged_in", -1) > 0);
        } else {
            bVar.aDj = Boolean.valueOf(((((registerReceiver.getIntExtra("plugged", -1) & 1) | 2) | 4) | 8) > 0);
        }
        return bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01aa  */
    /* renamed from: Dl */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private long m9414Dl() {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.C1784o.m9414Dl():long");
    }

    /* renamed from: cD */
    private boolean m9432cD(String str) {
        return m9433cE(str) == 1;
    }

    /* renamed from: cE */
    private int m9433cE(String str) {
        try {
            return Settings.Secure.getInt(this.f5625E.getContentResolver(), str);
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* renamed from: Dm */
    private float m9415Dm() {
        try {
            return Settings.System.getFloat(this.f5625E.getContentResolver(), "font_scale");
        } catch (Settings.SettingNotFoundException e2) {
            if (!C1820x.m10022Fn()) {
                return -1.0f;
            }
            this.logger.m10032c("DataCollector", "Error collecting font scale", e2);
            return -1.0f;
        }
    }

    /* renamed from: Dn */
    private String m9416Dn() {
        AudioManager audioManager = (AudioManager) this.f5625E.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (C1799h.m9652KY()) {
            for (AudioDeviceInfo audioDeviceInfo : audioManager.getDevices(2)) {
                sb.append(audioDeviceInfo.getType());
                sb.append(",");
            }
        } else {
            if (audioManager.isWiredHeadsetOn()) {
                sb.append("3,");
            }
            if (audioManager.isBluetoothScoOn()) {
                sb.append("7,");
            }
            if (audioManager.isBluetoothA2dpOn()) {
                sb.append(8);
            }
        }
        if (sb.length() > 0 && sb.charAt(sb.length() - 1) == ',') {
            sb.deleteCharAt(sb.length() - 1);
        }
        String sb2 = sb.toString();
        if (TextUtils.isEmpty(sb2) && C1820x.m10022Fn()) {
            this.logger.m10033f("DataCollector", "No sound outputs detected");
        }
        return sb2;
    }

    /* renamed from: Do */
    private String m9417Do() {
        if (!C1799h.m9653KZ()) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            LocaleList locales = this.f5625E.getResources().getConfiguration().getLocales();
            for (int i2 = 0; i2 < locales.size(); i2++) {
                sb.append(locales.get(i2));
                sb.append(",");
            }
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) == ',') {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: Dp */
    private Integer m9418Dp() {
        if (((AudioManager) this.f5625E.getSystemService("audio")) == null) {
            return null;
        }
        try {
            return Integer.valueOf((int) (r0.getStreamVolume(3) * ((Float) this.sdk.m9165a(C1709b.aOQ)).floatValue()));
        } catch (Throwable th) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10032c("DataCollector", "Unable to collect device volume", th);
            }
            return null;
        }
    }

    /* renamed from: Dq */
    private Boolean m9419Dq() {
        AudioManager audioManager = (AudioManager) this.f5625E.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        return Boolean.valueOf(audioManager.isMusicActive());
    }

    /* renamed from: Dr */
    private Boolean m9420Dr() {
        AudioManager audioManager = (AudioManager) this.f5625E.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        return Boolean.valueOf(audioManager.isSpeakerphoneOn());
    }

    /* renamed from: Ds */
    private double m9421Ds() {
        return Math.round((TimeZone.getDefault().getOffset(new Date().getTime()) * 10.0d) / 3600000.0d) / 10.0d;
    }

    /* renamed from: Dt */
    private boolean m9422Dt() {
        SensorManager sensorManager = (SensorManager) this.f5625E.getSystemService("sensor");
        return (sensorManager == null || sensorManager.getDefaultSensor(4) == null) ? false : true;
    }

    /* renamed from: Du */
    private String m9423Du() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f5625E.getSystemService("phone");
        return telephonyManager != null ? telephonyManager.getSimCountryIso().toUpperCase(Locale.ENGLISH) : "";
    }

    /* renamed from: Dv */
    private String m9424Dv() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f5625E.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            String networkOperator = telephonyManager.getNetworkOperator();
            return networkOperator.substring(0, Math.min(3, networkOperator.length()));
        } catch (Throwable th) {
            if (!C1820x.m10022Fn()) {
                return "";
            }
            this.logger.m10032c("DataCollector", "Unable to collect mobile country code", th);
            return "";
        }
    }

    /* renamed from: Dw */
    private String m9425Dw() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f5625E.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            String networkOperator = telephonyManager.getNetworkOperator();
            return networkOperator.substring(Math.min(3, networkOperator.length()));
        } catch (Throwable th) {
            if (!C1820x.m10022Fn()) {
                return "";
            }
            this.logger.m10032c("DataCollector", "Unable to collect mobile network code", th);
            return "";
        }
    }

    /* renamed from: Dx */
    private String m9426Dx() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f5625E.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            return telephonyManager.getNetworkOperatorName();
        } catch (Throwable th) {
            if (!C1820x.m10022Fn()) {
                return "";
            }
            this.logger.m10032c("DataCollector", "Unable to collect carrier", th);
            return "";
        }
    }

    /* renamed from: Dy */
    private boolean m9427Dy() {
        try {
            if (!m9406DB()) {
                if (!m9407DC()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: Dz */
    private Boolean m9428Dz() {
        if (C1799h.m9654La()) {
            return Boolean.valueOf(this.f5625E.getResources().getConfiguration().isScreenHdr());
        }
        return null;
    }

    /* renamed from: DA */
    private String[] m9405DA() {
        if (C1799h.m9651KX()) {
            return Build.SUPPORTED_ABIS;
        }
        return null;
    }

    /* renamed from: DB */
    private boolean m9406DB() {
        String str = Build.TAGS;
        return str != null && str.contains(m9434cF("lz}$blpz"));
    }

    /* renamed from: DC */
    private boolean m9407DC() {
        String[] strArr = {"&zpz}ld&hyy&Z|yl{|zl{'hyb", "&zk`g&z|", "&zpz}ld&k`g&z|", "&zpz}ld&qk`g&z|", "&mh}h&efjhe&qk`g&z|", "&mh}h&efjhe&k`g&z|", "&zpz}ld&zm&qk`g&z|", "&zpz}ld&k`g&oh`ezhol&z|", "&mh}h&efjhe&z|"};
        for (int i2 = 0; i2 < 9; i2++) {
            if (new File(m9434cF(strArr[i2])).exists()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: cF */
    private String m9434cF(String str) {
        int length = str.length();
        int[] iArr = {11, 12, 10, 3, 2, 1, 15, 10, 15, 14};
        char[] cArr = new char[length];
        for (int i2 = 0; i2 < length; i2++) {
            cArr[i2] = str.charAt(i2);
            for (int i3 = 9; i3 >= 0; i3--) {
                cArr[i2] = (char) (cArr[i2] ^ iArr[i3]);
            }
        }
        return new String(cArr);
    }

    /* renamed from: DD */
    public void m9441DD() {
        this.sdk.m9106BO().m8929a(new C1734i(this.sdk, new C1734i.a() { // from class: com.applovin.impl.sdk.o.1
            @Override // com.applovin.impl.sdk.p105e.C1734i.a
            /* renamed from: b */
            public void mo8887b(C1795d.a aVar) {
                C1784o.aDd.set(aVar);
            }
        }), C1742q.b.ADVERTISING_INFO_COLLECTION);
        this.sdk.m9106BO().m8929a(new C1724ab(this.sdk, true, "setDeviceVolume", new Runnable() { // from class: com.applovin.impl.sdk.o$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1784o.this.m9408DE();
            }
        }), C1742q.b.CACHING_OTHER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: DE */
    public /* synthetic */ void m9408DE() {
        this.aDe.set(m9418Dp());
    }

    /* renamed from: com.applovin.impl.sdk.o$a */
    public static class a {
        public final int aDh;

        /* renamed from: do */
        public final String f5626do;

        public a(String str, int i2) {
            this.f5626do = str;
            this.aDh = i2;
        }
    }
}
