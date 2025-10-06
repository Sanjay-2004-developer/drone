package com.ironsource.sdk.agent;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.a;
import com.ironsource.sdk.controller.FeaturesManager;
import com.ironsource.sdk.controller.o;
import com.ironsource.sdk.data.d;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class b implements com.ironsource.sdk.g, r.d, r.c, r.a, r.b, com.ironsource.sdk.d, com.ironsource.sdk.agent.c {

    /* renamed from: m, reason: collision with root package name */
    private static final String f10949m = "IronSourceAdsPublisherAgent";

    /* renamed from: n, reason: collision with root package name */
    private static b f10950n;

    /* renamed from: b, reason: collision with root package name */
    private com.ironsource.sdk.controller.k f10952b;

    /* renamed from: c, reason: collision with root package name */
    private q.e f10953c;

    /* renamed from: d, reason: collision with root package name */
    private String f10954d;

    /* renamed from: e, reason: collision with root package name */
    private String f10955e;

    /* renamed from: f, reason: collision with root package name */
    private long f10956f;

    /* renamed from: g, reason: collision with root package name */
    private o f10957g;

    /* renamed from: h, reason: collision with root package name */
    private com.ironsource.sdk.service.e f10958h;

    /* renamed from: i, reason: collision with root package name */
    private com.ironsource.sdk.service.d f10959i;

    /* renamed from: k, reason: collision with root package name */
    private com.ironsource.sdk.controller.e f10961k;

    /* renamed from: a, reason: collision with root package name */
    private final String f10951a = IronSourceConstants.SUPERSONIC_CONFIG_NAME;

    /* renamed from: j, reason: collision with root package name */
    private boolean f10960j = false;

    /* renamed from: l, reason: collision with root package name */
    private FeaturesManager f10962l = FeaturesManager.getInstance();

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f10963a;

        a(JSONObject jSONObject) {
            this.f10963a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f10952b.a(this.f10963a, (r.c) b.this);
        }
    }

    /* renamed from: com.ironsource.sdk.agent.b$b, reason: collision with other inner class name */
    class RunnableC0238b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f10965a;

        RunnableC0238b(JSONObject jSONObject) {
            this.f10965a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f10952b.a(this.f10965a);
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.b f10967a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f10968b;

        c(com.ironsource.sdk.b bVar, Map map) {
            this.f10967a = bVar;
            this.f10968b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.e eVar = this.f10967a.g() ? d.e.Banner : d.e.Interstitial;
            com.ironsource.sdk.data.c a2 = b.this.f10957g.a(eVar, this.f10967a);
            com.ironsource.sdk.Events.a aVar = new com.ironsource.sdk.Events.a();
            aVar.a(com.ironsource.sdk.constants.b.w, Boolean.valueOf(this.f10967a.h())).a(com.ironsource.sdk.constants.b.F, Boolean.valueOf(this.f10967a.j())).a(com.ironsource.sdk.constants.b.u, this.f10967a.e()).a(com.ironsource.sdk.constants.b.v, com.ironsource.sdk.e.a(this.f10967a)).a(com.ironsource.sdk.constants.b.G, Long.valueOf(com.ironsource.sdk.service.a.f11943a.b(this.f10967a.d())));
            com.ironsource.sdk.Events.f.a(com.ironsource.sdk.Events.h.f10856h, aVar.a());
            if (eVar == d.e.Banner) {
                b.this.f10952b.a(b.this.f10954d, b.this.f10955e, a2, (r.b) b.this);
                b.this.f10952b.a(a2, this.f10968b, (r.b) b.this);
            } else {
                b.this.f10952b.a(b.this.f10954d, b.this.f10955e, a2, (r.c) b.this);
                b.this.f10952b.b(a2, this.f10968b, b.this);
            }
        }
    }

    class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.data.c f10970a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f10971b;

        d(com.ironsource.sdk.data.c cVar, Map map) {
            this.f10970a = cVar;
            this.f10971b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f10952b.a(this.f10970a, this.f10971b, (r.c) b.this);
        }
    }

    class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.b f10973a;

        e(com.ironsource.sdk.b bVar) {
            this.f10973a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ironsource.sdk.data.c a2 = b.this.f10957g.a(d.e.Banner, this.f10973a);
            com.ironsource.sdk.Events.a aVar = new com.ironsource.sdk.Events.a();
            aVar.a(com.ironsource.sdk.constants.b.w, Boolean.valueOf(this.f10973a.h())).a(com.ironsource.sdk.constants.b.u, this.f10973a.e()).a(com.ironsource.sdk.constants.b.v, com.ironsource.sdk.e.a(this.f10973a));
            com.ironsource.sdk.Events.f.a(com.ironsource.sdk.Events.h.f10861m, aVar.a());
            b.this.f10952b.a(a2);
        }
    }

    class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10975a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f10976b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.data.c f10977c;

        f(String str, String str2, com.ironsource.sdk.data.c cVar) {
            this.f10975a = str;
            this.f10976b = str2;
            this.f10977c = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f10952b.a(this.f10975a, this.f10976b, this.f10977c, (r.d) b.this);
        }
    }

    class g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f10979a;

        g(JSONObject jSONObject) {
            this.f10979a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f10952b.a(this.f10979a, (r.d) b.this);
        }
    }

    class h implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10981a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f10982b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map f10983c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ q.e f10984d;

        h(String str, String str2, Map map, q.e eVar) {
            this.f10981a = str;
            this.f10982b = str2;
            this.f10983c = map;
            this.f10984d = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f10952b.a(this.f10981a, this.f10982b, this.f10983c, this.f10984d);
        }
    }

    class i implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f10986a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ q.e f10987b;

        i(Map map, q.e eVar) {
            this.f10986a = map;
            this.f10987b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f10952b.a(b.this.f10954d, b.this.f10955e, this.f10986a, this.f10987b);
        }
    }

    class j implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f10989a;

        j(Map map) {
            this.f10989a = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f10952b.a(this.f10989a, b.this.f10953c);
        }
    }

    class k implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10991a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f10992b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ q.e f10993c;

        k(String str, String str2, q.e eVar) {
            this.f10991a = str;
            this.f10992b = str2;
            this.f10993c = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f10952b.a(this.f10991a, this.f10992b, this.f10993c);
        }
    }

    class l implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ q.e f10995a;

        l(q.e eVar) {
            this.f10995a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f10952b.a(b.this.f10954d, b.this.f10955e, this.f10995a);
        }
    }

    class m implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10997a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f10998b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.data.c f10999c;

        m(String str, String str2, com.ironsource.sdk.data.c cVar) {
            this.f10997a = str;
            this.f10998b = str2;
            this.f10999c = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f10952b.a(this.f10997a, this.f10998b, this.f10999c, (r.c) b.this);
        }
    }

    class n implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f11001a;

        n(String str) {
            this.f11001a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f10952b.a(this.f11001a, b.this);
        }
    }

    private b(Context context, int i2) {
        c(context);
    }

    b(String str, String str2, Context context) {
        this.f10954d = str;
        this.f10955e = str2;
        c(context);
    }

    public static synchronized b a(Context context, int i2) throws Exception {
        b bVar;
        synchronized (b.class) {
            Logger.i(f10949m, "getInstance()");
            if (f10950n == null) {
                f10950n = new b(context, i2);
            }
            bVar = f10950n;
        }
        return bVar;
    }

    public static com.ironsource.sdk.d a(Context context, String str, String str2) {
        return a(str, str2, context);
    }

    public static synchronized com.ironsource.sdk.d a(String str, String str2, Context context) {
        b bVar;
        synchronized (b.class) {
            if (f10950n == null) {
                com.ironsource.sdk.Events.f.a(com.ironsource.sdk.Events.h.f10849a);
                f10950n = new b(str, str2, context);
            } else {
                com.ironsource.sdk.service.e.d().a(str);
                com.ironsource.sdk.service.e.d().b(str2);
            }
            bVar = f10950n;
        }
        return bVar;
    }

    private com.ironsource.sdk.service.e a(Context context) {
        com.ironsource.sdk.service.e d2 = com.ironsource.sdk.service.e.d();
        d2.c();
        d2.a(context, this.f10954d, this.f10955e);
        return d2;
    }

    private Map<String, String> a(Map<String, String> map) {
        map.put("adm", SDKUtils.decodeString(map.get("adm")));
        return map;
    }

    private q.b a(com.ironsource.sdk.data.c cVar) {
        if (cVar == null) {
            return null;
        }
        return (q.b) cVar.i();
    }

    public static synchronized b b(Context context) throws Exception {
        b a2;
        synchronized (b.class) {
            a2 = a(context, 0);
        }
        return a2;
    }

    private q.c b(com.ironsource.sdk.data.c cVar) {
        if (cVar == null) {
            return null;
        }
        return (q.c) cVar.i();
    }

    private void b(com.ironsource.sdk.b bVar, Map<String, String> map) {
        Logger.d(f10949m, "loadOnNewInstance " + bVar.d());
        this.f10952b.a(new c(bVar, map));
    }

    private q.f c(com.ironsource.sdk.data.c cVar) {
        if (cVar == null) {
            return null;
        }
        return (q.f) cVar.i();
    }

    private void c(Context context) {
        try {
            JSONObject networkConfiguration = SDKUtils.getNetworkConfiguration();
            com.ironsource.sdk.utils.b.a(context);
            IronSourceStorageUtils.initializeCacheDirectory(context, new com.ironsource.sdk.fileSystem.g(SDKUtils.getNetworkConfiguration().optJSONObject(a.C0240a.f11078i)));
            com.ironsource.sdk.utils.b.e().d(SDKUtils.getSDKVersion());
            this.f10958h = a(context);
            this.f10957g = new o();
            com.ironsource.sdk.controller.e eVar = new com.ironsource.sdk.controller.e();
            this.f10961k = eVar;
            if (context instanceof Activity) {
                eVar.a((Activity) context);
            }
            int debugMode = this.f10962l.getDebugMode();
            this.f10959i = new com.ironsource.sdk.service.d();
            this.f10952b = new com.ironsource.sdk.controller.k(context, this.f10961k, this.f10958h, this.f10957g, com.ironsource.environment.thread.b.f9009a, debugMode, this.f10962l.getDataManagerConfig(), this.f10954d, this.f10955e, this.f10959i);
            Logger.enableLogging(debugMode);
            Logger.i(f10949m, "C'tor");
            a(context, networkConfiguration);
            this.f10959i.d();
            this.f10959i.e();
            this.f10959i.a(context);
            this.f10959i.b();
            this.f10959i.a();
            this.f10959i.b(context);
            this.f10959i.c();
            this.f10956f = 0L;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void c(com.ironsource.sdk.b bVar, Map<String, String> map) {
        try {
            map = a(map);
        } catch (Exception e2) {
            com.ironsource.sdk.Events.a a2 = new com.ironsource.sdk.Events.a().a(com.ironsource.sdk.constants.b.z, e2.getMessage()).a(com.ironsource.sdk.constants.b.w, Boolean.valueOf(bVar.h())).a(com.ironsource.sdk.constants.b.F, Boolean.valueOf(bVar.j())).a(com.ironsource.sdk.constants.b.u, bVar.e()).a(com.ironsource.sdk.constants.b.v, com.ironsource.sdk.e.a(bVar)).a(com.ironsource.sdk.constants.b.G, Long.valueOf(com.ironsource.sdk.service.a.f11943a.b(bVar.d())));
            com.ironsource.sdk.service.a.f11943a.a(bVar.d());
            com.ironsource.sdk.Events.f.a(com.ironsource.sdk.Events.h.f10859k, a2.a());
            e2.printStackTrace();
            Logger.d(f10949m, "loadInAppBiddingAd failed decoding  ADM " + e2.getMessage());
        }
        b(bVar, map);
    }

    private com.ironsource.sdk.data.c d(d.e eVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f10957g.a(eVar, str);
    }

    private void e(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has(a.i.Z)) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("consent", Boolean.parseBoolean(jSONObject.getString(a.i.Z)));
            this.f10958h.a(jSONObject2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ironsource.sdk.d
    public com.ironsource.sdk.controller.k a() {
        return this.f10952b;
    }

    @Override // com.ironsource.sdk.g, com.ironsource.sdk.d
    public void a(Activity activity) {
        try {
            Logger.i(f10949m, "release()");
            com.ironsource.sdk.utils.a.g();
            this.f10961k.b();
            this.f10952b.a((Context) activity);
            this.f10952b.destroy();
            this.f10952b = null;
        } catch (Exception unused) {
        }
        f10950n = null;
    }

    @Override // com.ironsource.sdk.f
    public void a(Activity activity, com.ironsource.sdk.b bVar, Map<String, String> map) {
        this.f10961k.a(activity);
        Logger.i(f10949m, "showAd " + bVar.d());
        com.ironsource.sdk.data.c a2 = this.f10957g.a(d.e.Interstitial, bVar.d());
        if (a2 == null) {
            return;
        }
        this.f10952b.a(new d(a2, map));
    }

    @Override // com.ironsource.sdk.g, com.ironsource.sdk.f
    public void a(Activity activity, Map<String, String> map) {
        if (activity != null) {
            this.f10961k.a(activity);
        }
        this.f10952b.a(new j(map));
    }

    public void a(Context context, JSONObject jSONObject) {
        boolean optBoolean = jSONObject.optBoolean(a.C0240a.f11075f, false);
        this.f10960j = optBoolean;
        if (optBoolean) {
            try {
                ((Application) context).registerActivityLifecycleCallbacks(new com.ironsource.sdk.agent.a(this));
            } catch (Throwable th) {
                com.ironsource.sdk.Events.a aVar = new com.ironsource.sdk.Events.a();
                aVar.a(com.ironsource.sdk.constants.b.x, th.getMessage());
                com.ironsource.sdk.Events.f.a(com.ironsource.sdk.Events.h.u, aVar.a());
            }
        }
    }

    @Override // com.ironsource.sdk.f
    public void a(com.ironsource.sdk.b bVar) {
        Logger.d(f10949m, "destroyInstance " + bVar.d());
        this.f10952b.a(new e(bVar));
    }

    @Override // com.ironsource.sdk.f
    public void a(com.ironsource.sdk.b bVar, Map<String, String> map) {
        long currentTimeMillis = System.currentTimeMillis();
        map.put(a.h.y0, String.valueOf(currentTimeMillis));
        com.ironsource.sdk.service.a.f11943a.a(bVar.d(), currentTimeMillis);
        com.ironsource.sdk.Events.a aVar = new com.ironsource.sdk.Events.a();
        aVar.a(com.ironsource.sdk.constants.b.w, Boolean.valueOf(bVar.h())).a(com.ironsource.sdk.constants.b.F, Boolean.valueOf(bVar.j())).a(com.ironsource.sdk.constants.b.u, bVar.e()).a(com.ironsource.sdk.constants.b.v, com.ironsource.sdk.e.a(bVar)).a(com.ironsource.sdk.constants.b.G, Long.valueOf(currentTimeMillis));
        com.ironsource.sdk.Events.f.a(com.ironsource.sdk.Events.h.f10854f, aVar.a());
        Logger.d(f10949m, "loadAd " + bVar.d());
        if (bVar.i()) {
            c(bVar, map);
        } else {
            b(bVar, map);
        }
    }

    @Override // r.a
    public void a(d.e eVar, String str) {
        q.f c2;
        com.ironsource.sdk.data.c d2 = d(eVar, str);
        if (d2 != null) {
            if (eVar == d.e.Interstitial) {
                q.c b2 = b(d2);
                if (b2 != null) {
                    b2.onInterstitialOpen();
                    return;
                }
                return;
            }
            if (eVar != d.e.RewardedVideo || (c2 = c(d2)) == null) {
                return;
            }
            c2.a();
        }
    }

    @Override // r.a
    public void a(d.e eVar, String str, com.ironsource.sdk.data.a aVar) {
        q.b a2;
        com.ironsource.sdk.data.c d2 = d(eVar, str);
        if (d2 != null) {
            d2.b(2);
            if (eVar == d.e.RewardedVideo) {
                q.f c2 = c(d2);
                if (c2 != null) {
                    c2.a(aVar);
                    return;
                }
                return;
            }
            if (eVar == d.e.Interstitial) {
                q.c b2 = b(d2);
                if (b2 != null) {
                    b2.onInterstitialInitSuccess();
                    return;
                }
                return;
            }
            if (eVar != d.e.Banner || (a2 = a(d2)) == null) {
                return;
            }
            a2.onBannerInitSuccess();
        }
    }

    @Override // r.a
    public void a(d.e eVar, String str, String str2) {
        q.b a2;
        com.ironsource.sdk.data.c d2 = d(eVar, str);
        com.ironsource.sdk.Events.a a3 = new com.ironsource.sdk.Events.a().a(com.ironsource.sdk.constants.b.u, str).a(com.ironsource.sdk.constants.b.v, eVar).a(com.ironsource.sdk.constants.b.z, str2);
        if (d2 != null) {
            com.ironsource.sdk.service.a aVar = com.ironsource.sdk.service.a.f11943a;
            a3.a(com.ironsource.sdk.constants.b.G, Long.valueOf(aVar.b(d2.h())));
            a3.a(com.ironsource.sdk.constants.b.w, Boolean.valueOf(com.ironsource.sdk.Events.g.a(d2)));
            aVar.a(d2.h());
            d2.b(3);
            if (eVar == d.e.RewardedVideo) {
                q.f c2 = c(d2);
                if (c2 != null) {
                    c2.b(str2);
                }
            } else if (eVar == d.e.Interstitial) {
                q.c b2 = b(d2);
                if (b2 != null) {
                    b2.onInterstitialInitFailed(str2);
                }
            } else if (eVar == d.e.Banner && (a2 = a(d2)) != null) {
                a2.onBannerLoadFail(str2);
            }
        }
        com.ironsource.sdk.Events.f.a(com.ironsource.sdk.Events.h.f10857i, a3.a());
    }

    @Override // r.a
    public void a(d.e eVar, String str, String str2, JSONObject jSONObject) {
        q.b a2;
        com.ironsource.sdk.data.c d2 = d(eVar, str);
        if (d2 == null || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            Logger.i(f10949m, "Received Event Notification: " + str2 + " for demand source: " + d2.f());
            if (eVar == d.e.Interstitial) {
                q.c b2 = b(d2);
                if (b2 != null) {
                    jSONObject.put("demandSourceName", str);
                    b2.onInterstitialEventNotificationReceived(str2, jSONObject);
                }
            } else if (eVar == d.e.RewardedVideo) {
                q.f c2 = c(d2);
                if (c2 != null) {
                    jSONObject.put("demandSourceName", str);
                    c2.a(str2, jSONObject);
                }
            } else if (eVar == d.e.Banner && (a2 = a(d2)) != null) {
                jSONObject.put("demandSourceName", str);
                if (str2.equalsIgnoreCase(a.h.z)) {
                    a2.onBannerShowSuccess();
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    @Override // r.d
    public void a(String str, int i2) {
        q.f c2;
        com.ironsource.sdk.data.c d2 = d(d.e.RewardedVideo, str);
        if (d2 == null || (c2 = c(d2)) == null) {
            return;
        }
        c2.a(i2);
    }

    @Override // r.b
    public void a(String str, com.ironsource.sdk.WPAD.b bVar) {
        q.b a2;
        com.ironsource.sdk.data.c d2 = d(d.e.Banner, str);
        if (d2 == null || (a2 = a(d2)) == null) {
            return;
        }
        a2.onBannerLoadSuccess(d2.c(), bVar);
    }

    @Override // r.b
    public void a(String str, String str2) {
        q.b a2;
        com.ironsource.sdk.data.c d2 = d(d.e.Banner, str);
        if (d2 == null || (a2 = a(d2)) == null) {
            return;
        }
        a2.onBannerLoadFail(str2);
    }

    @Override // com.ironsource.sdk.g
    public void a(String str, String str2, int i2) {
        d.e productType;
        com.ironsource.sdk.data.c a2;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (productType = SDKUtils.getProductType(str)) == null || (a2 = this.f10957g.a(productType, str2)) == null) {
            return;
        }
        a2.c(i2);
    }

    @Override // com.ironsource.sdk.g
    public void a(String str, String str2, String str3, Map<String, String> map, q.c cVar) {
        this.f10954d = str;
        this.f10955e = str2;
        this.f10952b.a(new m(str, str2, this.f10957g.a(d.e.Interstitial, str3, map, cVar)));
    }

    @Override // com.ironsource.sdk.g
    public void a(String str, String str2, String str3, Map<String, String> map, q.f fVar) {
        this.f10954d = str;
        this.f10955e = str2;
        this.f10952b.a(new f(str, str2, this.f10957g.a(d.e.RewardedVideo, str3, map, fVar)));
    }

    @Override // com.ironsource.sdk.g
    public void a(String str, String str2, Map<String, String> map, q.e eVar) {
        this.f10954d = str;
        this.f10955e = str2;
        this.f10953c = eVar;
        this.f10952b.a(new h(str, str2, map, eVar));
    }

    @Override // com.ironsource.sdk.g
    public void a(String str, String str2, q.e eVar) {
        this.f10954d = str;
        this.f10955e = str2;
        this.f10952b.a(new k(str, str2, eVar));
    }

    @Override // com.ironsource.sdk.f
    public void a(Map<String, String> map, q.e eVar) {
        this.f10953c = eVar;
        this.f10952b.a(new i(map, eVar));
    }

    @Override // com.ironsource.sdk.g, com.ironsource.sdk.d
    public void a(JSONObject jSONObject) {
        e(jSONObject);
        this.f10952b.a(new RunnableC0238b(jSONObject));
    }

    @Override // com.ironsource.sdk.f
    public void a(q.e eVar) {
        this.f10952b.a(new l(eVar));
    }

    @Override // com.ironsource.sdk.g
    public boolean a(String str) {
        return this.f10952b.a(str);
    }

    @Override // com.ironsource.sdk.agent.c
    public void b(Activity activity) {
        try {
            this.f10952b.b();
            this.f10952b.a((Context) activity);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ironsource.sdk.f
    public void b(Activity activity, com.ironsource.sdk.b bVar, Map<String, String> map) {
        this.f10961k.a(activity);
        a(bVar, map);
    }

    @Override // r.a
    public void b(d.e eVar, String str) {
        q.c b2;
        com.ironsource.sdk.data.c d2 = d(eVar, str);
        if (d2 != null) {
            if (eVar == d.e.RewardedVideo) {
                q.f c2 = c(d2);
                if (c2 != null) {
                    c2.c();
                    return;
                }
                return;
            }
            if (eVar != d.e.Interstitial || (b2 = b(d2)) == null) {
                return;
            }
            b2.onInterstitialClose();
        }
    }

    @Override // r.c
    public void b(String str) {
        d.e eVar = d.e.Interstitial;
        com.ironsource.sdk.data.c d2 = d(eVar, str);
        com.ironsource.sdk.Events.a a2 = new com.ironsource.sdk.Events.a().a(com.ironsource.sdk.constants.b.u, str);
        if (d2 != null) {
            com.ironsource.sdk.Events.a a3 = a2.a(com.ironsource.sdk.constants.b.v, com.ironsource.sdk.Events.g.a(d2, eVar)).a(com.ironsource.sdk.constants.b.w, Boolean.valueOf(com.ironsource.sdk.Events.g.a(d2)));
            com.ironsource.sdk.service.a aVar = com.ironsource.sdk.service.a.f11943a;
            a3.a(com.ironsource.sdk.constants.b.G, Long.valueOf(aVar.b(d2.h())));
            aVar.a(d2.h());
            q.c b2 = b(d2);
            if (b2 != null) {
                b2.onInterstitialLoadSuccess();
            }
        }
        com.ironsource.sdk.Events.f.a(com.ironsource.sdk.Events.h.f10860l, a2.a());
    }

    @Override // r.c
    public void b(String str, String str2) {
        q.c b2;
        com.ironsource.sdk.data.c d2 = d(d.e.Interstitial, str);
        if (d2 == null || (b2 = b(d2)) == null) {
            return;
        }
        b2.onInterstitialShowFailed(str2);
    }

    @Override // com.ironsource.sdk.g
    public void b(JSONObject jSONObject) {
        this.f10952b.a(new g(jSONObject));
    }

    @Override // com.ironsource.sdk.f
    public boolean b(com.ironsource.sdk.b bVar) {
        Logger.d(f10949m, "isAdAvailable " + bVar.d());
        com.ironsource.sdk.data.c a2 = this.f10957g.a(d.e.Interstitial, bVar.d());
        if (a2 == null) {
            return false;
        }
        return a2.d();
    }

    @Override // com.ironsource.sdk.agent.c
    public void c(Activity activity) {
        this.f10961k.a(activity);
        this.f10952b.d();
        this.f10952b.b(activity);
    }

    @Override // r.a
    public void c(d.e eVar, String str) {
        q.b a2;
        com.ironsource.sdk.data.c d2 = d(eVar, str);
        if (d2 != null) {
            if (eVar == d.e.RewardedVideo) {
                q.f c2 = c(d2);
                if (c2 != null) {
                    c2.d();
                    return;
                }
                return;
            }
            if (eVar == d.e.Interstitial) {
                q.c b2 = b(d2);
                if (b2 != null) {
                    b2.onInterstitialClick();
                    return;
                }
                return;
            }
            if (eVar != d.e.Banner || (a2 = a(d2)) == null) {
                return;
            }
            a2.onBannerClick();
        }
    }

    @Override // r.c
    public void c(String str) {
        q.c b2;
        com.ironsource.sdk.data.c d2 = d(d.e.Interstitial, str);
        if (d2 == null || (b2 = b(d2)) == null) {
            return;
        }
        b2.onInterstitialShowSuccess();
    }

    @Override // r.c
    public void c(String str, String str2) {
        d.e eVar = d.e.Interstitial;
        com.ironsource.sdk.data.c d2 = d(eVar, str);
        com.ironsource.sdk.Events.a aVar = new com.ironsource.sdk.Events.a();
        aVar.a(com.ironsource.sdk.constants.b.z, str2).a(com.ironsource.sdk.constants.b.u, str);
        if (d2 != null) {
            com.ironsource.sdk.Events.a a2 = aVar.a(com.ironsource.sdk.constants.b.v, com.ironsource.sdk.Events.g.a(d2, eVar)).a(com.ironsource.sdk.constants.b.x, d2.e() == 2 ? com.ironsource.sdk.constants.b.D : com.ironsource.sdk.constants.b.E).a(com.ironsource.sdk.constants.b.w, Boolean.valueOf(com.ironsource.sdk.Events.g.a(d2)));
            com.ironsource.sdk.service.a aVar2 = com.ironsource.sdk.service.a.f11943a;
            a2.a(com.ironsource.sdk.constants.b.G, Long.valueOf(aVar2.b(d2.h())));
            aVar2.a(d2.h());
            q.c b2 = b(d2);
            if (b2 != null) {
                b2.onInterstitialLoadFailed(str2);
            }
        }
        com.ironsource.sdk.Events.f.a(com.ironsource.sdk.Events.h.f10855g, aVar.a());
    }

    @Override // com.ironsource.sdk.g
    public void c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("demandSourceName");
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        this.f10952b.a(new n(optString));
    }

    @Override // r.d
    public void d(String str) {
        q.f c2;
        com.ironsource.sdk.data.c d2 = d(d.e.RewardedVideo, str);
        if (d2 == null || (c2 = c(d2)) == null) {
            return;
        }
        c2.b();
    }

    @Override // r.d
    public void d(String str, String str2) {
        q.f c2;
        com.ironsource.sdk.data.c d2 = d(d.e.RewardedVideo, str);
        if (d2 == null || (c2 = c(d2)) == null) {
            return;
        }
        c2.a(str2);
    }

    @Override // com.ironsource.sdk.g
    public void d(JSONObject jSONObject) {
        this.f10952b.a(new a(jSONObject));
    }

    @Override // r.c
    public void onInterstitialAdRewarded(String str, int i2) {
        com.ironsource.sdk.data.c d2 = d(d.e.Interstitial, str);
        q.c b2 = b(d2);
        if (d2 == null || b2 == null) {
            return;
        }
        b2.onInterstitialAdRewarded(str, i2);
    }

    @Override // com.ironsource.sdk.g, com.ironsource.sdk.d
    public void onPause(Activity activity) {
        if (this.f10960j) {
            return;
        }
        b(activity);
    }

    @Override // com.ironsource.sdk.g, com.ironsource.sdk.d
    public void onResume(Activity activity) {
        if (this.f10960j) {
            return;
        }
        c(activity);
    }
}
