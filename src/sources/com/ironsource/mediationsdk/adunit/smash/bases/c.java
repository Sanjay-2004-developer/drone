package com.ironsource.mediationsdk.adunit.smash.bases;

import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.adunit.events.d;
import com.ironsource.mediationsdk.adunit.manager.i;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.timer.c;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.p;
import j.c;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class c<Listener extends j.c> implements NetworkInitializationListener, c.a, com.ironsource.mediationsdk.adunit.events.c, AdapterAdListener, p.a {

    /* renamed from: a, reason: collision with root package name */
    protected com.ironsource.mediationsdk.adunit.smash.a f9285a;

    /* renamed from: b, reason: collision with root package name */
    protected Listener f9286b;

    /* renamed from: c, reason: collision with root package name */
    protected BaseAdAdapter<?, AdapterAdListener> f9287c;

    /* renamed from: d, reason: collision with root package name */
    protected com.ironsource.mediationsdk.adunit.events.d f9288d;

    /* renamed from: e, reason: collision with root package name */
    protected h f9289e;

    /* renamed from: g, reason: collision with root package name */
    protected Placement f9291g;

    /* renamed from: h, reason: collision with root package name */
    protected com.ironsource.mediationsdk.model.a f9292h;

    /* renamed from: i, reason: collision with root package name */
    protected JSONObject f9293i;

    /* renamed from: j, reason: collision with root package name */
    protected String f9294j;

    /* renamed from: k, reason: collision with root package name */
    protected AdData f9295k;

    /* renamed from: l, reason: collision with root package name */
    protected Long f9296l;

    /* renamed from: m, reason: collision with root package name */
    protected com.ironsource.mediationsdk.utils.e f9297m;

    /* renamed from: o, reason: collision with root package name */
    private final com.ironsource.mediationsdk.p f9299o;

    /* renamed from: p, reason: collision with root package name */
    private final i f9300p;

    /* renamed from: f, reason: collision with root package name */
    private AtomicBoolean f9290f = new AtomicBoolean(false);

    /* renamed from: n, reason: collision with root package name */
    private com.ironsource.mediationsdk.timer.c f9298n = new com.ironsource.mediationsdk.timer.c(TimeUnit.SECONDS.toMillis(s()));

    /* renamed from: q, reason: collision with root package name */
    protected final Object f9301q = new Object();

    class a extends com.ironsource.environment.thread.e {
        a() {
        }

        @Override // com.ironsource.environment.thread.e
        public void a() {
            c.this.K();
        }
    }

    class b extends com.ironsource.environment.thread.e {
        b() {
        }

        @Override // com.ironsource.environment.thread.e
        public void a() {
            c.this.J();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.c$c, reason: collision with other inner class name */
    class C0223c extends com.ironsource.environment.thread.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f9304a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f9305b;

        C0223c(int i2, String str) {
            this.f9304a = i2;
            this.f9305b = str;
        }

        @Override // com.ironsource.environment.thread.e
        public void a() {
            c.this.a(this.f9304a, this.f9305b);
        }
    }

    class d extends com.ironsource.environment.thread.e {
        d() {
        }

        @Override // com.ironsource.environment.thread.e
        public void a() {
            c.this.H();
        }
    }

    class e extends com.ironsource.environment.thread.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdapterErrorType f9308a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f9309b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f9310c;

        e(AdapterErrorType adapterErrorType, int i2, String str) {
            this.f9308a = adapterErrorType;
            this.f9309b = i2;
            this.f9310c = str;
        }

        @Override // com.ironsource.environment.thread.e
        public void a() {
            c.this.a(this.f9308a, this.f9309b, this.f9310c);
        }
    }

    class f extends com.ironsource.environment.thread.e {
        f() {
        }

        @Override // com.ironsource.environment.thread.e
        public void a() {
            c.this.I();
        }
    }

    class g extends com.ironsource.environment.thread.e {
        g() {
        }

        @Override // com.ironsource.environment.thread.e
        public void a() {
            c.this.G();
        }
    }

    protected enum h {
        NONE,
        INIT_IN_PROGRESS,
        READY_TO_LOAD,
        LOADING,
        LOADED,
        SHOWING,
        FAILED
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(i iVar, com.ironsource.mediationsdk.adunit.smash.a aVar, BaseAdAdapter<?, ?> baseAdAdapter, com.ironsource.mediationsdk.model.a aVar2, com.ironsource.mediationsdk.p pVar, Listener listener) {
        this.f9285a = aVar;
        this.f9286b = listener;
        this.f9288d = new com.ironsource.mediationsdk.adunit.events.d(aVar.a(), d.b.PROVIDER, this);
        this.f9292h = aVar2;
        this.f9293i = aVar2.c();
        this.f9287c = baseAdAdapter;
        this.f9299o = pVar;
        this.f9300p = iVar;
        a(h.NONE);
    }

    private boolean C() {
        return this.f9289e == h.INIT_IN_PROGRESS;
    }

    private void E() {
        IronLog.INTERNAL.verbose(d());
        a(h.LOADING);
        a(false);
        try {
            this.f9298n.a((c.a) this);
            F();
        } catch (Throwable th) {
            String str = "unexpected error while calling adapter.loadAd() - " + th.getMessage() + " - state = " + this.f9289e;
            IronLog.INTERNAL.error(a(str));
            com.ironsource.mediationsdk.adunit.events.d dVar = this.f9288d;
            if (dVar != null) {
                dVar.f9209k.c(str);
            }
            onAdLoadFailed(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, 510, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        IronLog.INTERNAL.verbose(d());
        com.ironsource.mediationsdk.adunit.events.d dVar = this.f9288d;
        if (dVar != null) {
            dVar.f9208j.a(j());
        }
        this.f9286b.e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        boolean z;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        com.ironsource.mediationsdk.timer.c cVar = this.f9298n;
        if (cVar != null) {
            cVar.e();
        }
        synchronized (this.f9301q) {
            h hVar = this.f9289e;
            z = false;
            if (hVar == h.LOADING) {
                long a2 = com.ironsource.mediationsdk.utils.e.a(this.f9297m);
                ironLog.verbose(a("Load duration = " + a2));
                if (this.f9288d != null) {
                    if (u()) {
                        this.f9288d.f9205g.a(a2);
                    } else {
                        this.f9288d.f9205g.a(a2, false);
                    }
                }
                a(h.LOADED);
                z = N();
            } else if (hVar != h.FAILED) {
                ironLog.error(a(String.format("unexpected load success for %s, state - %s", k(), this.f9289e)));
                String format = String.format("unexpected load success, state - %s", this.f9289e);
                if (this.f9288d != null) {
                    if (u()) {
                        this.f9288d.f9209k.n(format);
                    } else {
                        this.f9288d.f9209k.k(format);
                    }
                }
            }
        }
        if (z) {
            this.f9286b.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        IronLog.INTERNAL.verbose(d());
        a(h.SHOWING);
        com.ironsource.mediationsdk.adunit.events.d dVar = this.f9288d;
        if (dVar != null) {
            dVar.f9208j.e(j());
        }
        this.f9286b.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        if (C()) {
            com.ironsource.mediationsdk.timer.c cVar = this.f9298n;
            if (cVar != null) {
                cVar.e();
            }
            a(h.READY_TO_LOAD);
            E();
            return;
        }
        if (this.f9289e == h.FAILED) {
            return;
        }
        ironLog.error(a(String.format("unexpected init success for %s, state - %s", k(), this.f9289e)));
        if (this.f9288d != null) {
            this.f9288d.f9209k.i(String.format("unexpected init success, state - %s", this.f9289e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        long a2 = com.ironsource.mediationsdk.utils.e.a(this.f9297m);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("Load duration = " + a2 + ", state = " + this.f9289e + ", isBidder = " + v()));
        synchronized (this.f9301q) {
            if (!y()) {
                ironLog.error(a(String.format("unexpected timeout for %s, state - %s, error - %s", k(), this.f9289e, 1025)));
                if (this.f9288d != null) {
                    this.f9288d.f9209k.p(String.format("unexpected timeout, state - %s, error - %s", this.f9289e, 1025));
                }
            } else {
                a(h.FAILED);
                com.ironsource.mediationsdk.adunit.events.d dVar = this.f9288d;
                if (dVar != null) {
                    dVar.f9205g.a(a2, 1025);
                    this.f9288d.f9205g.a(a2, 1025, "time out");
                }
                this.f9286b.a(ErrorBuilder.buildLoadFailedError("time out"), this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("error = " + i2 + ", " + str));
        if (C()) {
            com.ironsource.mediationsdk.timer.c cVar = this.f9298n;
            if (cVar != null) {
                cVar.e();
            }
            a(h.FAILED);
            a(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, i2, str, com.ironsource.mediationsdk.utils.e.a(this.f9297m));
            this.f9286b.a(new IronSourceError(i2, str), this);
            return;
        }
        if (this.f9289e == h.FAILED) {
            return;
        }
        ironLog.error(a(String.format("unexpected init failed for %s, state - %s, error - %s, %s", k(), this.f9289e, Integer.valueOf(i2), str)));
        if (this.f9288d != null) {
            this.f9288d.f9209k.h(String.format("unexpected init failed, state - %s, error - %s, %s", this.f9289e, Integer.valueOf(i2), str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AdapterErrorType adapterErrorType, int i2, String str) {
        long a2 = com.ironsource.mediationsdk.utils.e.a(this.f9297m);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("Load duration = " + a2 + ", error = " + i2 + ", " + str));
        com.ironsource.mediationsdk.timer.c cVar = this.f9298n;
        if (cVar != null) {
            cVar.e();
        }
        synchronized (this.f9301q) {
            h hVar = this.f9289e;
            if (hVar == h.LOADING) {
                a(adapterErrorType, i2, str, a2);
                a(h.FAILED);
                this.f9286b.a(new IronSourceError(i2, str), this);
                return;
            }
            if (hVar == h.FAILED) {
                a(adapterErrorType, i2, str, a2);
                return;
            }
            if (hVar == h.LOADED && adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_AD_EXPIRED) {
                this.f9296l = Long.valueOf(System.currentTimeMillis());
                ironLog.error(a(String.format("ad expired for %s, state = %s", this.f9292h.f(), this.f9289e)));
                com.ironsource.mediationsdk.adunit.events.d dVar = this.f9288d;
                if (dVar != null) {
                    dVar.f9209k.a(String.format("ad expired, state = %s", this.f9289e));
                }
                return;
            }
            ironLog.error(a(String.format("unexpected load failed for %s, state - %s, error - %s, %s", k(), this.f9289e, Integer.valueOf(i2), str)));
            String format = String.format("unexpected load failed, state - %s, error - %s, %s", this.f9289e, Integer.valueOf(i2), str);
            if (this.f9288d != null) {
                if (u()) {
                    this.f9288d.f9209k.m(format);
                } else if (this.f9285a.a() != IronSource.AD_UNIT.REWARDED_VIDEO || this.f9289e != h.SHOWING) {
                    this.f9288d.f9209k.j(format);
                }
            }
        }
    }

    private void a(AdapterErrorType adapterErrorType, int i2, String str, long j2) {
        if (this.f9288d != null) {
            if (adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL) {
                if (u()) {
                    this.f9288d.f9205g.c(j2, i2);
                    return;
                } else {
                    this.f9288d.f9205g.b(j2, i2);
                    return;
                }
            }
            if (TextUtils.isEmpty(str)) {
                this.f9288d.f9205g.a(j2, i2);
            } else if (u()) {
                this.f9288d.f9205g.b(j2, i2, str);
            } else {
                this.f9288d.f9205g.a(j2, i2, str);
            }
        }
    }

    private boolean b(com.ironsource.mediationsdk.adunit.events.b bVar) {
        return bVar == com.ironsource.mediationsdk.adunit.events.b.LOAD_AD || bVar == com.ironsource.mediationsdk.adunit.events.b.LOAD_AD_SUCCESS || bVar == com.ironsource.mediationsdk.adunit.events.b.LOAD_AD_FAILED || bVar == com.ironsource.mediationsdk.adunit.events.b.LOAD_AD_FAILED_WITH_REASON || bVar == com.ironsource.mediationsdk.adunit.events.b.LOAD_AD_NO_FILL || bVar == com.ironsource.mediationsdk.adunit.events.b.AD_OPENED || bVar == com.ironsource.mediationsdk.adunit.events.b.AD_CLOSED || bVar == com.ironsource.mediationsdk.adunit.events.b.SHOW_AD || bVar == com.ironsource.mediationsdk.adunit.events.b.SHOW_AD_FAILED || bVar == com.ironsource.mediationsdk.adunit.events.b.AD_CLICKED || bVar == com.ironsource.mediationsdk.adunit.events.b.AD_REWARDED;
    }

    private int o() {
        return 1;
    }

    private int s() {
        com.ironsource.mediationsdk.p pVar = this.f9299o;
        if (pVar == null) {
            return this.f9285a.f();
        }
        Integer e2 = pVar.e();
        int f2 = (e2 == null || e2.intValue() <= 0) ? this.f9285a.f() : e2.intValue();
        IronLog.INTERNAL.verbose(a("Load timeout for " + this.f9299o.c() + " - " + f2 + " seconds"));
        return f2;
    }

    public boolean A() {
        return x();
    }

    public boolean B() {
        return this.f9289e == h.SHOWING;
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface] */
    public void D() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        com.ironsource.mediationsdk.p i2 = i();
        String j2 = i2.j();
        Map<String, Object> a2 = p.c.a(i2.a());
        a2.put("adUnit", this.f9285a.a());
        b(j2);
        try {
            boolean z = false;
            if (u()) {
                this.f9288d.f9205g.a();
            } else {
                this.f9288d.f9205g.a(false);
            }
            this.f9296l = null;
            this.f9297m = new com.ironsource.mediationsdk.utils.e();
            this.f9295k = a(j2, a2);
            synchronized (this.f9301q) {
                if (this.f9289e != h.NONE) {
                    z = true;
                } else {
                    a(h.INIT_IN_PROGRESS);
                }
            }
            if (z) {
                String str = "loadAd - incorrect state while loading, state = " + this.f9289e;
                ironLog.error(a(str));
                this.f9288d.f9209k.c(str);
                onInitFailed(h.a.c(this.f9285a.a()), str);
                return;
            }
            this.f9298n.a((c.a) this);
            ?? networkAdapter = this.f9287c.getNetworkAdapter();
            if (networkAdapter != 0) {
                networkAdapter.init(this.f9295k, ContextProvider.getInstance().getApplicationContext(), this);
                return;
            }
            String str2 = "loadAd - network adapter not available " + k();
            ironLog.error(a(str2));
            onInitFailed(h.a.c(this.f9285a.a()), str2);
        } catch (Throwable th) {
            String str3 = "loadAd - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(a(str3));
            com.ironsource.mediationsdk.adunit.events.d dVar = this.f9288d;
            if (dVar != null) {
                dVar.f9209k.c(str3);
            }
            onInitFailed(h.a.c(this.f9285a.a()), str3);
        }
    }

    protected void F() {
        Object obj = this.f9287c;
        if (obj instanceof AdapterAdFullScreenInterface) {
            ((AdapterAdFullScreenInterface) obj).loadAd(this.f9295k, ContextProvider.getInstance().getCurrentActiveActivity(), this);
        } else {
            IronLog.INTERNAL.error(a("adapter not instance of AdapterAdFullScreenInterface"));
        }
    }

    public void L() {
        BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.f9287c;
        if (baseAdAdapter != null) {
            try {
                baseAdAdapter.releaseMemory();
                this.f9287c = null;
            } catch (Exception e2) {
                String str = "Exception while calling adapter.releaseMemory() from " + this.f9292h.f() + " - " + e2.getMessage() + " - state = " + this.f9289e;
                IronLog.INTERNAL.error(a(str));
                this.f9288d.f9209k.c(str);
            }
        }
        com.ironsource.mediationsdk.adunit.events.d dVar = this.f9288d;
        if (dVar != null) {
            dVar.f();
            this.f9288d = null;
        }
        com.ironsource.mediationsdk.timer.c cVar = this.f9298n;
        if (cVar != null) {
            cVar.d();
            this.f9298n = null;
        }
    }

    public void M() {
        IronLog.INTERNAL.verbose(d());
        com.ironsource.mediationsdk.adunit.events.d dVar = this.f9288d;
        if (dVar != null) {
            dVar.f9208j.a();
        }
    }

    protected boolean N() {
        return true;
    }

    protected AdData a(String str, Map<String, Object> map) {
        return new AdData(str, q(), a(map));
    }

    protected String a(String str) {
        String str2 = this.f9285a.a().name() + " - " + k() + " - state = " + this.f9289e;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str2 + " - " + str;
    }

    /* JADX WARN: Type inference failed for: r2v15, types: [com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface] */
    /* JADX WARN: Type inference failed for: r2v16, types: [com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface] */
    public Map<String, Object> a(com.ironsource.mediationsdk.adunit.events.b bVar) {
        HashMap hashMap = new HashMap();
        try {
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.f9287c;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, baseAdAdapter != null ? baseAdAdapter.getNetworkAdapter().getAdapterVersion() : "");
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter2 = this.f9287c;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, baseAdAdapter2 != null ? baseAdAdapter2.getNetworkAdapter().getNetworkSDKVersion() : "");
        } catch (Exception unused) {
            IronLog.INTERNAL.error(a("could not get adapter version for event data" + k()));
        }
        hashMap.put(IronSourceConstants.EVENTS_SUB_PROVIDER_ID, this.f9292h.i());
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER, this.f9292h.a());
        hashMap.put("instanceType", Integer.valueOf(l()));
        hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(o()));
        if (!TextUtils.isEmpty(this.f9294j)) {
            hashMap.put(IronSourceConstants.EVENTS_DYNAMIC_DEMAND_SOURCE_ID, this.f9294j);
        }
        hashMap.put("sessionDepth", r());
        if (this.f9285a.e() != null && this.f9285a.e().length() > 0) {
            hashMap.put("genericParams", this.f9285a.e());
        }
        if (!TextUtils.isEmpty(this.f9285a.c())) {
            hashMap.put("auctionId", this.f9285a.c());
        }
        if (b(bVar)) {
            hashMap.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(this.f9285a.d()));
            if (!TextUtils.isEmpty(this.f9285a.b())) {
                hashMap.put(IronSourceConstants.AUCTION_FALLBACK, this.f9285a.b());
            }
        }
        if (!TextUtils.isEmpty(this.f9285a.g().getCustomNetwork())) {
            hashMap.put(IronSourceConstants.EVENTS_CUSTOM_NETWORK_FIELD, this.f9285a.g().getCustomNetwork());
        }
        return hashMap;
    }

    protected Map<String, Object> a(Map<String, Object> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("userId", this.f9285a.i());
        return map;
    }

    @Override // com.ironsource.mediationsdk.timer.c.a
    public void a() {
        if (this.f9300p.c()) {
            this.f9300p.a(new a());
        } else {
            K();
        }
    }

    protected void a(h hVar) {
        this.f9289e = hVar;
    }

    public void a(boolean z) {
        this.f9290f.set(z);
    }

    @Override // com.ironsource.mediationsdk.utils.p.a
    public int b() {
        return this.f9292h.e();
    }

    public void b(String str) {
        this.f9294j = com.ironsource.mediationsdk.g.c().d(str);
    }

    @Override // com.ironsource.mediationsdk.utils.p.a
    public String c() {
        return this.f9292h.f();
    }

    protected String d() {
        return a((String) null);
    }

    public Long e() {
        return this.f9296l;
    }

    public AdInfo f() {
        return new AdInfo(this.f9299o.a(j()));
    }

    public IronSource.AD_UNIT g() {
        return this.f9285a.a();
    }

    public String h() {
        return this.f9285a.c();
    }

    public com.ironsource.mediationsdk.p i() {
        return this.f9299o;
    }

    protected String j() {
        Placement placement = this.f9291g;
        return placement == null ? "" : placement.getPlacementName();
    }

    public String k() {
        return String.format("%s %s", c(), Integer.valueOf(hashCode()));
    }

    public int l() {
        return this.f9292h.d();
    }

    public String m() {
        return this.f9292h.h().isMultipleInstances() ? this.f9292h.h().getProviderTypeForReflection() : this.f9292h.f();
    }

    public String n() {
        return this.f9292h.g();
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdClicked() {
        if (this.f9300p.c()) {
            this.f9300p.a(new g());
        } else {
            G();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadFailed(AdapterErrorType adapterErrorType, int i2, String str) {
        if (this.f9300p.c()) {
            this.f9300p.a(new e(adapterErrorType, i2, str));
        } else {
            a(adapterErrorType, i2, str);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadSuccess() {
        if (this.f9300p.c()) {
            this.f9300p.a(new d());
        } else {
            H();
        }
    }

    public void onAdOpened() {
        if (this.f9300p.c()) {
            this.f9300p.a(new f());
        } else {
            I();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
    public void onInitFailed(int i2, String str) {
        if (this.f9300p.c()) {
            this.f9300p.a(new C0223c(i2, str));
        } else {
            a(i2, str);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
    public void onInitSuccess() {
        if (this.f9300p.c()) {
            this.f9300p.a(new b());
        } else {
            J();
        }
    }

    public NetworkSettings p() {
        return this.f9285a.g();
    }

    protected Map<String, Object> q() {
        HashMap hashMap = new HashMap();
        hashMap.putAll(p.c.a(this.f9293i));
        return hashMap;
    }

    public Integer r() {
        com.ironsource.mediationsdk.adunit.smash.a aVar = this.f9285a;
        if (aVar != null) {
            return Integer.valueOf(aVar.h());
        }
        return null;
    }

    protected i t() {
        return this.f9300p;
    }

    protected boolean u() {
        return false;
    }

    public boolean v() {
        return this.f9292h.j();
    }

    public boolean w() {
        return this.f9289e == h.FAILED;
    }

    public boolean x() {
        return this.f9289e == h.LOADED;
    }

    public boolean y() {
        h hVar = this.f9289e;
        return hVar == h.INIT_IN_PROGRESS || hVar == h.LOADING;
    }

    public AtomicBoolean z() {
        return this.f9290f;
    }
}
