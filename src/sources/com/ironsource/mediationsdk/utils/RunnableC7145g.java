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
import com.ironsource.environment.C6889c;
import com.ironsource.environment.C6893g;
import com.ironsource.environment.C6905n;
import com.ironsource.mediationsdk.C7044g0;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.sdk.C7109d;
import com.ironsource.network.C7167b;
import com.ironsource.services.C7300a;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.ironsource.mediationsdk.utils.g */
/* loaded from: classes3.dex */
public class RunnableC7145g implements Runnable {

    /* renamed from: K */
    public static final String f16780K = "sdkVersion";

    /* renamed from: L */
    public static final String f16781L = "AdvIdOptOutReason";

    /* renamed from: M */
    private static final int f16782M = 15;

    /* renamed from: N */
    private static final int f16783N = 840;

    /* renamed from: O */
    private static final int f16784O = -720;

    /* renamed from: J */
    private Context f16794J;

    /* renamed from: a */
    private final String f16795a = getClass().getSimpleName();

    /* renamed from: b */
    private final String f16796b = "bundleId";

    /* renamed from: c */
    private final String f16797c = C6905n.f14835h1;

    /* renamed from: d */
    private final String f16798d = "isLimitAdTrackingEnabled";

    /* renamed from: e */
    private final String f16799e = "appKey";

    /* renamed from: f */
    private final String f16800f = C6905n.f14858p0;

    /* renamed from: g */
    private final String f16801g = DtbDeviceData.DEVICE_DATA_OS_VERSION_KEY;

    /* renamed from: h */
    private final String f16802h = "connectionType";

    /* renamed from: i */
    private final String f16803i = IjkMediaMeta.IJKM_KEY_LANGUAGE;

    /* renamed from: j */
    private final String f16804j = "deviceOEM";

    /* renamed from: k */
    private final String f16805k = "deviceModel";

    /* renamed from: l */
    private final String f16806l = "mobileCarrier";

    /* renamed from: m */
    private final String f16807m = "externalFreeMemory";

    /* renamed from: n */
    private final String f16808n = "internalFreeMemory";

    /* renamed from: o */
    private final String f16809o = "battery";

    /* renamed from: p */
    private final String f16810p = "gmtMinutesOffset";

    /* renamed from: q */
    private final String f16811q = "appVersion";

    /* renamed from: r */
    private final String f16812r = C6905n.f14840j0;

    /* renamed from: s */
    private final String f16813s = "pluginType";

    /* renamed from: t */
    private final String f16814t = "pluginVersion";

    /* renamed from: u */
    private final String f16815u = "plugin_fw_v";

    /* renamed from: v */
    private final String f16816v = "jb";

    /* renamed from: w */
    private final String f16817w = "advertisingIdType";

    /* renamed from: x */
    private final String f16818x = "mt";

    /* renamed from: y */
    private final String f16819y = "firstSession";

    /* renamed from: z */
    private final String f16820z = "mcc";

    /* renamed from: A */
    private final String f16785A = "mnc";

    /* renamed from: B */
    private final String f16786B = "icc";

    /* renamed from: C */
    private final String f16787C = "tz";

    /* renamed from: D */
    private final String f16788D = "auid";

    /* renamed from: E */
    private final String f16789E = "userLat";

    /* renamed from: F */
    private final String f16790F = "publisherAPI";

    /* renamed from: G */
    private final String f16791G = "missingDependencies";

    /* renamed from: H */
    private final String f16792H = "missingManifest";

    /* renamed from: I */
    private final String f16793I = "other";

    private RunnableC7145g() {
    }

    public RunnableC7145g(Context context) {
        this.f16794J = context.getApplicationContext();
    }

    /* renamed from: a */
    private String m22613a(String str) {
        return TextUtils.isEmpty(str) ? "missingDependencies" : !C6893g.f14594a.m20564b() ? "publisherAPI" : !C7300a.m23881E(this.f16794J) ? "missingManifest" : Boolean.parseBoolean(str) ? "userLat" : "other";
    }

    /* renamed from: a */
    private Map<String, Object> m22614a() {
        boolean z;
        String str;
        HashMap hashMap = new HashMap();
        hashMap.put(C6905n.f14840j0, IronSourceUtils.getSessionId());
        String m22619e = m22619e();
        if (!TextUtils.isEmpty(m22619e)) {
            hashMap.put("bundleId", m22619e);
            String m20533b = C6889c.m20533b(this.f16794J, m22619e);
            if (!TextUtils.isEmpty(m20533b)) {
                hashMap.put("appVersion", m20533b);
            }
        }
        hashMap.put("appKey", m22617c());
        String m23890N = C7300a.m23890N(this.f16794J);
        String m23891O = C7300a.m23891O(this.f16794J);
        boolean z2 = false;
        if (TextUtils.isEmpty(m23890N)) {
            m23890N = C7300a.m23946z(this.f16794J);
            z = true;
            str = !TextUtils.isEmpty(m23890N) ? IronSourceConstants.TYPE_UUID : "";
        } else {
            str = IronSourceConstants.TYPE_GAID;
            z = false;
        }
        if (!TextUtils.isEmpty(m23890N)) {
            hashMap.put(C6905n.f14835h1, m23890N);
            hashMap.put("advertisingIdType", str);
        }
        if (!TextUtils.isEmpty(m23891O)) {
            z2 = Boolean.parseBoolean(m23891O);
            hashMap.put("isLimitAdTrackingEnabled", Boolean.valueOf(z2));
        }
        if (z || z2) {
            hashMap.put(f16781L, m22613a(m23891O));
        }
        hashMap.put(C6905n.f14858p0, m22622h());
        if (!TextUtils.isEmpty(m22616b())) {
            hashMap.put(DtbDeviceData.DEVICE_DATA_OS_VERSION_KEY, m22616b());
        }
        String connectionType = IronSourceUtils.getConnectionType(this.f16794J);
        if (!TextUtils.isEmpty(connectionType)) {
            hashMap.put("connectionType", connectionType);
        }
        hashMap.put("sdkVersion", m22632r());
        String m22626l = m22626l();
        if (!TextUtils.isEmpty(m22626l)) {
            hashMap.put(IjkMediaMeta.IJKM_KEY_LANGUAGE, m22626l);
        }
        String m22621g = m22621g();
        if (!TextUtils.isEmpty(m22621g)) {
            hashMap.put("deviceOEM", m22621g);
        }
        String m22620f = m22620f();
        if (!TextUtils.isEmpty(m22620f)) {
            hashMap.put("deviceModel", m22620f);
        }
        String m22628n = m22628n();
        if (!TextUtils.isEmpty(m22628n)) {
            hashMap.put("mobileCarrier", m22628n);
        }
        hashMap.put("internalFreeMemory", Long.valueOf(m22625k()));
        hashMap.put("externalFreeMemory", Long.valueOf(m22623i()));
        hashMap.put("battery", Integer.valueOf(m22618d()));
        int m22624j = m22624j();
        if (m22615a(m22624j)) {
            hashMap.put("gmtMinutesOffset", Integer.valueOf(m22624j));
        }
        String m22630p = m22630p();
        if (!TextUtils.isEmpty(m22630p)) {
            hashMap.put("pluginType", m22630p);
        }
        String m22631q = m22631q();
        if (!TextUtils.isEmpty(m22631q)) {
            hashMap.put("pluginVersion", m22631q);
        }
        String m22629o = m22629o();
        if (!TextUtils.isEmpty(m22629o)) {
            hashMap.put("plugin_fw_v", m22629o);
        }
        String valueOf = String.valueOf(C7300a.m23939s());
        if (!TextUtils.isEmpty(valueOf)) {
            hashMap.put("jb", valueOf);
        }
        String m22627m = m22627m();
        if (!TextUtils.isEmpty(m22627m)) {
            hashMap.put("mt", m22627m);
        }
        String valueOf2 = String.valueOf(IronSourceUtils.getFirstSession(this.f16794J));
        if (!TextUtils.isEmpty(valueOf2)) {
            hashMap.put("firstSession", valueOf2);
        }
        String m23913f = C7300a.m23913f(this.f16794J);
        if (!TextUtils.isEmpty(m23913f)) {
            hashMap.put("auid", m23913f);
        }
        hashMap.put("mcc", Integer.valueOf(C7167b.m22842b(this.f16794J)));
        hashMap.put("mnc", Integer.valueOf(C7167b.m22843c(this.f16794J)));
        String m23945y = C7300a.m23945y(this.f16794J);
        if (!TextUtils.isEmpty(m23945y)) {
            hashMap.put("icc", m23945y);
        }
        String m23927m = C7300a.m23927m();
        if (!TextUtils.isEmpty(m23927m)) {
            hashMap.put("tz", m23927m);
        }
        IronLog.INTERNAL.verbose("collecting data for events: " + hashMap);
        return hashMap;
    }

    /* renamed from: a */
    private boolean m22615a(int i2) {
        return i2 <= f16783N && i2 >= f16784O && i2 % 15 == 0;
    }

    /* renamed from: b */
    private String m22616b() {
        try {
            String str = Build.VERSION.RELEASE;
            return "" + Build.VERSION.SDK_INT + "(" + str + ")";
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: c */
    private String m22617c() {
        return C7044g0.m21602o().m21681p();
    }

    /* renamed from: d */
    private int m22618d() {
        try {
            Intent registerReceiver = this.f16794J.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int intExtra = registerReceiver != null ? registerReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) : 0;
            int intExtra2 = registerReceiver != null ? registerReceiver.getIntExtra("scale", -1) : 0;
            if (intExtra == -1 || intExtra2 == -1) {
                return -1;
            }
            return (int) ((intExtra / intExtra2) * 100.0f);
        } catch (Exception e2) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, this.f16795a + ":getBatteryLevel()", e2);
            return -1;
        }
    }

    /* renamed from: e */
    private String m22619e() {
        try {
            return this.f16794J.getPackageName();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: f */
    private String m22620f() {
        try {
            return Build.MODEL;
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: g */
    private String m22621g() {
        try {
            return Build.MANUFACTURER;
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: h */
    private String m22622h() {
        return "Android";
    }

    /* renamed from: i */
    private long m22623i() {
        if (!m22633s()) {
            return -1L;
        }
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return (statFs.getAvailableBlocks() * statFs.getBlockSize()) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }

    /* renamed from: j */
    private int m22624j() {
        try {
            TimeZone timeZone = TimeZone.getDefault();
            return Math.round(((timeZone.getOffset(Calendar.getInstance(timeZone).getTimeInMillis()) / 1000) / 60) / 15) * 15;
        } catch (Exception e2) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, this.f16795a + ":getGmtMinutesOffset()", e2);
            return 0;
        }
    }

    /* renamed from: k */
    private long m22625k() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return (statFs.getAvailableBlocks() * statFs.getBlockSize()) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* renamed from: l */
    private String m22626l() {
        try {
            return Locale.getDefault().getLanguage();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: m */
    private String m22627m() {
        return C7044g0.m21602o().m21683r();
    }

    /* renamed from: n */
    private String m22628n() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.f16794J.getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            String networkOperatorName = telephonyManager.getNetworkOperatorName();
            return !networkOperatorName.equals("") ? networkOperatorName : "";
        } catch (Exception e2) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, this.f16795a + ":getMobileCarrier()", e2);
            return "";
        }
    }

    /* renamed from: o */
    private String m22629o() {
        try {
            return ConfigFile.getConfigFile().getPluginFrameworkVersion();
        } catch (Exception e2) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginFrameworkVersion()", e2);
            return "";
        }
    }

    /* renamed from: p */
    private String m22630p() {
        try {
            return ConfigFile.getConfigFile().getPluginType();
        } catch (Exception e2) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginType()", e2);
            return "";
        }
    }

    /* renamed from: q */
    private String m22631q() {
        try {
            return ConfigFile.getConfigFile().getPluginVersion();
        } catch (Exception e2) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginVersion()", e2);
            return "";
        }
    }

    /* renamed from: r */
    private String m22632r() {
        return IronSourceUtils.getSDKVersion();
    }

    /* renamed from: s */
    private boolean m22633s() {
        try {
            return Environment.getExternalStorageState().equals("mounted");
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C7109d.m22360a().m22363a(m22614a());
        } catch (Exception e2) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "Thread name = " + getClass().getSimpleName(), e2);
        }
    }
}
