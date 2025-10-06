package com.bytedance.sdk.openadsdk.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2529m;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.C2883c;
import com.bytedance.sdk.openadsdk.core.C2924j;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.p244e.C2894c;
import com.bytedance.sdk.openadsdk.core.settings.C2992c;
import com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3088g;
import com.bytedance.sdk.openadsdk.utils.C3170e;
import com.com.bytedance.overseas.sdk.p281b.C3196a;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.ironsource.environment.globaldata.C6894a;
import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes2.dex */
public class DeviceUtils {

    /* renamed from: a */
    public static String f12998a = "";

    /* renamed from: b */
    private static volatile boolean f12999b = false;

    /* renamed from: c */
    private static volatile boolean f13000c = false;

    /* renamed from: d */
    private static volatile boolean f13001d = true;

    /* renamed from: e */
    private static long f13002e;

    /* renamed from: f */
    private static int f13003f;

    /* renamed from: g */
    private static int f13004g;

    /* renamed from: h */
    private static int f13005h;

    /* renamed from: i */
    private static int f13006i;

    /* renamed from: j */
    private static int f13007j;

    /* renamed from: k */
    private static int f13008k;

    @JProtect
    /* renamed from: a */
    public static boolean m18196a() {
        if (SystemClock.elapsedRealtime() - f13002e >= 20000) {
            f13002e = SystemClock.elapsedRealtime();
            try {
                PowerManager powerManager = (PowerManager) C2985o.m16723a().getSystemService("power");
                if (powerManager != null) {
                    f13001d = powerManager.isInteractive();
                }
            } catch (Throwable th) {
                C2528l.m13490e("TTAD.DeviceUtils", th.getMessage());
            }
        }
        return f13001d;
    }

    /* renamed from: a */
    public static boolean m18197a(Context context) {
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m18202b(Context context) {
        try {
            return (context.getResources().getConfiguration().uiMode & 15) == 4;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: c */
    public static int m18204c(Context context) {
        if (m18202b(context)) {
            return 3;
        }
        return m18197a(context) ? 2 : 1;
    }

    /* renamed from: a */
    private static void m18195a(JSONObject jSONObject) throws JSONException {
        m18201b(jSONObject);
    }

    /* renamed from: b */
    private static void m18201b(JSONObject jSONObject) throws JSONException {
        jSONObject.put("model", Build.MODEL);
        if (C2985o.m16727d().mo16833A(C6894a.f14692v0)) {
            jSONObject.put(C6894a.f14692v0, C3196a.m18517a().m18519b());
        }
    }

    @JProtect
    /* renamed from: a */
    public static JSONObject m18194a(Context context, boolean z) {
        String m18291b;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sys_adb_status", m18210e(context));
            m18195a(jSONObject);
            jSONObject.put("type", m18204c(context));
            jSONObject.put("os", 1);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("conn_type", C3164ac.m18328l(context));
            jSONObject.put("app_set_id", C2992c.m16819c());
            jSONObject.put("app_set_id_scope", C2992c.m16817b());
            jSONObject.put("installed_source", C2992c.m16820d());
            jSONObject.put("screen_width", C3165ad.m18382c(context));
            jSONObject.put("screen_height", C3165ad.m18387d(context));
            jSONObject.put("sec_did", C2894c.m15655c());
            InterfaceC2994e m16727d = C2985o.m16727d();
            if (m16727d.mo16833A("boot")) {
                jSONObject.put("boot", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                jSONObject.put("power_on_time", String.valueOf(SystemClock.elapsedRealtime()));
            }
            jSONObject.put("uuid", C2924j.m15953c(context));
            jSONObject.put("rom_version", C3185t.m18454a());
            jSONObject.put("sys_compiling_time", C2924j.m15952b(context));
            jSONObject.put("timezone", C3164ac.m18337r());
            jSONObject.put(IjkMediaMeta.IJKM_KEY_LANGUAGE, C2924j.m15948a());
            jSONObject.put("carrier_name", C3186u.m18482a());
            if (z) {
                m18291b = C3164ac.m18275a(context);
            } else {
                m18291b = C3164ac.m18291b(context);
            }
            jSONObject.put("total_mem", String.valueOf(Long.parseLong(m18291b) * 1024));
            jSONObject.put("locale_language", m18205c());
            jSONObject.put("screen_bright", Math.ceil(m18206d() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", m18196a() ? 0 : 1);
            jSONObject.put("cpu_num", C3171f.m18417a(context));
            jSONObject.put("cpu_max_freq", C3171f.m18419b(context));
            jSONObject.put("cpu_min_freq", C3171f.m18420c(context));
            C3170e.a m18413a = C3170e.m18413a();
            jSONObject.put("battery_remaining_pct", (int) m18413a.f13082b);
            jSONObject.put("is_charging", m18413a.f13081a);
            jSONObject.put("total_space", String.valueOf(C3164ac.m18294c(context)));
            jSONObject.put("free_space_in", String.valueOf(C3164ac.m18299d(context)));
            jSONObject.put("sdcard_size", String.valueOf(C3164ac.m18303e(context)));
            jSONObject.put("rooted", C3164ac.m18307f(context));
            jSONObject.put("enable_assisted_clicking", m18209e());
            jSONObject.put("force_language", C2535s.m13523a(context, "tt_choose_language"));
            jSONObject.put("airplane", m18212f(context));
            jSONObject.put("darkmode", m18225m(context));
            jSONObject.put("headset", m18227n(context));
            jSONObject.put("ringmute", m18214g(context));
            jSONObject.put("screenscale", m18228o(context));
            jSONObject.put("volume", m18213g());
            jSONObject.put("low_power_mode", m18229p(context));
            if (m16727d.mo16833A("mnc")) {
                jSONObject.put("mnc", C3186u.m18484c());
            }
            if (m16727d.mo16833A("mcc")) {
                jSONObject.put("mcc", C3186u.m18483b());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: d */
    public static JSONObject m18208d(Context context) {
        return m18194a(context, false);
    }

    /* renamed from: b */
    public static int m18199b() {
        return C2883c.m15594a(C2985o.m16723a()).m15598b("limit_ad_track", -1);
    }

    /* renamed from: com.bytedance.sdk.openadsdk.utils.DeviceUtils$b */
    public static class RunnableC3160b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            int i2;
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(C2985o.m16723a());
                if (advertisingIdInfo != null) {
                    i2 = advertisingIdInfo.isLimitAdTrackingEnabled() ? 1 : 0;
                    if (C2985o.m16727d().mo16833A(C6894a.f14692v0)) {
                        String id = advertisingIdInfo.getId();
                        if (!TextUtils.isEmpty(id)) {
                            C3196a.m18517a().m18520b(id);
                            C3196a.m18518a(id);
                            C2894c.m15651a(id);
                        }
                    }
                } else {
                    i2 = -1;
                }
                if (i2 != -1) {
                    C2883c.m15594a(C2985o.m16723a()).m15595a("limit_ad_track", i2);
                }
            } catch (IOException e2) {
                C2528l.m13483c("TTAD.DeviceUtils", "getLmtTask error : signaling connection to Google Play Services failed.", e2);
            } catch (Throwable th) {
                C2528l.m13490e("TTAD.DeviceUtils", th.getMessage());
            }
        }
    }

    /* renamed from: c */
    public static String m18205c() {
        String languageTag = Locale.getDefault().toLanguageTag();
        return !TextUtils.isEmpty(languageTag) ? languageTag : "";
    }

    /* renamed from: d */
    public static float m18206d() {
        int i2 = -1;
        try {
            Context m16723a = C2985o.m16723a();
            if (m16723a != null) {
                i2 = Settings.System.getInt(m16723a.getContentResolver(), "screen_brightness", -1);
            }
        } catch (Throwable th) {
            C2528l.m13490e("TTAD.DeviceUtils", th.getMessage());
        }
        if (i2 < 0) {
            return -1.0f;
        }
        return Math.round((i2 / 255.0f) * 10.0f) / 10.0f;
    }

    /* renamed from: e */
    public static int m18209e() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) C2985o.m16723a().getSystemService("accessibility");
        if (accessibilityManager == null) {
            return -1;
        }
        return accessibilityManager.isEnabled() ? 1 : 0;
    }

    /* renamed from: e */
    public static int m18210e(Context context) {
        if (context == null) {
            return -1;
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", -1);
        } catch (Throwable th) {
            C2528l.m13490e("TTAD.DeviceUtils", th.getMessage());
            return -1;
        }
    }

    /* renamed from: f */
    public static int m18212f(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0 ? 1 : 0;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* renamed from: m */
    private static int m18225m(Context context) {
        int i2;
        try {
            i2 = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } catch (Throwable unused) {
        }
        if (i2 == 32) {
            return 1;
        }
        return i2 == 16 ? 0 : -1;
    }

    /* renamed from: n */
    private static int m18227n(Context context) {
        return f13007j;
    }

    /* renamed from: g */
    public static int m18214g(Context context) {
        return f13003f;
    }

    /* renamed from: o */
    private static float m18228o(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    /* renamed from: f */
    public static int m18211f() {
        return f13005h;
    }

    /* renamed from: g */
    public static int m18213g() {
        return f13006i;
    }

    /* renamed from: h */
    public static int m18215h() {
        return f13004g;
    }

    /* renamed from: p */
    private static int m18229p(Context context) {
        return f13008k;
    }

    /* renamed from: h */
    public static String m18216h(Context context) {
        if (TextUtils.isEmpty(f12998a)) {
            f12998a = C2883c.m15594a(context).m15600b("framework_name", "");
        }
        return f12998a;
    }

    @JProtect
    /* renamed from: i */
    public static void m18217i() {
        new RunnableC3160b().run();
        Context m16723a = C2985o.m16723a();
        if (m16723a != null) {
            C2883c.m15594a(m16723a).m15595a("cpu_count", C3171f.m18415a());
            C2883c.m15594a(m16723a).m15595a("cpu_max_frequency", C3171f.m18416a(C3171f.m18415a()));
            C2883c.m15594a(m16723a).m15595a("cpu_min_frequency", C3171f.m18418b(C3171f.m18415a()));
            String m18319i = C3164ac.m18319i();
            if (m18319i != null) {
                C2883c.m15594a(m16723a).m15597a("total_memory", m18319i);
            }
            C2883c.m15594a(m16723a).m15596a("total_internal_storage", C3164ac.m18322j());
            C2883c.m15594a(m16723a).m15596a("free_internal_storage", C2529m.m13492a());
            C2883c.m15594a(m16723a).m15596a("total_sdcard_storage", C3164ac.m18325k());
            C2883c.m15594a(m16723a).m15595a("is_root", C3164ac.m18330l() ? 1 : 0);
            if (TextUtils.isEmpty(m18216h(m16723a))) {
                try {
                    Class.forName("com.unity3d.player.UnityPlayer");
                    f12998a = "unity";
                } catch (ClassNotFoundException unused) {
                    f12998a = "native";
                }
                C2883c.m15594a(m16723a).m15597a("framework_name", f12998a);
            }
            m18219j();
            m18230q(m16723a);
            f13008k = m18232s(m16723a);
        }
    }

    /* renamed from: j */
    public static void m18219j() {
        try {
            int ringerMode = ((AudioManager) C2985o.m16723a().getSystemService("audio")).getRingerMode();
            if (ringerMode == 2) {
                f13003f = 1;
            } else if (ringerMode == 1) {
                f13003f = 2;
            } else {
                f13003f = 0;
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: q */
    private static void m18230q(Context context) {
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            f13004g = audioManager.getStreamMaxVolume(3);
            int streamVolume = audioManager.getStreamVolume(3);
            f13005h = streamVolume;
            f13006i = (int) ((streamVolume / f13004g) * 100.0d);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public static void m18231r(Context context) {
        if (context == null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        C3162aa.m18255b(new AbstractRunnableC2513h("DeviceUtils_get_low_power_mode") { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.1
            @Override // java.lang.Runnable
            public void run() {
                int unused = DeviceUtils.f13008k = DeviceUtils.m18232s(applicationContext);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public static int m18232s(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            if (!Build.MANUFACTURER.equalsIgnoreCase("XIAOMI") && !Build.MANUFACTURER.equalsIgnoreCase("HUAWEI")) {
                return ((PowerManager) context.getSystemService("power")).isPowerSaveMode() ? 1 : 0;
            }
            return m18233t(context);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        if (android.provider.Settings.System.getInt(r4.getContentResolver(), "SmartModeStatus") == 4) goto L8;
     */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int m18233t(android.content.Context r4) {
        /*
            java.lang.String r0 = android.os.Build.MANUFACTURER     // Catch: java.lang.Throwable -> L35
            java.lang.String r1 = "XIAOMI"
            boolean r0 = r0.equalsIgnoreCase(r1)     // Catch: java.lang.Throwable -> L35
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1c
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.lang.Throwable -> L35
            java.lang.String r0 = "POWER_SAVE_MODE_OPEN"
            int r4 = android.provider.Settings.System.getInt(r4, r0)     // Catch: java.lang.Throwable -> L35
            if (r4 != r1) goto L19
            goto L1a
        L19:
            r1 = 0
        L1a:
            r2 = r1
            goto L34
        L1c:
            java.lang.String r0 = android.os.Build.MANUFACTURER     // Catch: java.lang.Throwable -> L35
            java.lang.String r3 = "HUAWEI"
            boolean r0 = r0.equalsIgnoreCase(r3)     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L34
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.lang.Throwable -> L35
            java.lang.String r0 = "SmartModeStatus"
            int r4 = android.provider.Settings.System.getInt(r4, r0)     // Catch: java.lang.Throwable -> L35
            r0 = 4
            if (r4 != r0) goto L19
            goto L1a
        L34:
            return r2
        L35:
            r4 = -1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.DeviceUtils.m18233t(android.content.Context):int");
    }

    /* renamed from: i */
    public static void m18218i(Context context) {
        AudioInfoReceiver.m18237b(context);
    }

    /* renamed from: j */
    public static void m18220j(Context context) {
        Context applicationContext;
        if (f13000c || context == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        try {
            if (Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
                m18234u(applicationContext);
            } else {
                C3159a.m18240b(applicationContext);
            }
            f13000c = true;
        } catch (Throwable unused) {
        }
    }

    public static class AudioInfoReceiver extends BroadcastReceiver {

        /* renamed from: a */
        static final CopyOnWriteArrayList<InterfaceC3088g> f13011a = new CopyOnWriteArrayList<>();

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            try {
                if ("android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction())) {
                    if (intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3) {
                        int unused = DeviceUtils.f13005h = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_VALUE", 0);
                        Iterator<InterfaceC3088g> it = f13011a.iterator();
                        while (it.hasNext()) {
                            it.next().mo13874a(DeviceUtils.f13005h);
                        }
                        if (DeviceUtils.f13004g != 0) {
                            int unused2 = DeviceUtils.f13006i = (int) ((DeviceUtils.f13005h / DeviceUtils.f13004g) * 100.0d);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if ("android.intent.action.HEADSET_PLUG".equals(intent.getAction())) {
                    int unused3 = DeviceUtils.f13007j = intent.getIntExtra("state", 0);
                }
            } catch (Exception unused4) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static void m18237b(Context context) {
            if (DeviceUtils.f12999b || context == null) {
                return;
            }
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                intentFilter.addAction("android.intent.action.HEADSET_PLUG");
                context.registerReceiver(new AudioInfoReceiver(), intentFilter);
                boolean unused = DeviceUtils.f12999b = true;
            } catch (Throwable unused2) {
            }
        }

        /* renamed from: a */
        public static void m18236a(InterfaceC3088g interfaceC3088g) {
            if (interfaceC3088g != null) {
                CopyOnWriteArrayList<InterfaceC3088g> copyOnWriteArrayList = f13011a;
                if (copyOnWriteArrayList.contains(interfaceC3088g)) {
                    return;
                }
                copyOnWriteArrayList.add(interfaceC3088g);
            }
        }

        /* renamed from: b */
        public static void m18238b(InterfaceC3088g interfaceC3088g) {
            if (interfaceC3088g == null) {
                return;
            }
            f13011a.remove(interfaceC3088g);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.utils.DeviceUtils$a */
    private static class C3159a extends BroadcastReceiver {
        private C3159a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || context == null) {
                return;
            }
            if ("android.os.action.POWER_SAVE_MODE_CHANGED".equals(intent.getAction())) {
                DeviceUtils.m18231r(context);
            } else if ("huawei.intent.action.POWER_MODE_CHANGED_ACTION".equals(intent.getAction())) {
                int unused = DeviceUtils.f13008k = intent.getIntExtra("state", 0) == 1 ? 1 : 0;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static void m18240b(Context context) {
            if (context != null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                intentFilter.addAction("huawei.intent.action.POWER_MODE_CHANGED_ACTION");
                if (Build.VERSION.SDK_INT >= 33) {
                    context.registerReceiver(new C3159a(), intentFilter, 2);
                } else {
                    context.registerReceiver(new C3159a(), intentFilter);
                }
            }
        }
    }

    /* renamed from: u */
    private static void m18234u(Context context) {
        final Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        context.getContentResolver().registerContentObserver(Uri.parse("content://settings/system/POWER_SAVE_MODE_OPEN"), false, new ContentObserver(null) { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.2
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                super.onChange(z);
                DeviceUtils.m18231r(applicationContext);
            }
        });
    }
}
