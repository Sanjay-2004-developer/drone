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
import com.bytedance.sdk.component.adexpress.p160a.p162b.C2139a;
import com.bytedance.sdk.component.adexpress.p160a.p162b.C2141c;
import com.bytedance.sdk.component.adexpress.p165c.C2167b;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2522f;
import com.bytedance.sdk.component.utils.C2524h;
import com.bytedance.sdk.component.utils.C2525i;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2531o;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.p245f.C2896a;
import com.bytedance.sdk.openadsdk.core.settings.C3002m;
import com.bytedance.sdk.openadsdk.core.settings.InterfaceC2993d;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.multipro.aidl.C3122a;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.ironsource.mediationsdk.C7098p;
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
/* renamed from: com.bytedance.sdk.openadsdk.core.settings.o */
/* loaded from: classes2.dex */
public class C3004o implements InterfaceC2994e, C3002m.a {

    /* renamed from: d */
    final InterfaceC2993d.b<ConcurrentHashMap<String, Integer>> f11935d;

    /* renamed from: f */
    private Set<String> f11936f;

    /* renamed from: h */
    private final C2998i f11937h;

    /* renamed from: i */
    private final C3001l f11938i;

    /* renamed from: j */
    private final AtomicBoolean f11939j;

    /* renamed from: k */
    private volatile boolean f11940k;

    /* renamed from: l */
    private boolean f11941l;

    /* renamed from: m */
    private int f11942m;

    /* renamed from: n */
    private int f11943n;

    /* renamed from: o */
    private boolean f11944o;

    /* renamed from: p */
    private C2997h f11945p;

    /* renamed from: r */
    private final BroadcastReceiver f11946r;

    /* renamed from: s */
    private final Runnable f11947s;

    /* renamed from: t */
    private final Set<String> f11948t;

    /* renamed from: u */
    private final InterfaceC2993d.b<Set<String>> f11949u;

    /* renamed from: e */
    private static final String f11932e = C3164ac.m18333n();

    /* renamed from: g */
    private static final AbstractRunnableC2513h f11933g = new AbstractRunnableC2513h("TemplateReInitTask") { // from class: com.bytedance.sdk.openadsdk.core.settings.o.1
        @Override // java.lang.Runnable
        public void run() {
            C2141c.m11249a().m11270g();
            C2141c.m11249a().m11266b(false);
            C2139a.m11239b();
            C2141c.m11249a().m11265b();
        }
    };

    /* renamed from: a */
    public static String f11929a = "";

    /* renamed from: b */
    public static String f11930b = "IABTCF_TCString";

    /* renamed from: q */
    private static final C2999j f11934q = new C2999j();

    /* renamed from: c */
    static final ConcurrentHashMap<String, Integer> f11931c = new ConcurrentHashMap<>();

    /* compiled from: TTSdkSettings.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.o$a */
    private static final class a {

        /* renamed from: a */
        static final C3004o f11963a = new C3004o();
    }

    /* renamed from: b */
    private static int m16970b(boolean z) {
        return z ? 20 : 5;
    }

    private C3004o() {
        this.f11936f = Collections.synchronizedSet(new HashSet());
        this.f11937h = new C2998i();
        this.f11938i = new C3001l();
        this.f11939j = new AtomicBoolean(false);
        this.f11940k = false;
        this.f11941l = false;
        this.f11942m = 5000;
        this.f11943n = 10;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        this.f11946r = anonymousClass6;
        this.f11947s = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.o.7
            @Override // java.lang.Runnable
            public void run() {
                C2528l.m13477b("TTAD.SdkSettings", "auto fetch task active, try fetch remote data");
                C3004o.this.mo16883d(2);
                C3004o.this.m16974ak();
            }
        };
        this.f11935d = new InterfaceC2993d.b<ConcurrentHashMap<String, Integer>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.o.8
            @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2993d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ConcurrentHashMap<String, Integer> mo16823b(String str) {
                if (TextUtils.isEmpty(str)) {
                    return C3004o.f11931c;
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
        this.f11948t = new HashSet();
        this.f11949u = new InterfaceC2993d.b<Set<String>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.o.9
            @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2993d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Set<String> mo16823b(String str) {
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        int optInt = jSONObject.optInt("applog_count");
                        if (optInt >= 2 && optInt <= 100) {
                            C3004o.this.f11943n = optInt;
                        }
                        int optInt2 = jSONObject.optInt("applog_interval");
                        if (optInt2 >= 100 && optInt2 <= 30000) {
                            C3004o.this.f11942m = optInt2;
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
                return hashSet.size() == 0 ? new HashSet(Arrays.asList(CampaignEx.JSON_NATIVE_VIDEO_CLICK, C7098p.f16391u, "insight_log", "mrc_show")) : hashSet;
            }
        };
        try {
            if (C3136b.m18071c() && !C3002m.m16938a()) {
                Context m16723a = C2985o.m16723a();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("_dataChanged");
                if (Build.VERSION.SDK_INT >= 33) {
                    m16723a.registerReceiver(anonymousClass6, intentFilter, 4);
                } else {
                    m16723a.registerReceiver(anonymousClass6, intentFilter);
                }
            }
        } catch (Exception e2) {
            C2528l.m13483c("TTAD.SdkSettings", "", e2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: a */
    public void mo16862a() {
        File file;
        try {
            C2991b.m16808a();
            this.f11938i.m16958c();
            this.f11937h.m16958c();
            Context m16723a = C2985o.m16723a();
            if (Build.VERSION.SDK_INT >= 24) {
                file = new File(m16723a.getDataDir(), "shared_prefs");
            } else {
                file = new File(m16723a.getDatabasePath("1").getParentFile().getParentFile(), "shared_prefs");
            }
            File file2 = new File(file, "tt_sdk_settings.xml");
            if (file2.exists() && file2.isFile()) {
                String replace = file2.getName().replace(".xml", "");
                if (Build.VERSION.SDK_INT >= 24) {
                    m16723a.deleteSharedPreferences(replace);
                } else {
                    m16723a.getSharedPreferences(replace, 0).edit().clear().apply();
                    C2522f.m13452c(file2);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    private static void m16971b(int i2, boolean z) {
        Context m16723a = C2985o.m16723a();
        if (m16723a != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(m16723a.getPackageName());
                intent.setAction("_tryFetRemoDat");
                intent.putExtra("_force", z);
                intent.putExtra("_source", i2);
                m16723a.sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ai */
    public static void m16960ai() {
        Context m16723a;
        if (C3136b.m18071c() && (m16723a = C2985o.m16723a()) != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(m16723a.getPackageName());
                intent.setAction("_dataChanged");
                m16723a.sendBroadcast(intent);
            } catch (Throwable th) {
                C2528l.m13483c("TTAD.SdkSettings", "", th);
            }
        }
    }

    /* renamed from: b */
    public static int m16968b(Context context) {
        SharedPreferences m16973d;
        if (context == null || (m16973d = m16973d(context)) == null) {
            return -2;
        }
        if ((m16973d.getInt("IABTCF_CmpSdkID", Integer.MIN_VALUE) == Integer.MIN_VALUE && m16973d.getInt("IABTCF_CmpSdkVersion", Integer.MIN_VALUE) == Integer.MIN_VALUE) ? false : true) {
            return m16973d.getInt("IABTCF_gdprApplies", -1);
        }
        return -2;
    }

    /* renamed from: c */
    public static String m16972c(Context context) {
        SharedPreferences m16973d;
        return (context == null || (m16973d = m16973d(context)) == null) ? "" : m16973d.getString(f11930b, "");
    }

    /* renamed from: d */
    private static SharedPreferences m16973d(Context context) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: aj */
    public static InterfaceC2994e m16961aj() {
        if (C2985o.m16723a() == null) {
            IllegalStateException illegalStateException = new IllegalStateException("context is null");
            Log.e("Pangle", "context is null", illegalStateException);
            ApmHelper.reportCustomError("context is null", "context is null", illegalStateException);
            return f11934q;
        }
        return a.f11963a;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: b */
    public synchronized void mo16877b() {
        C2528l.m13477b("TTAD.SdkSettings", "loadLocalData: ");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = !this.f11940k;
        this.f11937h.m16955a(this.f11940k);
        this.f11938i.m16955a(this.f11940k);
        C2991b.m16810a(z);
        C2922h.m15900b().m15924d(m16964an());
        this.f11940k = true;
        C2528l.m13473a("TTAD.SdkSettings", "loadLocalData: finished, used", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime), "ms");
        if (z) {
            C2926l.m15960b().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.o.2
                @Override // java.lang.Runnable
                public void run() {
                    if (C3002m.m16938a()) {
                        C3004o.this.mo16883d(1);
                        C3004o.this.m16974ak();
                    } else {
                        C3122a.m18038a().m18047b();
                    }
                }
            }, 1000L);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: c */
    public String mo16880c() {
        return this.f11938i.m16954a("aes_key", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: d */
    public int mo16882d() {
        return this.f11938i.m16950a("max_tpl_cnts", 100);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: e */
    public JSONObject mo16885e() {
        return (JSONObject) this.f11938i.m16953a("digest", null, InterfaceC2993d.f11886a);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: f */
    public long mo16887f() {
        return this.f11938i.m16951a("data_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: g */
    public void mo16890g() {
        this.f11938i.m16952a().mo16825a("tt_sdk_settings").mo16825a("ab_test_param").mo16831a();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: a */
    public void mo16866a(JSONObject jSONObject, InterfaceC2993d.a aVar) {
        if (jSONObject == null || !jSONObject.has("dyn_draw_engine_url")) {
            return;
        }
        C3001l c3001l = this.f11938i;
        String str = f11932e;
        String a2 = c3001l.m16954a("dyn_draw_engine_url", str);
        String optString = jSONObject.optString("dyn_draw_engine_url", str);
        if (!TextUtils.isEmpty(a2) && !TextUtils.isEmpty(optString) && !optString.equals(a2)) {
            C2926l.m15960b().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.o.3
                @Override // java.lang.Runnable
                public void run() {
                    C3162aa.m18251a(C3004o.f11933g);
                }
            }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
        aVar.mo16829a("dyn_draw_engine_url", optString);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: a */
    public int mo16860a(String str) {
        if (str == null) {
            return 0;
        }
        return C2985o.m16727d().mo16927z(str).f11872r;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: b */
    public void mo16878b(JSONObject jSONObject, InterfaceC2993d.a aVar) {
        if (jSONObject.has("is_gdpr_user")) {
            int optInt = jSONObject.optInt("is_gdpr_user", -1);
            aVar.mo16827a("isGdprUser", (optInt == -1 || optInt == 1 || optInt == 0) ? optInt : -1);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: h */
    public boolean mo16891h() {
        return this.f11938i.m16950a("if_both_open", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: i */
    public boolean mo16894i() {
        return !(this.f11938i.m16950a("support_tnc", 1) == 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: j */
    public String mo16896j() {
        return this.f11938i.m16954a("ab_test_version", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: k */
    public int mo16897k() {
        return this.f11938i.m16950a("load_callback_strategy", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: l */
    public boolean mo16900l() {
        return this.f11938i.m16950a("support_mem_dynamic", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: b */
    public int mo16876b(String str) {
        Integer num;
        Map map = (Map) this.f11938i.m16953a("perf_con_stats_rate", f11931c, this.f11935d);
        if (map == null || (num = (Integer) map.get(str)) == null || num.intValue() < 0 || num.intValue() > 100) {
            return 100;
        }
        return num.intValue();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: m */
    public Set<String> mo16901m() {
        return m16967aq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: n */
    public int mo16903n() {
        m16967aq();
        return this.f11943n;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: o */
    public int mo16905o() {
        m16967aq();
        return this.f11942m;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: p */
    public boolean mo16907p() {
        return this.f11938i.m16956a("allow_blind_mode_request_ad", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: q */
    public boolean mo16910q() {
        return this.f11938i.m16956a("support_gzip", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: r */
    public boolean mo16911r() {
        return this.f11938i.m16956a("ad_revenue_enable", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: s */
    public int mo16913s() {
        return this.f11938i.m16950a("loadedCallbackOpportunity", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: t */
    public String mo16916t() {
        return this.f11938i.m16954a("ab_test_param", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: u */
    public C2997h mo16918u() {
        C2997h c2997h = this.f11945p;
        if (c2997h != null) {
            return c2997h;
        }
        C2997h c2997h2 = (C2997h) this.f11937h.m16953a("mediation_init_conf", C2997h.f11902a, new InterfaceC2993d.b<C2997h>() { // from class: com.bytedance.sdk.openadsdk.core.settings.o.4
            @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2993d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public C2997h mo16823b(String str) {
                return new C2997h(str);
            }
        });
        this.f11945p = c2997h2;
        return c2997h2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: v */
    public boolean mo16919v() {
        return this.f11938i.m16950a("landingpage_new_style", -1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: w */
    public long mo16921w() {
        return this.f11938i.m16951a(IronSourceConstants.EVENTS_DURATION, WorkRequest.MIN_BACKOFF_MILLIS);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: x */
    public int mo16923x() {
        return this.f11938i.m16950a(AppLovinMediationProvider.MAX, 50);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: y */
    public String mo16925y() {
        return this.f11938i.m16954a("pyload_h5", (String) null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: z */
    public C2995f mo16928z() {
        return (C2995f) this.f11938i.m16953a("insert_js_config", C2995f.f11888a, new InterfaceC2993d.b<C2995f>() { // from class: com.bytedance.sdk.openadsdk.core.settings.o.5
            @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2993d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public C2995f mo16823b(String str) {
                return new C2995f(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: A */
    public String mo16832A() {
        return this.f11938i.m16954a("playableLoadH5Url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: B */
    public int mo16834B() {
        int a2 = this.f11938i.m16950a("fetch_tpl_timeout_ctrl", PathInterpolatorCompat.MAX_NUM_POINTS);
        return a2 <= 0 ? PathInterpolatorCompat.MAX_NUM_POINTS : a2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: C */
    public int mo16835C() {
        int a2 = this.f11938i.m16950a("fetch_tpl_second", 0);
        if (a2 <= 0) {
            return 0;
        }
        return a2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: D */
    public void mo16836D() {
        String m16963am = m16963am();
        if (TextUtils.isEmpty(m16963am)) {
            return;
        }
        if (m16963am.equals("zh-Hant")) {
            C2525i.m13461a(C2985o.m16723a(), "zh", "tw");
        } else {
            C2525i.m13461a(C2985o.m16723a(), m16963am, null);
        }
        try {
            TTAdDislikeToast.m14493a();
        } catch (Throwable th) {
            C2528l.m13490e("TTAD.SdkSettings", th.getMessage());
        }
    }

    /* renamed from: am */
    private String m16963am() {
        return this.f11938i.m16954a("force_language", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: E */
    public int mo16837E() {
        return this.f11938i.m16950a("disable_rotate_banner_on_dislike", Integer.MAX_VALUE);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: c */
    public boolean mo16881c(String str) {
        return mo16927z(str).f11857c == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: d */
    public boolean mo16884d(String str) {
        return mo16927z(str).f11840B;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: e */
    public boolean mo16886e(String str) {
        int i2 = mo16927z(str).f11859e;
        if (i2 != 1) {
            return i2 == 2 && C2531o.m13509c(C2985o.m16723a()) != 0;
        }
        return C2531o.m13510d(C2985o.m16723a());
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: f */
    public boolean mo16888f(String str) {
        return mo16927z(str).f11861g == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: g */
    public int mo16889g(String str) {
        return mo16927z(str).f11871q;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: h */
    public boolean mo16892h(String str) {
        return str == null || mo16927z(str).f11867m == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: i */
    public int mo16893i(String str) {
        if (str == null) {
            return 1500;
        }
        return mo16927z(str).f11869o;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: j */
    public int mo16895j(String str) {
        return mo16927z(str).f11865k;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: k */
    public boolean mo16898k(String str) {
        try {
            return mo16927z(str).f11876v != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: F */
    public boolean mo16838F() {
        return this.f11938i.m16957b();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: l */
    public int mo16899l(String str) {
        return mo16927z(String.valueOf(str)).f11862h;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: m */
    public boolean mo16902m(String str) {
        return mo16899l(str) != 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: n */
    public int mo16904n(String str) {
        return mo16927z(str).f11864j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: a */
    public int mo16861a(String str, boolean z) {
        if (str == null) {
            return m16970b(z);
        }
        C2990a mo16927z = mo16927z(str);
        return mo16927z.f11878x != -1 ? mo16927z.f11878x : m16970b(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: o */
    public boolean mo16906o(String str) {
        return mo16927z(str).f11875u == 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: p */
    public boolean mo16908p(String str) {
        return str == null || DeviceUtils.m18214g(C2985o.m16723a()) == 0 || mo16927z(str).f11866l == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: G */
    public String mo16839G() {
        return this.f11938i.m16954a("ads_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: H */
    public String mo16840H() {
        return this.f11938i.m16954a("app_log_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: I */
    public String mo16841I() {
        return this.f11938i.m16954a("apm_url", "");
    }

    /* renamed from: an */
    private int m16964an() {
        return this.f11938i.m16950a("coppa", -99);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: J */
    public String mo16842J() {
        return this.f11938i.m16954a("policy_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: K */
    public int mo16843K() {
        return this.f11938i.m16950a("ivrv_downward", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: L */
    public String mo16844L() {
        return this.f11938i.m16954a("dyn_draw_engine_url", f11932e);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: M */
    public String mo16845M() {
        return this.f11938i.m16954a("dc", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: N */
    public int mo16846N() {
        return this.f11938i.m16950a("isGdprUser", -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: a */
    public int mo16859a(int i2) {
        return mo16927z(String.valueOf(i2)).f11844F;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: b */
    public int mo16875b(int i2) {
        return mo16927z(String.valueOf(i2)).f11856b;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: c */
    public int mo16879c(int i2) {
        return mo16927z(String.valueOf(i2)).f11863i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: O */
    public int mo16847O() {
        return this.f11938i.m16950a("vbtt", 5);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: q */
    public int mo16909q(String str) {
        return mo16927z(str).f11873s;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: r */
    public boolean mo16912r(String str) {
        return mo16927z(str).f11874t;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: s */
    public int mo16914s(String str) {
        return mo16927z(str).f11879y;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: t */
    public int mo16915t(String str) {
        return mo16927z(str).f11880z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: u */
    public int mo16917u(String str) {
        return mo16927z(str).f11839A;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: v */
    public boolean mo16920v(String str) {
        return mo16927z(str).f11841C;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: w */
    public boolean mo16922w(String str) {
        return mo16927z(str).f11842D;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: x */
    public int mo16924x(String str) {
        return mo16927z(str).f11843E;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: y */
    public boolean mo16926y(String str) {
        return C2985o.m16727d().mo16927z(str).f11868n == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: z */
    public C2990a mo16927z(String str) {
        return C2991b.m16806a(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: P */
    public boolean mo16848P() {
        int a2 = this.f11938i.m16950a("privacy_ad_enable", Integer.MAX_VALUE);
        if (a2 == 1) {
            return true;
        }
        if (a2 == 0) {
            return false;
        }
        int m18335p = C3164ac.m18335p();
        return m18335p == 1 || m18335p == 2 || m18335p == 3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: Q */
    public int mo16849Q() {
        int a2 = this.f11938i.m16950a("privacy_personalized_ad", Integer.MAX_VALUE);
        if (a2 != Integer.MAX_VALUE) {
            return a2;
        }
        int m18335p = C3164ac.m18335p();
        if (m18335p == 1 || m18335p == 2) {
            return 2;
        }
        return m18335p != 3 ? 0 : 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: R */
    public boolean mo16850R() {
        return this.f11938i.m16950a("privacy_sladar_enable", Integer.MAX_VALUE) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: ag */
    public boolean mo16873ag() {
        return this.f11938i.m16950a("perf_con_apm_native", Integer.MAX_VALUE) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: S */
    public boolean mo16851S() {
        boolean z = this.f11938i.m16950a("bus_con_sec_type", Integer.MAX_VALUE) != 0;
        C2528l.m13479b("TTAD.SdkSettings", "secSdk type: ", Boolean.valueOf(z));
        return z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: T */
    public boolean mo16852T() {
        return this.f11938i.m16956a("bus_con_dislike_report_raw", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: U */
    public boolean mo16853U() {
        return this.f11938i.m16950a("privacy_debug_unlock", 1) != 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: A */
    public boolean mo16833A(String str) {
        Set set = (Set) this.f11938i.m16953a("privacy_fields_allowed", Collections.emptySet(), InterfaceC2993d.f11887b);
        if (set.isEmpty()) {
            int m18335p = C3164ac.m18335p();
            if (m18335p == 1) {
                return true;
            }
            if (m18335p == 2 || m18335p == 3) {
                return "mcc".equals(str) || "mnc".equals(str);
            }
            return false;
        }
        return set.contains(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: V */
    public boolean mo16854V() {
        return this.f11940k;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: W */
    public boolean mo16855W() {
        return this.f11938i.m16949a("global_rate", 1.0f) == 1.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: X */
    public boolean mo16856X() {
        return this.f11938i.m16950a("read_video_from_cache", 1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: Y */
    public int mo16857Y() {
        int a2 = this.f11938i.m16950a("perf_con_webview_cache_count", 0);
        if (a2 < 0) {
            return 0;
        }
        return a2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: Z */
    public int mo16858Z() {
        int a2 = this.f11938i.m16950a("perf_con_webview_preload_cache", 0);
        if (a2 < 0) {
            return 0;
        }
        if (a2 > 5) {
            return 5;
        }
        return a2 > mo16857Y() ? mo16857Y() : a2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: aa */
    public String[] mo16867aa() {
        Set<String> set;
        try {
            set = this.f11936f;
        } catch (Throwable unused) {
        }
        if (set == null || set.size() == 0) {
            JSONArray jSONArray = new JSONArray(this.f11938i.m16954a("gecko_hosts", (String) null));
            if (jSONArray.length() != 0) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    this.f11936f.add(jSONArray.getString(i2));
                }
            }
            Set<String> m16933a = C3001l.m16933a(this.f11936f);
            this.f11936f = m16933a;
            if (m16933a != null) {
                if (m16933a.size() == 0) {
                }
            }
            return null;
        }
        return (String[]) this.f11936f.toArray(new String[0]);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: ab */
    public int mo16868ab() {
        return this.f11938i.m16950a("blank_detect_rate", 30);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: ac */
    public JSONObject mo16869ac() {
        return (JSONObject) this.f11938i.m16953a("video_cache_config", null, InterfaceC2993d.f11886a);
    }

    /* renamed from: ao */
    private long m16965ao() {
        long a2 = this.f11938i.m16951a("req_inter_min", TTAdConstant.AD_MAX_EVENT_TIME);
        return (a2 < 0 || a2 > 86400000) ? TTAdConstant.AD_MAX_EVENT_TIME : a2;
    }

    /* renamed from: ap */
    private long m16966ap() {
        return this.f11938i.m16951a("last_req_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: a */
    public void mo16864a(long j2) {
        this.f11938i.m16952a().mo16828a("last_req_time", j2).mo16831a();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: ad */
    public void mo16870ad() {
        this.f11941l = true;
    }

    /* renamed from: ak */
    void m16974ak() {
        if (C3002m.m16938a()) {
            C2926l.m15960b().removeCallbacks(this.f11947s);
            C2926l.m15960b().postDelayed(this.f11947s, m16965ao());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: d */
    public void mo16883d(int i2) {
        mo16863a(i2, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: a */
    public void mo16863a(int i2, boolean z) {
        if (!C2926l.m15963e() && i2 != 1 && i2 != 2) {
            if (z) {
                this.f11944o = true;
                return;
            }
            return;
        }
        try {
            if (TextUtils.isEmpty(C2922h.m15900b().m15923d())) {
                return;
            }
            if (this.f11944o) {
                this.f11944o = false;
                if (!z) {
                    z = true;
                }
            }
            long m16966ap = m16966ap();
            long currentTimeMillis = System.currentTimeMillis();
            long m16965ao = m16965ao();
            long j2 = currentTimeMillis - m16966ap;
            if (!z && j2 < m16965ao) {
                C2896a.m15664a();
                return;
            }
            if (!C3002m.m16938a()) {
                m16971b(i2, z);
            } else if (this.f11939j.compareAndSet(false, true)) {
                C3162aa.m18255b(new C3002m(this, this.f11938i, this.f11937h));
                C2926l.m15960b().removeCallbacks(this.f11947s);
            }
        } catch (Throwable th) {
            C2528l.m13472a("TTAD.SdkSettings", "load sdk settings error: ", th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.C3002m.a
    /* renamed from: a */
    public void mo16941a(boolean z) {
        this.f11939j.set(false);
        m16974ak();
        if (z) {
            m16960ai();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: a */
    public void mo16865a(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("_tryFetRemoDat");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this.f11946r, intentFilter, 4);
            } else {
                context.registerReceiver(this.f11946r, intentFilter);
            }
        } catch (Exception e2) {
            C2528l.m13483c("TTAD.SdkSettings", "", e2);
        }
        if (mo16854V()) {
            mo16883d(1);
            m16974ak();
        }
    }

    /* compiled from: TTSdkSettings.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.o$6, reason: invalid class name */
    class AnonymousClass6 extends BroadcastReceiver {

        /* renamed from: b */
        private final Runnable f11955b = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.o.6.1
            @Override // java.lang.Runnable
            public void run() {
                C3162aa.m18255b(new AbstractRunnableC2513h("LoadLocalData") { // from class: com.bytedance.sdk.openadsdk.core.settings.o.6.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            C3004o.this.mo16877b();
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
            C3162aa.m18255b(new AbstractRunnableC2513h("setting_receiver") { // from class: com.bytedance.sdk.openadsdk.core.settings.o.6.2
                @Override // java.lang.Runnable
                public void run() {
                    String action = intent.getAction();
                    if ("_tryFetRemoDat".equals(action)) {
                        C3004o.this.mo16863a(intent.getIntExtra("_source", 0), intent.getBooleanExtra("_force", false));
                    } else if ("_dataChanged".equals(action)) {
                        C2524h.m13459a().removeCallbacks(AnonymousClass6.this.f11955b);
                        C2524h.m13459a().postDelayed(AnonymousClass6.this.f11955b, WorkRequest.MIN_BACKOFF_MILLIS);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: ae */
    public boolean mo16871ae() {
        if (C2167b.m11554a(C2985o.m16723a())) {
            return this.f11938i.m16956a("support_rtl", false);
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: af */
    public int mo16872af() {
        return this.f11938i.m16950a("bus_con_send_log_type", 1);
    }

    /* renamed from: aq */
    private Set<String> m16967aq() {
        return (Set) this.f11938i.m16953a("perf_con_applog_send", this.f11948t, this.f11949u);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e
    /* renamed from: ah */
    public int mo16874ah() {
        return this.f11938i.m16950a("perf_con_thread_stack_size", 0);
    }
}
