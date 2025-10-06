package com.ironsource.mediationsdk.adunit.smash.bases;

import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.AbstractRunnableC6914e;
import com.ironsource.mediationsdk.C7043g;
import com.ironsource.mediationsdk.C7098p;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.adunit.events.C6949d;
import com.ironsource.mediationsdk.adunit.events.EnumC6947b;
import com.ironsource.mediationsdk.adunit.events.InterfaceC6948c;
import com.ironsource.mediationsdk.adunit.manager.InterfaceC6964i;
import com.ironsource.mediationsdk.adunit.smash.C6966a;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.C7070a;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.timer.C7135c;
import com.ironsource.mediationsdk.utils.C7143e;
import com.ironsource.mediationsdk.utils.C7154p;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import p429h.C8735a;
import p431j.InterfaceC8744c;
import p441p.C8903c;

/* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.c */
/* loaded from: classes3.dex */
public abstract class AbstractC6970c<Listener extends InterfaceC8744c> implements NetworkInitializationListener, C7135c.a, InterfaceC6948c, AdapterAdListener, C7154p.a {

    /* renamed from: a */
    protected C6966a f15248a;

    /* renamed from: b */
    protected Listener f15249b;

    /* renamed from: c */
    protected BaseAdAdapter<?, AdapterAdListener> f15250c;

    /* renamed from: d */
    protected C6949d f15251d;

    /* renamed from: e */
    protected h f15252e;

    /* renamed from: g */
    protected Placement f15254g;

    /* renamed from: h */
    protected C7070a f15255h;

    /* renamed from: i */
    protected JSONObject f15256i;

    /* renamed from: j */
    protected String f15257j;

    /* renamed from: k */
    protected AdData f15258k;

    /* renamed from: l */
    protected Long f15259l;

    /* renamed from: m */
    protected C7143e f15260m;

    /* renamed from: o */
    private final C7098p f15262o;

    /* renamed from: p */
    private final InterfaceC6964i f15263p;

    /* renamed from: f */
    private AtomicBoolean f15253f = new AtomicBoolean(false);

    /* renamed from: n */
    private C7135c f15261n = new C7135c(TimeUnit.SECONDS.toMillis(m21069s()));

    /* renamed from: q */
    protected final Object f15264q = new Object();

    /* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.c$a */
    class a extends AbstractRunnableC6914e {
        a() {
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC6914e
        /* renamed from: a */
        public void mo20648a() {
            AbstractC6970c.this.m21056K();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.c$b */
    class b extends AbstractRunnableC6914e {
        b() {
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC6914e
        /* renamed from: a */
        public void mo20648a() {
            AbstractC6970c.this.m21055J();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.c$c */
    class c extends AbstractRunnableC6914e {

        /* renamed from: a */
        final /* synthetic */ int f15267a;

        /* renamed from: b */
        final /* synthetic */ String f15268b;

        c(int i2, String str) {
            this.f15267a = i2;
            this.f15268b = str;
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC6914e
        /* renamed from: a */
        public void mo20648a() {
            AbstractC6970c.this.m21057a(this.f15267a, this.f15268b);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.c$d */
    class d extends AbstractRunnableC6914e {
        d() {
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC6914e
        /* renamed from: a */
        public void mo20648a() {
            AbstractC6970c.this.m21053H();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.c$e */
    class e extends AbstractRunnableC6914e {

        /* renamed from: a */
        final /* synthetic */ AdapterErrorType f15271a;

        /* renamed from: b */
        final /* synthetic */ int f15272b;

        /* renamed from: c */
        final /* synthetic */ String f15273c;

        e(AdapterErrorType adapterErrorType, int i2, String str) {
            this.f15271a = adapterErrorType;
            this.f15272b = i2;
            this.f15273c = str;
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC6914e
        /* renamed from: a */
        public void mo20648a() {
            AbstractC6970c.this.m21058a(this.f15271a, this.f15272b, this.f15273c);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.c$f */
    class f extends AbstractRunnableC6914e {
        f() {
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC6914e
        /* renamed from: a */
        public void mo20648a() {
            AbstractC6970c.this.m21054I();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.c$g */
    class g extends AbstractRunnableC6914e {
        g() {
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC6914e
        /* renamed from: a */
        public void mo20648a() {
            AbstractC6970c.this.m21052G();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.smash.bases.c$h */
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
    public AbstractC6970c(InterfaceC6964i interfaceC6964i, C6966a c6966a, BaseAdAdapter<?, ?> baseAdAdapter, C7070a c7070a, C7098p c7098p, Listener listener) {
        this.f15248a = c6966a;
        this.f15249b = listener;
        this.f15251d = new C6949d(c6966a.m21017a(), C6949d.b.PROVIDER, this);
        this.f15255h = c7070a;
        this.f15256i = c7070a.m21883c();
        this.f15250c = baseAdAdapter;
        this.f15262o = c7098p;
        this.f15263p = interfaceC6964i;
        m21076a(h.NONE);
    }

    /* renamed from: C */
    private boolean m21050C() {
        return this.f15252e == h.INIT_IN_PROGRESS;
    }

    /* renamed from: E */
    private void m21051E() {
        IronLog.INTERNAL.verbose(m21081d());
        m21076a(h.LOADING);
        m21077a(false);
        try {
            this.f15261n.m22507a((C7135c.a) this);
            mo21026F();
        } catch (Throwable th) {
            String str = "unexpected error while calling adapter.loadAd() - " + th.getMessage() + " - state = " + this.f15252e;
            IronLog.INTERNAL.error(m21074a(str));
            C6949d c6949d = this.f15251d;
            if (c6949d != null) {
                c6949d.f15153k.m20869c(str);
            }
            onAdLoadFailed(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, 510, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G */
    public void m21052G() {
        IronLog.INTERNAL.verbose(m21081d());
        C6949d c6949d = this.f15251d;
        if (c6949d != null) {
            c6949d.f15152j.m20804a(m21087j());
        }
        this.f15249b.mo20997e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public void m21053H() {
        boolean z;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m21081d());
        C7135c c7135c = this.f15261n;
        if (c7135c != null) {
            c7135c.m22508e();
        }
        synchronized (this.f15264q) {
            h hVar = this.f15252e;
            z = false;
            if (hVar == h.LOADING) {
                long m22607a = C7143e.m22607a(this.f15260m);
                ironLog.verbose(m21074a("Load duration = " + m22607a));
                if (this.f15251d != null) {
                    if (mo21031u()) {
                        this.f15251d.f15149g.m20846a(m22607a);
                    } else {
                        this.f15251d.f15149g.m20849a(m22607a, false);
                    }
                }
                m21076a(h.LOADED);
                z = mo21027N();
            } else if (hVar != h.FAILED) {
                ironLog.error(m21074a(String.format("unexpected load success for %s, state - %s", m21088k(), this.f15252e)));
                String format = String.format("unexpected load success, state - %s", this.f15252e);
                if (this.f15251d != null) {
                    if (mo21031u()) {
                        this.f15251d.f15153k.m20880n(format);
                    } else {
                        this.f15251d.f15153k.m20877k(format);
                    }
                }
            }
        }
        if (z) {
            this.f15249b.mo20993b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public void m21054I() {
        IronLog.INTERNAL.verbose(m21081d());
        m21076a(h.SHOWING);
        C6949d c6949d = this.f15251d;
        if (c6949d != null) {
            c6949d.f15152j.m20812e(m21087j());
        }
        this.f15249b.mo20979a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m21055J() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m21081d());
        if (m21050C()) {
            C7135c c7135c = this.f15261n;
            if (c7135c != null) {
                c7135c.m22508e();
            }
            m21076a(h.READY_TO_LOAD);
            m21051E();
            return;
        }
        if (this.f15252e == h.FAILED) {
            return;
        }
        ironLog.error(m21074a(String.format("unexpected init success for %s, state - %s", m21088k(), this.f15252e)));
        if (this.f15251d != null) {
            this.f15251d.f15153k.m20875i(String.format("unexpected init success, state - %s", this.f15252e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void m21056K() {
        long m22607a = C7143e.m22607a(this.f15260m);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m21074a("Load duration = " + m22607a + ", state = " + this.f15252e + ", isBidder = " + m21096v()));
        synchronized (this.f15264q) {
            if (!m21099y()) {
                ironLog.error(m21074a(String.format("unexpected timeout for %s, state - %s, error - %s", m21088k(), this.f15252e, 1025)));
                if (this.f15251d != null) {
                    this.f15251d.f15153k.m20882p(String.format("unexpected timeout, state - %s, error - %s", this.f15252e, 1025));
                }
            } else {
                m21076a(h.FAILED);
                C6949d c6949d = this.f15251d;
                if (c6949d != null) {
                    c6949d.f15149g.m20847a(m22607a, 1025);
                    this.f15251d.f15149g.m20848a(m22607a, 1025, "time out");
                }
                this.f15249b.mo20981a(ErrorBuilder.buildLoadFailedError("time out"), this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m21057a(int i2, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m21074a("error = " + i2 + ", " + str));
        if (m21050C()) {
            C7135c c7135c = this.f15261n;
            if (c7135c != null) {
                c7135c.m22508e();
            }
            m21076a(h.FAILED);
            m21059a(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, i2, str, C7143e.m22607a(this.f15260m));
            this.f15249b.mo20981a(new IronSourceError(i2, str), this);
            return;
        }
        if (this.f15252e == h.FAILED) {
            return;
        }
        ironLog.error(m21074a(String.format("unexpected init failed for %s, state - %s, error - %s, %s", m21088k(), this.f15252e, Integer.valueOf(i2), str)));
        if (this.f15251d != null) {
            this.f15251d.f15153k.m20874h(String.format("unexpected init failed, state - %s, error - %s, %s", this.f15252e, Integer.valueOf(i2), str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m21058a(AdapterErrorType adapterErrorType, int i2, String str) {
        long m22607a = C7143e.m22607a(this.f15260m);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m21074a("Load duration = " + m22607a + ", error = " + i2 + ", " + str));
        C7135c c7135c = this.f15261n;
        if (c7135c != null) {
            c7135c.m22508e();
        }
        synchronized (this.f15264q) {
            h hVar = this.f15252e;
            if (hVar == h.LOADING) {
                m21059a(adapterErrorType, i2, str, m22607a);
                m21076a(h.FAILED);
                this.f15249b.mo20981a(new IronSourceError(i2, str), this);
                return;
            }
            if (hVar == h.FAILED) {
                m21059a(adapterErrorType, i2, str, m22607a);
                return;
            }
            if (hVar == h.LOADED && adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_AD_EXPIRED) {
                this.f15259l = Long.valueOf(System.currentTimeMillis());
                ironLog.error(m21074a(String.format("ad expired for %s, state = %s", this.f15255h.m21886f(), this.f15252e)));
                C6949d c6949d = this.f15251d;
                if (c6949d != null) {
                    c6949d.f15153k.m20865a(String.format("ad expired, state = %s", this.f15252e));
                }
                return;
            }
            ironLog.error(m21074a(String.format("unexpected load failed for %s, state - %s, error - %s, %s", m21088k(), this.f15252e, Integer.valueOf(i2), str)));
            String format = String.format("unexpected load failed, state - %s, error - %s, %s", this.f15252e, Integer.valueOf(i2), str);
            if (this.f15251d != null) {
                if (mo21031u()) {
                    this.f15251d.f15153k.m20879m(format);
                } else if (this.f15248a.m21017a() != IronSource.AD_UNIT.REWARDED_VIDEO || this.f15252e != h.SHOWING) {
                    this.f15251d.f15153k.m20876j(format);
                }
            }
        }
    }

    /* renamed from: a */
    private void m21059a(AdapterErrorType adapterErrorType, int i2, String str, long j2) {
        if (this.f15251d != null) {
            if (adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL) {
                if (mo21031u()) {
                    this.f15251d.f15149g.m20855c(j2, i2);
                    return;
                } else {
                    this.f15251d.f15149g.m20853b(j2, i2);
                    return;
                }
            }
            if (TextUtils.isEmpty(str)) {
                this.f15251d.f15149g.m20847a(j2, i2);
            } else if (mo21031u()) {
                this.f15251d.f15149g.m20854b(j2, i2, str);
            } else {
                this.f15251d.f15149g.m20848a(j2, i2, str);
            }
        }
    }

    /* renamed from: b */
    private boolean m21064b(EnumC6947b enumC6947b) {
        return enumC6947b == EnumC6947b.LOAD_AD || enumC6947b == EnumC6947b.LOAD_AD_SUCCESS || enumC6947b == EnumC6947b.LOAD_AD_FAILED || enumC6947b == EnumC6947b.LOAD_AD_FAILED_WITH_REASON || enumC6947b == EnumC6947b.LOAD_AD_NO_FILL || enumC6947b == EnumC6947b.AD_OPENED || enumC6947b == EnumC6947b.AD_CLOSED || enumC6947b == EnumC6947b.SHOW_AD || enumC6947b == EnumC6947b.SHOW_AD_FAILED || enumC6947b == EnumC6947b.AD_CLICKED || enumC6947b == EnumC6947b.AD_REWARDED;
    }

    /* renamed from: o */
    private int m21068o() {
        return 1;
    }

    /* renamed from: s */
    private int m21069s() {
        C7098p c7098p = this.f15262o;
        if (c7098p == null) {
            return this.f15248a.m21022f();
        }
        Integer m22210e = c7098p.m22210e();
        int m21022f = (m22210e == null || m22210e.intValue() <= 0) ? this.f15248a.m21022f() : m22210e.intValue();
        IronLog.INTERNAL.verbose(m21074a("Load timeout for " + this.f15262o.m22208c() + " - " + m21022f + " seconds"));
        return m21022f;
    }

    /* renamed from: A */
    public boolean mo21045A() {
        return m21098x();
    }

    /* renamed from: B */
    public boolean m21070B() {
        return this.f15252e == h.SHOWING;
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface] */
    /* renamed from: D */
    public void m21071D() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m21081d());
        C7098p m21086i = m21086i();
        String m22215j = m21086i.m22215j();
        Map<String, Object> m29413a = C8903c.m29413a(m21086i.m22206a());
        m29413a.put("adUnit", this.f15248a.m21017a());
        m21079b(m22215j);
        try {
            boolean z = false;
            if (mo21031u()) {
                this.f15251d.f15149g.m20844a();
            } else {
                this.f15251d.f15149g.m20850a(false);
            }
            this.f15259l = null;
            this.f15260m = new C7143e();
            this.f15258k = mo21029a(m22215j, m29413a);
            synchronized (this.f15264q) {
                if (this.f15252e != h.NONE) {
                    z = true;
                } else {
                    m21076a(h.INIT_IN_PROGRESS);
                }
            }
            if (z) {
                String str = "loadAd - incorrect state while loading, state = " + this.f15252e;
                ironLog.error(m21074a(str));
                this.f15251d.f15153k.m20869c(str);
                onInitFailed(C8735a.m29259c(this.f15248a.m21017a()), str);
                return;
            }
            this.f15261n.m22507a((C7135c.a) this);
            ?? networkAdapter = this.f15250c.getNetworkAdapter();
            if (networkAdapter != 0) {
                networkAdapter.init(this.f15258k, ContextProvider.getInstance().getApplicationContext(), this);
                return;
            }
            String str2 = "loadAd - network adapter not available " + m21088k();
            ironLog.error(m21074a(str2));
            onInitFailed(C8735a.m29259c(this.f15248a.m21017a()), str2);
        } catch (Throwable th) {
            String str3 = "loadAd - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(m21074a(str3));
            C6949d c6949d = this.f15251d;
            if (c6949d != null) {
                c6949d.f15153k.m20869c(str3);
            }
            onInitFailed(C8735a.m29259c(this.f15248a.m21017a()), str3);
        }
    }

    /* renamed from: F */
    protected void mo21026F() {
        Object obj = this.f15250c;
        if (obj instanceof AdapterAdFullScreenInterface) {
            ((AdapterAdFullScreenInterface) obj).loadAd(this.f15258k, ContextProvider.getInstance().getCurrentActiveActivity(), this);
        } else {
            IronLog.INTERNAL.error(m21074a("adapter not instance of AdapterAdFullScreenInterface"));
        }
    }

    /* renamed from: L */
    public void m21072L() {
        BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.f15250c;
        if (baseAdAdapter != null) {
            try {
                baseAdAdapter.releaseMemory();
                this.f15250c = null;
            } catch (Exception e2) {
                String str = "Exception while calling adapter.releaseMemory() from " + this.f15255h.m21886f() + " - " + e2.getMessage() + " - state = " + this.f15252e;
                IronLog.INTERNAL.error(m21074a(str));
                this.f15251d.f15153k.m20869c(str);
            }
        }
        C6949d c6949d = this.f15251d;
        if (c6949d != null) {
            c6949d.m20828f();
            this.f15251d = null;
        }
        C7135c c7135c = this.f15261n;
        if (c7135c != null) {
            c7135c.m22503d();
            this.f15261n = null;
        }
    }

    /* renamed from: M */
    public void m21073M() {
        IronLog.INTERNAL.verbose(m21081d());
        C6949d c6949d = this.f15251d;
        if (c6949d != null) {
            c6949d.f15152j.m20802a();
        }
    }

    /* renamed from: N */
    protected boolean mo21027N() {
        return true;
    }

    /* renamed from: a */
    protected AdData mo21029a(String str, Map<String, Object> map) {
        return new AdData(str, m21093q(), mo21030a(map));
    }

    /* renamed from: a */
    protected String m21074a(String str) {
        String str2 = this.f15248a.m21017a().name() + " - " + m21088k() + " - state = " + this.f15252e;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str2 + " - " + str;
    }

    /* JADX WARN: Type inference failed for: r2v15, types: [com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface] */
    /* JADX WARN: Type inference failed for: r2v16, types: [com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface] */
    /* renamed from: a */
    public Map<String, Object> mo20818a(EnumC6947b enumC6947b) {
        HashMap hashMap = new HashMap();
        try {
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.f15250c;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, baseAdAdapter != null ? baseAdAdapter.getNetworkAdapter().getAdapterVersion() : "");
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter2 = this.f15250c;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, baseAdAdapter2 != null ? baseAdAdapter2.getNetworkAdapter().getNetworkSDKVersion() : "");
        } catch (Exception unused) {
            IronLog.INTERNAL.error(m21074a("could not get adapter version for event data" + m21088k()));
        }
        hashMap.put(IronSourceConstants.EVENTS_SUB_PROVIDER_ID, this.f15255h.m21889i());
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER, this.f15255h.m21881a());
        hashMap.put("instanceType", Integer.valueOf(m21089l()));
        hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(m21068o()));
        if (!TextUtils.isEmpty(this.f15257j)) {
            hashMap.put(IronSourceConstants.EVENTS_DYNAMIC_DEMAND_SOURCE_ID, this.f15257j);
        }
        hashMap.put("sessionDepth", m21094r());
        if (this.f15248a.m21021e() != null && this.f15248a.m21021e().length() > 0) {
            hashMap.put("genericParams", this.f15248a.m21021e());
        }
        if (!TextUtils.isEmpty(this.f15248a.m21019c())) {
            hashMap.put("auctionId", this.f15248a.m21019c());
        }
        if (m21064b(enumC6947b)) {
            hashMap.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(this.f15248a.m21020d()));
            if (!TextUtils.isEmpty(this.f15248a.m21018b())) {
                hashMap.put(IronSourceConstants.AUCTION_FALLBACK, this.f15248a.m21018b());
            }
        }
        if (!TextUtils.isEmpty(this.f15248a.m21023g().getCustomNetwork())) {
            hashMap.put(IronSourceConstants.EVENTS_CUSTOM_NETWORK_FIELD, this.f15248a.m21023g().getCustomNetwork());
        }
        return hashMap;
    }

    /* renamed from: a */
    protected Map<String, Object> mo21030a(Map<String, Object> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("userId", this.f15248a.m21025i());
        return map;
    }

    @Override // com.ironsource.mediationsdk.timer.C7135c.a
    /* renamed from: a */
    public void mo21075a() {
        if (this.f15263p.mo20996c()) {
            this.f15263p.mo20985a(new a());
        } else {
            m21056K();
        }
    }

    /* renamed from: a */
    protected void m21076a(h hVar) {
        this.f15252e = hVar;
    }

    /* renamed from: a */
    public void m21077a(boolean z) {
        this.f15253f.set(z);
    }

    @Override // com.ironsource.mediationsdk.utils.C7154p.a
    /* renamed from: b */
    public int mo21078b() {
        return this.f15255h.m21885e();
    }

    /* renamed from: b */
    public void m21079b(String str) {
        this.f15257j = C7043g.m21499c().m21518d(str);
    }

    @Override // com.ironsource.mediationsdk.utils.C7154p.a
    /* renamed from: c */
    public String mo21080c() {
        return this.f15255h.m21886f();
    }

    /* renamed from: d */
    protected String m21081d() {
        return m21074a((String) null);
    }

    /* renamed from: e */
    public Long m21082e() {
        return this.f15259l;
    }

    /* renamed from: f */
    public AdInfo m21083f() {
        return new AdInfo(this.f15262o.m22205a(m21087j()));
    }

    /* renamed from: g */
    public IronSource.AD_UNIT m21084g() {
        return this.f15248a.m21017a();
    }

    /* renamed from: h */
    public String m21085h() {
        return this.f15248a.m21019c();
    }

    /* renamed from: i */
    public C7098p m21086i() {
        return this.f15262o;
    }

    /* renamed from: j */
    protected String m21087j() {
        Placement placement = this.f15254g;
        return placement == null ? "" : placement.getPlacementName();
    }

    /* renamed from: k */
    public String m21088k() {
        return String.format("%s %s", mo21080c(), Integer.valueOf(hashCode()));
    }

    /* renamed from: l */
    public int m21089l() {
        return this.f15255h.m21884d();
    }

    /* renamed from: m */
    public String m21090m() {
        return this.f15255h.m21888h().isMultipleInstances() ? this.f15255h.m21888h().getProviderTypeForReflection() : this.f15255h.m21886f();
    }

    /* renamed from: n */
    public String m21091n() {
        return this.f15255h.m21887g();
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdClicked() {
        if (this.f15263p.mo20996c()) {
            this.f15263p.mo20985a(new g());
        } else {
            m21052G();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadFailed(AdapterErrorType adapterErrorType, int i2, String str) {
        if (this.f15263p.mo20996c()) {
            this.f15263p.mo20985a(new e(adapterErrorType, i2, str));
        } else {
            m21058a(adapterErrorType, i2, str);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadSuccess() {
        if (this.f15263p.mo20996c()) {
            this.f15263p.mo20985a(new d());
        } else {
            m21053H();
        }
    }

    public void onAdOpened() {
        if (this.f15263p.mo20996c()) {
            this.f15263p.mo20985a(new f());
        } else {
            m21054I();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
    public void onInitFailed(int i2, String str) {
        if (this.f15263p.mo20996c()) {
            this.f15263p.mo20985a(new c(i2, str));
        } else {
            m21057a(i2, str);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
    public void onInitSuccess() {
        if (this.f15263p.mo20996c()) {
            this.f15263p.mo20985a(new b());
        } else {
            m21055J();
        }
    }

    /* renamed from: p */
    public NetworkSettings m21092p() {
        return this.f15248a.m21023g();
    }

    /* renamed from: q */
    protected Map<String, Object> m21093q() {
        HashMap hashMap = new HashMap();
        hashMap.putAll(C8903c.m29413a(this.f15256i));
        return hashMap;
    }

    /* renamed from: r */
    public Integer m21094r() {
        C6966a c6966a = this.f15248a;
        if (c6966a != null) {
            return Integer.valueOf(c6966a.m21024h());
        }
        return null;
    }

    /* renamed from: t */
    protected InterfaceC6964i m21095t() {
        return this.f15263p;
    }

    /* renamed from: u */
    protected boolean mo21031u() {
        return false;
    }

    /* renamed from: v */
    public boolean m21096v() {
        return this.f15255h.m21890j();
    }

    /* renamed from: w */
    public boolean m21097w() {
        return this.f15252e == h.FAILED;
    }

    /* renamed from: x */
    public boolean m21098x() {
        return this.f15252e == h.LOADED;
    }

    /* renamed from: y */
    public boolean m21099y() {
        h hVar = this.f15252e;
        return hVar == h.INIT_IN_PROGRESS || hVar == h.LOADING;
    }

    /* renamed from: z */
    public AtomicBoolean m21100z() {
        return this.f15253f;
    }
}
