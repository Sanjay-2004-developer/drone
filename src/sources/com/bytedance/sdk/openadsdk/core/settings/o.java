package com.bytedance.sdk.openadsdk.core.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import androidx.work.WorkRequest;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.settings.d;
import com.bytedance.sdk.openadsdk.core.settings.m;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TTSdkSettings.java */
/* loaded from: classes2.dex */
public class o implements e, m.a {

    /* renamed from: d, reason: collision with root package name */
    final d.b<ConcurrentHashMap<String, Integer>> f6805d;

    /* renamed from: f, reason: collision with root package name */
    private Set<String> f6806f;

    /* renamed from: h, reason: collision with root package name */
    private final i f6807h;

    /* renamed from: i, reason: collision with root package name */
    private final l f6808i;

    /* renamed from: j, reason: collision with root package name */
    private final AtomicBoolean f6809j;

    /* renamed from: k, reason: collision with root package name */
    private volatile boolean f6810k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f6811l;

    /* renamed from: m, reason: collision with root package name */
    private int f6812m;

    /* renamed from: n, reason: collision with root package name */
    private int f6813n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f6814o;

    /* renamed from: p, reason: collision with root package name */
    private h f6815p;

    /* renamed from: r, reason: collision with root package name */
    private final BroadcastReceiver f6816r;

    /* renamed from: s, reason: collision with root package name */
    private final Runnable f6817s;
    private final Set<String> t;
    private final d.b<Set<String>> u;

    /* renamed from: e, reason: collision with root package name */
    private static final String f6802e = ac.n();

    /* renamed from: g, reason: collision with root package name */
    private static final com.bytedance.sdk.component.g.h f6803g = new com.bytedance.sdk.component.g.h("TemplateReInitTask") { // from class: com.bytedance.sdk.openadsdk.core.settings.o.1
        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.adexpress.a.b.c.a().g();
            com.bytedance.sdk.component.adexpress.a.b.c.a().b(false);
            com.bytedance.sdk.component.adexpress.a.b.a.b();
            com.bytedance.sdk.component.adexpress.a.b.c.a().b();
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public static String f6799a = "";

    /* renamed from: b, reason: collision with root package name */
    public static String f6800b = "IABTCF_TCString";

    /* renamed from: q, reason: collision with root package name */
    private static final j f6804q = new j();

    /* renamed from: c, reason: collision with root package name */
    static final ConcurrentHashMap<String, Integer> f6801c = new ConcurrentHashMap<>();

    /* compiled from: TTSdkSettings.java */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final o f6831a = new o();
    }

    private static int b(boolean z) {
        return z ? 20 : 5;
    }

    private o() {
        this.f6806f = Collections.synchronizedSet(new HashSet());
        this.f6807h = new i();
        this.f6808i = new l();
        this.f6809j = new AtomicBoolean(false);
        this.f6810k = false;
        this.f6811l = false;
        this.f6812m = 5000;
        this.f6813n = 10;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        this.f6816r = anonymousClass6;
        this.f6817s = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.o.7
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.utils.l.b("TTAD.SdkSettings", "auto fetch task active, try fetch remote data");
                o.this.d(2);
                o.this.ak();
            }
        };
        this.f6805d = new d.b<ConcurrentHashMap<String, Integer>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.o.8
            @Override // com.bytedance.sdk.openadsdk.core.settings.d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ConcurrentHashMap<String, Integer> b(String str) {
                if (TextUtils.isEmpty(str)) {
                    return o.f6801c;
                }
                ConcurrentHashMap<String, Integer> concurrentHashMap = new ConcurrentHashMap<>();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        int optInt = jSONObject.optInt(next, 100);
                        if (!TextUtils.isEmpty(next) && optInt >= 0 && optInt <= 100) {
                            concurrentHashMap.put(next, Integer.valueOf(optInt));
                        }
                    }
                } catch (JSONException e2) {
                    Log.i("TTAD.SdkSettings", e2.getMessage());
                }
                return concurrentHashMap;
            }
        };
        this.t = new HashSet();
        this.u = new d.b<Set<String>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.o.9
            @Override // com.bytedance.sdk.openadsdk.core.settings.d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Set<String> b(String str) {
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        int optInt = jSONObject.optInt("applog_count");
                        if (optInt >= 2 && optInt <= 100) {
                            o.this.f6813n = optInt;
                        }
                        int optInt2 = jSONObject.optInt("applog_interval");
                        if (optInt2 >= 100 && optInt2 <= 30000) {
                            o.this.f6812m = optInt2;
                        }
                        JSONArray jSONArray = jSONObject.getJSONArray("core_label_arr");
                        if (jSONArray != null) {
                            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                String string = jSONArray.getString(i2);
                                if (!TextUtils.isEmpty(string)) {
                                    hashSet.add(string);
                                }
                            }
                        }
                    } catch (JSONException e2) {
                        Log.i("TTAD.SdkSettings", e2.getMessage());
                    }
                }
                return hashSet.size() == 0 ? new HashSet(Arrays.asList(CampaignEx.JSON_NATIVE_VIDEO_CLICK, p.u, "insight_log", "mrc_show")) : hashSet;
            }
        };
        try {
            if (com.bytedance.sdk.openadsdk.multipro.b.c() && !m.a()) {
                Context a2 = com.bytedance.sdk.openadsdk.core.o.a();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("_dataChanged");
                if (Build.VERSION.SDK_INT >= 33) {
                    a2.registerReceiver(anonymousClass6, intentFilter, 4);
                } else {
                    a2.registerReceiver(anonymousClass6, intentFilter);
                }
            }
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.l.c("TTAD.SdkSettings", "", e2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public void a() {
        File file;
        try {
            b.a();
            this.f6808i.c();
            this.f6807h.c();
            Context a2 = com.bytedance.sdk.openadsdk.core.o.a();
            if (Build.VERSION.SDK_INT >= 24) {
                file = new File(a2.getDataDir(), "shared_prefs");
            } else {
                file = new File(a2.getDatabasePath("1").getParentFile().getParentFile(), "shared_prefs");
            }
            File file2 = new File(file, "tt_sdk_settings.xml");
            if (file2.exists() && file2.isFile()) {
                String replace = file2.getName().replace(".xml", "");
                if (Build.VERSION.SDK_INT >= 24) {
                    a2.deleteSharedPreferences(replace);
                } else {
                    a2.getSharedPreferences(replace, 0).edit().clear().apply();
                    com.bytedance.sdk.component.utils.f.c(file2);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void b(int i2, boolean z) {
        Context a2 = com.bytedance.sdk.openadsdk.core.o.a();
        if (a2 != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(a2.getPackageName());
                intent.setAction("_tryFetRemoDat");
                intent.putExtra("_force", z);
                intent.putExtra("_source", i2);
                a2.sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        }
    }

    public static void ai() {
        Context a2;
        if (com.bytedance.sdk.openadsdk.multipro.b.c() && (a2 = com.bytedance.sdk.openadsdk.core.o.a()) != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(a2.getPackageName());
                intent.setAction("_dataChanged");
                a2.sendBroadcast(intent);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.l.c("TTAD.SdkSettings", "", th);
            }
        }
    }

    public static int b(Context context) {
        SharedPreferences d2;
        if (context == null || (d2 = d(context)) == null) {
            return -2;
        }
        if ((d2.getInt("IABTCF_CmpSdkID", Integer.MIN_VALUE) == Integer.MIN_VALUE && d2.getInt("IABTCF_CmpSdkVersion", Integer.MIN_VALUE) == Integer.MIN_VALUE) ? false : true) {
            return d2.getInt("IABTCF_gdprApplies", -1);
        }
        return -2;
    }

    public static String c(Context context) {
        SharedPreferences d2;
        return (context == null || (d2 = d(context)) == null) ? "" : d2.getString(f6800b, "");
    }

    private static SharedPreferences d(Context context) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context);
        } catch (Exception unused) {
            return null;
        }
    }

    public static e aj() {
        if (com.bytedance.sdk.openadsdk.core.o.a() == null) {
            IllegalStateException illegalStateException = new IllegalStateException("context is null");
            Log.e("Pangle", "context is null", illegalStateException);
            ApmHelper.reportCustomError("context is null", "context is null", illegalStateException);
            return f6804q;
        }
        return a.f6831a;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public synchronized void b() {
        com.bytedance.sdk.component.utils.l.b("TTAD.SdkSettings", "loadLocalData: ");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = !this.f6810k;
        this.f6807h.a(this.f6810k);
        this.f6808i.a(this.f6810k);
        b.a(z);
        com.bytedance.sdk.openadsdk.core.h.b().d(an());
        this.f6810k = true;
        com.bytedance.sdk.component.utils.l.a("TTAD.SdkSettings", "loadLocalData: finished, used", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime), "ms");
        if (z) {
            com.bytedance.sdk.openadsdk.core.l.b().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.o.2
                @Override // java.lang.Runnable
                public void run() {
                    if (m.a()) {
                        o.this.d(1);
                        o.this.ak();
                    } else {
                        com.bytedance.sdk.openadsdk.multipro.aidl.a.a().b();
                    }
                }
            }, 1000L);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public String c() {
        return this.f6808i.a("aes_key", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int d() {
        return this.f6808i.a("max_tpl_cnts", 100);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public JSONObject e() {
        return (JSONObject) this.f6808i.a("digest", null, d.f6756a);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public long f() {
        return this.f6808i.a("data_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public void g() {
        this.f6808i.a().a("tt_sdk_settings").a("ab_test_param").a();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public void a(JSONObject jSONObject, d.a aVar) {
        if (jSONObject == null || !jSONObject.has("dyn_draw_engine_url")) {
            return;
        }
        l lVar = this.f6808i;
        String str = f6802e;
        String a2 = lVar.a("dyn_draw_engine_url", str);
        String optString = jSONObject.optString("dyn_draw_engine_url", str);
        if (!TextUtils.isEmpty(a2) && !TextUtils.isEmpty(optString) && !optString.equals(a2)) {
            com.bytedance.sdk.openadsdk.core.l.b().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.o.3
                @Override // java.lang.Runnable
                public void run() {
                    aa.a(o.f6803g);
                }
            }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
        aVar.a("dyn_draw_engine_url", optString);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int a(String str) {
        if (str == null) {
            return 0;
        }
        return com.bytedance.sdk.openadsdk.core.o.d().z(str).f6749r;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public void b(JSONObject jSONObject, d.a aVar) {
        if (jSONObject.has("is_gdpr_user")) {
            int optInt = jSONObject.optInt("is_gdpr_user", -1);
            aVar.a("isGdprUser", (optInt == -1 || optInt == 1 || optInt == 0) ? optInt : -1);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean h() {
        return this.f6808i.a("if_both_open", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean i() {
        return !(this.f6808i.a("support_tnc", 1) == 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public String j() {
        return this.f6808i.a("ab_test_version", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int k() {
        return this.f6808i.a("load_callback_strategy", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean l() {
        return this.f6808i.a("support_mem_dynamic", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int b(String str) {
        Integer num;
        Map map = (Map) this.f6808i.a("perf_con_stats_rate", f6801c, this.f6805d);
        if (map == null || (num = (Integer) map.get(str)) == null || num.intValue() < 0 || num.intValue() > 100) {
            return 100;
        }
        return num.intValue();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public Set<String> m() {
        return aq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int n() {
        aq();
        return this.f6813n;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int o() {
        aq();
        return this.f6812m;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean p() {
        return this.f6808i.a("allow_blind_mode_request_ad", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean q() {
        return this.f6808i.a("support_gzip", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean r() {
        return this.f6808i.a("ad_revenue_enable", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int s() {
        return this.f6808i.a("loadedCallbackOpportunity", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public String t() {
        return this.f6808i.a("ab_test_param", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public h u() {
        h hVar = this.f6815p;
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = (h) this.f6807h.a("mediation_init_conf", h.f6772a, new d.b<h>() { // from class: com.bytedance.sdk.openadsdk.core.settings.o.4
            @Override // com.bytedance.sdk.openadsdk.core.settings.d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public h b(String str) {
                return new h(str);
            }
        });
        this.f6815p = hVar2;
        return hVar2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean v() {
        return this.f6808i.a("landingpage_new_style", -1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public long w() {
        return this.f6808i.a(IronSourceConstants.EVENTS_DURATION, WorkRequest.MIN_BACKOFF_MILLIS);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int x() {
        return this.f6808i.a(AppLovinMediationProvider.MAX, 50);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public String y() {
        return this.f6808i.a("pyload_h5", (String) null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public f z() {
        return (f) this.f6808i.a("insert_js_config", f.f6758a, new d.b<f>() { // from class: com.bytedance.sdk.openadsdk.core.settings.o.5
            @Override // com.bytedance.sdk.openadsdk.core.settings.d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public f b(String str) {
                return new f(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public String A() {
        return this.f6808i.a("playableLoadH5Url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int B() {
        int a2 = this.f6808i.a("fetch_tpl_timeout_ctrl", PathInterpolatorCompat.MAX_NUM_POINTS);
        return a2 <= 0 ? PathInterpolatorCompat.MAX_NUM_POINTS : a2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int C() {
        int a2 = this.f6808i.a("fetch_tpl_second", 0);
        if (a2 <= 0) {
            return 0;
        }
        return a2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public void D() {
        String am = am();
        if (TextUtils.isEmpty(am)) {
            return;
        }
        if (am.equals("zh-Hant")) {
            com.bytedance.sdk.component.utils.i.a(com.bytedance.sdk.openadsdk.core.o.a(), "zh", "tw");
        } else {
            com.bytedance.sdk.component.utils.i.a(com.bytedance.sdk.openadsdk.core.o.a(), am, null);
        }
        try {
            TTAdDislikeToast.a();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.e("TTAD.SdkSettings", th.getMessage());
        }
    }

    private String am() {
        return this.f6808i.a("force_language", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int E() {
        return this.f6808i.a("disable_rotate_banner_on_dislike", Integer.MAX_VALUE);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean c(String str) {
        return z(str).f6734c == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean d(String str) {
        return z(str).B;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean e(String str) {
        int i2 = z(str).f6736e;
        if (i2 != 1) {
            return i2 == 2 && com.bytedance.sdk.component.utils.o.c(com.bytedance.sdk.openadsdk.core.o.a()) != 0;
        }
        return com.bytedance.sdk.component.utils.o.d(com.bytedance.sdk.openadsdk.core.o.a());
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean f(String str) {
        return z(str).f6738g == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int g(String str) {
        return z(str).f6748q;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean h(String str) {
        return str == null || z(str).f6744m == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int i(String str) {
        if (str == null) {
            return 1500;
        }
        return z(str).f6746o;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int j(String str) {
        return z(str).f6742k;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean k(String str) {
        try {
            return z(str).v != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean F() {
        return this.f6808i.b();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int l(String str) {
        return z(String.valueOf(str)).f6739h;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean m(String str) {
        return l(str) != 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int n(String str) {
        return z(str).f6741j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int a(String str, boolean z) {
        if (str == null) {
            return b(z);
        }
        com.bytedance.sdk.openadsdk.core.settings.a z2 = z(str);
        return z2.x != -1 ? z2.x : b(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean o(String str) {
        return z(str).u == 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean p(String str) {
        return str == null || DeviceUtils.g(com.bytedance.sdk.openadsdk.core.o.a()) == 0 || z(str).f6743l == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public String G() {
        return this.f6808i.a("ads_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public String H() {
        return this.f6808i.a("app_log_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public String I() {
        return this.f6808i.a("apm_url", "");
    }

    private int an() {
        return this.f6808i.a("coppa", -99);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public String J() {
        return this.f6808i.a("policy_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int K() {
        return this.f6808i.a("ivrv_downward", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public String L() {
        return this.f6808i.a("dyn_draw_engine_url", f6802e);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public String M() {
        return this.f6808i.a("dc", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int N() {
        return this.f6808i.a("isGdprUser", -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int a(int i2) {
        return z(String.valueOf(i2)).F;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int b(int i2) {
        return z(String.valueOf(i2)).f6733b;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int c(int i2) {
        return z(String.valueOf(i2)).f6740i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int O() {
        return this.f6808i.a("vbtt", 5);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int q(String str) {
        return z(str).f6750s;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean r(String str) {
        return z(str).t;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int s(String str) {
        return z(str).y;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int t(String str) {
        return z(str).z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int u(String str) {
        return z(str).A;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean v(String str) {
        return z(str).C;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean w(String str) {
        return z(str).D;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int x(String str) {
        return z(str).E;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean y(String str) {
        return com.bytedance.sdk.openadsdk.core.o.d().z(str).f6745n == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public com.bytedance.sdk.openadsdk.core.settings.a z(String str) {
        return b.a(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean P() {
        int a2 = this.f6808i.a("privacy_ad_enable", Integer.MAX_VALUE);
        if (a2 == 1) {
            return true;
        }
        if (a2 == 0) {
            return false;
        }
        int p2 = ac.p();
        return p2 == 1 || p2 == 2 || p2 == 3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int Q() {
        int a2 = this.f6808i.a("privacy_personalized_ad", Integer.MAX_VALUE);
        if (a2 != Integer.MAX_VALUE) {
            return a2;
        }
        int p2 = ac.p();
        if (p2 == 1 || p2 == 2) {
            return 2;
        }
        return p2 != 3 ? 0 : 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean R() {
        return this.f6808i.a("privacy_sladar_enable", Integer.MAX_VALUE) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean ag() {
        return this.f6808i.a("perf_con_apm_native", Integer.MAX_VALUE) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean S() {
        boolean z = this.f6808i.a("bus_con_sec_type", Integer.MAX_VALUE) != 0;
        com.bytedance.sdk.component.utils.l.b("TTAD.SdkSettings", "secSdk type: ", Boolean.valueOf(z));
        return z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean T() {
        return this.f6808i.a("bus_con_dislike_report_raw", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean U() {
        return this.f6808i.a("privacy_debug_unlock", 1) != 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean A(String str) {
        Set set = (Set) this.f6808i.a("privacy_fields_allowed", Collections.emptySet(), d.f6757b);
        if (set.isEmpty()) {
            int p2 = ac.p();
            if (p2 == 1) {
                return true;
            }
            if (p2 == 2 || p2 == 3) {
                return "mcc".equals(str) || "mnc".equals(str);
            }
            return false;
        }
        return set.contains(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean V() {
        return this.f6810k;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean W() {
        return this.f6808i.a("global_rate", 1.0f) == 1.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean X() {
        return this.f6808i.a("read_video_from_cache", 1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int Y() {
        int a2 = this.f6808i.a("perf_con_webview_cache_count", 0);
        if (a2 < 0) {
            return 0;
        }
        return a2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int Z() {
        int a2 = this.f6808i.a("perf_con_webview_preload_cache", 0);
        if (a2 < 0) {
            return 0;
        }
        if (a2 > 5) {
            return 5;
        }
        return a2 > Y() ? Y() : a2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public String[] aa() {
        Set<String> set;
        try {
            set = this.f6806f;
        } catch (Throwable unused) {
        }
        if (set == null || set.size() == 0) {
            JSONArray jSONArray = new JSONArray(this.f6808i.a("gecko_hosts", (String) null));
            if (jSONArray.length() != 0) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    this.f6806f.add(jSONArray.getString(i2));
                }
            }
            Set<String> a2 = l.a(this.f6806f);
            this.f6806f = a2;
            if (a2 != null) {
                if (a2.size() == 0) {
                }
            }
            return null;
        }
        return (String[]) this.f6806f.toArray(new String[0]);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int ab() {
        return this.f6808i.a("blank_detect_rate", 30);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public JSONObject ac() {
        return (JSONObject) this.f6808i.a("video_cache_config", null, d.f6756a);
    }

    private long ao() {
        long a2 = this.f6808i.a("req_inter_min", TTAdConstant.AD_MAX_EVENT_TIME);
        return (a2 < 0 || a2 > 86400000) ? TTAdConstant.AD_MAX_EVENT_TIME : a2;
    }

    private long ap() {
        return this.f6808i.a("last_req_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public void a(long j2) {
        this.f6808i.a().a("last_req_time", j2).a();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public void ad() {
        this.f6811l = true;
    }

    void ak() {
        if (m.a()) {
            com.bytedance.sdk.openadsdk.core.l.b().removeCallbacks(this.f6817s);
            com.bytedance.sdk.openadsdk.core.l.b().postDelayed(this.f6817s, ao());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public void d(int i2) {
        a(i2, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public void a(int i2, boolean z) {
        if (!com.bytedance.sdk.openadsdk.core.l.e() && i2 != 1 && i2 != 2) {
            if (z) {
                this.f6814o = true;
                return;
            }
            return;
        }
        try {
            if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.h.b().d())) {
                return;
            }
            if (this.f6814o) {
                this.f6814o = false;
                if (!z) {
                    z = true;
                }
            }
            long ap = ap();
            long currentTimeMillis = System.currentTimeMillis();
            long ao = ao();
            long j2 = currentTimeMillis - ap;
            if (!z && j2 < ao) {
                com.bytedance.sdk.openadsdk.core.f.a.a();
                return;
            }
            if (!m.a()) {
                b(i2, z);
            } else if (this.f6809j.compareAndSet(false, true)) {
                aa.b(new m(this, this.f6808i, this.f6807h));
                com.bytedance.sdk.openadsdk.core.l.b().removeCallbacks(this.f6817s);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.l.a("TTAD.SdkSettings", "load sdk settings error: ", th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.m.a
    public void a(boolean z) {
        this.f6809j.set(false);
        ak();
        if (z) {
            ai();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public void a(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("_tryFetRemoDat");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this.f6816r, intentFilter, 4);
            } else {
                context.registerReceiver(this.f6816r, intentFilter);
            }
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.l.c("TTAD.SdkSettings", "", e2);
        }
        if (V()) {
            d(1);
            ak();
        }
    }

    /* compiled from: TTSdkSettings.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.o$6, reason: invalid class name */
    class AnonymousClass6 extends BroadcastReceiver {

        /* renamed from: b, reason: collision with root package name */
        private final Runnable f6823b = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.o.6.1
            @Override // java.lang.Runnable
            public void run() {
                aa.b(new com.bytedance.sdk.component.g.h("LoadLocalData") { // from class: com.bytedance.sdk.openadsdk.core.settings.o.6.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            o.this.b();
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        };

        AnonymousClass6() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            if (intent == null) {
                return;
            }
            aa.b(new com.bytedance.sdk.component.g.h("setting_receiver") { // from class: com.bytedance.sdk.openadsdk.core.settings.o.6.2
                @Override // java.lang.Runnable
                public void run() {
                    String action = intent.getAction();
                    if ("_tryFetRemoDat".equals(action)) {
                        o.this.a(intent.getIntExtra("_source", 0), intent.getBooleanExtra("_force", false));
                    } else if ("_dataChanged".equals(action)) {
                        com.bytedance.sdk.component.utils.h.a().removeCallbacks(AnonymousClass6.this.f6823b);
                        com.bytedance.sdk.component.utils.h.a().postDelayed(AnonymousClass6.this.f6823b, WorkRequest.MIN_BACKOFF_MILLIS);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public boolean ae() {
        if (com.bytedance.sdk.component.adexpress.c.b.a(com.bytedance.sdk.openadsdk.core.o.a())) {
            return this.f6808i.a("support_rtl", false);
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int af() {
        return this.f6808i.a("bus_con_send_log_type", 1);
    }

    private Set<String> aq() {
        return (Set) this.f6808i.a("perf_con_applog_send", this.t, this.u);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.e
    public int ah() {
        return this.f6808i.a("perf_con_thread_stack_size", 0);
    }
}
