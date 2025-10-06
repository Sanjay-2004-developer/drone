package com.ironsource.mediationsdk.adunit.manager;

import android.content.Context;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.InterfaceC6902k;
import com.ironsource.environment.NetworkStateReceiver;
import com.ironsource.environment.thread.AbstractRunnableC6914e;
import com.ironsource.environment.thread.HandlerThreadC6912c;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.C6996d;
import com.ironsource.mediationsdk.C7043g;
import com.ironsource.mediationsdk.C7048h;
import com.ironsource.mediationsdk.C7049h0;
import com.ironsource.mediationsdk.C7050i;
import com.ironsource.mediationsdk.C7058k;
import com.ironsource.mediationsdk.C7096o;
import com.ironsource.mediationsdk.C7098p;
import com.ironsource.mediationsdk.C7158w;
import com.ironsource.mediationsdk.C7162y;
import com.ironsource.mediationsdk.InterfaceC6985b;
import com.ironsource.mediationsdk.InterfaceC7027e;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.adunit.events.C6949d;
import com.ironsource.mediationsdk.adunit.events.C6955j;
import com.ironsource.mediationsdk.adunit.events.EnumC6947b;
import com.ironsource.mediationsdk.adunit.events.InterfaceC6948c;
import com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c;
import com.ironsource.mediationsdk.adunit.waterfall.C6976c;
import com.ironsource.mediationsdk.adunit.waterfall.C6979f;
import com.ironsource.mediationsdk.adunit.waterfall.C6980g;
import com.ironsource.mediationsdk.adunit.waterfall.InterfaceC6977d;
import com.ironsource.mediationsdk.bidding.C6991d;
import com.ironsource.mediationsdk.bidding.C6992e;
import com.ironsource.mediationsdk.bidding.CallableC6988a;
import com.ironsource.mediationsdk.bidding.InterfaceC6989b;
import com.ironsource.mediationsdk.bidding.InterfaceC6990c;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.testSuite.C7126d;
import com.ironsource.mediationsdk.utils.C7139a;
import com.ironsource.mediationsdk.utils.C7143e;
import com.ironsource.mediationsdk.utils.C7151m;
import com.ironsource.mediationsdk.utils.C7153o;
import com.ironsource.mediationsdk.utils.C7154p;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.services.C7304e;
import com.ironsource.services.InterfaceC7303d;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p429h.C8735a;
import p430i.C8736a;
import p431j.InterfaceC8744c;
import p432k.C8747a;
import p435l.AbstractC8841a;

/* renamed from: com.ironsource.mediationsdk.adunit.manager.d */
/* loaded from: classes3.dex */
public abstract class AbstractC6959d<Smash extends AbstractC6970c<?>, Listener extends AdapterAdListener> implements InterfaceC8744c, InterfaceC7027e, InterfaceC6948c, InterfaceC6962g, InterfaceC6902k, InterfaceC6985b, InterfaceC6977d, InterfaceC6989b, InterfaceC6964i {

    /* renamed from: A */
    private AdInfo f15175A;

    /* renamed from: B */
    private C7049h0 f15176B;

    /* renamed from: E */
    private boolean f15179E;

    /* renamed from: F */
    private C7126d f15180F;

    /* renamed from: H */
    private HandlerThreadC6912c f15182H;

    /* renamed from: a */
    protected C6976c<Smash> f15183a;

    /* renamed from: b */
    protected ConcurrentHashMap<String, C7058k.a> f15184b;

    /* renamed from: c */
    protected C7048h f15185c;

    /* renamed from: d */
    protected C7058k f15186d;

    /* renamed from: e */
    protected int f15187e;

    /* renamed from: g */
    protected JSONObject f15189g;

    /* renamed from: h */
    protected C7098p f15190h;

    /* renamed from: i */
    protected Placement f15191i;

    /* renamed from: k */
    private NetworkStateReceiver f15193k;

    /* renamed from: l */
    protected C7154p f15194l;

    /* renamed from: m */
    protected C7143e f15195m;

    /* renamed from: n */
    protected C7143e f15196n;

    /* renamed from: o */
    protected C8736a f15197o;

    /* renamed from: p */
    protected f f15198p;

    /* renamed from: q */
    protected C6956a f15199q;

    /* renamed from: r */
    protected C7162y f15200r;

    /* renamed from: s */
    protected C6949d f15201s;

    /* renamed from: t */
    protected AbstractC8841a f15202t;

    /* renamed from: u */
    protected C7139a f15203u;

    /* renamed from: v */
    protected IronSourceSegment f15204v;

    /* renamed from: z */
    private Boolean f15208z;

    /* renamed from: f */
    protected String f15188f = "";

    /* renamed from: j */
    protected boolean f15192j = false;

    /* renamed from: x */
    protected final Object f15206x = new Object();

    /* renamed from: y */
    private long f15207y = 0;

    /* renamed from: G */
    private AtomicBoolean f15181G = new AtomicBoolean(false);

    /* renamed from: w */
    protected UUID f15205w = UUID.randomUUID();

    /* renamed from: C */
    final InterfaceC7303d f15177C = C7304e.m23953e().mo23948b();

    /* renamed from: D */
    final InterfaceC7303d.a f15178D = C7304e.m23952d().mo23947a();

    /* renamed from: com.ironsource.mediationsdk.adunit.manager.d$a */
    class a extends AbstractRunnableC6914e {
        a() {
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC6914e
        /* renamed from: a */
        public void mo20648a() {
            AbstractC6959d.this.m20965x();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.manager.d$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ NetworkSettings f15210a;

        b(NetworkSettings networkSettings) {
            this.f15210a = networkSettings;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6959d.this.m20957c(this.f15210a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.manager.d$c */
    class c extends TimerTask {
        c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            AbstractC6959d.this.m20967z();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.manager.d$d */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6959d.this.f15189g = new JSONObject();
            AbstractC6959d.this.f15201s.f15151i.m20830a();
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            AbstractC6959d.this.m20953b(hashMap, arrayList, sb, arrayList2);
            if (AbstractC6959d.this.f15197o.getCollectBiddingDataAsyncEnabled()) {
                AbstractC6959d.this.m20949a(hashMap, arrayList, sb, arrayList2);
            } else {
                AbstractC6959d.this.m20948a(hashMap, arrayList, sb.toString());
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.manager.d$e */
    class e implements C6991d.b {

        /* renamed from: a */
        final /* synthetic */ Map f15214a;

        /* renamed from: b */
        final /* synthetic */ StringBuilder f15215b;

        /* renamed from: c */
        final /* synthetic */ List f15216c;

        e(Map map, StringBuilder sb, List list) {
            this.f15214a = map;
            this.f15215b = sb;
            this.f15216c = list;
        }

        @Override // com.ironsource.mediationsdk.bidding.C6991d.b
        /* renamed from: a */
        public void mo21009a(List<C6992e> list, long j2, List<String> list2) {
            AbstractC6959d.this.f15201s.f15150h.m20857a(j2);
            for (C6992e c6992e : list) {
                NetworkSettings m29266a = AbstractC6959d.this.f15197o.m29266a(c6992e.m21189c());
                Map<String, Object> m20943a = AbstractC6959d.this.m20943a(m29266a, C6996d.m21220b().m21234b(m29266a, AbstractC6959d.this.f15197o.getAdUnit(), AbstractC6959d.this.m20999h()));
                if (c6992e.m21187a() != null) {
                    this.f15214a.put(c6992e.m21189c(), c6992e.m21187a());
                    StringBuilder sb = this.f15215b;
                    sb.append(c6992e.m21190d());
                    sb.append(c6992e.m21189c());
                    sb.append(",");
                    AbstractC6959d.this.f15201s.f15150h.m20860a(m20943a, c6992e.m21191e());
                } else {
                    AbstractC6959d.this.f15201s.f15150h.m20861a(m20943a, c6992e.m21191e(), c6992e.m21188b());
                }
            }
            Iterator<String> it = list2.iterator();
            while (it.hasNext()) {
                NetworkSettings m29266a2 = AbstractC6959d.this.f15197o.m29266a(it.next());
                AbstractC6959d.this.f15201s.f15150h.m20862b(AbstractC6959d.this.m20943a(m29266a2, C6996d.m21220b().m21234b(m29266a2, AbstractC6959d.this.f15197o.getAdUnit(), AbstractC6959d.this.m20999h())), j2);
            }
            AbstractC6959d.this.m20948a((Map<String, Object>) this.f15214a, (List<String>) this.f15216c, this.f15215b.toString());
        }

        @Override // com.ironsource.mediationsdk.bidding.C6991d.b
        public void onFailure(String str) {
            AbstractC6959d.this.f15201s.f15150h.m20858a(str);
            AbstractC6959d.this.m20948a((Map<String, Object>) this.f15214a, (List<String>) this.f15216c, this.f15215b.toString());
        }
    }

    /* renamed from: com.ironsource.mediationsdk.adunit.manager.d$f */
    protected enum f {
        NONE,
        READY_TO_LOAD,
        AUCTION,
        LOADING,
        READY_TO_SHOW,
        SHOWING
    }

    public AbstractC6959d(C8736a c8736a, C7049h0 c7049h0, IronSourceSegment ironSourceSegment, boolean z) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("adUnit = " + c8736a.getAdUnit() + ", loading mode = " + c8736a.getLoadingData().m29316a());
        StringBuilder sb = new StringBuilder();
        sb.append(c8736a.getAdUnit());
        sb.append(" initiated object per waterfall mode");
        IronSourceUtils.sendAutomationLog(sb.toString());
        C7143e c7143e = new C7143e();
        this.f15182H = m20939a(c8736a);
        this.f15204v = ironSourceSegment;
        this.f15197o = c8736a;
        this.f15201s = new C6949d(c8736a.getAdUnit(), C6949d.b.MEDIATION, this);
        this.f15202t = mo20913e();
        this.f15199q = new C6956a(this.f15197o.getLoadingData(), this);
        m20978a(f.NONE);
        this.f15176B = c7049h0;
        this.f15183a = new C6976c<>(this.f15197o.getAuctionSettings().m22596f(), this.f15197o.getAuctionSettings().m22599i(), this);
        this.f15201s.f15148f.m20843a(mo20918l(), this.f15197o.getLoadingData().m29316a().toString());
        this.f15184b = new ConcurrentHashMap<>();
        this.f15191i = null;
        mo20968C();
        this.f15189g = new JSONObject();
        if (this.f15197o.m29286r()) {
            this.f15185c = new C7048h(new C7050i(this.f15197o.getAuctionSettings(), z, IronSourceUtils.getSessionId()));
        }
        this.f15186d = new C7058k(this.f15197o.mo29278j(), this.f15197o.getAuctionSettings().m22593c());
        m20964p();
        m20963o();
        this.f15195m = new C7143e();
        m20978a(f.READY_TO_LOAD);
        this.f15200r = new C7162y(c8736a.getAdExpirationInMinutes(), this);
        this.f15203u = new C7139a();
        this.f15201s.f15148f.m20842a(C7143e.m22607a(c7143e));
        if (this.f15197o.getLoadingData().m29320e()) {
            ironLog.verbose("first automatic load");
            m21008w();
        }
    }

    /* renamed from: A */
    private C6980g<Smash> m20935A() {
        IronLog.INTERNAL.verbose();
        return new C6979f(this.f15197o).m21121d(this.f15183a.m21113b());
    }

    /* renamed from: B */
    private void m20936B() {
        this.f15203u.m22577a(this.f15197o.getAdUnit(), false);
    }

    /* renamed from: G */
    private void m20937G() {
        IronLog.INTERNAL.verbose(m20998f());
        synchronized (this.f15206x) {
            f fVar = this.f15198p;
            f fVar2 = f.AUCTION;
            if (fVar == fVar2) {
                return;
            }
            m20978a(fVar2);
            this.f15181G.set(false);
            long m22601k = this.f15197o.getAuctionSettings().m22601k() - C7143e.m22607a(this.f15195m);
            if (m22601k > 0) {
                new Timer().schedule(new c(), m22601k);
            } else {
                m20967z();
            }
        }
    }

    /* renamed from: H */
    private void m20938H() {
        IronLog.INTERNAL.verbose(m20998f());
        m20941a(m20961g(), m21001j());
    }

    /* renamed from: a */
    private HandlerThreadC6912c m20939a(C8736a c8736a) {
        if (c8736a.getThreadPerManager()) {
            return IronSourceThreadManager.INSTANCE.createAndStartThread(String.format("%s_%s", c8736a.getAdUnit().name(), Integer.valueOf(hashCode())));
        }
        if (c8736a.getSharedManagersThread()) {
            return IronSourceThreadManager.INSTANCE.getSharedManagersThread();
        }
        return null;
    }

    /* renamed from: a */
    private Smash m20940a(C7098p c7098p, String str) {
        NetworkSettings m29266a = this.f15197o.m29266a(c7098p.m22208c());
        if (m29266a != null) {
            C6996d.m21220b().m21234b(m29266a, this.f15197o.getAdUnit(), m20999h());
            BaseAdAdapter<?, Listener> m20972a = m20972a(m29266a, this.f15197o.getAdUnit());
            if (m20972a != null) {
                Smash mo20901a = mo20901a(m29266a, m20972a, this.f15177C.mo23949a(this.f15197o.getAdUnit()), str, c7098p);
                this.f15184b.put(c7098p.m22208c(), C7058k.a.ISAuctionPerformanceDidntAttemptToLoad);
                return mo20901a;
            }
            IronLog.INTERNAL.error(m20991b("addSmashToWaterfall - could not load ad adapter for " + m29266a.getProviderInstanceName()));
        } else {
            String str2 = "could not find matching provider settings for auction response item - item = " + c7098p.m22208c() + " state = " + this.f15198p;
            IronLog.INTERNAL.error(m20991b(str2));
            this.f15201s.f15153k.m20870d(str2);
        }
        return null;
    }

    /* renamed from: a */
    private String m20941a(List<C7098p> list, String str) {
        IronLog.INTERNAL.verbose(m20991b("waterfall.size() = " + list.size()));
        this.f15184b.clear();
        StringBuilder sb = new StringBuilder();
        CopyOnWriteArrayList<Smash> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        for (int i2 = 0; i2 < list.size(); i2++) {
            C7098p c7098p = list.get(i2);
            Smash m20940a = m20940a(c7098p, str);
            if (m20940a != null) {
                copyOnWriteArrayList.add(m20940a);
                sb.append(m20973a(c7098p, m20940a.m21089l()));
            }
            if (i2 != list.size() - 1) {
                sb.append(",");
            }
        }
        this.f15183a.m21110a(this.f15197o.getLoadingData().m29316a(), copyOnWriteArrayList, str);
        IronLog.INTERNAL.verbose(m20991b("updateWaterfall() - next waterfall is " + ((Object) sb)));
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Map<String, Object> m20943a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        HashMap hashMap = new HashMap();
        try {
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER, networkSettings.getProviderDefaultInstance());
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, adapterBaseInterface.getAdapterVersion());
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, adapterBaseInterface.getNetworkSDKVersion());
            hashMap.put(IronSourceConstants.EVENTS_SUB_PROVIDER_ID, networkSettings.getSubProviderId());
            hashMap.put("instanceType", Integer.valueOf(networkSettings.getInstanceType(this.f15197o.getAdUnit())));
            hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(m20962m()));
        } catch (Exception e2) {
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.INTERNAL, "getProviderEventData " + networkSettings.getProviderDefaultInstance(), e2);
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m20948a(Map<String, Object> map, List<String> list, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m20991b("auction waterfallString = " + str));
        boolean z = false;
        if (map.size() == 0 && list.size() == 0) {
            ironLog.verbose(m20991b("auction failed - no candidates"));
            this.f15201s.f15151i.m20831a(1005, "No candidates available for auctioning");
            mo20903a(C8735a.m29261e(this.f15197o.getAdUnit()), "no available ad to load", false);
            return;
        }
        this.f15201s.f15151i.m20835b(str);
        if (this.f15185c == null) {
            ironLog.error(m20991b("mAuctionHandler is null"));
            return;
        }
        int mo23949a = this.f15177C.mo23949a(this.f15197o.getAdUnit());
        C7096o c7096o = new C7096o(this.f15197o.getAdUnit());
        c7096o.m22184b(IronSourceUtils.isEncryptedResponse());
        c7096o.m22180a(map);
        c7096o.m22179a(list);
        c7096o.m22176a(this.f15186d);
        c7096o.m22173a(mo23949a);
        c7096o.m22175a(this.f15204v);
        c7096o.m22188d(this.f15179E);
        C7126d c7126d = this.f15180F;
        if (c7126d != null && c7126d.m22441a()) {
            z = true;
        }
        c7096o.m22190e(z);
        mo20904a(ContextProvider.getInstance().getApplicationContext(), c7096o, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m20949a(Map<String, Object> map, List<String> list, StringBuilder sb, List<CallableC6988a> list2) {
        if (list2.isEmpty()) {
            m20948a(map, list, sb.toString());
            return;
        }
        C6991d c6991d = new C6991d();
        e eVar = new e(map, sb, list);
        this.f15201s.f15150h.m20856a();
        c6991d.m21186a(list2, eVar, this.f15197o.getCollectBiddingDataTimeout(), TimeUnit.MILLISECONDS);
    }

    /* renamed from: a */
    private void m20950a(JSONObject jSONObject) {
        this.f15203u.m22577a(this.f15197o.getAdUnit(), jSONObject != null ? jSONObject.optBoolean(C7043g.f15801e, false) : false);
        m20954b(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m20953b(Map<String, Object> map, List<String> list, StringBuilder sb, List<CallableC6988a> list2) {
        StringBuilder sb2;
        String str;
        String sb3;
        StringBuilder sb4;
        for (NetworkSettings networkSettings : this.f15197o.mo29278j()) {
            C7126d c7126d = this.f15180F;
            if (c7126d == null || c7126d.m22442a(networkSettings, this.f15197o.getAdUnit())) {
                if (!this.f15194l.m22720b(new C7153o(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.f15197o.getAdUnit()))) && m20960d(networkSettings)) {
                    AdData mo20900a = mo20900a(networkSettings, (String) null);
                    if (networkSettings.isBidder(this.f15197o.getAdUnit())) {
                        AdapterBaseInterface m21234b = C6996d.m21220b().m21234b(networkSettings, this.f15197o.getAdUnit(), m20999h());
                        if (!(m21234b instanceof InterfaceC6990c)) {
                            if (m21234b == null) {
                                sb2 = new StringBuilder("prepareAuctionCandidates - could not load network adapter ");
                                str = networkSettings.getProviderName();
                            } else {
                                sb2 = new StringBuilder("network adapter ");
                                sb2.append(networkSettings.getProviderName());
                                str = " does not implementing BiddingDataInterface";
                            }
                            sb2.append(str);
                            sb3 = sb2.toString();
                        } else if (this.f15197o.getCollectBiddingDataAsyncEnabled()) {
                            list2.add(new CallableC6988a(networkSettings.getInstanceType(this.f15197o.getAdUnit()), networkSettings.getProviderInstanceName(), mo20900a, (InterfaceC6990c) m21234b, this, networkSettings));
                        } else {
                            try {
                                Map<String, Object> mo21182a = ((InterfaceC6990c) m21234b).mo21182a(mo20900a);
                                if (mo21182a != null) {
                                    map.put(networkSettings.getProviderInstanceName(), mo21182a);
                                    sb.append(networkSettings.getInstanceType(this.f15197o.getAdUnit()));
                                    sb.append(networkSettings.getProviderInstanceName());
                                    sb.append(",");
                                } else {
                                    this.f15201s.f15153k.m20866a(m20943a(networkSettings, m21234b), "Missing bidding data");
                                }
                            } catch (Exception e2) {
                                e = e2;
                                sb4 = new StringBuilder("prepareAuctionCandidates - exception while calling networkAdapter.getBiddingData - ");
                                sb4.append(e.getMessage());
                                sb3 = sb4.toString();
                                IronLog.INTERNAL.error(sb3);
                                this.f15201s.f15153k.m20869c(sb3);
                            } catch (NoClassDefFoundError e3) {
                                e = e3;
                                sb4 = new StringBuilder("prepareAuctionCandidates - error while calling networkAdapter.getBiddingData - ");
                                sb4.append(e.getMessage());
                                sb3 = sb4.toString();
                                IronLog.INTERNAL.error(sb3);
                                this.f15201s.f15153k.m20869c(sb3);
                            }
                        }
                        this.f15201s.f15153k.m20869c(sb3);
                    } else {
                        list.add(networkSettings.getProviderInstanceName());
                        sb.append(networkSettings.getInstanceType(this.f15197o.getAdUnit()));
                        sb.append(networkSettings.getProviderInstanceName());
                        sb.append(",");
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private void m20954b(JSONObject jSONObject) {
        int i2;
        try {
            if (jSONObject == null) {
                this.f15197o.m29270b(false);
                IronLog.INTERNAL.verbose(m20991b("loading configuration from auction response is null, using the following: " + this.f15197o.m29287s()));
                return;
            }
            try {
                if (jSONObject.has(C7043g.f15820n0) && (i2 = jSONObject.getInt(C7043g.f15820n0)) > 0) {
                    this.f15197o.m29267a(i2);
                }
                if (jSONObject.has(C7043g.f15822o0)) {
                    this.f15197o.m29268a(jSONObject.getBoolean(C7043g.f15822o0));
                }
                this.f15197o.m29270b(jSONObject.optBoolean(C7043g.f15824p0, false));
            } catch (JSONException e2) {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("failed to update loading configuration for" + this.f15197o.getAdUnit() + " Error: " + e2.getMessage());
                ironLog.verbose(m20991b(this.f15197o.m29287s()));
            }
        } finally {
            IronLog.INTERNAL.verbose(m20991b(this.f15197o.m29287s()));
        }
    }

    /* renamed from: b */
    private boolean m20955b(EnumC6947b enumC6947b) {
        return (enumC6947b == EnumC6947b.INIT_STARTED || enumC6947b == EnumC6947b.LOAD_AD || enumC6947b == EnumC6947b.AUCTION_REQUEST || enumC6947b == EnumC6947b.AUCTION_REQUEST_WATERFALL || enumC6947b == EnumC6947b.AUCTION_FAILED_NO_CANDIDATES || enumC6947b == EnumC6947b.COLLECT_TOKEN || enumC6947b == EnumC6947b.COLLECT_TOKENS_COMPLETED || enumC6947b == EnumC6947b.COLLECT_TOKENS_FAILED || enumC6947b == EnumC6947b.INSTANCE_COLLECT_TOKEN || enumC6947b == EnumC6947b.INSTANCE_COLLECT_TOKEN_SUCCESS || enumC6947b == EnumC6947b.INSTANCE_COLLECT_TOKEN_FAILED || enumC6947b == EnumC6947b.INSTANCE_COLLECT_TOKEN_TIMED_OUT) ? false : true;
    }

    /* renamed from: b */
    private boolean m20956b(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        if (this.f15183a.m21111a(adapterBaseInterface, this.f15197o.getAdUnit(), networkSettings.getProviderInstanceName())) {
            return false;
        }
        return networkSettings.shouldEarlyInit() || networkSettings.isIronSource() || networkSettings.isBidder(this.f15197o.getAdUnit());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m20957c(NetworkSettings networkSettings) {
        IronLog.INTERNAL.verbose(m20991b(String.format("Start initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName())));
        AdData mo20900a = mo20900a(networkSettings, this.f15197o.getUserId());
        AdapterBaseInterface m21234b = C6996d.m21220b().m21234b(networkSettings, this.f15197o.getAdUnit(), m20999h());
        if (m21234b != null) {
            try {
                m21234b.init(mo20900a, ContextProvider.getInstance().getApplicationContext(), null);
            } catch (Exception e2) {
                this.f15201s.f15153k.m20869c("initProvider - exception while calling networkAdapter.init with " + networkSettings.getProviderName() + " - " + e2);
            }
        }
        IronLog.INTERNAL.verbose(m20991b(String.format("Done initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName())));
    }

    /* renamed from: c */
    private boolean m20958c(EnumC6947b enumC6947b) {
        return enumC6947b == EnumC6947b.LOAD_AD_SUCCESS || enumC6947b == EnumC6947b.LOAD_AD_FAILED || enumC6947b == EnumC6947b.LOAD_AD_FAILED_WITH_REASON || enumC6947b == EnumC6947b.AUCTION_SUCCESS || enumC6947b == EnumC6947b.AUCTION_FAILED || enumC6947b == EnumC6947b.AD_UNIT_CAPPED;
    }

    /* renamed from: c */
    private boolean m20959c(boolean z) {
        Boolean bool = this.f15208z;
        if (bool == null) {
            return false;
        }
        return (z && !bool.booleanValue() && mo20934q()) || (!z && this.f15208z.booleanValue());
    }

    /* renamed from: d */
    private boolean m20960d(NetworkSettings networkSettings) {
        AdapterBaseInterface m21234b = C6996d.m21220b().m21234b(networkSettings, this.f15197o.getAdUnit(), m20999h());
        if (m21234b instanceof AdapterSettingsInterface) {
            return this.f15183a.m21112a(this.f15197o.getLoadingData().m29316a(), networkSettings.getProviderInstanceName(), networkSettings.getProviderTypeForReflection(), ((AdapterSettingsInterface) m21234b).getLoadWhileShowSupportedState(networkSettings), m21234b, this.f15197o.getAdUnit());
        }
        return false;
    }

    /* renamed from: g */
    private List<C7098p> m20961g() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (NetworkSettings networkSettings : this.f15197o.mo29278j()) {
            if (!networkSettings.isBidder(this.f15197o.getAdUnit()) && m20960d(networkSettings)) {
                C7153o c7153o = new C7153o(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.f15197o.getAdUnit()));
                if (!this.f15194l.m22720b(c7153o)) {
                    copyOnWriteArrayList.add(new C7098p(c7153o.mo21080c()));
                }
            }
        }
        return copyOnWriteArrayList;
    }

    /* renamed from: m */
    private int m20962m() {
        return 1;
    }

    /* renamed from: o */
    private void m20963o() {
        IronLog.INTERNAL.verbose(m20998f());
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings networkSettings : this.f15197o.mo29278j()) {
            if (m20956b(networkSettings, C6996d.m21220b().m21234b(networkSettings, this.f15197o.getAdUnit(), m20999h()))) {
                arrayList.add(new b(networkSettings));
            }
        }
        IronSourceThreadManager.INSTANCE.executeTasks(this.f15197o.getProvidersParallelInit(), this.f15197o.getWaitUntilAllProvidersFinishInit(), arrayList);
    }

    /* renamed from: p */
    private void m20964p() {
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings networkSettings : this.f15197o.mo29278j()) {
            arrayList.add(new C7153o(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.f15197o.getAdUnit())));
        }
        this.f15194l = new C7154p(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public void m20965x() {
        f fVar;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m20998f());
        synchronized (this.f15206x) {
            if (this.f15197o.getLoadingData().m29320e() && this.f15194l.m22719a()) {
                ironLog.verbose(m20991b("all smashes are capped"));
                mo20903a(C8735a.m29257a(this.f15197o.getAdUnit()), "all smashes are capped", false);
                return;
            }
            C8747a.a m29316a = this.f15197o.getLoadingData().m29316a();
            C8747a.a aVar = C8747a.a.AUTOMATIC_LOAD_WHILE_SHOW;
            if (m29316a != aVar && this.f15198p == f.SHOWING) {
                IronLog.API.error(m20991b("load cannot be invoked while showing an ad"));
                IronSourceError ironSourceError = new IronSourceError(C8735a.m29260d(this.f15197o.getAdUnit()), "load cannot be invoked while showing an ad");
                if (this.f15197o.getLoadingData().m29321f()) {
                    mo20982a(ironSourceError, mo20919r());
                } else {
                    this.f15202t.mo29370a(false, (AdInfo) null);
                }
                return;
            }
            if (this.f15197o.getLoadingData().m29316a() != aVar && (((fVar = this.f15198p) != f.READY_TO_LOAD && fVar != f.READY_TO_SHOW) || C7158w.m22744a().m22751b(this.f15197o.getAdUnit()))) {
                IronLog.API.error(m20991b("load is already in progress"));
                return;
            }
            this.f15189g = new JSONObject();
            m20936B();
            if (mo20919r()) {
                this.f15201s.f15149g.m20844a();
            } else {
                this.f15201s.f15149g.m20850a(mo21003n());
            }
            this.f15196n = new C7143e();
            if (this.f15197o.m29286r()) {
                if (!this.f15184b.isEmpty()) {
                    this.f15186d.m21833a(this.f15184b);
                    this.f15184b.clear();
                }
                m20937G();
            } else {
                m20978a(f.LOADING);
            }
            if (this.f15197o.m29286r()) {
                return;
            }
            ironLog.verbose(m20991b("auction disabled"));
            m20938H();
            m20966y();
        }
    }

    /* renamed from: y */
    private void m20966y() {
        C6980g<Smash> m20935A = m20935A();
        if (m20935A.m21124c()) {
            mo20903a(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "Mediation No fill", false);
        }
        Iterator<Smash> it = m20935A.m21122a().iterator();
        while (it.hasNext()) {
            it.next().m21071D();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z */
    public void m20967z() {
        IronLog.INTERNAL.verbose(m20998f());
        AsyncTask.execute(new d());
    }

    /* renamed from: C */
    protected void mo20968C() {
        C7158w.m22744a().m22748a(this.f15197o.getAdUnit(), this.f15197o.getDelayLoadFailure());
    }

    /* renamed from: D */
    protected boolean mo20969D() {
        return true;
    }

    /* renamed from: E */
    protected boolean m20970E() {
        return true;
    }

    /* renamed from: F */
    public void m20971F() {
        Iterator<NetworkSettings> it = this.f15197o.mo29278j().iterator();
        while (it.hasNext()) {
            C6996d.m21220b().m21234b(it.next(), this.f15197o.getAdUnit(), m20999h());
        }
    }

    /* renamed from: a */
    protected BaseAdAdapter<?, Listener> m20972a(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit) {
        BaseAdAdapter<?, Listener> baseAdAdapter = (BaseAdAdapter<?, Listener>) C6996d.m21220b().m21229a(networkSettings, ad_unit, m20999h());
        if (baseAdAdapter != null) {
            return baseAdAdapter;
        }
        return null;
    }

    /* renamed from: a */
    protected AdData mo20900a(NetworkSettings networkSettings, String str) {
        return AdData.createAdDataForNetworkAdapter(mo20909b(networkSettings), this.f15197o.getAdUnit(), str);
    }

    /* renamed from: a */
    protected abstract Smash mo20901a(NetworkSettings networkSettings, BaseAdAdapter<?, Listener> baseAdAdapter, int i2, String str, C7098p c7098p);

    /* renamed from: a */
    protected String m20973a(C7098p c7098p, int i2) {
        return String.format("%s%s", Integer.valueOf(i2), c7098p.m22208c());
    }

    /* renamed from: a */
    public Map<String, Object> mo20818a(EnumC6947b enumC6947b) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
        hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
        JSONObject jSONObject = this.f15189g;
        if (jSONObject != null && jSONObject.length() > 0) {
            hashMap.put("genericParams", this.f15189g);
        }
        hashMap.put("sessionDepth", Integer.valueOf(this.f15177C.mo23949a(this.f15197o.getAdUnit())));
        if (m20958c(enumC6947b)) {
            hashMap.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(this.f15187e));
            if (!TextUtils.isEmpty(this.f15188f)) {
                hashMap.put(IronSourceConstants.AUCTION_FALLBACK, this.f15188f);
            }
        }
        if (m20955b(enumC6947b) && !TextUtils.isEmpty(this.f15183a.m21114c())) {
            hashMap.put("auctionId", this.f15183a.m21114c());
        }
        return hashMap;
    }

    /* renamed from: a */
    public void mo20902a() {
        IronLog.INTERNAL.verbose(m20998f());
        m21008w();
    }

    @Override // com.ironsource.mediationsdk.adunit.waterfall.InterfaceC6977d
    /* renamed from: a */
    public void mo20974a(int i2) {
        this.f15201s.f15153k.m20883q("waterfalls hold too many with size = " + i2);
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7027e
    /* renamed from: a */
    public void mo20975a(int i2, String str, int i3, String str2, long j2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m20998f());
        if (!m21006u()) {
            String str3 = "unexpected auction fail - error = " + i2 + ", " + str + " state = " + this.f15198p;
            ironLog.error(m20991b(str3));
            this.f15201s.f15153k.m20871e(str3);
            return;
        }
        String str4 = "Auction failed | moving to fallback waterfall (error " + i2 + " - " + str + ")";
        ironLog.verbose(m20991b(str4));
        IronSourceUtils.sendAutomationLog(mo20917i() + ": " + str4);
        this.f15187e = i3;
        this.f15188f = str2;
        this.f15189g = new JSONObject();
        m20938H();
        this.f15201s.f15151i.m20832a(j2, i2, str);
        m20978a(f.LOADING);
        m20966y();
    }

    /* renamed from: a */
    protected void mo20903a(int i2, String str, boolean z) {
        m20978a(f.READY_TO_LOAD);
        IronLog.INTERNAL.verbose(m20991b("errorCode = " + i2 + ", errorReason = " + str));
        if (this.f15197o.getLoadingData().m29321f()) {
            if (!z) {
                this.f15201s.f15149g.m20848a(C7143e.m22607a(this.f15196n), i2, str);
            }
            mo20982a(new IronSourceError(i2, str), false);
        } else {
            if (!z) {
                this.f15201s.f15153k.m20867b(i2, str);
            }
            m20995b(false);
        }
        this.f15199q.m20891c();
    }

    /* renamed from: a */
    protected void mo20904a(Context context, C7096o c7096o, InterfaceC7027e interfaceC7027e) {
        C7048h c7048h = this.f15185c;
        if (c7048h != null) {
            c7048h.m21716a(context, c7096o, interfaceC7027e);
        } else {
            IronLog.INTERNAL.error(m20991b("mAuctionHandler is null"));
        }
    }

    /* renamed from: a */
    public void m20976a(Context context, boolean z) {
        IronLog.INTERNAL.verbose(m20991b("track = " + z));
        try {
            this.f15192j = z;
            if (z) {
                if (this.f15193k == null) {
                    this.f15193k = new NetworkStateReceiver(context, this);
                }
                context.getApplicationContext().registerReceiver(this.f15193k, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            } else if (this.f15193k != null) {
                context.getApplicationContext().unregisterReceiver(this.f15193k);
            }
        } catch (Exception e2) {
            IronLog.INTERNAL.error("Got an error from receiver with message: " + e2.getMessage());
        }
    }

    /* renamed from: a */
    public void m20977a(IronSourceSegment ironSourceSegment) {
        this.f15204v = ironSourceSegment;
    }

    /* renamed from: a */
    protected void m20978a(f fVar) {
        synchronized (this.f15206x) {
            this.f15198p = fVar;
        }
    }

    @Override // p431j.InterfaceC8744c
    /* renamed from: a */
    public void mo20979a(AbstractC6970c<?> abstractC6970c) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m20991b(abstractC6970c.m21088k()));
        this.f15201s.f15152j.m20812e(m21002k());
        this.f15183a.m21109a(abstractC6970c);
        this.f15194l.m22718a(abstractC6970c);
        if (this.f15194l.m22720b(abstractC6970c)) {
            ironLog.verbose(m20991b(abstractC6970c.mo21080c() + " was session capped"));
            abstractC6970c.m21073M();
            IronSourceUtils.sendAutomationLog(abstractC6970c.mo21080c() + " was session capped");
        }
        C7151m.m22670a(ContextProvider.getInstance().getApplicationContext(), m21002k(), this.f15197o.getAdUnit());
        if (C7151m.m22677b(ContextProvider.getInstance().getApplicationContext(), m21002k(), this.f15197o.getAdUnit())) {
            ironLog.verbose(m20991b("placement " + m21002k() + " is capped"));
            this.f15201s.f15152j.m20816i(m21002k());
        }
        this.f15178D.mo23950b(this.f15197o.getAdUnit());
        if (this.f15197o.m29286r()) {
            C7098p m21086i = abstractC6970c.m21086i();
            this.f15185c.m21720a(m21086i, abstractC6970c.m21089l(), this.f15190h, m21002k());
            this.f15184b.put(abstractC6970c.mo21080c(), C7058k.a.ISAuctionPerformanceShowedSuccessfully);
            if (mo20969D()) {
                m20994b(m21086i, m21002k());
            }
        }
        mo20915g(abstractC6970c);
        if (this.f15197o.getLoadingData().m29320e()) {
            m20995b(false);
        }
        this.f15199q.m20894f();
    }

    /* renamed from: a */
    protected void mo20980a(AbstractC6970c<?> abstractC6970c, AdInfo adInfo) {
        this.f15202t.mo29374c(adInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    @Override // p431j.InterfaceC8744c
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo20981a(com.ironsource.mediationsdk.logger.IronSourceError r7, com.ironsource.mediationsdk.adunit.smash.bases.AbstractC6970c<?> r8) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.adunit.manager.AbstractC6959d.mo20981a(com.ironsource.mediationsdk.logger.IronSourceError, com.ironsource.mediationsdk.adunit.smash.bases.c):void");
    }

    /* renamed from: a */
    protected void mo20982a(IronSourceError ironSourceError, boolean z) {
        C7158w.m22744a().m22750b(this.f15197o.getAdUnit(), ironSourceError, z);
    }

    @Override // com.ironsource.mediationsdk.bidding.InterfaceC6989b
    /* renamed from: a */
    public void mo20983a(NetworkSettings networkSettings) {
        AdapterBaseInterface m21234b = C6996d.m21220b().m21234b(networkSettings, this.f15197o.getAdUnit(), m20999h());
        if (m21234b != null) {
            this.f15201s.f15150h.m20859a(m20943a(networkSettings, m21234b));
        }
    }

    /* renamed from: a */
    public void m20984a(C7126d c7126d) {
        this.f15180F = c7126d;
        this.f15179E = c7126d != null;
        this.f15208z = null;
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.InterfaceC6964i
    /* renamed from: a */
    public void mo20985a(Runnable runnable) {
        HandlerThreadC6912c handlerThreadC6912c = this.f15182H;
        if (handlerThreadC6912c != null) {
            handlerThreadC6912c.m20645a(runnable);
        }
    }

    @Override // com.ironsource.mediationsdk.bidding.InterfaceC6989b
    /* renamed from: a */
    public void mo20986a(String str) {
        this.f15201s.f15153k.m20869c(str);
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7027e
    /* renamed from: a */
    public void mo20987a(List<C7098p> list, String str, C7098p c7098p, JSONObject jSONObject, JSONObject jSONObject2, int i2, long j2, int i3, String str2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m20998f());
        if (!m21006u()) {
            ironLog.error(m20991b("unexpected auction success for auctionId - " + str + " state = " + this.f15198p));
            C6955j c6955j = this.f15201s.f15153k;
            StringBuilder sb = new StringBuilder("unexpected auction success, state = ");
            sb.append(this.f15198p);
            c6955j.m20872f(sb.toString());
            return;
        }
        this.f15188f = "";
        this.f15187e = i2;
        this.f15190h = c7098p;
        this.f15189g = jSONObject;
        if (!TextUtils.isEmpty(str2)) {
            this.f15201s.f15153k.m20863a(i3, str2);
        }
        m20950a(jSONObject2);
        if (this.f15203u.m22578a(this.f15197o.getAdUnit())) {
            this.f15201s.f15151i.m20834a(str);
            mo20903a(IronSourceError.ERROR_AD_UNIT_CAPPED, "Ad unit is capped", true);
            return;
        }
        String m20941a = m20941a(list, str);
        this.f15201s.f15151i.m20833a(j2, this.f15197o.m29287s());
        this.f15201s.f15151i.m20836c(m20941a);
        m20978a(f.LOADING);
        m20966y();
    }

    /* renamed from: a */
    protected void m20988a(AbstractC8841a abstractC8841a) {
        this.f15202t = abstractC8841a;
    }

    @Override // com.ironsource.environment.InterfaceC6902k
    /* renamed from: a */
    public void mo20608a(boolean z) {
        if (!this.f15192j || this.f15197o.getLoadingData().m29321f()) {
            return;
        }
        IronLog.INTERNAL.verbose("network availability changed to - " + z);
        if (m20959c(z)) {
            m20989a(z, false, (AbstractC6970c<?>) null);
        }
    }

    /* renamed from: a */
    protected void m20989a(boolean z, boolean z2, AbstractC6970c<?> abstractC6970c) {
        synchronized (this.f15206x) {
            Boolean bool = this.f15208z;
            if (bool == null || bool.booleanValue() != z) {
                this.f15208z = Boolean.valueOf(z);
                long j2 = 0;
                if (this.f15207y != 0) {
                    j2 = new Date().getTime() - this.f15207y;
                }
                this.f15207y = new Date().getTime();
                this.f15201s.f15149g.m20851a(z, j2, z2);
                AdInfo m21083f = abstractC6970c != null ? abstractC6970c.m21083f() : this.f15175A;
                this.f15175A = m21083f;
                AbstractC8841a abstractC8841a = this.f15202t;
                if (!z) {
                    m21083f = null;
                }
                abstractC8841a.mo29370a(z, m21083f);
            }
        }
    }

    /* renamed from: a */
    protected boolean m20990a(f fVar, f fVar2) {
        boolean z;
        synchronized (this.f15206x) {
            if (this.f15198p == fVar) {
                this.f15198p = fVar2;
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: b */
    protected String m20991b(String str) {
        String name = this.f15197o.getAdUnit().name();
        if (TextUtils.isEmpty(str)) {
            return name;
        }
        return name + " - " + str;
    }

    /* renamed from: b */
    protected abstract JSONObject mo20909b(NetworkSettings networkSettings);

    @Override // com.ironsource.mediationsdk.InterfaceC6985b
    /* renamed from: b */
    public void mo20992b() {
        if (this.f15197o.getLoadingData().m29320e()) {
            m20978a(f.READY_TO_LOAD);
            m20995b(true);
            m21008w();
        }
    }

    @Override // p431j.InterfaceC8744c
    /* renamed from: b */
    public void mo20993b(AbstractC6970c<?> abstractC6970c) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m20991b(abstractC6970c.m21088k()));
        if (!abstractC6970c.m21085h().equals(this.f15183a.m21114c())) {
            ironLog.error(m20991b("invoked from " + abstractC6970c.mo21080c() + " with state = " + this.f15198p + " auctionId: " + abstractC6970c.m21085h() + " and the current id is " + this.f15183a.m21114c()));
            C6955j c6955j = this.f15201s.f15153k;
            StringBuilder sb = new StringBuilder("onAdLoadSuccess invoked with state = ");
            sb.append(this.f15198p);
            c6955j.m20877k(sb.toString());
            return;
        }
        if (this.f15197o.getCom.ironsource.mediationsdk.g.p0 java.lang.String()) {
            List<Smash> m21113b = this.f15183a.m21113b();
            C6979f c6979f = new C6979f(this.f15197o);
            boolean m21117a = c6979f.m21117a(abstractC6970c, m21113b);
            synchronized (this.f15206x) {
                if (m21117a) {
                    if (m21004s()) {
                        m21000i(abstractC6970c);
                    }
                }
                if (c6979f.m21118a(m21113b)) {
                    m21000i(c6979f.m21120c(m21113b));
                }
            }
        }
        this.f15184b.put(abstractC6970c.mo21080c(), C7058k.a.ISAuctionPerformanceLoadedSuccessfully);
        if (m20990a(f.LOADING, f.READY_TO_SHOW)) {
            long m22607a = C7143e.m22607a(this.f15196n);
            if (mo20919r()) {
                this.f15201s.f15149g.m20846a(m22607a);
            } else {
                this.f15201s.f15149g.m20849a(m22607a, mo21003n());
            }
            if (this.f15197o.getLoadingData().m29320e()) {
                this.f15200r.m22786a(0L);
            }
            if (!this.f15197o.getCom.ironsource.mediationsdk.g.p0 java.lang.String()) {
                m21000i(abstractC6970c);
            }
            mo20916h(abstractC6970c);
        }
    }

    /* renamed from: b */
    protected void m20994b(C7098p c7098p, String str) {
        if (c7098p == null) {
            IronLog.INTERNAL.error(m20991b("reportImpressionDataToPublisher - no auctionResponseItem or listener"));
            C6949d c6949d = this.f15201s;
            if (c6949d != null) {
                c6949d.f15153k.m20869c("reportImpressionDataToPublisher - no auctionResponseItem or listener");
                return;
            }
            return;
        }
        ImpressionData m22205a = c7098p.m22205a(str);
        if (m22205a != null) {
            for (ImpressionDataListener impressionDataListener : new HashSet(this.f15176B.m21735a())) {
                IronLog.CALLBACK.info(m20991b("onImpressionSuccess " + impressionDataListener.getClass().getSimpleName() + ": " + m22205a));
                impressionDataListener.onImpressionSuccess(m22205a);
            }
        }
    }

    /* renamed from: b */
    protected void m20995b(boolean z) {
        m20989a(false, z, (AbstractC6970c<?>) null);
    }

    @Override // com.ironsource.mediationsdk.adunit.manager.InterfaceC6964i
    /* renamed from: c */
    public boolean mo20996c() {
        return this.f15197o.getThreadPerManager() || this.f15197o.getSharedManagersThread();
    }

    /* renamed from: e */
    protected abstract AbstractC8841a mo20913e();

    @Override // p431j.InterfaceC8744c
    /* renamed from: e */
    public void mo20997e(AbstractC6970c<?> abstractC6970c) {
        IronLog.INTERNAL.verbose(m20991b(abstractC6970c.m21088k()));
        this.f15201s.f15152j.m20804a(m21002k());
        this.f15202t.mo29369a(this.f15191i, abstractC6970c.m21083f());
    }

    /* renamed from: f */
    protected String m20998f() {
        return m20991b((String) null);
    }

    /* renamed from: g */
    protected void mo20915g(AbstractC6970c<?> abstractC6970c) {
        this.f15202t.mo29375d(abstractC6970c.m21083f());
    }

    /* renamed from: h */
    public UUID m20999h() {
        return this.f15205w;
    }

    /* renamed from: h */
    protected void mo20916h(AbstractC6970c<?> abstractC6970c) {
        if (this.f15197o.getLoadingData().m29321f()) {
            mo20980a(abstractC6970c, abstractC6970c.m21083f());
        } else {
            m20989a(true, false, abstractC6970c);
        }
    }

    /* renamed from: i */
    protected abstract String mo20917i();

    /* renamed from: i */
    protected void m21000i(AbstractC6970c<?> abstractC6970c) {
        if (this.f15197o.m29286r() && this.f15181G.compareAndSet(false, true)) {
            C7098p m21086i = abstractC6970c.m21086i();
            this.f15185c.m21719a(m21086i, abstractC6970c.m21089l(), this.f15190h);
            ArrayList<String> arrayList = new ArrayList<>();
            ConcurrentHashMap<String, C7098p> concurrentHashMap = new ConcurrentHashMap<>();
            for (Smash smash : this.f15183a.m21113b()) {
                arrayList.add(smash.mo21080c());
                concurrentHashMap.put(smash.mo21080c(), smash.m21086i());
            }
            this.f15185c.m21721a(arrayList, concurrentHashMap, abstractC6970c.m21089l(), this.f15190h, m21086i);
        }
    }

    /* renamed from: j */
    protected String m21001j() {
        return "fallback_" + System.currentTimeMillis();
    }

    /* renamed from: k */
    protected String m21002k() {
        Placement placement = this.f15191i;
        return placement == null ? "" : placement.getPlacementName();
    }

    /* renamed from: l */
    abstract String mo20918l();

    /* renamed from: n */
    protected boolean mo21003n() {
        return false;
    }

    /* renamed from: q */
    protected boolean mo20934q() {
        return false;
    }

    /* renamed from: r */
    protected abstract boolean mo20919r();

    /* renamed from: s */
    protected boolean m21004s() {
        boolean z;
        synchronized (this.f15206x) {
            f fVar = this.f15198p;
            z = fVar == f.LOADING || fVar == f.READY_TO_SHOW;
        }
        return z;
    }

    /* renamed from: t */
    protected boolean m21005t() {
        boolean z;
        synchronized (this.f15206x) {
            z = this.f15198p == f.READY_TO_SHOW;
        }
        return z;
    }

    /* renamed from: u */
    protected boolean m21006u() {
        boolean z;
        synchronized (this.f15206x) {
            z = this.f15198p == f.AUCTION;
        }
        return z;
    }

    /* renamed from: v */
    protected boolean m21007v() {
        boolean z;
        synchronized (this.f15206x) {
            z = this.f15198p == f.LOADING;
        }
        return z;
    }

    /* renamed from: w */
    public void m21008w() {
        if (mo20996c()) {
            mo20985a(new a());
        } else {
            m20965x();
        }
    }
}
