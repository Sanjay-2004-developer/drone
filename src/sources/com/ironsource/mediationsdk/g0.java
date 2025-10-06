package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adquality.AdQualityBridge;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.demandOnly.c;
import com.ironsource.mediationsdk.demandOnly.h;
import com.ironsource.mediationsdk.demandOnly.m;
import com.ironsource.mediationsdk.demandOnly.w;
import com.ironsource.mediationsdk.events.ISErrorListener;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.logger.LogListener;
import com.ironsource.mediationsdk.metadata.MetaData;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.n0;
import com.ironsource.mediationsdk.sdk.InitializationListener;
import com.ironsource.mediationsdk.sdk.InterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import com.ironsource.mediationsdk.sdk.OfferwallListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoManualListener;
import com.ironsource.mediationsdk.sdk.SegmentListener;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.mediationsdk.server.ServerURL;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mediationsdk.utils.m;
import com.ironsource.mediationsdk.utils.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class g0 implements com.ironsource.mediationsdk.sdk.g, com.ironsource.mediationsdk.utils.j, com.ironsource.mediationsdk.demandOnly.c, c.b, c.InterfaceC0228c, c.a {
    private static boolean q0 = false;
    private final String A;
    private int B;
    private boolean C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private Boolean J;
    private IronSourceBannerLayout K;
    private String L;
    private Boolean M;
    private a0 N;
    private u0 O;
    private r0 P;
    private com.ironsource.mediationsdk.adunit.manager.f Q;
    private com.ironsource.mediationsdk.adunit.manager.j R;
    private com.ironsource.mediationsdk.adunit.manager.b S;
    private InitializationListener T;
    private AtomicBoolean U;
    private boolean V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private boolean Z;

    /* renamed from: a, reason: collision with root package name */
    private final String f9803a;
    private boolean a0;

    /* renamed from: b, reason: collision with root package name */
    private final String f9804b;
    private int b0;

    /* renamed from: c, reason: collision with root package name */
    private AbstractAdapter f9805c;
    private final ConcurrentHashMap<String, m.d> c0;

    /* renamed from: d, reason: collision with root package name */
    private q0 f9806d;
    private final ConcurrentHashMap<String, m.b> d0;

    /* renamed from: e, reason: collision with root package name */
    private IronSourceLoggerManager f9807e;
    private final ConcurrentHashMap<String, m.d> e0;

    /* renamed from: f, reason: collision with root package name */
    private com.ironsource.mediationsdk.sdk.h f9808f;
    private com.ironsource.mediationsdk.demandOnly.k f0;

    /* renamed from: g, reason: collision with root package name */
    private com.ironsource.mediationsdk.logger.c f9809g;
    private com.ironsource.mediationsdk.demandOnly.p g0;

    /* renamed from: h, reason: collision with root package name */
    private AtomicBoolean f9810h;
    private com.ironsource.mediationsdk.demandOnly.f h0;

    /* renamed from: i, reason: collision with root package name */
    private final Object f9811i;
    private com.ironsource.mediationsdk.impressionData.a i0;

    /* renamed from: j, reason: collision with root package name */
    private com.ironsource.mediationsdk.utils.n f9812j;
    private com.ironsource.mediationsdk.globalData.a j0;

    /* renamed from: k, reason: collision with root package name */
    private String f9813k;
    private f1 k0;

    /* renamed from: l, reason: collision with root package name */
    private String f9814l;
    private boolean l0;

    /* renamed from: m, reason: collision with root package name */
    private String f9815m;
    private AdQualityBridge m0;

    /* renamed from: n, reason: collision with root package name */
    private String f9816n;
    ISErrorListener n0;

    /* renamed from: o, reason: collision with root package name */
    private Map<String, String> f9817o;
    com.ironsource.mediationsdk.demandOnly.w<ISDemandOnlyInterstitialListener> o0;

    /* renamed from: p, reason: collision with root package name */
    private String f9818p;
    com.ironsource.mediationsdk.demandOnly.w<ISDemandOnlyRewardedVideoListener> p0;

    /* renamed from: q, reason: collision with root package name */
    private AtomicBoolean f9819q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f9820r;

    /* renamed from: s, reason: collision with root package name */
    private List<IronSource.AD_UNIT> f9821s;
    private String t;
    private Context u;
    private Boolean v;
    private Set<IronSource.AD_UNIT> w;
    private Set<IronSource.AD_UNIT> x;
    private boolean y;
    private IronSourceSegment z;

    class a implements ISErrorListener {
        a() {
        }

        @Override // com.ironsource.mediationsdk.events.ISErrorListener
        public void onError(Throwable th) {
            IronLog.INTERNAL.error(th.getMessage());
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9823a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f9824b;

        /* renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f9825c;

        static {
            int[] iArr = new int[m.b.values().length];
            f9825c = iArr;
            try {
                iArr[m.b.CAPPED_PER_DELIVERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9825c[m.b.CAPPED_PER_COUNT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9825c[m.b.CAPPED_PER_PACE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9825c[m.b.NOT_CAPPED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[n0.d.values().length];
            f9824b = iArr2;
            try {
                iArr2[n0.d.INIT_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9824b[n0.d.INIT_IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[IronSource.AD_UNIT.values().length];
            f9823a = iArr3;
            try {
                iArr3[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9823a[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9823a[IronSource.AD_UNIT.OFFERWALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9823a[IronSource.AD_UNIT.BANNER.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9823a[IronSource.AD_UNIT.NATIVE_AD.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public interface c {
        void a(String str);
    }

    private static class d {

        /* renamed from: a, reason: collision with root package name */
        static volatile g0 f9826a = new g0(null);

        private d() {
        }
    }

    private g0() {
        this.f9803a = getClass().getName();
        this.f9804b = "!SDK-VERSION-STRING!:com.ironsource:mediationsdk:\u200b7.6.0";
        this.f9811i = new Object();
        this.f9812j = null;
        this.f9813k = null;
        this.f9814l = "";
        this.f9815m = null;
        this.f9816n = null;
        this.f9817o = null;
        this.f9818p = null;
        this.f9820r = false;
        this.v = null;
        this.y = true;
        this.A = "sessionDepth";
        this.M = null;
        this.l0 = false;
        v();
        this.f9810h = new AtomicBoolean();
        this.w = new HashSet();
        this.x = new HashSet();
        this.D = false;
        this.C = false;
        this.E = false;
        this.f9819q = new AtomicBoolean(true);
        this.U = new AtomicBoolean(false);
        this.B = 0;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = false;
        this.t = IronSourceUtils.getSessionId();
        this.J = Boolean.FALSE;
        this.Z = false;
        this.L = null;
        this.N = null;
        this.O = null;
        this.T = null;
        this.P = null;
        this.V = false;
        this.c0 = new ConcurrentHashMap<>();
        this.e0 = new ConcurrentHashMap<>();
        this.d0 = new ConcurrentHashMap<>();
        this.f0 = null;
        this.g0 = null;
        this.h0 = null;
        this.b0 = 1;
        this.i0 = new com.ironsource.mediationsdk.impressionData.a();
        this.j0 = new com.ironsource.mediationsdk.globalData.a();
        this.k0 = new f1();
        this.n0 = new a();
        this.m0 = null;
        this.o0 = new w.a();
        this.p0 = new w.b();
    }

    /* synthetic */ g0(a aVar) {
        this();
    }

    private boolean B() {
        com.ironsource.mediationsdk.utils.n nVar = this.f9812j;
        return (nVar == null || nVar.b() == null || this.f9812j.b().getInterstitialConfigurations() == null) ? false : true;
    }

    private boolean C() {
        return B() && E();
    }

    private boolean E() {
        com.ironsource.mediationsdk.utils.n nVar = this.f9812j;
        return (nVar == null || nVar.h() == null || this.f9812j.h().b() == null || this.f9812j.h().b().size() <= 0) ? false : true;
    }

    private boolean F() {
        com.ironsource.mediationsdk.utils.n nVar = this.f9812j;
        return (nVar == null || nVar.b() == null || this.f9812j.b().getNativeAdConfigurations() == null) ? false : true;
    }

    private boolean G() {
        return F() && H();
    }

    private boolean H() {
        com.ironsource.mediationsdk.utils.n nVar = this.f9812j;
        return (nVar == null || nVar.h() == null || this.f9812j.h().c() == null || this.f9812j.h().c().isEmpty()) ? false : true;
    }

    private boolean I() {
        com.ironsource.mediationsdk.utils.n nVar = this.f9812j;
        return (nVar == null || nVar.b() == null || this.f9812j.b().getOfferwallConfigurations() == null) ? false : true;
    }

    private boolean K() {
        com.ironsource.mediationsdk.utils.n nVar = this.f9812j;
        return (nVar == null || nVar.b() == null || this.f9812j.b().getRewardedVideoConfigurations() == null) ? false : true;
    }

    private boolean L() {
        return K() && M();
    }

    private boolean M() {
        com.ironsource.mediationsdk.utils.n nVar = this.f9812j;
        return (nVar == null || nVar.h() == null || this.f9812j.h().d() == null || this.f9812j.h().d().size() <= 0) ? false : true;
    }

    private void R() {
        if (this.T == null || !this.U.compareAndSet(false, true)) {
            return;
        }
        IronLog.CALLBACK.verbose("onInitializationCompleted()");
        com.ironsource.mediationsdk.events.i.i().a(new com.ironsource.eventsmodule.b(IronSourceConstants.TROUBLESHOOTING_INIT_COMPLETED, IronSourceUtils.getMediationAdditionalData(false)));
        this.T.onInitializationComplete();
    }

    private void S() {
        if (q0) {
            return;
        }
        q0 = true;
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
        try {
            mediationAdditionalData.put("status", "false");
            mediationAdditionalData.put(IronSourceConstants.EVENTS_ERROR_CODE, 1);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        com.ironsource.mediationsdk.events.i.i().a(new com.ironsource.eventsmodule.b(114, mediationAdditionalData));
    }

    private void T() {
        ConcurrentHashMap<String, List<String>> c2 = h0.b().c();
        if (c2.containsKey(com.ironsource.mediationsdk.metadata.a.f10007c)) {
            if (TextUtils.isEmpty(c2.get(com.ironsource.mediationsdk.metadata.a.f10007c).get(0))) {
                return;
            }
            com.ironsource.environment.g.f8901a.b(!MetaDataUtils.getMetaDataBooleanValue(r0));
        }
    }

    private boolean U() {
        return this.m0 == null && this.f9812j.b().getAdQualityConfigurations().a() && AdQualityBridge.adQualityAvailable();
    }

    private void V() {
        if (this.E) {
            X();
            return;
        }
        boolean h2 = this.f9812j.b().getBannerConfigurations().d().h();
        this.a0 = h2;
        if (h2) {
            W();
        } else {
            d0();
        }
    }

    private void W() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> a2 = a(this.f9812j.h().a());
        if (a2.size() > 0) {
            this.S = new com.ironsource.mediationsdk.adunit.manager.b(a2, this.f9812j.b().getBannerConfigurations(), IronSourceUtils.getUserIdForNetworks(), h0.b(), this.z, this.f9812j.k());
            u();
        } else {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
            a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
            a(IronSourceConstants.TROUBLESHOOTING_BN_INIT_FAILED, mediationAdditionalData);
            a(IronSource.AD_UNIT.BANNER, false);
        }
    }

    private void X() {
        this.f9807e.log(IronSourceLogger.IronSourceTag.INTERNAL, "Banner started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.f9812j.h().a().size(); i2++) {
            String str = this.f9812j.h().a().get(i2);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.f9812j.i().b(str));
            }
        }
        if (arrayList.isEmpty()) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, false, 1);
            a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
            a(IronSourceConstants.TROUBLESHOOTING_BN_INIT_FAILED, mediationAdditionalData);
            a(IronSource.AD_UNIT.BANNER, false);
            return;
        }
        synchronized (this.d0) {
            com.ironsource.mediationsdk.model.h bannerConfigurations = this.f9812j.b().getBannerConfigurations();
            h.a aVar = new h.a("Mediation");
            if (bannerConfigurations.k()) {
                aVar.a("isOneFlow", 1);
            }
            this.h0 = new com.ironsource.mediationsdk.demandOnly.f(arrayList, bannerConfigurations, p(), q(), new h.b(com.ironsource.mediationsdk.events.e.i(), aVar));
        }
        for (m.b bVar : this.d0.values()) {
            this.h0.a(bVar.getBanner(), bVar.getInstanceId());
        }
        this.d0.clear();
    }

    private void Y() {
        this.f9807e.log(IronSourceLogger.IronSourceTag.INTERNAL, "Interstitial started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.f9812j.h().b().size(); i2++) {
            String str = this.f9812j.h().b().get(i2);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.f9812j.i().b(str));
            }
        }
        if (arrayList.isEmpty()) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, false, 1);
            a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
            a(IronSourceConstants.TROUBLESHOOTING_IS_INIT_FAILED, mediationAdditionalData);
            a(IronSource.AD_UNIT.INTERSTITIAL, false);
            return;
        }
        synchronized (this.c0) {
            this.f0 = a((List<NetworkSettings>) arrayList);
        }
        Iterator<m.d> it = this.c0.values().iterator();
        while (it.hasNext()) {
            this.f0.a(it.next());
        }
        this.c0.clear();
    }

    private void Z() {
        this.f9807e.log(IronSourceLogger.IronSourceTag.INTERNAL, "Rewarded Video started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.f9812j.h().d().size(); i2++) {
            String str = this.f9812j.h().d().get(i2);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.f9812j.i().b(str));
            }
        }
        if (arrayList.isEmpty()) {
            a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
            return;
        }
        synchronized (this.e0) {
            this.g0 = b(arrayList);
        }
        if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
            a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
            return;
        }
        Iterator<m.d> it = this.e0.values().iterator();
        while (it.hasNext()) {
            this.g0.a(it.next());
        }
        this.e0.clear();
    }

    private int a(com.ironsource.mediationsdk.model.v vVar) {
        return !this.X && !this.V && vVar.k().e() ? 2 : 1;
    }

    private com.ironsource.mediationsdk.demandOnly.k a(List<NetworkSettings> list) {
        com.ironsource.mediationsdk.model.m interstitialConfigurations = this.f9812j.b().getInterstitialConfigurations();
        h.a aVar = new h.a("Mediation");
        if (interstitialConfigurations.k()) {
            aVar.a("isOneFlow", 1);
        }
        return new com.ironsource.mediationsdk.demandOnly.k(list, interstitialConfigurations, com.ironsource.mediationsdk.d.b(), this.o0, p(), q(), new h.b(com.ironsource.mediationsdk.events.e.i(), aVar));
    }

    private IronSourceError a(n0.d dVar) {
        if (!this.H) {
            return new IronSourceError(510, "ironSource SDK was not initialized");
        }
        if (!this.E) {
            return new IronSourceError(510, "ironSource SDK was not initialized using Demand Only mode");
        }
        if (dVar == n0.d.INIT_FAILED) {
            return new IronSourceError(510, "ironSource initialization failed");
        }
        if (dVar == n0.d.INIT_IN_PROGRESS && n0.c().d()) {
            return new IronSourceError(510, "ironSource initialization in progress");
        }
        return null;
    }

    private com.ironsource.mediationsdk.utils.n a(Context context, String str) {
        if (IronSourceUtils.isInitResponseCached(context)) {
            String cachedValueByKeyOfCachedInitResponse = IronSourceUtils.getCachedValueByKeyOfCachedInitResponse(context, "appKey");
            String cachedValueByKeyOfCachedInitResponse2 = IronSourceUtils.getCachedValueByKeyOfCachedInitResponse(context, "userId");
            String cachedValueByKeyOfCachedInitResponse3 = IronSourceUtils.getCachedValueByKeyOfCachedInitResponse(context, com.ironsource.mediationsdk.utils.n.Y1);
            if (cachedValueByKeyOfCachedInitResponse.equals(str)) {
                com.ironsource.mediationsdk.utils.n nVar = new com.ironsource.mediationsdk.utils.n(context, cachedValueByKeyOfCachedInitResponse, cachedValueByKeyOfCachedInitResponse2, cachedValueByKeyOfCachedInitResponse3);
                nVar.a(n.a.CACHE);
                return nVar;
            }
        }
        return null;
    }

    private com.ironsource.mediationsdk.utils.n a(Context context, String str, c cVar) {
        com.ironsource.mediationsdk.utils.n nVar = null;
        if (!IronSourceUtils.isNetworkConnected(context)) {
            return null;
        }
        try {
            String b2 = b(context);
            if (TextUtils.isEmpty(b2)) {
                b2 = com.ironsource.services.a.z(context);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "using custom identifier", 1);
            }
            String str2 = b2;
            IronSourceSegment ironSourceSegment = this.z;
            String stringFromURL = HttpFunctions.getStringFromURL(ServerURL.getCPVProvidersURL(context, p(), str, str2, r(), this.V, ironSourceSegment != null ? ironSourceSegment.getSegmentData() : null, A()), cVar);
            if (stringFromURL == null) {
                IronLog.INTERNAL.warning("serverResponseString is null");
                return null;
            }
            if (IronSourceUtils.isEncryptedResponse()) {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("encrypt");
                String optString = new JSONObject(stringFromURL).optString(com.ironsource.mediationsdk.utils.n.Y1, null);
                if (TextUtils.isEmpty(optString)) {
                    ironLog.warning("encryptedResponse is empty - return null");
                    return null;
                }
                stringFromURL = IronSourceAES.decode(com.ironsource.mediationsdk.utils.f.b().c(), optString);
                if (TextUtils.isEmpty(stringFromURL)) {
                    ironLog.warning("encoded response invalid - return null");
                    S();
                    return null;
                }
            }
            com.ironsource.mediationsdk.utils.n nVar2 = new com.ironsource.mediationsdk.utils.n(context, p(), str, stringFromURL);
            try {
                nVar2.a(n.a.SERVER);
                if (nVar2.m()) {
                    return nVar2;
                }
                IronLog.INTERNAL.warning("response invalid - return null");
                return null;
            } catch (Exception e2) {
                e = e2;
                nVar = nVar2;
                IronLog.INTERNAL.warning("exception = " + e);
                e.printStackTrace();
                return nVar;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    private List<NetworkSettings> a(ArrayList<String> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            String str = arrayList.get(i2);
            if (!TextUtils.isEmpty(str)) {
                arrayList2.add(this.f9812j.i().b(str));
            }
        }
        return arrayList2;
    }

    private void a(int i2, JSONObject jSONObject) {
        com.ironsource.mediationsdk.events.e.i().a(new com.ironsource.eventsmodule.b(i2, jSONObject));
    }

    private void a(IronSource.AD_UNIT ad_unit) {
        String str = ad_unit + " ad unit has already been initialized";
        this.f9807e.log(IronSourceLogger.IronSourceTag.API, str, 3);
        IronSourceUtils.sendAutomationLog(str);
    }

    private void a(IronSource.AD_UNIT ad_unit, boolean z) {
        ConcurrentHashMap concurrentHashMap;
        int i2 = b.f9823a[ad_unit.ordinal()];
        if (i2 == 1) {
            if (!this.C) {
                if (this.V) {
                    if (this.W) {
                        this.W = false;
                        w.a().a(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                        return;
                    }
                    return;
                }
                if (z || K() || this.x.contains(ad_unit)) {
                    y0.a().a(false, (AdInfo) null);
                    return;
                }
                return;
            }
            Iterator<m.d> it = this.e0.values().iterator();
            while (it.hasNext()) {
                String instanceId = it.next().getInstanceId();
                this.p0.a(instanceId).onRewardedVideoAdLoadFailed(instanceId, ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            }
            concurrentHashMap = this.e0;
        } else if (i2 != 2) {
            if (i2 == 3) {
                if (z || I() || this.x.contains(ad_unit)) {
                    this.f9808f.onOfferwallAvailable(false);
                    return;
                }
                return;
            }
            if (i2 != 4) {
                return;
            }
            if (!this.E) {
                if (this.J.booleanValue()) {
                    this.J = Boolean.FALSE;
                    w.a().a(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_INIT_FAILED_AFTER_LOAD, "init() had failed"));
                    this.K = null;
                    this.L = null;
                    return;
                }
                return;
            }
            for (m.b bVar : this.d0.values()) {
                ISDemandOnlyBannerLayout banner = bVar.getBanner();
                if (banner != null) {
                    banner.getListener().a(bVar.getInstanceId(), ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", "Banner"));
                }
            }
            concurrentHashMap = this.d0;
        } else {
            if (!this.D) {
                if (this.Z) {
                    this.Z = false;
                    w.a().a(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                    return;
                }
                return;
            }
            Iterator<m.d> it2 = this.c0.values().iterator();
            while (it2.hasNext()) {
                String instanceId2 = it2.next().getInstanceId();
                this.o0.a(instanceId2).onInterstitialAdLoadFailed(instanceId2, ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", "Interstitial"));
            }
            concurrentHashMap = this.c0;
        }
        concurrentHashMap.clear();
    }

    private synchronized void a(m.d dVar, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        String instanceId = dVar.getInstanceId();
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId=" + instanceId);
        try {
        } catch (Throwable th) {
            IronLog.API.error(th.getMessage());
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(instanceId, new IronSourceError(510, th.getMessage()));
        }
        if (!this.G) {
            ironLog.error("initISDemandOnly() must be called before loadISDemandOnlyInterstitial()");
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(instanceId, new IronSourceError(510, "initISDemandOnly() must be called before loadISDemandOnlyInterstitial()"));
            return;
        }
        if (!this.D) {
            ironLog.error("Interstitial was initialized in mediation mode. Use loadInterstitial instead");
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(instanceId, new IronSourceError(510, "Interstitial was initialized in mediation mode. Use loadInterstitial instead"));
            return;
        }
        n0.d a2 = n0.c().a();
        if (a2 == n0.d.INIT_FAILED) {
            ironLog.error("init() had failed");
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(instanceId, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
            return;
        }
        IronSourceError c2 = dVar.c();
        if (c2 != null) {
            if (c2.getErrorCode() == 1060) {
                b(IronSourceConstants.TROUBLESHOOTING_DO_CALLED_IS_LOAD_WITH_NO_ACTIVITY, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.getCom.ironsource.mediationsdk.p.n java.lang.String()), 1));
            }
            ironLog.error(c2.toString());
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(instanceId, c2);
            return;
        }
        e(dVar.getActivity());
        if (a2 == n0.d.INIT_IN_PROGRESS) {
            if (n0.c().d()) {
                ironLog.error("init() had failed");
                iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(instanceId, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
            } else {
                synchronized (this.c0) {
                    this.c0.put(dVar.getInstanceId(), dVar);
                }
                if (!TextUtils.isEmpty(dVar.getInstanceId())) {
                    a(IronSourceConstants.TROUBLESHOOTING_DO_IAB_IS_LOAD_FAILED_INIT_IN_PROGRESS, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.getCom.ironsource.mediationsdk.p.n java.lang.String()), 1));
                }
            }
            return;
        }
        if (!C()) {
            ironLog.error("No interstitial configurations found");
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(instanceId, ErrorBuilder.buildInitFailedError("the server response does not contain interstitial data", "Interstitial"));
            return;
        }
        synchronized (this.c0) {
            com.ironsource.mediationsdk.demandOnly.k kVar = this.f0;
            if (kVar != null) {
                kVar.a(dVar);
                return;
            }
            this.c0.put(dVar.getInstanceId(), dVar);
            if (!TextUtils.isEmpty(dVar.getCom.ironsource.mediationsdk.p.n java.lang.String())) {
                a(IronSourceConstants.TROUBLESHOOTING_DO_IAB_IS_LOAD_FAILED_INIT_IN_PROGRESS, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.getCom.ironsource.mediationsdk.p.n java.lang.String()), 1));
            }
        }
    }

    private void a(com.ironsource.mediationsdk.model.e eVar, Context context, com.ironsource.mediationsdk.utils.n nVar) {
        com.ironsource.mediationsdk.events.e.i().a(eVar.c(), context);
        com.ironsource.mediationsdk.events.e.i().b(eVar.d(), context);
        com.ironsource.mediationsdk.events.e.i().b(eVar.f());
        com.ironsource.mediationsdk.events.e.i().a(eVar.e());
        com.ironsource.mediationsdk.events.e.i().c(eVar.a());
        com.ironsource.mediationsdk.events.e.i().c(eVar.i(), context);
        com.ironsource.mediationsdk.events.e.i().a(eVar.h(), context);
        com.ironsource.mediationsdk.events.e.i().b(eVar.j(), context);
        com.ironsource.mediationsdk.events.e.i().d(eVar.g(), context);
        com.ironsource.mediationsdk.events.e.i().a(nVar.b().getApplicationConfigurations().i());
        com.ironsource.mediationsdk.events.e.i().a(eVar.k());
        com.ironsource.mediationsdk.events.e.i().d(eVar.b());
    }

    private void a(com.ironsource.mediationsdk.utils.b bVar) {
        com.ironsource.environment.g gVar = com.ironsource.environment.g.f8901a;
        gVar.c(bVar.getShouldUseAppSet());
        gVar.a(bVar.getShouldReuseAdvId());
        gVar.a(bVar.getUserAgentExpirationThresholdInHours());
    }

    private void a(com.ironsource.mediationsdk.utils.n nVar) {
        this.f9809g.setDebugLevel(nVar.b().getApplicationConfigurations().g().b());
        this.f9807e.setLoggerDebugLevel(com.ironsource.mediationsdk.logger.a.f9985c, nVar.b().getApplicationConfigurations().g().a());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.ironsource.mediationsdk.utils.n r9, android.content.Context r10) {
        /*
            r8 = this;
            boolean r0 = r8.K()
            r1 = 0
            if (r0 == 0) goto L18
            com.ironsource.mediationsdk.model.j r0 = r9.b()
            com.ironsource.mediationsdk.model.v r0 = r0.getRewardedVideoConfigurations()
            com.ironsource.mediationsdk.model.e r0 = r0.n()
            boolean r0 = r0.l()
            goto L19
        L18:
            r0 = 0
        L19:
            boolean r2 = r8.B()
            if (r2 == 0) goto L30
            com.ironsource.mediationsdk.model.j r2 = r9.b()
            com.ironsource.mediationsdk.model.m r2 = r2.getInterstitialConfigurations()
            com.ironsource.mediationsdk.model.e r2 = r2.j()
            boolean r2 = r2.l()
            goto L31
        L30:
            r2 = 0
        L31:
            boolean r3 = r8.x()
            if (r3 == 0) goto L48
            com.ironsource.mediationsdk.model.j r3 = r9.b()
            com.ironsource.mediationsdk.model.h r3 = r3.getBannerConfigurations()
            com.ironsource.mediationsdk.model.e r3 = r3.h()
            boolean r3 = r3.l()
            goto L49
        L48:
            r3 = 0
        L49:
            boolean r4 = r8.F()
            if (r4 == 0) goto L60
            com.ironsource.mediationsdk.model.j r4 = r9.b()
            com.ironsource.mediationsdk.model.n r4 = r4.getNativeAdConfigurations()
            com.ironsource.mediationsdk.model.e r4 = r4.getEventsConfigurations()
            boolean r4 = r4.l()
            goto L61
        L60:
            r4 = 0
        L61:
            boolean r5 = r8.I()
            if (r5 == 0) goto L78
            com.ironsource.mediationsdk.model.j r5 = r9.b()
            com.ironsource.mediationsdk.model.p r5 = r5.getOfferwallConfigurations()
            com.ironsource.mediationsdk.model.e r5 = r5.c()
            boolean r5 = r5.l()
            goto L79
        L78:
            r5 = 0
        L79:
            com.ironsource.mediationsdk.model.j r6 = r9.b()
            com.ironsource.mediationsdk.model.c r6 = r6.getApplicationConfigurations()
            com.ironsource.mediationsdk.utils.k r6 = r6.h()
            boolean r7 = r6.i()
            if (r0 == 0) goto L9b
            com.ironsource.mediationsdk.model.j r0 = r9.b()
            com.ironsource.mediationsdk.model.v r0 = r0.getRewardedVideoConfigurations()
            com.ironsource.mediationsdk.model.e r0 = r0.n()
        L97:
            r8.b(r0, r10, r9)
            goto Lb1
        L9b:
            if (r5 == 0) goto Laa
            com.ironsource.mediationsdk.model.j r0 = r9.b()
            com.ironsource.mediationsdk.model.p r0 = r0.getOfferwallConfigurations()
            com.ironsource.mediationsdk.model.e r0 = r0.c()
            goto L97
        Laa:
            com.ironsource.mediationsdk.events.i r0 = com.ironsource.mediationsdk.events.i.i()
            r0.b(r1)
        Lb1:
            if (r2 == 0) goto Lc3
            com.ironsource.mediationsdk.model.j r0 = r9.b()
            com.ironsource.mediationsdk.model.m r0 = r0.getInterstitialConfigurations()
            com.ironsource.mediationsdk.model.e r0 = r0.j()
        Lbf:
            r8.a(r0, r10, r9)
            goto Le8
        Lc3:
            if (r3 == 0) goto Ld2
            com.ironsource.mediationsdk.model.j r0 = r9.b()
            com.ironsource.mediationsdk.model.h r0 = r0.getBannerConfigurations()
            com.ironsource.mediationsdk.model.e r0 = r0.h()
            goto Lbf
        Ld2:
            if (r4 == 0) goto Le1
            com.ironsource.mediationsdk.model.j r0 = r9.b()
            com.ironsource.mediationsdk.model.n r0 = r0.getNativeAdConfigurations()
            com.ironsource.mediationsdk.model.e r0 = r0.getEventsConfigurations()
            goto Lbf
        Le1:
            com.ironsource.mediationsdk.events.e r9 = com.ironsource.mediationsdk.events.e.i()
            r9.b(r1)
        Le8:
            com.ironsource.mediationsdk.events.h r9 = com.ironsource.mediationsdk.events.h.P
            r9.b(r7)
            if (r7 == 0) goto L112
            java.lang.String r0 = r6.j()
            r9.b(r0, r10)
            int[] r0 = r6.l()
            r9.c(r0, r10)
            int[] r0 = r6.k()
            r9.a(r0, r10)
            boolean r10 = r6.g()
            r9.a(r10)
            int r10 = r6.h()
            r9.d(r10)
        L112:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.g0.a(com.ironsource.mediationsdk.utils.n, android.content.Context):void");
    }

    private void a(String str, m.a aVar) {
        if (a(str, 1, 128)) {
            return;
        }
        aVar.a(ErrorBuilder.buildInvalidKeyValueError(IronSourceConstants.EVENTS_DYNAMIC_USER_ID, IronSourceConstants.SUPERSONIC_CONFIG_NAME, "dynamicUserId is invalid, should be between 1-128 chars in length."));
    }

    private void a(JSONObject jSONObject, Object[][] objArr) {
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    jSONObject.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e2) {
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "IronSourceObject addToDictionary: " + Log.getStackTraceString(e2), 3);
            }
        }
    }

    private void a(boolean z, String str) {
        if (z) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(this.C, true, this.b0);
            if (str != null) {
                a(mediationAdditionalData, new Object[][]{new Object[]{"placement", str}});
            }
            b(IronSourceConstants.RV_API_IS_CAPPED_TRUE, mediationAdditionalData);
        }
    }

    private void a(boolean z, boolean z2, int i2, JSONObject jSONObject) {
        StringBuilder sb;
        String str;
        try {
            sb = new StringBuilder();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (!z2) {
            if (!z) {
                sb.append(",");
                str = IronSourceConstants.EVENTS_INIT_CONTEXT_FLOW;
            }
            sb.append(String.format(",cachedUserAgent=%s", Boolean.valueOf(com.ironsource.services.a.x)));
            jSONObject.put(IronSourceConstants.EVENTS_EXT1, sb.toString());
            jSONObject.put("sessionDepth", i2);
            com.ironsource.mediationsdk.events.i.i().a(new com.ironsource.eventsmodule.b(14, jSONObject));
        }
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(ContextProvider.getInstance().getCurrentActiveActivity() != null);
        str = String.format(",Activity=%s", objArr);
        sb.append(str);
        sb.append(String.format(",cachedUserAgent=%s", Boolean.valueOf(com.ironsource.services.a.x)));
        jSONObject.put(IronSourceConstants.EVENTS_EXT1, sb.toString());
        jSONObject.put("sessionDepth", i2);
        com.ironsource.mediationsdk.events.i.i().a(new com.ironsource.eventsmodule.b(14, jSONObject));
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x00fc, code lost:
    
        if (r5 != false) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized void a(boolean r10, boolean r11, com.ironsource.mediationsdk.IronSource.AD_UNIT... r12) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.g0.a(boolean, boolean, com.ironsource.mediationsdk.IronSource$AD_UNIT[]):void");
    }

    private boolean a(m.b bVar) {
        if (n0.c().a() != n0.d.INIT_IN_PROGRESS) {
            return false;
        }
        synchronized (this.d0) {
            this.d0.put(bVar.getInstanceId(), bVar);
        }
        return true;
    }

    private boolean a(String str, int i2, int i3) {
        return str != null && str.length() >= i2 && str.length() <= i3;
    }

    private void a0() {
        if (this.D) {
            Y();
            return;
        }
        boolean h2 = this.f9812j.b().getInterstitialConfigurations().g().h();
        this.Y = h2;
        if (h2) {
            b0();
        } else {
            e0();
        }
    }

    private com.ironsource.mediationsdk.demandOnly.p b(List<NetworkSettings> list) {
        com.ironsource.mediationsdk.model.v rewardedVideoConfigurations = this.f9812j.b().getRewardedVideoConfigurations();
        h.a aVar = new h.a("Mediation");
        if (rewardedVideoConfigurations.d()) {
            aVar.a("isOneFlow", 1);
        }
        return new com.ironsource.mediationsdk.demandOnly.p(list, rewardedVideoConfigurations, com.ironsource.mediationsdk.d.b(), this.p0, p(), q(), new h.b(com.ironsource.mediationsdk.events.i.i(), aVar));
    }

    private void b(int i2, JSONObject jSONObject) {
        com.ironsource.mediationsdk.events.i.i().a(new com.ironsource.eventsmodule.b(i2, jSONObject));
    }

    private void b(IronSource.AD_UNIT ad_unit) {
        int i2 = b.f9823a[ad_unit.ordinal()];
        if (i2 == 1) {
            f0();
            return;
        }
        if (i2 == 2) {
            a0();
        } else if (i2 == 3) {
            this.f9806d.a(p(), q());
        } else {
            if (i2 != 4) {
                return;
            }
            V();
        }
    }

    private void b(com.ironsource.mediationsdk.model.e eVar, Context context, com.ironsource.mediationsdk.utils.n nVar) {
        com.ironsource.mediationsdk.events.i.i().a(eVar.c(), context);
        com.ironsource.mediationsdk.events.i.i().b(eVar.d(), context);
        com.ironsource.mediationsdk.events.i.i().b(eVar.f());
        com.ironsource.mediationsdk.events.i.i().a(eVar.e());
        com.ironsource.mediationsdk.events.i.i().c(eVar.a());
        com.ironsource.mediationsdk.events.i.i().c(eVar.i(), context);
        com.ironsource.mediationsdk.events.i.i().a(eVar.h(), context);
        com.ironsource.mediationsdk.events.i.i().b(eVar.j(), context);
        com.ironsource.mediationsdk.events.i.i().d(eVar.g(), context);
        com.ironsource.mediationsdk.events.i.i().a(nVar.b().getApplicationConfigurations().i());
        com.ironsource.mediationsdk.events.i.i().a(eVar.k());
        com.ironsource.mediationsdk.events.i.i().d(eVar.b());
    }

    private void b(com.ironsource.mediationsdk.utils.n nVar, Context context) {
        a(nVar);
        a(nVar, context);
    }

    private void b(String str, m.a aVar) {
        if (str != null) {
            try {
                if (str.length() > 64) {
                    aVar.a(ErrorBuilder.buildInvalidKeyValueError("segment", IronSourceConstants.SUPERSONIC_CONFIG_NAME, "segment value should not exceed 64 characters."));
                }
            } catch (Exception unused) {
                aVar.a(ErrorBuilder.buildInvalidKeyValueError("segment", IronSourceConstants.SUPERSONIC_CONFIG_NAME, "segment value should not exceed 64 characters."));
            }
        }
    }

    private boolean b(m.b bVar) {
        synchronized (this.d0) {
            if (this.h0 != null) {
                return false;
            }
            this.d0.put(bVar.getInstanceId(), bVar);
            return true;
        }
    }

    private boolean b(com.ironsource.mediationsdk.utils.n nVar) {
        return nVar != null && nVar.l();
    }

    private void b0() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> a2 = a(this.f9812j.h().b());
        if (a2.size() <= 0) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
            a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
            a(IronSourceConstants.TROUBLESHOOTING_IS_INIT_FAILED, mediationAdditionalData);
            a(IronSource.AD_UNIT.INTERSTITIAL, false);
            return;
        }
        com.ironsource.mediationsdk.adunit.manager.f fVar = new com.ironsource.mediationsdk.adunit.manager.f(a2, this.f9812j.b().getInterstitialConfigurations(), IronSourceUtils.getUserIdForNetworks(), h0.b(), this.z, this.f9812j.k());
        this.Q = fVar;
        Boolean bool = this.v;
        if (bool != null) {
            fVar.a(this.u, bool.booleanValue());
        }
        if (this.Z) {
            this.Z = false;
            this.Q.w();
        }
    }

    private com.ironsource.mediationsdk.utils.n c(Context context) {
        com.ironsource.mediationsdk.utils.n nVar = this.f9812j;
        return nVar != null ? nVar : d0.b(context);
    }

    private void c0() {
        this.f9807e.log(IronSourceLogger.IronSourceTag.INTERNAL, "Rewarded Video started in programmatic mode", 0);
        List<NetworkSettings> a2 = a(this.f9812j.h().d());
        if (a2.size() <= 0) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, this.b0);
            a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
            b(IronSourceConstants.TROUBLESHOOTING_RV_INIT_FAILED, mediationAdditionalData);
            a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
            return;
        }
        i0 i0Var = new i0(a2, this.f9812j.b().getRewardedVideoConfigurations(), p(), IronSourceUtils.getUserIdForNetworks(), h0.b().a(), this.z);
        this.N = i0Var;
        Boolean bool = this.v;
        if (bool != null) {
            i0Var.a(this.u, bool.booleanValue());
        }
    }

    private void d(Activity activity, String str) {
        try {
            InterstitialPlacement n2 = n(str);
            if (n2 == null) {
                n2 = l();
            }
            if (n2 == null) {
                this.f9807e.log(IronSourceLogger.IronSourceTag.INTERNAL, "showProgrammaticInterstitial error: empty default placement in response", 3);
                b0.a().a(new IronSourceError(1020, "showProgrammaticInterstitial error: empty default placement in response"), (AdInfo) null);
                return;
            }
            if (activity != null) {
                e(activity);
            } else if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
                this.f9807e.log(IronSourceLogger.IronSourceTag.API, "Activity must be provided in showInterstitial when initializing SDK with context", 3);
                b0.a().a(new IronSourceError(510, "Activity must be provided in showInterstitial when initializing SDK with context"), (AdInfo) null);
                return;
            }
            if (this.Y) {
                this.Q.a(activity, new Placement(n2));
            } else {
                this.O.a(activity, n2.getPlacementName());
            }
        } catch (Exception e2) {
            this.f9807e.logException(IronSourceLogger.IronSourceTag.API, "showProgrammaticInterstitial()", e2);
        }
    }

    private void d0() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> a2 = a(this.f9812j.h().a());
        if (a2.size() > 0) {
            this.f9807e.log(IronSourceLogger.IronSourceTag.INTERNAL, "Banner started in programmatic mode", 0);
            this.P = new r0(a2, new s(p(), IronSourceUtils.getUserIdForNetworks(), this.f9812j.b().getBannerConfigurations()), h0.b().a(), this.z);
            u();
        } else {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
            a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
            a(IronSourceConstants.TROUBLESHOOTING_BN_INIT_FAILED, mediationAdditionalData);
            a(IronSource.AD_UNIT.BANNER, false);
        }
    }

    private void e(Activity activity) {
        ContextProvider.getInstance().updateActivity(activity);
        IronLog.INTERNAL.verbose("activity is updated to: " + activity.hashCode());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void e(android.app.Activity r7, java.lang.String r8) {
        /*
            r6 = this;
            r0 = 3
            r1 = 0
            com.ironsource.mediationsdk.model.Placement r8 = r6.r(r8)     // Catch: java.lang.Exception -> L29
            if (r8 != 0) goto Lf
            com.ironsource.mediationsdk.model.Placement r8 = r6.m()     // Catch: java.lang.Exception -> Ld
            goto Lf
        Ld:
            r2 = move-exception
            goto L2b
        Lf:
            if (r8 != 0) goto L34
            java.lang.String r2 = "showProgrammaticRewardedVideo error: empty default placement in response"
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r3 = r6.f9807e     // Catch: java.lang.Exception -> Ld
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r4 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.INTERNAL     // Catch: java.lang.Exception -> Ld
            r3.log(r4, r2, r0)     // Catch: java.lang.Exception -> Ld
            com.ironsource.mediationsdk.logger.IronSourceError r3 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch: java.lang.Exception -> Ld
            r4 = 1021(0x3fd, float:1.431E-42)
            r3.<init>(r4, r2)     // Catch: java.lang.Exception -> Ld
            com.ironsource.mediationsdk.y0 r2 = com.ironsource.mediationsdk.y0.a()     // Catch: java.lang.Exception -> Ld
            r2.a(r3, r1)     // Catch: java.lang.Exception -> Ld
            return
        L29:
            r2 = move-exception
            r8 = r1
        L2b:
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r3 = r6.f9807e
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r4 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API
            java.lang.String r5 = "showProgrammaticRewardedVideo()"
            r3.logException(r4, r5, r2)
        L34:
            if (r7 == 0) goto L3a
            r6.e(r7)
            goto L5b
        L3a:
            com.ironsource.environment.ContextProvider r2 = com.ironsource.environment.ContextProvider.getInstance()
            android.app.Activity r2 = r2.getCurrentActiveActivity()
            if (r2 != 0) goto L5b
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r7 = r6.f9807e
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r8 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API
            java.lang.String r2 = "Activity must be provided in showRewardedVideo when initializing SDK with context"
            r7.log(r8, r2, r0)
            com.ironsource.mediationsdk.y0 r7 = com.ironsource.mediationsdk.y0.a()
            java.lang.String r8 = "Rewarded Video"
            com.ironsource.mediationsdk.logger.IronSourceError r8 = com.ironsource.mediationsdk.utils.ErrorBuilder.buildInitFailedError(r2, r8)
            r7.a(r8, r1)
            return
        L5b:
            com.ironsource.mediationsdk.adunit.manager.j r2 = r6.R
            if (r2 == 0) goto L6b
            boolean r3 = r6.V
            if (r3 != 0) goto L67
            boolean r3 = r6.X
            if (r3 == 0) goto L6b
        L67:
            r2.a(r7, r8)
            goto L8a
        L6b:
            com.ironsource.mediationsdk.a0 r2 = r6.N
            if (r2 == 0) goto L73
            r2.a(r7, r8)
            goto L8a
        L73:
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r7 = r6.f9807e
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r8 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API
            java.lang.String r2 = "showProgrammaticRewardedVideo - show called before init completed, managers not initiated yet"
            r7.log(r8, r2, r0)
            com.ironsource.mediationsdk.logger.IronSourceError r7 = new com.ironsource.mediationsdk.logger.IronSourceError
            r8 = 1023(0x3ff, float:1.434E-42)
            r7.<init>(r8, r2)
            com.ironsource.mediationsdk.y0 r8 = com.ironsource.mediationsdk.y0.a()
            r8.a(r7, r1)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.g0.e(android.app.Activity, java.lang.String):void");
    }

    private void e(Context context) {
        AtomicBoolean atomicBoolean = this.f9810h;
        if (atomicBoolean == null || !atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        com.ironsource.mediationsdk.events.j.a().a(new com.ironsource.mediationsdk.utils.g(context));
        com.ironsource.mediationsdk.events.e.i().a(context, this.z);
        com.ironsource.mediationsdk.events.i.i().a(context, this.z);
        com.ironsource.mediationsdk.events.h.P.a(context, this.z);
    }

    private void e0() {
        this.f9807e.log(IronSourceLogger.IronSourceTag.INTERNAL, "Adunit: Interstitial is now initiated - programmatic mode", 0);
        List<NetworkSettings> a2 = a(this.f9812j.h().b());
        if (a2.size() <= 0) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
            a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
            a(IronSourceConstants.TROUBLESHOOTING_IS_INIT_FAILED, mediationAdditionalData);
            a(IronSource.AD_UNIT.INTERSTITIAL, false);
            return;
        }
        u0 u0Var = new u0(a2, this.f9812j.b().getInterstitialConfigurations(), p(), IronSourceUtils.getUserIdForNetworks(), this.f9812j.b().getInterstitialConfigurations().b(), h0.b().a(), this.z);
        this.O = u0Var;
        Boolean bool = this.v;
        if (bool != null) {
            u0Var.a(this.u, bool.booleanValue());
        }
        if (this.Z) {
            this.Z = false;
            this.O.i();
        }
    }

    private void f(Context context) {
        this.j0.a(context);
        this.j0.e(IronSourceUtils.getSDKVersion());
        this.j0.g(this.t);
        this.j0.f(ConfigFile.getConfigFile().getPluginType());
        this.j0.a(g.a.a());
        this.j0.b(IronSourceUtils.isGooglePlayInstalled(context));
        this.j0.a(d.a.a());
    }

    private void f0() {
        if (this.C) {
            Z();
            return;
        }
        com.ironsource.mediationsdk.model.v rewardedVideoConfigurations = this.f9812j.b().getRewardedVideoConfigurations();
        this.X = rewardedVideoConfigurations.k().h();
        this.b0 = a(rewardedVideoConfigurations);
        if (this.V || this.X) {
            g0();
        } else {
            c0();
        }
    }

    private void g() {
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        boolean isInitResponseCached = IronSourceUtils.isInitResponseCached(applicationContext);
        long firstSessionTimestamp = IronSourceUtils.getFirstSessionTimestamp(applicationContext);
        if (isInitResponseCached || firstSessionTimestamp != -1) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        IronLog.INTERNAL.verbose("get first session timestamp = " + currentTimeMillis);
        IronSourceUtils.saveFirstSessionTimestamp(applicationContext, currentTimeMillis);
    }

    private void g0() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> a2 = a(this.f9812j.h().d());
        if (a2.size() <= 0) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, this.b0);
            a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
            b(IronSourceConstants.TROUBLESHOOTING_RV_INIT_FAILED, mediationAdditionalData);
            a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
            return;
        }
        com.ironsource.mediationsdk.adunit.manager.j jVar = new com.ironsource.mediationsdk.adunit.manager.j(a2, this.f9812j.b().getRewardedVideoConfigurations(), IronSourceUtils.getUserIdForNetworks(), this.V, h0.b(), this.z, this.f9812j.k());
        this.R = jVar;
        Boolean bool = this.v;
        if (bool != null) {
            jVar.a(this.u, bool.booleanValue());
        }
        if (this.W && this.V) {
            this.W = false;
            this.R.w();
        }
    }

    private InterstitialPlacement l() {
        com.ironsource.mediationsdk.model.m interstitialConfigurations = this.f9812j.b().getInterstitialConfigurations();
        if (interstitialConfigurations != null) {
            return interstitialConfigurations.a();
        }
        return null;
    }

    private com.ironsource.mediationsdk.model.i l(String str) {
        com.ironsource.mediationsdk.model.i a2;
        com.ironsource.mediationsdk.model.h bannerConfigurations = this.f9812j.b().getBannerConfigurations();
        return bannerConfigurations == null ? new com.ironsource.mediationsdk.model.l() : (TextUtils.isEmpty(str) || (a2 = bannerConfigurations.a(str)) == null) ? bannerConfigurations.j() : a2;
    }

    private Placement m() {
        com.ironsource.mediationsdk.model.v rewardedVideoConfigurations = this.f9812j.b().getRewardedVideoConfigurations();
        if (rewardedVideoConfigurations != null) {
            return rewardedVideoConfigurations.a();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ironsource.mediationsdk.utils.m.b m(java.lang.String r5) {
        /*
            r4 = this;
            com.ironsource.mediationsdk.utils.n r0 = r4.f9812j
            if (r0 == 0) goto L47
            com.ironsource.mediationsdk.model.j r0 = r0.b()
            if (r0 == 0) goto L47
            com.ironsource.mediationsdk.utils.n r0 = r4.f9812j
            com.ironsource.mediationsdk.model.j r0 = r0.b()
            com.ironsource.mediationsdk.model.m r0 = r0.getInterstitialConfigurations()
            if (r0 != 0) goto L17
            goto L47
        L17:
            com.ironsource.mediationsdk.model.InterstitialPlacement r5 = r4.n(r5)     // Catch: java.lang.Exception -> L30
            if (r5 != 0) goto L35
            com.ironsource.mediationsdk.model.InterstitialPlacement r5 = r4.l()     // Catch: java.lang.Exception -> L2e
            if (r5 != 0) goto L35
            java.lang.String r0 = "Default placement was not found"
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r1 = r4.f9807e     // Catch: java.lang.Exception -> L2e
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r2 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch: java.lang.Exception -> L2e
            r3 = 3
            r1.log(r2, r0, r3)     // Catch: java.lang.Exception -> L2e
            goto L35
        L2e:
            r0 = move-exception
            goto L32
        L30:
            r0 = move-exception
            r5 = 0
        L32:
            r0.printStackTrace()
        L35:
            if (r5 != 0) goto L3a
            com.ironsource.mediationsdk.utils.m$b r5 = com.ironsource.mediationsdk.utils.m.b.NOT_CAPPED
            return r5
        L3a:
            com.ironsource.environment.ContextProvider r0 = com.ironsource.environment.ContextProvider.getInstance()
            android.content.Context r0 = r0.getApplicationContext()
            com.ironsource.mediationsdk.utils.m$b r5 = com.ironsource.mediationsdk.utils.m.c(r0, r5)
            return r5
        L47:
            com.ironsource.mediationsdk.utils.m$b r5 = com.ironsource.mediationsdk.utils.m.b.NOT_CAPPED
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.g0.m(java.lang.String):com.ironsource.mediationsdk.utils.m$b");
    }

    private InterstitialPlacement n(String str) {
        com.ironsource.mediationsdk.model.m interstitialConfigurations = this.f9812j.b().getInterstitialConfigurations();
        if (interstitialConfigurations != null) {
            return interstitialConfigurations.a(str);
        }
        return null;
    }

    public static g0 o() {
        return d.f9826a;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ironsource.mediationsdk.utils.m.b q(java.lang.String r5) {
        /*
            r4 = this;
            com.ironsource.mediationsdk.utils.n r0 = r4.f9812j
            if (r0 == 0) goto L47
            com.ironsource.mediationsdk.model.j r0 = r0.b()
            if (r0 == 0) goto L47
            com.ironsource.mediationsdk.utils.n r0 = r4.f9812j
            com.ironsource.mediationsdk.model.j r0 = r0.b()
            com.ironsource.mediationsdk.model.v r0 = r0.getRewardedVideoConfigurations()
            if (r0 != 0) goto L17
            goto L47
        L17:
            com.ironsource.mediationsdk.model.Placement r5 = r4.r(r5)     // Catch: java.lang.Exception -> L30
            if (r5 != 0) goto L35
            com.ironsource.mediationsdk.model.Placement r5 = r4.m()     // Catch: java.lang.Exception -> L2e
            if (r5 != 0) goto L35
            java.lang.String r0 = "Default placement was not found"
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r1 = r4.f9807e     // Catch: java.lang.Exception -> L2e
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r2 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch: java.lang.Exception -> L2e
            r3 = 3
            r1.log(r2, r0, r3)     // Catch: java.lang.Exception -> L2e
            goto L35
        L2e:
            r0 = move-exception
            goto L32
        L30:
            r0 = move-exception
            r5 = 0
        L32:
            r0.printStackTrace()
        L35:
            if (r5 != 0) goto L3a
            com.ironsource.mediationsdk.utils.m$b r5 = com.ironsource.mediationsdk.utils.m.b.NOT_CAPPED
            return r5
        L3a:
            com.ironsource.environment.ContextProvider r0 = com.ironsource.environment.ContextProvider.getInstance()
            android.content.Context r0 = r0.getApplicationContext()
            com.ironsource.mediationsdk.utils.m$b r5 = com.ironsource.mediationsdk.utils.m.c(r0, r5)
            return r5
        L47:
            com.ironsource.mediationsdk.utils.m$b r5 = com.ironsource.mediationsdk.utils.m.b.NOT_CAPPED
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.g0.q(java.lang.String):com.ironsource.mediationsdk.utils.m$b");
    }

    private Placement r(String str) {
        com.ironsource.mediationsdk.model.v rewardedVideoConfigurations = this.f9812j.b().getRewardedVideoConfigurations();
        if (rewardedVideoConfigurations != null) {
            return rewardedVideoConfigurations.a(str);
        }
        return null;
    }

    private void u() {
        if (this.J.booleanValue()) {
            IronLog.INTERNAL.verbose("load banner after init");
            this.J = Boolean.FALSE;
            a(this.K, this.L);
            this.K = null;
            this.L = null;
        }
    }

    private void v() {
        this.f9807e = IronSourceLoggerManager.getLogger(0);
        com.ironsource.mediationsdk.logger.c cVar = new com.ironsource.mediationsdk.logger.c(null, 1);
        this.f9809g = cVar;
        this.f9807e.addLogger(cVar);
        this.f9808f = new com.ironsource.mediationsdk.sdk.h();
        q0 q0Var = new q0();
        this.f9806d = q0Var;
        q0Var.setInternalOfferwallListener(this.f9808f);
    }

    private boolean w() {
        try {
            Class<?> cls = Class.forName("com.ironsource.adqualitysdk.sdk.IronSourceAdQuality");
            IronLog.INTERNAL.verbose("AdQuality SDK exist: " + cls.getName());
            return true;
        } catch (Throwable unused) {
            IronLog.INTERNAL.verbose("No AdQuality SDK found");
            return false;
        }
    }

    private boolean w(String str) {
        if (str == null) {
            return false;
        }
        return str.matches("^[a-zA-Z0-9]*$");
    }

    private m.a x(String str) {
        IronSourceError ironSourceError;
        String str2;
        m.a aVar = new m.a();
        if (str != null) {
            if (a(str, 5, 10)) {
                str2 = w(str) ? "length should be between 5-10 characters" : "should contain only english characters and numbers";
                return aVar;
            }
            ironSourceError = ErrorBuilder.buildInvalidCredentialsError("appKey", str, str2);
        } else {
            ironSourceError = new IronSourceError(IronSourceError.ERROR_CODE_INVALID_KEY_VALUE, "Init Fail - appKey is missing");
        }
        aVar.a(ironSourceError);
        return aVar;
    }

    private boolean x() {
        com.ironsource.mediationsdk.utils.n nVar = this.f9812j;
        return (nVar == null || nVar.b() == null || this.f9812j.b().getBannerConfigurations() == null) ? false : true;
    }

    private boolean y() {
        return x() && z();
    }

    private boolean z() {
        com.ironsource.mediationsdk.utils.n nVar = this.f9812j;
        return (nVar == null || nVar.h() == null || this.f9812j.h().a() == null || this.f9812j.h().a().size() <= 0) ? false : true;
    }

    boolean A() {
        return this.C || this.D || this.E;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x002a, code lost:
    
        if (r3.h() != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean D() {
        /*
            r9 = this;
            java.lang.String r0 = "isInterstitialReady():"
            r1 = 1
            r2 = 0
            boolean r3 = r9.D     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L13
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r3 = r9.f9807e     // Catch: java.lang.Throwable -> L60
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r4 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch: java.lang.Throwable -> L60
            java.lang.String r5 = "Interstitial was initialized in demand only mode. Use isISDemandOnlyInterstitialReady instead"
            r6 = 3
            r3.log(r4, r5, r6)     // Catch: java.lang.Throwable -> L60
            return r2
        L13:
            boolean r3 = r9.Y     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L22
            com.ironsource.mediationsdk.adunit.manager.f r3 = r9.Q     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L2e
            boolean r3 = r3.q()     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L2e
            goto L2c
        L22:
            com.ironsource.mediationsdk.u0 r3 = r9.O     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L2e
            boolean r3 = r3.h()     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L2e
        L2c:
            r3 = 1
            goto L2f
        L2e:
            r3 = 0
        L2f:
            org.json.JSONObject r4 = com.ironsource.mediationsdk.utils.IronSourceUtils.getMediationAdditionalData(r2, r1, r1)     // Catch: java.lang.Throwable -> L5b
            com.ironsource.eventsmodule.b r5 = new com.ironsource.eventsmodule.b     // Catch: java.lang.Throwable -> L5b
            if (r3 == 0) goto L3a
            r6 = 2101(0x835, float:2.944E-42)
            goto L3c
        L3a:
            r6 = 2102(0x836, float:2.946E-42)
        L3c:
            r5.<init>(r6, r4)     // Catch: java.lang.Throwable -> L5b
            com.ironsource.mediationsdk.events.e r4 = com.ironsource.mediationsdk.events.e.i()     // Catch: java.lang.Throwable -> L5b
            r4.a(r5)     // Catch: java.lang.Throwable -> L5b
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r4 = r9.f9807e     // Catch: java.lang.Throwable -> L5b
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r5 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch: java.lang.Throwable -> L5b
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5b
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L5b
            r6.append(r3)     // Catch: java.lang.Throwable -> L5b
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L5b
            r4.log(r5, r6, r1)     // Catch: java.lang.Throwable -> L5b
            r2 = r3
            goto L7c
        L5b:
            r4 = move-exception
            r8 = r4
            r4 = r3
            r3 = r8
            goto L62
        L60:
            r3 = move-exception
            r4 = 0
        L62:
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r5 = r9.f9807e
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r6 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r0)
            r7.append(r4)
            java.lang.String r0 = r7.toString()
            r5.log(r6, r0, r1)
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r0 = r9.f9807e
            java.lang.String r1 = "isInterstitialReady()"
            r0.logException(r6, r1, r3)
        L7c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.g0.D():boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x002f, code lost:
    
        if (r3.q() != false) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean J() {
        /*
            r9 = this;
            java.lang.String r0 = "isRewardedVideoAvailable():"
            r1 = 1
            r2 = 0
            boolean r3 = r9.C     // Catch: java.lang.Throwable -> L7b
            if (r3 == 0) goto L13
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r3 = r9.f9807e     // Catch: java.lang.Throwable -> L7b
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r4 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch: java.lang.Throwable -> L7b
            java.lang.String r5 = "Rewarded Video was initialized in demand only mode. Use isISDemandOnlyRewardedVideoAvailable instead"
            r6 = 3
            r3.log(r4, r5, r6)     // Catch: java.lang.Throwable -> L7b
            return r2
        L13:
            boolean r3 = r9.V     // Catch: java.lang.Throwable -> L7b
            if (r3 != 0) goto L27
            boolean r3 = r9.X     // Catch: java.lang.Throwable -> L7b
            if (r3 == 0) goto L1c
            goto L27
        L1c:
            com.ironsource.mediationsdk.a0 r3 = r9.N     // Catch: java.lang.Throwable -> L7b
            if (r3 == 0) goto L33
            boolean r3 = r3.d()     // Catch: java.lang.Throwable -> L7b
            if (r3 == 0) goto L33
            goto L31
        L27:
            com.ironsource.mediationsdk.adunit.manager.j r3 = r9.R     // Catch: java.lang.Throwable -> L7b
            if (r3 == 0) goto L33
            boolean r3 = r3.q()     // Catch: java.lang.Throwable -> L7b
            if (r3 == 0) goto L33
        L31:
            r3 = 1
            goto L34
        L33:
            r3 = 0
        L34:
            org.json.JSONObject r4 = com.ironsource.mediationsdk.utils.IronSourceUtils.getMediationAdditionalData(r2)     // Catch: java.lang.Throwable -> L76
            java.lang.Object[][] r5 = new java.lang.Object[r1][]     // Catch: java.lang.Throwable -> L76
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L76
            java.lang.String r7 = "programmatic"
            r6[r2] = r7     // Catch: java.lang.Throwable -> L76
            int r7 = r9.b0     // Catch: java.lang.Throwable -> L76
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L76
            r6[r1] = r7     // Catch: java.lang.Throwable -> L76
            r5[r2] = r6     // Catch: java.lang.Throwable -> L76
            r9.a(r4, r5)     // Catch: java.lang.Throwable -> L76
            com.ironsource.eventsmodule.b r5 = new com.ironsource.eventsmodule.b     // Catch: java.lang.Throwable -> L76
            if (r3 == 0) goto L55
            r6 = 1101(0x44d, float:1.543E-42)
            goto L57
        L55:
            r6 = 1102(0x44e, float:1.544E-42)
        L57:
            r5.<init>(r6, r4)     // Catch: java.lang.Throwable -> L76
            com.ironsource.mediationsdk.events.i r4 = com.ironsource.mediationsdk.events.i.i()     // Catch: java.lang.Throwable -> L76
            r4.a(r5)     // Catch: java.lang.Throwable -> L76
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r4 = r9.f9807e     // Catch: java.lang.Throwable -> L76
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r5 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch: java.lang.Throwable -> L76
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L76
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L76
            r6.append(r3)     // Catch: java.lang.Throwable -> L76
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L76
            r4.log(r5, r6, r1)     // Catch: java.lang.Throwable -> L76
            r2 = r3
            goto L97
        L76:
            r4 = move-exception
            r8 = r4
            r4 = r3
            r3 = r8
            goto L7d
        L7b:
            r3 = move-exception
            r4 = 0
        L7d:
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r5 = r9.f9807e
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r6 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r0)
            r7.append(r4)
            java.lang.String r0 = r7.toString()
            r5.log(r6, r0, r1)
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r0 = r9.f9807e
            java.lang.String r1 = "isRewardedVideoAvailable()"
            r0.logException(r6, r1, r3)
        L97:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.g0.J():boolean");
    }

    public void N() {
        IronSourceLoggerManager ironSourceLoggerManager = this.f9807e;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "loadInterstitial()", 1);
        try {
            if (this.D) {
                this.f9807e.log(ironSourceTag, "Interstitial was initialized in demand only mode. Use loadISDemandOnlyInterstitial instead", 3);
                w.a().a(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("Interstitial was initialized in demand only mode. Use loadISDemandOnlyInterstitial instead", "Interstitial"));
                return;
            }
            if (!this.G) {
                this.f9807e.log(ironSourceTag, "init() must be called before loadInterstitial()", 3);
                w.a().a(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() must be called before loadInterstitial()", "Interstitial"));
                return;
            }
            n0.d a2 = n0.c().a();
            if (a2 == n0.d.INIT_FAILED) {
                this.f9807e.log(ironSourceTag, "init() had failed", 3);
                w.a().a(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                return;
            }
            if (a2 == n0.d.INIT_IN_PROGRESS) {
                if (!n0.c().d()) {
                    this.Z = true;
                    return;
                } else {
                    this.f9807e.log(ironSourceTag, "init() had failed", 3);
                    w.a().a(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                    return;
                }
            }
            if (!C()) {
                this.f9807e.log(ironSourceTag, "No interstitial configurations found", 3);
                w.a().a(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("the server response does not contain interstitial data", "Interstitial"));
                return;
            }
            if (this.Y) {
                com.ironsource.mediationsdk.adunit.manager.f fVar = this.Q;
                if (fVar != null) {
                    fVar.w();
                    return;
                }
            } else {
                u0 u0Var = this.O;
                if (u0Var != null) {
                    u0Var.i();
                    return;
                }
            }
            this.Z = true;
        } catch (Throwable th) {
            this.f9807e.logException(IronSourceLogger.IronSourceTag.API, "loadInterstitial()", th);
            w.a().a(IronSource.AD_UNIT.INTERSTITIAL, new IronSourceError(510, th.getMessage()));
        }
    }

    public void O() {
        IronSourceLoggerManager ironSourceLoggerManager = this.f9807e;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "loadRewardedVideo()", 1);
        try {
            if (this.C) {
                this.f9807e.log(ironSourceTag, "Rewarded Video was initialized in demand only mode. Use loadISDemandOnlyRewardedVideo instead", 3);
                w.a().a(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("Rewarded Video was initialized in demand only mode. Use loadISDemandOnlyRewardedVideo instead", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            if (!this.V && !this.l0) {
                this.f9807e.log(ironSourceTag, "Rewarded Video is not initiated with manual load", 3);
                return;
            }
            if (!this.F) {
                this.f9807e.log(ironSourceTag, "init() must be called before loadRewardedVideo()", 3);
                w.a().a(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() must be called before loadRewardedVideo()", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            n0.d a2 = n0.c().a();
            if (a2 == n0.d.INIT_FAILED) {
                this.f9807e.log(ironSourceTag, "init() had failed", 3);
                w.a().a(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            if (a2 == n0.d.INIT_IN_PROGRESS) {
                if (!n0.c().d()) {
                    this.W = true;
                    return;
                } else {
                    this.f9807e.log(ironSourceTag, "init() had failed", 3);
                    w.a().a(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                    return;
                }
            }
            if (!L()) {
                this.f9807e.log(ironSourceTag, "No rewarded video configurations found", 3);
                w.a().a(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("the server response does not contain rewarded video data", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            com.ironsource.mediationsdk.adunit.manager.j jVar = this.R;
            if (jVar == null) {
                this.W = true;
            } else {
                jVar.w();
            }
        } catch (Throwable th) {
            this.f9807e.logException(IronSourceLogger.IronSourceTag.API, "loadRewardedVideo()", th);
            w.a().a(IronSource.AD_UNIT.REWARDED_VIDEO, new IronSourceError(510, th.getMessage()));
        }
    }

    public void P() {
        com.ironsource.mediationsdk.adunit.manager.f fVar = this.Q;
        if (fVar != null) {
            fVar.a((com.ironsource.mediationsdk.testSuite.d) null);
        }
        com.ironsource.mediationsdk.adunit.manager.j jVar = this.R;
        if (jVar != null) {
            jVar.a((com.ironsource.mediationsdk.testSuite.d) null);
        }
        com.ironsource.mediationsdk.adunit.manager.b bVar = this.S;
        if (bVar != null) {
            bVar.a((com.ironsource.mediationsdk.testSuite.d) null);
        }
        this.l0 = false;
    }

    public void Q() {
        IronLog.API.info("removing all impression data listeners");
        h0.b().d();
        a0 a0Var = this.N;
        if (a0Var != null) {
            a0Var.c();
        }
        u0 u0Var = this.O;
        if (u0Var != null) {
            u0Var.c();
        }
        r0 r0Var = this.P;
        if (r0Var != null) {
            r0Var.c();
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.c.a
    public ISDemandOnlyBannerLayout a(Activity activity, ISBannerSize iSBannerSize) {
        IronSourceLoggerManager ironSourceLoggerManager = this.f9807e;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "createBannerForDemandOnly()", 1);
        if (activity == null) {
            this.f9807e.log(ironSourceTag, "createBannerForDemandOnly() : Activity cannot be null", 3);
            return null;
        }
        ContextProvider.getInstance().updateActivity(activity);
        return new ISDemandOnlyBannerLayout(activity, iSBannerSize);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.c
    public String a(Context context) {
        String str;
        b(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_CALLED, (JSONObject) null);
        if (context == null) {
            IronLog.API.error("bidding data cannot be retrieved, context required");
            return null;
        }
        n0.d a2 = n0.c().a();
        n0.d dVar = n0.d.NOT_INIT;
        if (a2 == dVar) {
            IronLog.API.error("bidding data cannot be retrieved, SDK not initialized");
            b(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_RETURNED_NULL, (JSONObject) null);
            return null;
        }
        if (a2 == n0.d.INIT_FAILED) {
            IronLog.API.error("bidding data cannot be retrieved, SDK failed to initialize");
            b(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_RETURNED_NULL, (JSONObject) null);
            return null;
        }
        try {
            com.ironsource.mediationsdk.utils.n c2 = c(context);
            if (a2 == dVar) {
                f(context);
            }
            if (a2 != n0.d.INITIATED) {
                n0.c().a(c2);
                if (c2 != null) {
                    n0.c().a(context, c2);
                }
            }
            com.ironsource.mediationsdk.utils.q b2 = com.ironsource.mediationsdk.utils.n.b(c2);
            JSONObject a3 = this.k0.a(context, b2);
            g.c().a(a3, true);
            str = b2.e() ? IronSourceAES.compressAndEncrypt(a3.toString()) : IronSourceAES.encrypt(a3.toString());
        } catch (Throwable th) {
            b(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_ENRICH_TOKEN_ERROR, (JSONObject) null);
            IronLog.API.error("got error during token creation: " + th.getMessage());
            str = null;
        }
        if (str == null) {
            b(IronSourceConstants.TROUBLESHOOTING_DO_GET_BIDDING_DATA_RETURNED_NULL, (JSONObject) null);
        }
        return str;
    }

    String a(String str, m.b bVar) {
        if (bVar == null) {
            return null;
        }
        int i2 = b.f9825c[bVar.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            return null;
        }
        return "placement " + str + " is capped";
    }

    @Override // com.ironsource.mediationsdk.utils.j
    public void a() {
        if (this.J.booleanValue()) {
            this.J = Boolean.FALSE;
            w.a().a(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_LOAD_WHILE_LONG_INITIATION, "init() had failed"));
            this.K = null;
            this.L = null;
        }
        if (this.Z) {
            this.Z = false;
            w.a().a(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
        }
        if (this.W) {
            this.W = false;
            w.a().a(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
        }
        synchronized (this.c0) {
            Iterator<m.d> it = this.c0.values().iterator();
            while (it.hasNext()) {
                String instanceId = it.next().getInstanceId();
                this.o0.a(instanceId).onInterstitialAdLoadFailed(instanceId, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
            }
            this.c0.clear();
        }
        synchronized (this.e0) {
            Iterator<m.d> it2 = this.e0.values().iterator();
            while (it2.hasNext()) {
                String instanceId2 = it2.next().getInstanceId();
                this.p0.a(instanceId2).onRewardedVideoAdLoadFailed(instanceId2, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            }
            this.e0.clear();
        }
        synchronized (this.d0) {
            for (m.b bVar : this.d0.values()) {
                ISDemandOnlyBannerLayout banner = bVar.getBanner();
                if (banner != null) {
                    banner.getListener().a(bVar.getInstanceId(), ErrorBuilder.buildInitFailedError("init() had failed", "Banner"));
                }
            }
            this.d0.clear();
        }
    }

    public void a(long j2) {
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(A());
        try {
            mediationAdditionalData.put(IronSourceConstants.EVENTS_DURATION, j2);
            mediationAdditionalData.put("sessionDepth", this.B);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        com.ironsource.mediationsdk.events.i.i().a(new com.ironsource.eventsmodule.b(IronSourceConstants.INIT_COMPLETE, mediationAdditionalData));
    }

    public void a(Activity activity) {
        try {
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, "onPause()", 1);
            ContextProvider.getInstance().onPause(activity);
        } catch (Throwable th) {
            this.f9807e.logException(IronSourceLogger.IronSourceTag.API, "onPause()", th);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.c.a
    public synchronized void a(Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str) {
        m.b a2 = new m.c().b(str).a(activity).a(iSDemandOnlyBannerLayout).a(IronSource.AD_UNIT.BANNER).a();
        IronSourceError c2 = a2.c();
        if (c2 != null) {
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, c2.getErrorMessage(), 3);
            if (iSDemandOnlyBannerLayout != null) {
                iSDemandOnlyBannerLayout.getListener().a(str, c2);
            }
            return;
        }
        IronSourceError a3 = a(n0.c().a());
        if (a3 != null) {
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, a3.getErrorMessage(), 3);
            iSDemandOnlyBannerLayout.getListener().a(str, a3);
            return;
        }
        ContextProvider.getInstance().updateActivity(activity);
        if (a(a2)) {
            return;
        }
        if (!y()) {
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
            iSDemandOnlyBannerLayout.getListener().a(str, ErrorBuilder.buildInitFailedError("the server response does not contain banner data", "Banner"));
        } else {
            if (b(a2)) {
                return;
            }
            this.h0.a(iSDemandOnlyBannerLayout, str);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.c.a
    public synchronized void a(Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str, String str2) {
        m.b a2 = new m.c().b(str).a(activity).a(true).a(str2).a(iSDemandOnlyBannerLayout).a(IronSource.AD_UNIT.BANNER).a();
        IronSourceError c2 = a2.c();
        if (c2 != null) {
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, c2.getErrorMessage(), 3);
            if (iSDemandOnlyBannerLayout != null) {
                iSDemandOnlyBannerLayout.getListener().a(str, c2);
            }
            return;
        }
        IronSourceError a3 = a(n0.c().a());
        if (a3 != null) {
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, a3.getErrorMessage(), 3);
            iSDemandOnlyBannerLayout.getListener().a(str, a3);
            return;
        }
        ContextProvider.getInstance().updateActivity(activity);
        if (a(a2)) {
            return;
        }
        if (!y()) {
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
            iSDemandOnlyBannerLayout.getListener().a(str, ErrorBuilder.buildInitFailedError("the server response does not contain banner data", "Banner"));
        } else {
            if (b(a2)) {
                return;
            }
            this.h0.a(iSDemandOnlyBannerLayout, str, str2);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.c.b
    public synchronized void a(Activity activity, String str) {
        a(new m.c().b(str).a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).a(IronSource.AD_UNIT.INTERSTITIAL).b(), this.o0.a(str));
    }

    @Override // com.ironsource.mediationsdk.demandOnly.c.InterfaceC0228c
    public synchronized void a(Activity activity, String str, String str2) {
        a(new m.c().b(str).a(str2).a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).a(true).a(IronSource.AD_UNIT.REWARDED_VIDEO).b(), this.p0.a(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00af A[Catch: all -> 0x01d8, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x000e, B:9:0x0015, B:11:0x0019, B:13:0x0021, B:14:0x0023, B:16:0x0027, B:19:0x0031, B:22:0x0035, B:24:0x0039, B:26:0x004d, B:27:0x004f, B:29:0x0057, B:30:0x0059, B:32:0x0061, B:33:0x0063, B:35:0x006b, B:37:0x006d, B:40:0x008a, B:42:0x00af, B:43:0x00b1, B:45:0x00b9, B:46:0x00c8, B:48:0x0118, B:50:0x0129, B:51:0x0131, B:53:0x013b, B:54:0x0144, B:57:0x0157, B:59:0x017b, B:61:0x0181, B:63:0x0185, B:65:0x0187, B:71:0x0191, B:72:0x019b, B:75:0x0070, B:77:0x0078, B:79:0x0082, B:81:0x01b7, B:84:0x01c8, B:85:0x01cc), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b9 A[Catch: all -> 0x01d8, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x000e, B:9:0x0015, B:11:0x0019, B:13:0x0021, B:14:0x0023, B:16:0x0027, B:19:0x0031, B:22:0x0035, B:24:0x0039, B:26:0x004d, B:27:0x004f, B:29:0x0057, B:30:0x0059, B:32:0x0061, B:33:0x0063, B:35:0x006b, B:37:0x006d, B:40:0x008a, B:42:0x00af, B:43:0x00b1, B:45:0x00b9, B:46:0x00c8, B:48:0x0118, B:50:0x0129, B:51:0x0131, B:53:0x013b, B:54:0x0144, B:57:0x0157, B:59:0x017b, B:61:0x0181, B:63:0x0185, B:65:0x0187, B:71:0x0191, B:72:0x019b, B:75:0x0070, B:77:0x0078, B:79:0x0082, B:81:0x01b7, B:84:0x01c8, B:85:0x01cc), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0118 A[Catch: all -> 0x01d8, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x000e, B:9:0x0015, B:11:0x0019, B:13:0x0021, B:14:0x0023, B:16:0x0027, B:19:0x0031, B:22:0x0035, B:24:0x0039, B:26:0x004d, B:27:0x004f, B:29:0x0057, B:30:0x0059, B:32:0x0061, B:33:0x0063, B:35:0x006b, B:37:0x006d, B:40:0x008a, B:42:0x00af, B:43:0x00b1, B:45:0x00b9, B:46:0x00c8, B:48:0x0118, B:50:0x0129, B:51:0x0131, B:53:0x013b, B:54:0x0144, B:57:0x0157, B:59:0x017b, B:61:0x0181, B:63:0x0185, B:65:0x0187, B:71:0x0191, B:72:0x019b, B:75:0x0070, B:77:0x0078, B:79:0x0082, B:81:0x01b7, B:84:0x01c8, B:85:0x01cc), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0157 A[Catch: all -> 0x01d8, TRY_ENTER, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x000e, B:9:0x0015, B:11:0x0019, B:13:0x0021, B:14:0x0023, B:16:0x0027, B:19:0x0031, B:22:0x0035, B:24:0x0039, B:26:0x004d, B:27:0x004f, B:29:0x0057, B:30:0x0059, B:32:0x0061, B:33:0x0063, B:35:0x006b, B:37:0x006d, B:40:0x008a, B:42:0x00af, B:43:0x00b1, B:45:0x00b9, B:46:0x00c8, B:48:0x0118, B:50:0x0129, B:51:0x0131, B:53:0x013b, B:54:0x0144, B:57:0x0157, B:59:0x017b, B:61:0x0181, B:63:0x0185, B:65:0x0187, B:71:0x0191, B:72:0x019b, B:75:0x0070, B:77:0x0078, B:79:0x0082, B:81:0x01b7, B:84:0x01c8, B:85:0x01cc), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void a(android.content.Context r8, java.lang.String r9, boolean r10, com.ironsource.mediationsdk.sdk.InitializationListener r11, com.ironsource.mediationsdk.IronSource.AD_UNIT... r12) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.g0.a(android.content.Context, java.lang.String, boolean, com.ironsource.mediationsdk.sdk.InitializationListener, com.ironsource.mediationsdk.IronSource$AD_UNIT[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00bf A[Catch: all -> 0x00f1, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x000e, B:10:0x0012, B:12:0x001c, B:14:0x0087, B:15:0x0036, B:17:0x003e, B:19:0x0042, B:20:0x0046, B:22:0x004e, B:23:0x0051, B:25:0x0059, B:27:0x005d, B:28:0x0061, B:30:0x0069, B:31:0x006c, B:33:0x0074, B:35:0x0078, B:37:0x007c, B:39:0x0084, B:45:0x00bf, B:47:0x00c3, B:48:0x00c9, B:49:0x00d4, B:51:0x00da, B:56:0x008a, B:58:0x008e, B:59:0x009b, B:61:0x009f, B:62:0x00ac, B:64:0x00b0, B:65:0x00b6, B:66:0x00a5, B:67:0x0094), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00da A[Catch: all -> 0x00f1, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x000e, B:10:0x0012, B:12:0x001c, B:14:0x0087, B:15:0x0036, B:17:0x003e, B:19:0x0042, B:20:0x0046, B:22:0x004e, B:23:0x0051, B:25:0x0059, B:27:0x005d, B:28:0x0061, B:30:0x0069, B:31:0x006c, B:33:0x0074, B:35:0x0078, B:37:0x007c, B:39:0x0084, B:45:0x00bf, B:47:0x00c3, B:48:0x00c9, B:49:0x00d4, B:51:0x00da, B:56:0x008a, B:58:0x008e, B:59:0x009b, B:61:0x009f, B:62:0x00ac, B:64:0x00b0, B:65:0x00b6, B:66:0x00a5, B:67:0x0094), top: B:2:0x0001 }] */
    @Override // com.ironsource.mediationsdk.demandOnly.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void a(android.content.Context r9, java.lang.String r10, com.ironsource.mediationsdk.IronSource.AD_UNIT... r11) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.g0.a(android.content.Context, java.lang.String, com.ironsource.mediationsdk.IronSource$AD_UNIT[]):void");
    }

    @Override // com.ironsource.mediationsdk.sdk.g
    public void a(Context context, boolean z) {
        this.u = context;
        this.v = Boolean.valueOf(z);
        if (this.Y) {
            com.ironsource.mediationsdk.adunit.manager.f fVar = this.Q;
            if (fVar != null) {
                fVar.a(context, z);
            }
        } else {
            u0 u0Var = this.O;
            if (u0Var != null) {
                u0Var.a(context, z);
            }
        }
        if (this.X) {
            com.ironsource.mediationsdk.adunit.manager.j jVar = this.R;
            if (jVar != null) {
                jVar.a(context, z);
                return;
            }
            return;
        }
        a0 a0Var = this.N;
        if (a0Var != null) {
            a0Var.a(context, z);
        }
    }

    synchronized void a(AbstractAdapter abstractAdapter) {
        this.f9805c = abstractAdapter;
    }

    public void a(IronSource.AD_UNIT ad_unit, WaterfallConfiguration waterfallConfiguration) {
        if (ad_unit == null) {
            IronLog.API.error("AdUnit should not be null.");
            return;
        }
        IronLog ironLog = IronLog.API;
        Object[] objArr = new Object[2];
        objArr[0] = ad_unit.name();
        objArr[1] = waterfallConfiguration == null ? "NULL" : waterfallConfiguration.toString();
        ironLog.info(String.format("(%s, %s)", objArr));
        com.ironsource.eventsmodule.b bVar = new com.ironsource.eventsmodule.b(53, IronSourceUtils.getMediationAdditionalData(false));
        bVar.a(IronSourceConstants.EVENTS_EXT1, waterfallConfiguration == null ? "" : waterfallConfiguration.toJsonString());
        com.ironsource.mediationsdk.events.i.i().a(bVar, ad_unit);
        this.j0.a(ad_unit, waterfallConfiguration);
    }

    public void a(IronSource.AD_UNIT ad_unit, com.ironsource.mediationsdk.testSuite.d dVar) {
        com.ironsource.mediationsdk.adunit.manager.b bVar;
        com.ironsource.mediationsdk.adunit.manager.j jVar;
        com.ironsource.mediationsdk.adunit.manager.f fVar;
        if (this.l0) {
            if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL && (fVar = this.Q) != null) {
                fVar.a(dVar);
            }
            if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO && (jVar = this.R) != null) {
                jVar.a(dVar);
            }
            if (ad_unit != IronSource.AD_UNIT.BANNER || (bVar = this.S) == null) {
                return;
            }
            bVar.a(dVar);
        }
    }

    public void a(IronSourceBannerLayout ironSourceBannerLayout) {
        com.ironsource.mediationsdk.adunit.manager.b bVar;
        this.f9807e.log(IronSourceLogger.IronSourceTag.API, "destroyBanner()", 1);
        try {
            if (!this.a0 || (bVar = this.S) == null) {
                r0 r0Var = this.P;
                if (r0Var != null) {
                    r0Var.a(ironSourceBannerLayout);
                }
            } else {
                bVar.a(ironSourceBannerLayout);
            }
        } catch (Throwable th) {
            this.f9807e.logException(IronSourceLogger.IronSourceTag.API, "destroyBanner()", th);
        }
    }

    public void a(IronSourceBannerLayout ironSourceBannerLayout, String str) {
        IronLog.INTERNAL.verbose("placementName = " + str);
        if (this.E) {
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, "Banner was initialized in demand only mode. Use loadISDemandOnlyBanner instead", 3);
            w.a().a(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildInitFailedError("Banner was initialized in demand only mode. Use loadISDemandOnlyBanner instead", "Banner"));
            return;
        }
        if (ironSourceBannerLayout == null || ironSourceBannerLayout.isDestroyed()) {
            String concat = "loadBanner can't be called - ".concat(ironSourceBannerLayout == null ? "banner layout is null " : "banner layout is destroyed");
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, concat, 3);
            w.a().a(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildLoadFailedError(concat));
            return;
        }
        if (!this.H) {
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, "init() must be called before loadBanner()", 3);
            w.a().a(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildLoadFailedError("init() must be called before loadBanner()"));
            return;
        }
        if (ironSourceBannerLayout.getSize().getDescription().equals(t.f10431f) && (ironSourceBannerLayout.getSize().getWidth() <= 0 || ironSourceBannerLayout.getSize().getHeight() <= 0)) {
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, "loadBanner: Unsupported banner size. Height and width must be bigger than 0", 3);
            w.a().a(IronSource.AD_UNIT.BANNER, ErrorBuilder.unsupportedBannerSize(""));
            return;
        }
        n0.d a2 = n0.c().a();
        if (a2 == n0.d.INIT_FAILED) {
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
            w.a().a(IronSource.AD_UNIT.BANNER, new IronSourceError(600, "Init() had failed"));
            return;
        }
        if (a2 == n0.d.INIT_IN_PROGRESS) {
            if (n0.c().d()) {
                this.f9807e.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
                w.a().a(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, "Init() had failed"));
                return;
            } else {
                this.K = ironSourceBannerLayout;
                this.J = Boolean.TRUE;
                this.L = str;
                return;
            }
        }
        if (!y()) {
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
            w.a().a(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_LOAD_NO_CONFIG, "the server response does not contain banner data"));
            return;
        }
        r0 r0Var = this.P;
        if (r0Var == null && this.S == null) {
            this.K = ironSourceBannerLayout;
            this.J = Boolean.TRUE;
            this.L = str;
        } else if (this.a0) {
            this.S.a(ironSourceBannerLayout, new Placement(l(str)));
        } else {
            r0Var.a(ironSourceBannerLayout, l(str));
        }
    }

    public void a(IronSourceSegment ironSourceSegment) {
        this.z = ironSourceSegment;
        com.ironsource.mediationsdk.adunit.manager.j jVar = this.R;
        if (jVar != null) {
            jVar.a(ironSourceSegment);
        }
        a0 a0Var = this.N;
        if (a0Var != null) {
            a0Var.a(ironSourceSegment);
        }
        com.ironsource.mediationsdk.adunit.manager.f fVar = this.Q;
        if (fVar != null) {
            fVar.a(ironSourceSegment);
        }
        u0 u0Var = this.O;
        if (u0Var != null) {
            u0Var.a(ironSourceSegment);
        }
        r0 r0Var = this.P;
        if (r0Var != null) {
            r0Var.a(ironSourceSegment);
        }
        com.ironsource.mediationsdk.adunit.manager.b bVar = this.S;
        if (bVar != null) {
            bVar.a(ironSourceSegment);
        }
        AdQualityBridge adQualityBridge = this.m0;
        if (adQualityBridge != null) {
            adQualityBridge.setSegment(ironSourceSegment);
        }
        com.ironsource.mediationsdk.events.e.i().a(this.z);
        com.ironsource.mediationsdk.events.i.i().a(this.z);
        com.ironsource.mediationsdk.events.h.P.a(this.z);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.c.b
    public void a(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        this.o0.a((com.ironsource.mediationsdk.demandOnly.w<ISDemandOnlyInterstitialListener>) iSDemandOnlyInterstitialListener);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.c.InterfaceC0228c
    public void a(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        this.p0.a((com.ironsource.mediationsdk.demandOnly.w<ISDemandOnlyRewardedVideoListener>) iSDemandOnlyRewardedVideoListener);
    }

    void a(m.d dVar, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        String instanceId = dVar.getInstanceId();
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId=" + instanceId);
        try {
        } catch (Throwable th) {
            IronLog.API.error(th.getMessage());
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(instanceId, new IronSourceError(510, th.getMessage()));
        }
        if (!this.F) {
            ironLog.error("initISDemandOnly() must be called before loadDemandOnlyRewardedVideo()");
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(instanceId, new IronSourceError(510, "initISDemandOnly() must be called before loadDemandOnlyRewardedVideo()"));
            return;
        }
        if (!this.C) {
            ironLog.error("Rewarded video was initialized in mediation mode");
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(instanceId, new IronSourceError(510, "Rewarded video was initialized in mediation mode"));
            return;
        }
        n0.d a2 = n0.c().a();
        if (a2 == n0.d.INIT_FAILED) {
            ironLog.error("init() had failed");
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(instanceId, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        IronSourceError c2 = dVar.c();
        if (c2 != null) {
            if (c2.getErrorCode() == 1060) {
                b(IronSourceConstants.TROUBLESHOOTING_DO_CALLED_RV_LOAD_WITH_NO_ACTIVITY, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.getCom.ironsource.mediationsdk.p.n java.lang.String()), 1));
            }
            ironLog.error(c2.toString());
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(instanceId, c2);
            return;
        }
        e(dVar.getActivity());
        if (a2 == n0.d.INIT_IN_PROGRESS) {
            if (n0.c().d()) {
                ironLog.error("init() had failed");
                iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(instanceId, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            synchronized (this.e0) {
                this.e0.put(instanceId, dVar);
            }
            if (TextUtils.isEmpty(dVar.getCom.ironsource.mediationsdk.p.n java.lang.String())) {
                return;
            }
            b(IronSourceConstants.TROUBLESHOOTING_DO_IAB_RV_LOAD_FAILED_INIT_IN_PROGRESS, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.getCom.ironsource.mediationsdk.p.n java.lang.String()), 1));
            return;
        }
        if (!L()) {
            ironLog.error("No rewarded video configurations found");
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(instanceId, ErrorBuilder.buildInitFailedError("the server response does not contain rewarded video data", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        synchronized (this.e0) {
            com.ironsource.mediationsdk.demandOnly.p pVar = this.g0;
            if (pVar != null) {
                pVar.a(dVar);
                return;
            }
            this.e0.put(instanceId, dVar);
            if (!TextUtils.isEmpty(dVar.getCom.ironsource.mediationsdk.p.n java.lang.String())) {
                b(IronSourceConstants.TROUBLESHOOTING_DO_IAB_RV_LOAD_FAILED_INIT_IN_PROGRESS, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.getCom.ironsource.mediationsdk.p.n java.lang.String()), 1));
            }
            return;
        }
        IronLog.API.error(th.getMessage());
        iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(instanceId, new IronSourceError(510, th.getMessage()));
    }

    @Override // com.ironsource.mediationsdk.impressionData.c
    public void a(ImpressionDataListener impressionDataListener) {
        if (p.b.a((Object) impressionDataListener, "removeImpressionDataListener - listener is null")) {
            h0.b().b(impressionDataListener);
            a0 a0Var = this.N;
            if (a0Var != null) {
                a0Var.a(impressionDataListener);
            }
            u0 u0Var = this.O;
            if (u0Var != null) {
                u0Var.a(impressionDataListener);
            }
            r0 r0Var = this.P;
            if (r0Var != null) {
                r0Var.a(impressionDataListener);
            }
            IronLog.API.info("remove impression data listener from " + impressionDataListener.getClass().getSimpleName());
        }
    }

    @Override // com.ironsource.mediationsdk.logger.b
    public void a(LogListener logListener) {
        if (logListener == null) {
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, "setLogListener(LogListener:null)", 1);
            return;
        }
        this.f9809g.a(logListener);
        this.f9807e.log(IronSourceLogger.IronSourceTag.API, "setLogListener(LogListener:" + logListener.getClass().getSimpleName() + ")", 1);
    }

    public void a(InterstitialListener interstitialListener) {
        this.f9807e.log(IronSourceLogger.IronSourceTag.API, interstitialListener == null ? "setInterstitialListener(ISListener:null)" : "setInterstitialListener(ISListener)", 1);
        this.f9808f.a(interstitialListener);
        b0.a().a(interstitialListener);
    }

    public void a(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        IronLog ironLog = IronLog.API;
        if (levelPlayInterstitialListener == null) {
            ironLog.info("ISListener is null");
        } else {
            ironLog.info();
        }
        b0.a().a(levelPlayInterstitialListener);
    }

    public void a(LevelPlayRewardedVideoListener levelPlayRewardedVideoListener) {
        IronLog ironLog = IronLog.API;
        if (levelPlayRewardedVideoListener == null) {
            ironLog.info("RVListener is null");
        } else {
            ironLog.info();
        }
        y0.a().a(levelPlayRewardedVideoListener);
    }

    public synchronized void a(LevelPlayRewardedVideoManualListener levelPlayRewardedVideoManualListener) {
        IronLog ironLog;
        String str;
        if (levelPlayRewardedVideoManualListener == null) {
            IronLog.API.info("RVListener is null");
        } else {
            IronLog.API.info();
        }
        if (!this.F) {
            if (levelPlayRewardedVideoManualListener == null) {
                this.V = false;
                ironLog = IronLog.API;
                str = "Disabling rewarded video manual mode";
            } else {
                this.V = true;
                ironLog = IronLog.API;
                str = "Enabling rewarded video manual mode";
            }
            ironLog.info(str);
        }
        y0.a().a(levelPlayRewardedVideoManualListener);
    }

    @Override // com.ironsource.mediationsdk.sdk.j
    public void a(OfferwallListener offerwallListener) {
        this.f9807e.log(IronSourceLogger.IronSourceTag.API, offerwallListener == null ? "setOfferwallListener(OWListener:null)" : "setOfferwallListener(OWListener)", 1);
        this.f9808f.a(offerwallListener);
    }

    public void a(RewardedVideoListener rewardedVideoListener) {
        this.f9807e.log(IronSourceLogger.IronSourceTag.API, rewardedVideoListener == null ? "setRewardedVideoListener(RVListener:null)" : "setRewardedVideoListener(RVListener)", 1);
        this.f9808f.a(rewardedVideoListener);
        y0.a().a(rewardedVideoListener);
    }

    public synchronized void a(RewardedVideoManualListener rewardedVideoManualListener) {
        IronLog ironLog;
        String str;
        if (rewardedVideoManualListener == null) {
            IronLog.API.info("RVListener is null");
        } else {
            IronLog.API.info();
        }
        if (!this.F) {
            if (rewardedVideoManualListener == null) {
                this.V = false;
                ironLog = IronLog.API;
                str = "Disabling rewarded video manual mode";
            } else {
                this.V = true;
                ironLog = IronLog.API;
                str = "Enabling rewarded video manual mode";
            }
            ironLog.info(str);
        }
        this.f9808f.a((RewardedVideoListener) rewardedVideoManualListener);
        y0.a().a(rewardedVideoManualListener);
    }

    void a(SegmentListener segmentListener) {
        com.ironsource.mediationsdk.sdk.h hVar = this.f9808f;
        if (hVar != null) {
            hVar.a(segmentListener);
            n0.c().a(this.f9808f);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.c.InterfaceC0228c
    public synchronized void a(String str) {
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId=" + str);
        ISDemandOnlyRewardedVideoListener a2 = this.p0.a(str);
        try {
        } catch (Exception e2) {
            IronLog.API.error(e2.getMessage());
            if (a2 != null) {
                a2.onRewardedVideoAdShowFailed(str, new IronSourceError(510, e2.getMessage()));
            }
        }
        if (!this.C) {
            ironLog.error("Rewarded video was initialized in mediation mode. Use showRewardedVideo instead");
            a2.onRewardedVideoAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Rewarded video was initialized in mediation mode. Use showRewardedVideo instead"));
            return;
        }
        com.ironsource.mediationsdk.demandOnly.p pVar = this.g0;
        if (pVar != null) {
            pVar.b(str);
        } else {
            ironLog.error("Rewarded video was not initiated");
            a2.onRewardedVideoAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Rewarded video was not initiated"));
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.j
    public void a(String str, String str2) {
    }

    public void a(String str, List<String> list) {
        IronLog ironLog = IronLog.API;
        ironLog.verbose("key = " + str + ", values = " + list.toString());
        String checkMetaDataKeyValidity = MetaDataUtils.checkMetaDataKeyValidity(str);
        String checkMetaDataValueValidity = MetaDataUtils.checkMetaDataValueValidity(list);
        if (checkMetaDataKeyValidity.length() > 0) {
            ironLog.verbose(checkMetaDataKeyValidity);
            return;
        }
        if (checkMetaDataValueValidity.length() > 0) {
            ironLog.verbose(checkMetaDataValueValidity);
            return;
        }
        MetaData formatMetaData = MetaDataUtils.formatMetaData(str, list);
        String metaDataKey = formatMetaData.getMetaDataKey();
        List<String> metaDataValue = formatMetaData.getMetaDataValue();
        if (!MetaDataUtils.isMediationOnlyKey(metaDataKey)) {
            com.ironsource.mediationsdk.d.b().a(metaDataKey, metaDataValue);
        } else if (n0.c().a() == n0.d.INITIATED && MetaDataUtils.isMediationKeysBeforeInit(metaDataKey)) {
            ironLog.error("setMetaData with key = " + metaDataKey + " must to be called before init");
        } else {
            h0.b().a(metaDataKey, metaDataValue);
        }
        try {
            ConcurrentHashMap<String, List<String>> c2 = com.ironsource.mediationsdk.d.b().c();
            c2.putAll(h0.b().c());
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, List<String>> entry : c2.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            this.j0.a(jSONObject);
        } catch (JSONException e2) {
            IronLog.INTERNAL.error("got the following error " + e2.getMessage());
            e2.printStackTrace();
        }
        com.ironsource.mediationsdk.events.i.i().a(new com.ironsource.eventsmodule.b(n0.c().a() == n0.d.INITIATED ? 51 : 50, IronSourceUtils.getJsonForMetaData(str, list, metaDataValue)));
    }

    public void a(String str, JSONObject jSONObject) {
        if (p.b.a((Object) jSONObject, "setAdRevenueData - impressionData is null") && p.b.a((Object) str, "setAdRevenueData - dataSource is null")) {
            this.i0.a(str, jSONObject);
        }
    }

    @Override // com.ironsource.mediationsdk.utils.j
    public void a(List<IronSource.AD_UNIT> list, boolean z, com.ironsource.mediationsdk.model.j jVar) {
        IronLog.INTERNAL.verbose();
        try {
            this.f9809g.a(jVar.getApplicationConfigurations().g().d());
            this.f9821s = list;
            this.f9820r = true;
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, "onInitSuccess()", 1);
            IronSourceUtils.sendAutomationLog("init success");
            if (z) {
                JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
                try {
                    mediationAdditionalData.put("revived", true);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                com.ironsource.mediationsdk.events.i.i().a(new com.ironsource.eventsmodule.b(114, mediationAdditionalData));
            }
            com.ironsource.mediationsdk.events.e.i().h();
            com.ironsource.mediationsdk.events.i.i().h();
            com.ironsource.mediationsdk.d.b().b(p(), q());
            for (IronSource.AD_UNIT ad_unit : IronSource.AD_UNIT.values()) {
                if (this.w.contains(ad_unit)) {
                    if (list.contains(ad_unit)) {
                        b(ad_unit);
                    } else {
                        a(ad_unit, false);
                    }
                }
            }
            if (w() && U()) {
                AdQualityBridge adQualityBridge = new AdQualityBridge(ContextProvider.getInstance().getApplicationContext(), p(), q(), new com.ironsource.mediationsdk.adquality.b(), this.f9812j.b().getApplicationConfigurations().g().a());
                this.m0 = adQualityBridge;
                IronSourceSegment ironSourceSegment = this.z;
                if (ironSourceSegment != null) {
                    adQualityBridge.setSegment(ironSourceSegment);
                }
            }
            R();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.g
    public void a(Map<String, String> map) {
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                this.f9807e.log(IronSourceLogger.IronSourceTag.API, this.f9803a + ":setRewardedVideoServerParameters(params:" + map.toString() + ")", 1);
                this.f9817o = new HashMap(map);
            } catch (Exception e2) {
                this.f9807e.logException(IronSourceLogger.IronSourceTag.API, this.f9803a + ":setRewardedVideoServerParameters(params:" + map.toString() + ")", e2);
            }
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.g
    public void a(boolean z) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "setAdaptersDebug : " + z, 1);
        com.ironsource.mediationsdk.d.b().a(z);
    }

    public IronSourceBannerLayout b(Activity activity, ISBannerSize iSBannerSize) {
        IronSourceLoggerManager ironSourceLoggerManager = this.f9807e;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "createBanner()", 1);
        if (activity == null) {
            this.f9807e.log(ironSourceTag, "createBanner() : Activity cannot be null", 3);
            return null;
        }
        ContextProvider.getInstance().updateActivity(activity);
        return new IronSourceBannerLayout(activity, iSBannerSize);
    }

    com.ironsource.mediationsdk.utils.n b(Context context, String str, c cVar) {
        synchronized (this.f9811i) {
            com.ironsource.mediationsdk.utils.n nVar = this.f9812j;
            if (nVar != null) {
                return new com.ironsource.mediationsdk.utils.n(nVar);
            }
            com.ironsource.mediationsdk.utils.n a2 = a(context, str, cVar);
            if (a2 == null || !a2.m()) {
                IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
                logger.log(ironSourceTag, "Null or invalid response. Trying to get cached response", 0);
                a2 = a(context, p());
                if (a2 != null) {
                    IronSourceError buildUsingCachedConfigurationError = ErrorBuilder.buildUsingCachedConfigurationError(p(), str);
                    this.f9807e.log(ironSourceTag, buildUsingCachedConfigurationError.toString() + ": " + a2.toString(), 1);
                    com.ironsource.mediationsdk.events.i.i().a(new com.ironsource.eventsmodule.b(140, IronSourceUtils.getMediationAdditionalData(false)));
                }
            }
            if (a2 != null) {
                this.f9812j = a2;
                IronSourceUtils.saveLastResponse(context, a2.toString());
                b(this.f9812j, context);
                com.ironsource.mediationsdk.events.e.i().c(true);
                com.ironsource.mediationsdk.events.i.i().c(true);
                com.ironsource.mediationsdk.events.h.P.c(true);
            }
            return a2;
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.g
    public String b(Context context) {
        String N = com.ironsource.services.a.N(context);
        return !TextUtils.isEmpty(N) ? N : "";
    }

    HashSet<String> b(String str, String str2) {
        com.ironsource.mediationsdk.utils.n nVar = this.f9812j;
        return nVar == null ? new HashSet<>() : nVar.i().a(str, str2);
    }

    @Override // com.ironsource.mediationsdk.sdk.g
    public void b() {
        this.f9817o = null;
    }

    public void b(Activity activity) {
        try {
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, "onResume()", 1);
            ContextProvider.getInstance().onResume(activity);
        } catch (Throwable th) {
            this.f9807e.logException(IronSourceLogger.IronSourceTag.API, "onResume()", th);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.c.InterfaceC0228c
    public synchronized void b(Activity activity, String str) {
        a(new m.c().b(str).a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).a(IronSource.AD_UNIT.REWARDED_VIDEO).b(), this.p0.a(str));
    }

    @Override // com.ironsource.mediationsdk.demandOnly.c.b
    public synchronized void b(Activity activity, String str, String str2) {
        a(new m.c().b(str).a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).a(IronSource.AD_UNIT.INTERSTITIAL).a(true).a(str2).b(), this.o0.a(str));
    }

    public void b(IronSourceBannerLayout ironSourceBannerLayout) {
        a(ironSourceBannerLayout, "");
    }

    @Override // com.ironsource.mediationsdk.impressionData.c
    public void b(ImpressionDataListener impressionDataListener) {
        if (p.b.a((Object) impressionDataListener, "addImpressionDataListener - listener is null")) {
            h0.b().a(impressionDataListener);
            a0 a0Var = this.N;
            if (a0Var != null) {
                a0Var.b(impressionDataListener);
            }
            u0 u0Var = this.O;
            if (u0Var != null) {
                u0Var.b(impressionDataListener);
            }
            r0 r0Var = this.P;
            if (r0Var != null) {
                r0Var.b(impressionDataListener);
            }
            IronLog.API.info("add impression data listener to " + impressionDataListener.getClass().getSimpleName());
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.c.b
    public void b(String str) {
        this.f9807e.log(IronSourceLogger.IronSourceTag.API, "showDemandOnlyInterstitial() instanceId=" + str, 1);
        ISDemandOnlyInterstitialListener a2 = this.o0.a(str);
        try {
            if (!this.D) {
                IronLog.API.error("Interstitial was initialized in mediation mode. Use showInterstitial instead");
                a2.onInterstitialAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Interstitial was initialized in mediation mode. Use showInterstitial instead"));
                return;
            }
            com.ironsource.mediationsdk.demandOnly.k kVar = this.f0;
            if (kVar != null) {
                kVar.a(str);
            } else {
                IronLog.API.error("Interstitial was not initiated");
                a2.onInterstitialAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Interstitial was not initiated"));
            }
        } catch (Exception e2) {
            IronLog.API.error(e2.getMessage());
            if (a2 != null) {
                a2.onInterstitialAdShowFailed(str, ErrorBuilder.buildInitFailedError("showISDemandOnlyInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"));
            }
        }
    }

    public void b(String str, JSONObject jSONObject) {
        String str2 = "networkKey = " + str;
        if (jSONObject != null) {
            str2 = str2 + " networkData = " + jSONObject;
        }
        IronLog.API.verbose(str2);
        com.ironsource.mediationsdk.d.b().a(str, jSONObject);
    }

    public void b(boolean z) {
        this.M = Boolean.valueOf(z);
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "setConsent : " + z, 1);
        com.ironsource.mediationsdk.d.b().b(z);
        if (this.f9805c != null) {
            this.f9807e.log(IronSourceLogger.IronSourceTag.ADAPTER_API, "Offerwall | setConsent(consent:" + z + ")", 1);
            this.f9805c.setConsent(z);
        }
        int i2 = !z ? 41 : 40;
        this.j0.a(z);
        com.ironsource.mediationsdk.events.i.i().a(new com.ironsource.eventsmodule.b(i2, IronSourceUtils.getMediationAdditionalData(false)));
    }

    @Override // com.ironsource.mediationsdk.sdk.j
    public void c() {
        try {
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, "showOfferwall()", 1);
            if (!I()) {
                this.f9808f.onOfferwallShowFailed(ErrorBuilder.buildInitFailedError("showOfferwall can't be called before the Offerwall ad unit initialization completed successfully", IronSourceConstants.OFFERWALL_AD_UNIT));
                return;
            }
            com.ironsource.mediationsdk.model.q a2 = this.f9812j.b().getOfferwallConfigurations().a();
            if (a2 != null) {
                j(a2.getPlacementName());
            }
        } catch (Exception e2) {
            this.f9807e.logException(IronSourceLogger.IronSourceTag.API, "showOfferwall()", e2);
            this.f9808f.onOfferwallShowFailed(ErrorBuilder.buildInitFailedError("showOfferwall can't be called before the Offerwall ad unit initialization completed successfully", IronSourceConstants.OFFERWALL_AD_UNIT));
        }
    }

    public void c(Activity activity) {
        IronSourceLoggerManager ironSourceLoggerManager = this.f9807e;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "showInterstitial()", 1);
        try {
            if (this.D) {
                this.f9807e.log(ironSourceTag, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead", 3);
                b0.a().a(new IronSourceError(510, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead"), (AdInfo) null);
            } else {
                if (!B()) {
                    b0.a().a(ErrorBuilder.buildInitFailedError("showInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"), (AdInfo) null);
                    return;
                }
                InterstitialPlacement l2 = l();
                if (l2 != null) {
                    c(activity, l2.getPlacementName());
                } else {
                    b0.a().a(new IronSourceError(1020, "showInterstitial error: empty default placement in response"), (AdInfo) null);
                }
            }
        } catch (Exception e2) {
            this.f9807e.logException(IronSourceLogger.IronSourceTag.API, "showInterstitial()", e2);
            b0.a().a(new IronSourceError(510, e2.getMessage()), (AdInfo) null);
        }
    }

    public void c(Activity activity, String str) {
        String str2 = "showInterstitial(" + str + ")";
        IronSourceLoggerManager ironSourceLoggerManager = this.f9807e;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, str2, 1);
        try {
            if (this.D) {
                this.f9807e.log(ironSourceTag, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead", 3);
                b0.a().a(new IronSourceError(510, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead"), (AdInfo) null);
            } else if (B()) {
                d(activity, str);
            } else {
                b0.a().a(ErrorBuilder.buildInitFailedError("showInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"), (AdInfo) null);
            }
        } catch (Exception e2) {
            this.f9807e.logException(IronSourceLogger.IronSourceTag.API, str2, e2);
            b0.a().a(new IronSourceError(510, e2.getMessage()), (AdInfo) null);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.c.a
    public void c(String str) {
        this.f9807e.log(IronSourceLogger.IronSourceTag.API, "destroyBanner()", 1);
        try {
            com.ironsource.mediationsdk.demandOnly.f fVar = this.h0;
            if (fVar != null) {
                fVar.a(str);
            }
        } catch (Throwable th) {
            this.f9807e.logException(IronSourceLogger.IronSourceTag.API, "destroyISDemandOnlyBanner()", th);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.g
    public void d() {
        this.f9807e.log(IronSourceLogger.IronSourceTag.API, "removeRewardedVideoListener()", 1);
        this.f9808f.a((RewardedVideoListener) null);
        y0.a().a((RewardedVideoListener) null);
        y0.a().a((LevelPlayRewardedVideoBaseListener) null);
    }

    public void d(Activity activity) {
        if (!K()) {
            y0.a().a(ErrorBuilder.buildInitFailedError("showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", IronSourceConstants.REWARDED_VIDEO_AD_UNIT), (AdInfo) null);
            this.f9807e.log(IronSourceLogger.IronSourceTag.INTERNAL, "showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", 3);
            return;
        }
        Placement m2 = m();
        if (m2 != null) {
            f(activity, m2.getPlacementName());
            return;
        }
        this.f9807e.log(IronSourceLogger.IronSourceTag.INTERNAL, "showRewardedVideo error: empty default placement in response", 3);
        y0.a().a(new IronSourceError(1021, "showRewardedVideo error: empty default placement in response"), (AdInfo) null);
    }

    public void d(Context context) {
        com.ironsource.mediationsdk.testSuite.events.a aVar = com.ironsource.mediationsdk.testSuite.events.a.f10508a;
        aVar.b();
        if (!this.f9820r) {
            aVar.a(IronSourceConstants.errorCode_TEST_SUITE_SDK_NOT_INITIALIZED);
            IronLog.API.error("TestSuite cannot be launched, SDK not initialized");
            return;
        }
        if (!b(this.f9812j)) {
            aVar.a(IronSourceConstants.errorCode_TEST_SUITE_DISABLED);
            IronLog.API.error("TestSuite cannot be launched, Please contact your account manager to enable it");
            return;
        }
        if (!IronSourceUtils.isNetworkConnected(context)) {
            aVar.a(IronSourceConstants.errorCode_TEST_SUITE_NO_NETWORK_CONNECTIVITY);
            IronLog.API.error("TestSuite cannot be launched, No network connectivity");
            return;
        }
        com.ironsource.mediationsdk.adunit.manager.f fVar = this.Q;
        if (fVar != null) {
            fVar.F();
        }
        com.ironsource.mediationsdk.adunit.manager.j jVar = this.R;
        if (jVar != null) {
            jVar.F();
        }
        com.ironsource.mediationsdk.adunit.manager.b bVar = this.S;
        if (bVar != null) {
            bVar.F();
            this.S.K();
        }
        new com.ironsource.mediationsdk.testSuite.b().a(context, p(), this.f9812j.g(), IronSourceUtils.getSDKVersion(), this.f9812j.b().getTestSuiteSettings().b(), j(), this.V);
        this.l0 = true;
        aVar.c();
    }

    @Override // com.ironsource.mediationsdk.utils.j
    public void d(String str) {
        try {
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, "onInitFailed(reason:" + str + ")", 1);
            IronSourceUtils.sendAutomationLog("Mediation init failed");
            if (this.f9808f != null) {
                Iterator<IronSource.AD_UNIT> it = this.w.iterator();
                while (it.hasNext()) {
                    a(it.next(), true);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.g
    public void e() {
        this.f9807e.log(IronSourceLogger.IronSourceTag.API, "removeOfferwallListener()", 1);
        this.f9808f.a((OfferwallListener) null);
    }

    @Override // com.ironsource.mediationsdk.sdk.g
    public boolean e(String str) {
        try {
            String str2 = this.f9803a + ":setDynamicUserId(dynamicUserId:" + str + ")";
            IronSourceLoggerManager ironSourceLoggerManager = this.f9807e;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
            ironSourceLoggerManager.log(ironSourceTag, str2, 1);
            m.a aVar = new m.a();
            a(str, aVar);
            if (!aVar.b()) {
                IronSourceLoggerManager.getLogger().log(ironSourceTag, aVar.a().toString(), 2);
                return false;
            }
            this.f9816n = str;
            com.ironsource.mediationsdk.events.i.i().a(new com.ironsource.eventsmodule.b(52, IronSourceUtils.getJsonForUserId(true)));
            return true;
        } catch (Exception e2) {
            this.f9807e.logException(IronSourceLogger.IronSourceTag.API, this.f9803a + ":setDynamicUserId(dynamicUserId:" + str + ")", e2);
            return false;
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.g
    public void f() {
        this.f9807e.log(IronSourceLogger.IronSourceTag.API, "removeInterstitialListener()", 1);
        this.f9808f.a((InterstitialListener) null);
        b0.a().a((InterstitialListener) null);
        b0.a().a((LevelPlayInterstitialListener) null);
    }

    public void f(Activity activity, String str) {
        String str2 = "showRewardedVideo(" + str + ")";
        IronSourceLoggerManager ironSourceLoggerManager = this.f9807e;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, str2, 1);
        try {
            if (this.C) {
                this.f9807e.log(ironSourceTag, "Rewarded Video was initialized in demand only mode. Use showISDemandOnlyRewardedVideo instead", 3);
                y0.a().a(ErrorBuilder.buildInitFailedError("Rewarded Video was initialized in demand only mode. Use showISDemandOnlyRewardedVideo instead", IronSourceConstants.REWARDED_VIDEO_AD_UNIT), (AdInfo) null);
            } else if (K()) {
                e(activity, str);
            } else {
                y0.a().a(ErrorBuilder.buildInitFailedError("showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", IronSourceConstants.REWARDED_VIDEO_AD_UNIT), (AdInfo) null);
            }
        } catch (Exception e2) {
            this.f9807e.logException(IronSourceLogger.IronSourceTag.API, str2, e2);
            y0.a().a(new IronSourceError(510, e2.getMessage()), (AdInfo) null);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.c.b
    public synchronized boolean f(String str) {
        boolean z;
        com.ironsource.mediationsdk.demandOnly.k kVar = this.f0;
        if (kVar != null) {
            z = kVar.b(str);
        }
        return z;
    }

    @Override // com.ironsource.mediationsdk.sdk.g
    public InterstitialPlacement g(String str) {
        try {
            InterstitialPlacement n2 = n(str);
            if (n2 == null) {
                try {
                    this.f9807e.log(IronSourceLogger.IronSourceTag.API, "Placement is not valid, please make sure you are using the right placements, using the default placement.", 2);
                    n2 = l();
                } catch (Exception unused) {
                    return n2;
                }
            }
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, "getPlacementInfo(placement: " + str + "):" + n2, 1);
            return n2;
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.j
    public void getOfferwallCredits() {
        this.f9807e.log(IronSourceLogger.IronSourceTag.API, "getOfferwallCredits()", 1);
        try {
            this.f9806d.getOfferwallCredits();
        } catch (Throwable th) {
            this.f9807e.logException(IronSourceLogger.IronSourceTag.API, "getOfferwallCredits()", th);
        }
    }

    public String h() {
        String str;
        if (this.I) {
            n0 c2 = n0.c();
            int i2 = b.f9824b[c2.a().ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    str = "";
                } else if (!c2.d()) {
                    str = "init() not finished yet";
                }
            }
            str = "init() had failed";
        } else {
            str = "init() must be called first";
        }
        return (G() || !str.isEmpty()) ? str : "No Native Ad configurations found";
    }

    @Override // com.ironsource.mediationsdk.sdk.g
    public void h(String str) {
        try {
            String str2 = this.f9803a + ":setMediationType(mediationType:" + str + ")";
            IronSourceLoggerManager ironSourceLoggerManager = this.f9807e;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
            ironSourceLoggerManager.log(ironSourceTag, str2, 1);
            if (a(str, 1, 64) && w(str)) {
                this.f9818p = str;
                this.j0.d(str);
            } else {
                this.f9807e.log(ironSourceTag, " mediationType value is invalid - should be alphanumeric and 1-64 chars in length", 1);
            }
        } catch (Exception e2) {
            this.f9807e.logException(IronSourceLogger.IronSourceTag.API, this.f9803a + ":setMediationType(mediationType:" + str + ")", e2);
        }
    }

    public com.ironsource.mediationsdk.adunit.manager.h i() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> a2 = a(this.f9812j.h().c());
        if (a2.size() > 0) {
            return new com.ironsource.mediationsdk.adunit.manager.h(a2, this.f9812j.b().getNativeAdConfigurations(), IronSourceUtils.getUserIdForNetworks(), h0.b(), this.z, this.f9812j.k());
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
        a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
        a(IronSourceConstants.TROUBLESHOOTING_NT_INIT_FAILED, mediationAdditionalData);
        return null;
    }

    @Override // com.ironsource.mediationsdk.sdk.g
    public Placement i(String str) {
        try {
            Placement r2 = r(str);
            if (r2 == null) {
                try {
                    this.f9807e.log(IronSourceLogger.IronSourceTag.API, "Placement is not valid, please make sure you are using the right placements, using the default placement.", 2);
                    r2 = m();
                } catch (Exception unused) {
                    return r2;
                }
            }
            this.f9807e.log(IronSourceLogger.IronSourceTag.API, "getPlacementInfo(placement: " + str + "):" + r2, 1);
            return r2;
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.j
    public boolean isOfferwallAvailable() {
        try {
            q0 q0Var = this.f9806d;
            if (q0Var != null) {
                return q0Var.isOfferwallAvailable();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    Boolean j() {
        return this.M;
    }

    @Override // com.ironsource.mediationsdk.sdk.j
    public void j(String str) {
        String str2 = "showOfferwall(" + str + ")";
        IronSourceLoggerManager ironSourceLoggerManager = this.f9807e;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, str2, 1);
        try {
            if (!I()) {
                this.f9808f.onOfferwallShowFailed(ErrorBuilder.buildInitFailedError("showOfferwall can't be called before the Offerwall ad unit initialization completed successfully", IronSourceConstants.OFFERWALL_AD_UNIT));
                return;
            }
            com.ironsource.mediationsdk.model.q a2 = this.f9812j.b().getOfferwallConfigurations().a(str);
            if (a2 == null) {
                this.f9807e.log(ironSourceTag, "Placement is not valid, please make sure you are using the right placements, using the default placement.", 3);
                a2 = this.f9812j.b().getOfferwallConfigurations().a();
                if (a2 == null) {
                    this.f9807e.log(ironSourceTag, "Default placement was not found, please make sure you are using the right placements.", 3);
                    return;
                }
            }
            this.f9806d.j(a2.getPlacementName());
        } catch (Exception e2) {
            this.f9807e.logException(IronSourceLogger.IronSourceTag.API, str2, e2);
            this.f9808f.onOfferwallShowFailed(ErrorBuilder.buildInitFailedError("showOfferwall can't be called before the Offerwall ad unit initialization completed successfully", IronSourceConstants.OFFERWALL_AD_UNIT));
        }
    }

    public com.ironsource.mediationsdk.utils.n k() {
        return this.f9812j;
    }

    @Override // com.ironsource.mediationsdk.demandOnly.c.InterfaceC0228c
    public synchronized boolean k(String str) {
        boolean z;
        com.ironsource.mediationsdk.demandOnly.p pVar = this.g0;
        if (pVar != null) {
            z = pVar.a(str);
        }
        return z;
    }

    public String n() {
        return this.f9816n;
    }

    public com.ironsource.mediationsdk.model.o o(String str) {
        com.ironsource.mediationsdk.model.o a2;
        com.ironsource.mediationsdk.model.n nativeAdConfigurations = this.f9812j.b().getNativeAdConfigurations();
        if (nativeAdConfigurations == null) {
            return null;
        }
        return (TextUtils.isEmpty(str) || (a2 = nativeAdConfigurations.a(str)) == null) ? nativeAdConfigurations.e() : a2;
    }

    synchronized AbstractAdapter p(String str) {
        try {
            AbstractAdapter abstractAdapter = this.f9805c;
            if (abstractAdapter != null && abstractAdapter.getProviderName().equals(str)) {
                return this.f9805c;
            }
        } catch (Exception e2) {
            this.f9807e.log(IronSourceLogger.IronSourceTag.INTERNAL, "getOfferwallAdapter exception: " + e2, 1);
        }
        return null;
    }

    public String p() {
        return this.f9813k;
    }

    public String q() {
        return this.f9814l;
    }

    public String r() {
        return this.f9818p;
    }

    public Map<String, String> s() {
        return this.f9817o;
    }

    boolean s(String str) {
        if (!x()) {
            return false;
        }
        com.ironsource.mediationsdk.model.i iVar = null;
        try {
            iVar = this.f9812j.b().getBannerConfigurations().a(str);
            if (iVar == null && (iVar = this.f9812j.b().getBannerConfigurations().j()) == null) {
                this.f9807e.log(IronSourceLogger.IronSourceTag.API, "Banner default placement was not found", 3);
                return false;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (iVar == null) {
            return false;
        }
        return com.ironsource.mediationsdk.utils.m.d(ContextProvider.getInstance().getApplicationContext(), iVar.getPlacementName());
    }

    public String t() {
        return this.t;
    }

    boolean t(String str) {
        if (this.D) {
            return false;
        }
        boolean z = m(str) != m.b.NOT_CAPPED;
        if (z) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(this.D, true, 1);
            try {
                mediationAdditionalData.put("placement", str);
                mediationAdditionalData.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
            } catch (Exception unused) {
            }
            com.ironsource.mediationsdk.events.e.i().a(new com.ironsource.eventsmodule.b(IronSourceConstants.IS_CHECK_CAPPED_TRUE, mediationAdditionalData));
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        if (r0 != 3) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean u(java.lang.String r4) {
        /*
            r3 = this;
            com.ironsource.mediationsdk.utils.m$b r0 = r3.q(r4)
            if (r0 == 0) goto L17
            int[] r1 = com.ironsource.mediationsdk.g0.b.f9825c
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L18
            r2 = 2
            if (r0 == r2) goto L18
            r2 = 3
            if (r0 == r2) goto L18
        L17:
            r1 = 0
        L18:
            r3.a(r1, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.g0.u(java.lang.String):boolean");
    }

    void v(String str) {
        IronLog.API.verbose("userId = " + str);
        this.f9814l = str;
        com.ironsource.mediationsdk.events.i.i().a(new com.ironsource.eventsmodule.b(52, IronSourceUtils.getJsonForUserId(false)));
        AdQualityBridge adQualityBridge = this.m0;
        if (adQualityBridge != null) {
            adQualityBridge.changeUserId(str);
        }
    }
}
