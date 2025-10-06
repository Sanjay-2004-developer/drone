package com.ironsource.sdk.agent;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.thread.C6911b;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.C7196b;
import com.ironsource.sdk.C7250e;
import com.ironsource.sdk.Events.C7172a;
import com.ironsource.sdk.Events.C7177f;
import com.ironsource.sdk.Events.C7178g;
import com.ironsource.sdk.Events.C7179h;
import com.ironsource.sdk.InterfaceC7242d;
import com.ironsource.sdk.InterfaceC7259g;
import com.ironsource.sdk.WPAD.C7186b;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.ironsource.sdk.controller.C7216e;
import com.ironsource.sdk.controller.C7226k;
import com.ironsource.sdk.controller.C7230o;
import com.ironsource.sdk.controller.FeaturesManager;
import com.ironsource.sdk.data.C7243a;
import com.ironsource.sdk.data.C7245c;
import com.ironsource.sdk.data.C7246d;
import com.ironsource.sdk.fileSystem.C7258g;
import com.ironsource.sdk.service.C7285a;
import com.ironsource.sdk.service.C7288d;
import com.ironsource.sdk.service.C7289e;
import com.ironsource.sdk.utils.C7291a;
import com.ironsource.sdk.utils.C7292b;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p442q.InterfaceC8906b;
import p442q.InterfaceC8907c;
import p442q.InterfaceC8909e;
import p442q.InterfaceC8910f;
import p443r.InterfaceC8912a;
import p443r.InterfaceC8913b;
import p443r.InterfaceC8914c;
import p443r.InterfaceC8915d;

/* renamed from: com.ironsource.sdk.agent.b */
/* loaded from: classes3.dex */
public final class C7193b implements InterfaceC7259g, InterfaceC8915d, InterfaceC8914c, InterfaceC8912a, InterfaceC8913b, InterfaceC7242d, InterfaceC7194c {

    /* renamed from: m */
    private static final String f17278m = "IronSourceAdsPublisherAgent";

    /* renamed from: n */
    private static C7193b f17279n;

    /* renamed from: b */
    private C7226k f17281b;

    /* renamed from: c */
    private InterfaceC8909e f17282c;

    /* renamed from: d */
    private String f17283d;

    /* renamed from: e */
    private String f17284e;

    /* renamed from: f */
    private long f17285f;

    /* renamed from: g */
    private C7230o f17286g;

    /* renamed from: h */
    private C7289e f17287h;

    /* renamed from: i */
    private C7288d f17288i;

    /* renamed from: k */
    private C7216e f17290k;

    /* renamed from: a */
    private final String f17280a = IronSourceConstants.SUPERSONIC_CONFIG_NAME;

    /* renamed from: j */
    private boolean f17289j = false;

    /* renamed from: l */
    private FeaturesManager f17291l = FeaturesManager.getInstance();

    /* renamed from: com.ironsource.sdk.agent.b$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f17292a;

        a(JSONObject jSONObject) {
            this.f17292a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7193b.this.f17281b.mo23264a(this.f17292a, (InterfaceC8914c) C7193b.this);
        }
    }

    /* renamed from: com.ironsource.sdk.agent.b$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f17294a;

        b(JSONObject jSONObject) {
            this.f17294a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7193b.this.f17281b.mo23262a(this.f17294a);
        }
    }

    /* renamed from: com.ironsource.sdk.agent.b$c */
    class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C7196b f17296a;

        /* renamed from: b */
        final /* synthetic */ Map f17297b;

        c(C7196b c7196b, Map map) {
            this.f17296a = c7196b;
            this.f17297b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7246d.e eVar = this.f17296a.m23056g() ? C7246d.e.Banner : C7246d.e.Interstitial;
            C7245c m23418a = C7193b.this.f17286g.m23418a(eVar, this.f17296a);
            C7172a c7172a = new C7172a();
            c7172a.m22876a(C7199b.f17746w, Boolean.valueOf(this.f17296a.m23057h())).m22876a(C7199b.f17710F, Boolean.valueOf(this.f17296a.m23059j())).m22876a(C7199b.f17744u, this.f17296a.m23054e()).m22876a(C7199b.f17745v, C7250e.m23552a(this.f17296a)).m22876a(C7199b.f17711G, Long.valueOf(C7285a.f18556a.m23751b(this.f17296a.m23053d())));
            C7177f.m22891a(C7179h.f17172h, c7172a.m22877a());
            if (eVar == C7246d.e.Banner) {
                C7193b.this.f17281b.mo23254a(C7193b.this.f17283d, C7193b.this.f17284e, m23418a, (InterfaceC8913b) C7193b.this);
                C7193b.this.f17281b.mo23247a(m23418a, this.f17297b, (InterfaceC8913b) C7193b.this);
            } else {
                C7193b.this.f17281b.mo23255a(C7193b.this.f17283d, C7193b.this.f17284e, m23418a, (InterfaceC8914c) C7193b.this);
                C7193b.this.f17281b.mo23272b(m23418a, this.f17297b, C7193b.this);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.agent.b$d */
    class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C7245c f17299a;

        /* renamed from: b */
        final /* synthetic */ Map f17300b;

        d(C7245c c7245c, Map map) {
            this.f17299a = c7245c;
            this.f17300b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7193b.this.f17281b.mo23248a(this.f17299a, this.f17300b, (InterfaceC8914c) C7193b.this);
        }
    }

    /* renamed from: com.ironsource.sdk.agent.b$e */
    class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C7196b f17302a;

        e(C7196b c7196b) {
            this.f17302a = c7196b;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7245c m23418a = C7193b.this.f17286g.m23418a(C7246d.e.Banner, this.f17302a);
            C7172a c7172a = new C7172a();
            c7172a.m22876a(C7199b.f17746w, Boolean.valueOf(this.f17302a.m23057h())).m22876a(C7199b.f17744u, this.f17302a.m23054e()).m22876a(C7199b.f17745v, C7250e.m23552a(this.f17302a));
            C7177f.m22891a(C7179h.f17177m, c7172a.m22877a());
            C7193b.this.f17281b.mo23246a(m23418a);
        }
    }

    /* renamed from: com.ironsource.sdk.agent.b$f */
    class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f17304a;

        /* renamed from: b */
        final /* synthetic */ String f17305b;

        /* renamed from: c */
        final /* synthetic */ C7245c f17306c;

        f(String str, String str2, C7245c c7245c) {
            this.f17304a = str;
            this.f17305b = str2;
            this.f17306c = c7245c;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7193b.this.f17281b.mo23256a(this.f17304a, this.f17305b, this.f17306c, (InterfaceC8915d) C7193b.this);
        }
    }

    /* renamed from: com.ironsource.sdk.agent.b$g */
    class g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f17308a;

        g(JSONObject jSONObject) {
            this.f17308a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7193b.this.f17281b.mo23265a(this.f17308a, (InterfaceC8915d) C7193b.this);
        }
    }

    /* renamed from: com.ironsource.sdk.agent.b$h */
    class h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f17310a;

        /* renamed from: b */
        final /* synthetic */ String f17311b;

        /* renamed from: c */
        final /* synthetic */ Map f17312c;

        /* renamed from: d */
        final /* synthetic */ InterfaceC8909e f17313d;

        h(String str, String str2, Map map, InterfaceC8909e interfaceC8909e) {
            this.f17310a = str;
            this.f17311b = str2;
            this.f17312c = map;
            this.f17313d = interfaceC8909e;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7193b.this.f17281b.mo23258a(this.f17310a, this.f17311b, this.f17312c, this.f17313d);
        }
    }

    /* renamed from: com.ironsource.sdk.agent.b$i */
    class i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Map f17315a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC8909e f17316b;

        i(Map map, InterfaceC8909e interfaceC8909e) {
            this.f17315a = map;
            this.f17316b = interfaceC8909e;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7193b.this.f17281b.mo23258a(C7193b.this.f17283d, C7193b.this.f17284e, this.f17315a, this.f17316b);
        }
    }

    /* renamed from: com.ironsource.sdk.agent.b$j */
    class j implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Map f17318a;

        j(Map map) {
            this.f17318a = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7193b.this.f17281b.mo23261a(this.f17318a, C7193b.this.f17282c);
        }
    }

    /* renamed from: com.ironsource.sdk.agent.b$k */
    class k implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f17320a;

        /* renamed from: b */
        final /* synthetic */ String f17321b;

        /* renamed from: c */
        final /* synthetic */ InterfaceC8909e f17322c;

        k(String str, String str2, InterfaceC8909e interfaceC8909e) {
            this.f17320a = str;
            this.f17321b = str2;
            this.f17322c = interfaceC8909e;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7193b.this.f17281b.mo23259a(this.f17320a, this.f17321b, this.f17322c);
        }
    }

    /* renamed from: com.ironsource.sdk.agent.b$l */
    class l implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC8909e f17324a;

        l(InterfaceC8909e interfaceC8909e) {
            this.f17324a = interfaceC8909e;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7193b.this.f17281b.mo23259a(C7193b.this.f17283d, C7193b.this.f17284e, this.f17324a);
        }
    }

    /* renamed from: com.ironsource.sdk.agent.b$m */
    class m implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f17326a;

        /* renamed from: b */
        final /* synthetic */ String f17327b;

        /* renamed from: c */
        final /* synthetic */ C7245c f17328c;

        m(String str, String str2, C7245c c7245c) {
            this.f17326a = str;
            this.f17327b = str2;
            this.f17328c = c7245c;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7193b.this.f17281b.mo23255a(this.f17326a, this.f17327b, this.f17328c, (InterfaceC8914c) C7193b.this);
        }
    }

    /* renamed from: com.ironsource.sdk.agent.b$n */
    class n implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f17330a;

        n(String str) {
            this.f17330a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7193b.this.f17281b.mo23260a(this.f17330a, C7193b.this);
        }
    }

    private C7193b(Context context, int i2) {
        m22993c(context);
    }

    C7193b(String str, String str2, Context context) {
        this.f17283d = str;
        this.f17284e = str2;
        m22993c(context);
    }

    /* renamed from: a */
    public static synchronized C7193b m22980a(Context context, int i2) throws Exception {
        C7193b c7193b;
        synchronized (C7193b.class) {
            Logger.m23808i(f17278m, "getInstance()");
            if (f17279n == null) {
                f17279n = new C7193b(context, i2);
            }
            c7193b = f17279n;
        }
        return c7193b;
    }

    /* renamed from: a */
    public static InterfaceC7242d m22982a(Context context, String str, String str2) {
        return m22983a(str, str2, context);
    }

    /* renamed from: a */
    public static synchronized InterfaceC7242d m22983a(String str, String str2, Context context) {
        C7193b c7193b;
        synchronized (C7193b.class) {
            if (f17279n == null) {
                C7177f.m22890a(C7179h.f17165a);
                f17279n = new C7193b(str, str2, context);
            } else {
                C7289e.m23780d().m23785a(str);
                C7289e.m23780d().m23791b(str2);
            }
            c7193b = f17279n;
        }
        return c7193b;
    }

    /* renamed from: a */
    private C7289e m22984a(Context context) {
        C7289e m23780d = C7289e.m23780d();
        m23780d.m23794c();
        m23780d.m23784a(context, this.f17283d, this.f17284e);
        return m23780d;
    }

    /* renamed from: a */
    private Map<String, String> m22985a(Map<String, String> map) {
        map.put("adm", SDKUtils.decodeString(map.get("adm")));
        return map;
    }

    /* renamed from: a */
    private InterfaceC8906b m22986a(C7245c c7245c) {
        if (c7245c == null) {
            return null;
        }
        return (InterfaceC8906b) c7245c.m23520i();
    }

    /* renamed from: b */
    public static synchronized C7193b m22987b(Context context) throws Exception {
        C7193b m22980a;
        synchronized (C7193b.class) {
            m22980a = m22980a(context, 0);
        }
        return m22980a;
    }

    /* renamed from: b */
    private InterfaceC8907c m22989b(C7245c c7245c) {
        if (c7245c == null) {
            return null;
        }
        return (InterfaceC8907c) c7245c.m23520i();
    }

    /* renamed from: b */
    private void m22990b(C7196b c7196b, Map<String, String> map) {
        Logger.m23804d(f17278m, "loadOnNewInstance " + c7196b.m23053d());
        this.f17281b.m23382a(new c(c7196b, map));
    }

    /* renamed from: c */
    private InterfaceC8910f m22992c(C7245c c7245c) {
        if (c7245c == null) {
            return null;
        }
        return (InterfaceC8910f) c7245c.m23520i();
    }

    /* renamed from: c */
    private void m22993c(Context context) {
        try {
            JSONObject networkConfiguration = SDKUtils.getNetworkConfiguration();
            C7292b.m23824a(context);
            IronSourceStorageUtils.initializeCacheDirectory(context, new C7258g(SDKUtils.getNetworkConfiguration().optJSONObject(C7198a.a.f17412i)));
            C7292b.m23826e().m23835d(SDKUtils.getSDKVersion());
            this.f17287h = m22984a(context);
            this.f17286g = new C7230o();
            C7216e c7216e = new C7216e();
            this.f17290k = c7216e;
            if (context instanceof Activity) {
                c7216e.m23123a((Activity) context);
            }
            int debugMode = this.f17291l.getDebugMode();
            this.f17288i = new C7288d();
            this.f17281b = new C7226k(context, this.f17290k, this.f17287h, this.f17286g, C6911b.f14902a, debugMode, this.f17291l.getDataManagerConfig(), this.f17283d, this.f17284e, this.f17288i);
            Logger.enableLogging(debugMode);
            Logger.m23808i(f17278m, "C'tor");
            m23003a(context, networkConfiguration);
            this.f17288i.m23778d();
            this.f17288i.m23779e();
            this.f17288i.m23772a(context);
            this.f17288i.m23775b();
            this.f17288i.m23771a();
            this.f17288i.m23776b(context);
            this.f17288i.m23777c();
            this.f17285f = 0L;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: c */
    private void m22994c(C7196b c7196b, Map<String, String> map) {
        try {
            map = m22985a(map);
        } catch (Exception e2) {
            C7172a m22876a = new C7172a().m22876a(C7199b.f17749z, e2.getMessage()).m22876a(C7199b.f17746w, Boolean.valueOf(c7196b.m23057h())).m22876a(C7199b.f17710F, Boolean.valueOf(c7196b.m23059j())).m22876a(C7199b.f17744u, c7196b.m23054e()).m22876a(C7199b.f17745v, C7250e.m23552a(c7196b)).m22876a(C7199b.f17711G, Long.valueOf(C7285a.f18556a.m23751b(c7196b.m23053d())));
            C7285a.f18556a.m23749a(c7196b.m23053d());
            C7177f.m22891a(C7179h.f17175k, m22876a.m22877a());
            e2.printStackTrace();
            Logger.m23804d(f17278m, "loadInAppBiddingAd failed decoding  ADM " + e2.getMessage());
        }
        m22990b(c7196b, map);
    }

    /* renamed from: d */
    private C7245c m22995d(C7246d.e eVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f17286g.m23419a(eVar, str);
    }

    /* renamed from: e */
    private void m22998e(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has(C7198a.i.f17661Z)) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("consent", Boolean.parseBoolean(jSONObject.getString(C7198a.i.f17661Z)));
            this.f17287h.m23788a(jSONObject2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ironsource.sdk.InterfaceC7242d
    /* renamed from: a */
    public C7226k mo22999a() {
        return this.f17281b;
    }

    @Override // com.ironsource.sdk.InterfaceC7259g, com.ironsource.sdk.InterfaceC7242d
    /* renamed from: a */
    public void mo23000a(Activity activity) {
        try {
            Logger.m23808i(f17278m, "release()");
            C7291a.m23816g();
            this.f17290k.m23124b();
            this.f17281b.mo23237a((Context) activity);
            this.f17281b.destroy();
            this.f17281b = null;
        } catch (Exception unused) {
        }
        f17279n = null;
    }

    @Override // com.ironsource.sdk.InterfaceC7251f
    /* renamed from: a */
    public void mo23001a(Activity activity, C7196b c7196b, Map<String, String> map) {
        this.f17290k.m23123a(activity);
        Logger.m23808i(f17278m, "showAd " + c7196b.m23053d());
        C7245c m23419a = this.f17286g.m23419a(C7246d.e.Interstitial, c7196b.m23053d());
        if (m23419a == null) {
            return;
        }
        this.f17281b.m23382a(new d(m23419a, map));
    }

    @Override // com.ironsource.sdk.InterfaceC7259g, com.ironsource.sdk.InterfaceC7251f
    /* renamed from: a */
    public void mo23002a(Activity activity, Map<String, String> map) {
        if (activity != null) {
            this.f17290k.m23123a(activity);
        }
        this.f17281b.m23382a(new j(map));
    }

    /* renamed from: a */
    public void m23003a(Context context, JSONObject jSONObject) {
        boolean optBoolean = jSONObject.optBoolean(C7198a.a.f17409f, false);
        this.f17289j = optBoolean;
        if (optBoolean) {
            try {
                ((Application) context).registerActivityLifecycleCallbacks(new C7192a(this));
            } catch (Throwable th) {
                C7172a c7172a = new C7172a();
                c7172a.m22876a(C7199b.f17747x, th.getMessage());
                C7177f.m22891a(C7179h.f17185u, c7172a.m22877a());
            }
        }
    }

    @Override // com.ironsource.sdk.InterfaceC7251f
    /* renamed from: a */
    public void mo23004a(C7196b c7196b) {
        Logger.m23804d(f17278m, "destroyInstance " + c7196b.m23053d());
        this.f17281b.m23382a(new e(c7196b));
    }

    @Override // com.ironsource.sdk.InterfaceC7251f
    /* renamed from: a */
    public void mo23005a(C7196b c7196b, Map<String, String> map) {
        long currentTimeMillis = System.currentTimeMillis();
        map.put(C7198a.h.f17632y0, String.valueOf(currentTimeMillis));
        C7285a.f18556a.m23750a(c7196b.m23053d(), currentTimeMillis);
        C7172a c7172a = new C7172a();
        c7172a.m22876a(C7199b.f17746w, Boolean.valueOf(c7196b.m23057h())).m22876a(C7199b.f17710F, Boolean.valueOf(c7196b.m23059j())).m22876a(C7199b.f17744u, c7196b.m23054e()).m22876a(C7199b.f17745v, C7250e.m23552a(c7196b)).m22876a(C7199b.f17711G, Long.valueOf(currentTimeMillis));
        C7177f.m22891a(C7179h.f17170f, c7172a.m22877a());
        Logger.m23804d(f17278m, "loadAd " + c7196b.m23053d());
        if (c7196b.m23058i()) {
            m22994c(c7196b, map);
        } else {
            m22990b(c7196b, map);
        }
    }

    @Override // p443r.InterfaceC8912a
    /* renamed from: a */
    public void mo23006a(C7246d.e eVar, String str) {
        InterfaceC8910f m22992c;
        C7245c m22995d = m22995d(eVar, str);
        if (m22995d != null) {
            if (eVar == C7246d.e.Interstitial) {
                InterfaceC8907c m22989b = m22989b(m22995d);
                if (m22989b != null) {
                    m22989b.onInterstitialOpen();
                    return;
                }
                return;
            }
            if (eVar != C7246d.e.RewardedVideo || (m22992c = m22992c(m22995d)) == null) {
                return;
            }
            m22992c.m29420a();
        }
    }

    @Override // p443r.InterfaceC8912a
    /* renamed from: a */
    public void mo23007a(C7246d.e eVar, String str, C7243a c7243a) {
        InterfaceC8906b m22986a;
        C7245c m22995d = m22995d(eVar, str);
        if (m22995d != null) {
            m22995d.m23512b(2);
            if (eVar == C7246d.e.RewardedVideo) {
                InterfaceC8910f m22992c = m22992c(m22995d);
                if (m22992c != null) {
                    m22992c.m29422a(c7243a);
                    return;
                }
                return;
            }
            if (eVar == C7246d.e.Interstitial) {
                InterfaceC8907c m22989b = m22989b(m22995d);
                if (m22989b != null) {
                    m22989b.onInterstitialInitSuccess();
                    return;
                }
                return;
            }
            if (eVar != C7246d.e.Banner || (m22986a = m22986a(m22995d)) == null) {
                return;
            }
            m22986a.onBannerInitSuccess();
        }
    }

    @Override // p443r.InterfaceC8912a
    /* renamed from: a */
    public void mo23008a(C7246d.e eVar, String str, String str2) {
        InterfaceC8906b m22986a;
        C7245c m22995d = m22995d(eVar, str);
        C7172a m22876a = new C7172a().m22876a(C7199b.f17744u, str).m22876a(C7199b.f17745v, eVar).m22876a(C7199b.f17749z, str2);
        if (m22995d != null) {
            C7285a c7285a = C7285a.f18556a;
            m22876a.m22876a(C7199b.f17711G, Long.valueOf(c7285a.m23751b(m22995d.m23519h())));
            m22876a.m22876a(C7199b.f17746w, Boolean.valueOf(C7178g.m22896a(m22995d)));
            c7285a.m23749a(m22995d.m23519h());
            m22995d.m23512b(3);
            if (eVar == C7246d.e.RewardedVideo) {
                InterfaceC8910f m22992c = m22992c(m22995d);
                if (m22992c != null) {
                    m22992c.m29426b(str2);
                }
            } else if (eVar == C7246d.e.Interstitial) {
                InterfaceC8907c m22989b = m22989b(m22995d);
                if (m22989b != null) {
                    m22989b.onInterstitialInitFailed(str2);
                }
            } else if (eVar == C7246d.e.Banner && (m22986a = m22986a(m22995d)) != null) {
                m22986a.onBannerLoadFail(str2);
            }
        }
        C7177f.m22891a(C7179h.f17173i, m22876a.m22877a());
    }

    @Override // p443r.InterfaceC8912a
    /* renamed from: a */
    public void mo23009a(C7246d.e eVar, String str, String str2, JSONObject jSONObject) {
        InterfaceC8906b m22986a;
        C7245c m22995d = m22995d(eVar, str);
        if (m22995d == null || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            Logger.m23808i(f17278m, "Received Event Notification: " + str2 + " for demand source: " + m22995d.m23517f());
            if (eVar == C7246d.e.Interstitial) {
                InterfaceC8907c m22989b = m22989b(m22995d);
                if (m22989b != null) {
                    jSONObject.put("demandSourceName", str);
                    m22989b.onInterstitialEventNotificationReceived(str2, jSONObject);
                }
            } else if (eVar == C7246d.e.RewardedVideo) {
                InterfaceC8910f m22992c = m22992c(m22995d);
                if (m22992c != null) {
                    jSONObject.put("demandSourceName", str);
                    m22992c.m29424a(str2, jSONObject);
                }
            } else if (eVar == C7246d.e.Banner && (m22986a = m22986a(m22995d)) != null) {
                jSONObject.put("demandSourceName", str);
                if (str2.equalsIgnoreCase(C7198a.h.f17633z)) {
                    m22986a.onBannerShowSuccess();
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    @Override // p443r.InterfaceC8915d
    /* renamed from: a */
    public void mo23010a(String str, int i2) {
        InterfaceC8910f m22992c;
        C7245c m22995d = m22995d(C7246d.e.RewardedVideo, str);
        if (m22995d == null || (m22992c = m22992c(m22995d)) == null) {
            return;
        }
        m22992c.m29421a(i2);
    }

    @Override // p443r.InterfaceC8913b
    /* renamed from: a */
    public void mo23011a(String str, C7186b c7186b) {
        InterfaceC8906b m22986a;
        C7245c m22995d = m22995d(C7246d.e.Banner, str);
        if (m22995d == null || (m22986a = m22986a(m22995d)) == null) {
            return;
        }
        m22986a.onBannerLoadSuccess(m22995d.m23513c(), c7186b);
    }

    @Override // p443r.InterfaceC8913b
    /* renamed from: a */
    public void mo23012a(String str, String str2) {
        InterfaceC8906b m22986a;
        C7245c m22995d = m22995d(C7246d.e.Banner, str);
        if (m22995d == null || (m22986a = m22986a(m22995d)) == null) {
            return;
        }
        m22986a.onBannerLoadFail(str2);
    }

    @Override // com.ironsource.sdk.InterfaceC7259g
    /* renamed from: a */
    public void mo23013a(String str, String str2, int i2) {
        C7246d.e productType;
        C7245c m23419a;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (productType = SDKUtils.getProductType(str)) == null || (m23419a = this.f17286g.m23419a(productType, str2)) == null) {
            return;
        }
        m23419a.m23514c(i2);
    }

    @Override // com.ironsource.sdk.InterfaceC7259g
    /* renamed from: a */
    public void mo23014a(String str, String str2, String str3, Map<String, String> map, InterfaceC8907c interfaceC8907c) {
        this.f17283d = str;
        this.f17284e = str2;
        this.f17281b.m23382a(new m(str, str2, this.f17286g.m23420a(C7246d.e.Interstitial, str3, map, interfaceC8907c)));
    }

    @Override // com.ironsource.sdk.InterfaceC7259g
    /* renamed from: a */
    public void mo23015a(String str, String str2, String str3, Map<String, String> map, InterfaceC8910f interfaceC8910f) {
        this.f17283d = str;
        this.f17284e = str2;
        this.f17281b.m23382a(new f(str, str2, this.f17286g.m23420a(C7246d.e.RewardedVideo, str3, map, interfaceC8910f)));
    }

    @Override // com.ironsource.sdk.InterfaceC7259g
    /* renamed from: a */
    public void mo23016a(String str, String str2, Map<String, String> map, InterfaceC8909e interfaceC8909e) {
        this.f17283d = str;
        this.f17284e = str2;
        this.f17282c = interfaceC8909e;
        this.f17281b.m23382a(new h(str, str2, map, interfaceC8909e));
    }

    @Override // com.ironsource.sdk.InterfaceC7259g
    /* renamed from: a */
    public void mo23017a(String str, String str2, InterfaceC8909e interfaceC8909e) {
        this.f17283d = str;
        this.f17284e = str2;
        this.f17281b.m23382a(new k(str, str2, interfaceC8909e));
    }

    @Override // com.ironsource.sdk.InterfaceC7251f
    /* renamed from: a */
    public void mo23018a(Map<String, String> map, InterfaceC8909e interfaceC8909e) {
        this.f17282c = interfaceC8909e;
        this.f17281b.m23382a(new i(map, interfaceC8909e));
    }

    @Override // com.ironsource.sdk.InterfaceC7259g, com.ironsource.sdk.InterfaceC7242d
    /* renamed from: a */
    public void mo23019a(JSONObject jSONObject) {
        m22998e(jSONObject);
        this.f17281b.m23382a(new b(jSONObject));
    }

    @Override // com.ironsource.sdk.InterfaceC7251f
    /* renamed from: a */
    public void mo23020a(InterfaceC8909e interfaceC8909e) {
        this.f17281b.m23382a(new l(interfaceC8909e));
    }

    @Override // com.ironsource.sdk.InterfaceC7259g
    /* renamed from: a */
    public boolean mo23021a(String str) {
        return this.f17281b.mo23267a(str);
    }

    @Override // com.ironsource.sdk.agent.InterfaceC7194c
    /* renamed from: b */
    public void mo23022b(Activity activity) {
        try {
            this.f17281b.mo23269b();
            this.f17281b.mo23237a((Context) activity);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ironsource.sdk.InterfaceC7251f
    /* renamed from: b */
    public void mo23023b(Activity activity, C7196b c7196b, Map<String, String> map) {
        this.f17290k.m23123a(activity);
        mo23005a(c7196b, map);
    }

    @Override // p443r.InterfaceC8912a
    /* renamed from: b */
    public void mo23024b(C7246d.e eVar, String str) {
        InterfaceC8907c m22989b;
        C7245c m22995d = m22995d(eVar, str);
        if (m22995d != null) {
            if (eVar == C7246d.e.RewardedVideo) {
                InterfaceC8910f m22992c = m22992c(m22995d);
                if (m22992c != null) {
                    m22992c.m29427c();
                    return;
                }
                return;
            }
            if (eVar != C7246d.e.Interstitial || (m22989b = m22989b(m22995d)) == null) {
                return;
            }
            m22989b.onInterstitialClose();
        }
    }

    @Override // p443r.InterfaceC8914c
    /* renamed from: b */
    public void mo23025b(String str) {
        C7246d.e eVar = C7246d.e.Interstitial;
        C7245c m22995d = m22995d(eVar, str);
        C7172a m22876a = new C7172a().m22876a(C7199b.f17744u, str);
        if (m22995d != null) {
            C7172a m22876a2 = m22876a.m22876a(C7199b.f17745v, C7178g.m22894a(m22995d, eVar)).m22876a(C7199b.f17746w, Boolean.valueOf(C7178g.m22896a(m22995d)));
            C7285a c7285a = C7285a.f18556a;
            m22876a2.m22876a(C7199b.f17711G, Long.valueOf(c7285a.m23751b(m22995d.m23519h())));
            c7285a.m23749a(m22995d.m23519h());
            InterfaceC8907c m22989b = m22989b(m22995d);
            if (m22989b != null) {
                m22989b.onInterstitialLoadSuccess();
            }
        }
        C7177f.m22891a(C7179h.f17176l, m22876a.m22877a());
    }

    @Override // p443r.InterfaceC8914c
    /* renamed from: b */
    public void mo23026b(String str, String str2) {
        InterfaceC8907c m22989b;
        C7245c m22995d = m22995d(C7246d.e.Interstitial, str);
        if (m22995d == null || (m22989b = m22989b(m22995d)) == null) {
            return;
        }
        m22989b.onInterstitialShowFailed(str2);
    }

    @Override // com.ironsource.sdk.InterfaceC7259g
    /* renamed from: b */
    public void mo23027b(JSONObject jSONObject) {
        this.f17281b.m23382a(new g(jSONObject));
    }

    @Override // com.ironsource.sdk.InterfaceC7251f
    /* renamed from: b */
    public boolean mo23028b(C7196b c7196b) {
        Logger.m23804d(f17278m, "isAdAvailable " + c7196b.m23053d());
        C7245c m23419a = this.f17286g.m23419a(C7246d.e.Interstitial, c7196b.m23053d());
        if (m23419a == null) {
            return false;
        }
        return m23419a.m23515d();
    }

    @Override // com.ironsource.sdk.agent.InterfaceC7194c
    /* renamed from: c */
    public void mo23029c(Activity activity) {
        this.f17290k.m23123a(activity);
        this.f17281b.mo23279d();
        this.f17281b.mo23271b(activity);
    }

    @Override // p443r.InterfaceC8912a
    /* renamed from: c */
    public void mo23030c(C7246d.e eVar, String str) {
        InterfaceC8906b m22986a;
        C7245c m22995d = m22995d(eVar, str);
        if (m22995d != null) {
            if (eVar == C7246d.e.RewardedVideo) {
                InterfaceC8910f m22992c = m22992c(m22995d);
                if (m22992c != null) {
                    m22992c.m29428d();
                    return;
                }
                return;
            }
            if (eVar == C7246d.e.Interstitial) {
                InterfaceC8907c m22989b = m22989b(m22995d);
                if (m22989b != null) {
                    m22989b.onInterstitialClick();
                    return;
                }
                return;
            }
            if (eVar != C7246d.e.Banner || (m22986a = m22986a(m22995d)) == null) {
                return;
            }
            m22986a.onBannerClick();
        }
    }

    @Override // p443r.InterfaceC8914c
    /* renamed from: c */
    public void mo23031c(String str) {
        InterfaceC8907c m22989b;
        C7245c m22995d = m22995d(C7246d.e.Interstitial, str);
        if (m22995d == null || (m22989b = m22989b(m22995d)) == null) {
            return;
        }
        m22989b.onInterstitialShowSuccess();
    }

    @Override // p443r.InterfaceC8914c
    /* renamed from: c */
    public void mo23032c(String str, String str2) {
        C7246d.e eVar = C7246d.e.Interstitial;
        C7245c m22995d = m22995d(eVar, str);
        C7172a c7172a = new C7172a();
        c7172a.m22876a(C7199b.f17749z, str2).m22876a(C7199b.f17744u, str);
        if (m22995d != null) {
            C7172a m22876a = c7172a.m22876a(C7199b.f17745v, C7178g.m22894a(m22995d, eVar)).m22876a(C7199b.f17747x, m22995d.m23516e() == 2 ? C7199b.f17708D : C7199b.f17709E).m22876a(C7199b.f17746w, Boolean.valueOf(C7178g.m22896a(m22995d)));
            C7285a c7285a = C7285a.f18556a;
            m22876a.m22876a(C7199b.f17711G, Long.valueOf(c7285a.m23751b(m22995d.m23519h())));
            c7285a.m23749a(m22995d.m23519h());
            InterfaceC8907c m22989b = m22989b(m22995d);
            if (m22989b != null) {
                m22989b.onInterstitialLoadFailed(str2);
            }
        }
        C7177f.m22891a(C7179h.f17171g, c7172a.m22877a());
    }

    @Override // com.ironsource.sdk.InterfaceC7259g
    /* renamed from: c */
    public void mo23033c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("demandSourceName");
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        this.f17281b.m23382a(new n(optString));
    }

    @Override // p443r.InterfaceC8915d
    /* renamed from: d */
    public void mo23034d(String str) {
        InterfaceC8910f m22992c;
        C7245c m22995d = m22995d(C7246d.e.RewardedVideo, str);
        if (m22995d == null || (m22992c = m22992c(m22995d)) == null) {
            return;
        }
        m22992c.m29425b();
    }

    @Override // p443r.InterfaceC8915d
    /* renamed from: d */
    public void mo23035d(String str, String str2) {
        InterfaceC8910f m22992c;
        C7245c m22995d = m22995d(C7246d.e.RewardedVideo, str);
        if (m22995d == null || (m22992c = m22992c(m22995d)) == null) {
            return;
        }
        m22992c.m29423a(str2);
    }

    @Override // com.ironsource.sdk.InterfaceC7259g
    /* renamed from: d */
    public void mo23036d(JSONObject jSONObject) {
        this.f17281b.m23382a(new a(jSONObject));
    }

    @Override // p443r.InterfaceC8914c
    public void onInterstitialAdRewarded(String str, int i2) {
        C7245c m22995d = m22995d(C7246d.e.Interstitial, str);
        InterfaceC8907c m22989b = m22989b(m22995d);
        if (m22995d == null || m22989b == null) {
            return;
        }
        m22989b.onInterstitialAdRewarded(str, i2);
    }

    @Override // com.ironsource.sdk.InterfaceC7259g, com.ironsource.sdk.InterfaceC7242d
    public void onPause(Activity activity) {
        if (this.f17289j) {
            return;
        }
        mo23022b(activity);
    }

    @Override // com.ironsource.sdk.InterfaceC7259g, com.ironsource.sdk.InterfaceC7242d
    public void onResume(Activity activity) {
        if (this.f17289j) {
            return;
        }
        mo23029c(activity);
    }
}
