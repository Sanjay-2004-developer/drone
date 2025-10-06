package com.ironsource.mediationsdk.utils;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.amazon.device.ads.DtbDeviceData;
import com.applovin.sdk.AppLovinEventTypes;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.g0;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes3.dex */
public class g implements Runnable {
    public static final String K = "sdkVersion";
    public static final String L = "AdvIdOptOutReason";
    private static final int M = 15;
    private static final int N = 840;
    private static final int O = -720;
    private Context J;

    /* renamed from: a, reason: collision with root package name */
    private final String f10622a = getClass().getSimpleName();

    /* renamed from: b, reason: collision with root package name */
    private final String f10623b = "bundleId";

    /* renamed from: c, reason: collision with root package name */
    private final String f10624c = com.ironsource.environment.n.h1;

    /* renamed from: d, reason: collision with root package name */
    private final String f10625d = "isLimitAdTrackingEnabled";

    /* renamed from: e, reason: collision with root package name */
    private final String f10626e = "appKey";

    /* renamed from: f, reason: collision with root package name */
    private final String f10627f = com.ironsource.environment.n.p0;

    /* renamed from: g, reason: collision with root package name */
    private final String f10628g = DtbDeviceData.DEVICE_DATA_OS_VERSION_KEY;

    /* renamed from: h, reason: collision with root package name */
    private final String f10629h = "connectionType";

    /* renamed from: i, reason: collision with root package name */
    private final String f10630i = IjkMediaMeta.IJKM_KEY_LANGUAGE;

    /* renamed from: j, reason: collision with root package name */
    private final String f10631j = "deviceOEM";

    /* renamed from: k, reason: collision with root package name */
    private final String f10632k = "deviceModel";

    /* renamed from: l, reason: collision with root package name */
    private final String f10633l = "mobileCarrier";

    /* renamed from: m, reason: collision with root package name */
    private final String f10634m = "externalFreeMemory";

    /* renamed from: n, reason: collision with root package name */
    private final String f10635n = "internalFreeMemory";

    /* renamed from: o, reason: collision with root package name */
    private final String f10636o = "battery";

    /* renamed from: p, reason: collision with root package name */
    private final String f10637p = "gmtMinutesOffset";

    /* renamed from: q, reason: collision with root package name */
    private final String f10638q = "appVersion";

    /* renamed from: r, reason: collision with root package name */
    private final String f10639r = com.ironsource.environment.n.j0;

    /* renamed from: s, reason: collision with root package name */
    private final String f10640s = "pluginType";
    private final String t = "pluginVersion";
    private final String u = "plugin_fw_v";
    private final String v = "jb";
    private final String w = "advertisingIdType";
    private final String x = "mt";
    private final String y = "firstSession";
    private final String z = "mcc";
    private final String A = "mnc";
    private final String B = "icc";
    private final String C = "tz";
    private final String D = "auid";
    private final String E = "userLat";
    private final String F = "publisherAPI";
    private final String G = "missingDependencies";
    private final String H = "missingManifest";
    private final String I = "other";

    private g() {
    }

    public g(Context context) {
        this.J = context.getApplicationContext();
    }

    private String a(String str) {
        return TextUtils.isEmpty(str) ? "missingDependencies" : !com.ironsource.environment.g.f8901a.b() ? "publisherAPI" : !com.ironsource.services.a.E(this.J) ? "missingManifest" : Boolean.parseBoolean(str) ? "userLat" : "other";
    }

    private Map<String, Object> a() {
        boolean z;
        String str;
        HashMap hashMap = new HashMap();
        hashMap.put(com.ironsource.environment.n.j0, IronSourceUtils.getSessionId());
        String e2 = e();
        if (!TextUtils.isEmpty(e2)) {
            hashMap.put("bundleId", e2);
            String b2 = com.ironsource.environment.c.b(this.J, e2);
            if (!TextUtils.isEmpty(b2)) {
                hashMap.put("appVersion", b2);
            }
        }
        hashMap.put("appKey", c());
        String N2 = com.ironsource.services.a.N(this.J);
        String O2 = com.ironsource.services.a.O(this.J);
        boolean z2 = false;
        if (TextUtils.isEmpty(N2)) {
            N2 = com.ironsource.services.a.z(this.J);
            z = true;
            str = !TextUtils.isEmpty(N2) ? IronSourceConstants.TYPE_UUID : "";
        } else {
            str = IronSourceConstants.TYPE_GAID;
            z = false;
        }
        if (!TextUtils.isEmpty(N2)) {
            hashMap.put(com.ironsource.environment.n.h1, N2);
            hashMap.put("advertisingIdType", str);
        }
        if (!TextUtils.isEmpty(O2)) {
            z2 = Boolean.parseBoolean(O2);
            hashMap.put("isLimitAdTrackingEnabled", Boolean.valueOf(z2));
        }
        if (z || z2) {
            hashMap.put(L, a(O2));
        }
        hashMap.put(com.ironsource.environment.n.p0, h());
        if (!TextUtils.isEmpty(b())) {
            hashMap.put(DtbDeviceData.DEVICE_DATA_OS_VERSION_KEY, b());
        }
        String connectionType = IronSourceUtils.getConnectionType(this.J);
        if (!TextUtils.isEmpty(connectionType)) {
            hashMap.put("connectionType", connectionType);
        }
        hashMap.put("sdkVersion", r());
        String l2 = l();
        if (!TextUtils.isEmpty(l2)) {
            hashMap.put(IjkMediaMeta.IJKM_KEY_LANGUAGE, l2);
        }
        String g2 = g();
        if (!TextUtils.isEmpty(g2)) {
            hashMap.put("deviceOEM", g2);
        }
        String f2 = f();
        if (!TextUtils.isEmpty(f2)) {
            hashMap.put("deviceModel", f2);
        }
        String n2 = n();
        if (!TextUtils.isEmpty(n2)) {
            hashMap.put("mobileCarrier", n2);
        }
        hashMap.put("internalFreeMemory", Long.valueOf(k()));
        hashMap.put("externalFreeMemory", Long.valueOf(i()));
        hashMap.put("battery", Integer.valueOf(d()));
        int j2 = j();
        if (a(j2)) {
            hashMap.put("gmtMinutesOffset", Integer.valueOf(j2));
        }
        String p2 = p();
        if (!TextUtils.isEmpty(p2)) {
            hashMap.put("pluginType", p2);
        }
        String q2 = q();
        if (!TextUtils.isEmpty(q2)) {
            hashMap.put("pluginVersion", q2);
        }
        String o2 = o();
        if (!TextUtils.isEmpty(o2)) {
            hashMap.put("plugin_fw_v", o2);
        }
        String valueOf = String.valueOf(com.ironsource.services.a.s());
        if (!TextUtils.isEmpty(valueOf)) {
            hashMap.put("jb", valueOf);
        }
        String m2 = m();
        if (!TextUtils.isEmpty(m2)) {
            hashMap.put("mt", m2);
        }
        String valueOf2 = String.valueOf(IronSourceUtils.getFirstSession(this.J));
        if (!TextUtils.isEmpty(valueOf2)) {
            hashMap.put("firstSession", valueOf2);
        }
        String f3 = com.ironsource.services.a.f(this.J);
        if (!TextUtils.isEmpty(f3)) {
            hashMap.put("auid", f3);
        }
        hashMap.put("mcc", Integer.valueOf(com.ironsource.network.b.b(this.J)));
        hashMap.put("mnc", Integer.valueOf(com.ironsource.network.b.c(this.J)));
        String y = com.ironsource.services.a.y(this.J);
        if (!TextUtils.isEmpty(y)) {
            hashMap.put("icc", y);
        }
        String m3 = com.ironsource.services.a.m();
        if (!TextUtils.isEmpty(m3)) {
            hashMap.put("tz", m3);
        }
        IronLog.INTERNAL.verbose("collecting data for events: " + hashMap);
        return hashMap;
    }

    private boolean a(int i2) {
        return i2 <= N && i2 >= O && i2 % 15 == 0;
    }

    private String b() {
        try {
            String str = Build.VERSION.RELEASE;
            return "" + Build.VERSION.SDK_INT + "(" + str + ")";
        } catch (Exception unused) {
            return "";
        }
    }

    private String c() {
        return g0.o().p();
    }

    private int d() {
        try {
            Intent registerReceiver = this.J.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int intExtra = registerReceiver != null ? registerReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) : 0;
            int intExtra2 = registerReceiver != null ? registerReceiver.getIntExtra("scale", -1) : 0;
            if (intExtra == -1 || intExtra2 == -1) {
                return -1;
            }
            return (int) ((intExtra / intExtra2) * 100.0f);
        } catch (Exception e2) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, this.f10622a + ":getBatteryLevel()", e2);
            return -1;
        }
    }

    private String e() {
        try {
            return this.J.getPackageName();
        } catch (Exception unused) {
            return "";
        }
    }

    private String f() {
        try {
            return Build.MODEL;
        } catch (Exception unused) {
            return "";
        }
    }

    private String g() {
        try {
            return Build.MANUFACTURER;
        } catch (Exception unused) {
            return "";
        }
    }

    private String h() {
        return "Android";
    }

    private long i() {
        if (!s()) {
            return -1L;
        }
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return (statFs.getAvailableBlocks() * statFs.getBlockSize()) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }

    private int j() {
        try {
            TimeZone timeZone = TimeZone.getDefault();
            return Math.round(((timeZone.getOffset(Calendar.getInstance(timeZone).getTimeInMillis()) / 1000) / 60) / 15) * 15;
        } catch (Exception e2) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, this.f10622a + ":getGmtMinutesOffset()", e2);
            return 0;
        }
    }

    private long k() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return (statFs.getAvailableBlocks() * statFs.getBlockSize()) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        } catch (Exception unused) {
            return -1L;
        }
    }

    private String l() {
        try {
            return Locale.getDefault().getLanguage();
        } catch (Exception unused) {
            return "";
        }
    }

    private String m() {
        return g0.o().r();
    }

    private String n() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.J.getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            String networkOperatorName = telephonyManager.getNetworkOperatorName();
            return !networkOperatorName.equals("") ? networkOperatorName : "";
        } catch (Exception e2) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, this.f10622a + ":getMobileCarrier()", e2);
            return "";
        }
    }

    private String o() {
        try {
            return ConfigFile.getConfigFile().getPluginFrameworkVersion();
        } catch (Exception e2) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginFrameworkVersion()", e2);
            return "";
        }
    }

    private String p() {
        try {
            return ConfigFile.getConfigFile().getPluginType();
        } catch (Exception e2) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginType()", e2);
            return "";
        }
    }

    private String q() {
        try {
            return ConfigFile.getConfigFile().getPluginVersion();
        } catch (Exception e2) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginVersion()", e2);
            return "";
        }
    }

    private String r() {
        return IronSourceUtils.getSDKVersion();
    }

    private boolean s() {
        try {
            return Environment.getExternalStorageState().equals("mounted");
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            com.ironsource.mediationsdk.sdk.d.a().a(a());
        } catch (Exception e2) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "Thread name = " + getClass().getSimpleName(), e2);
        }
    }
}
