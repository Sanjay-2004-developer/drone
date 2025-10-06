package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.C7058k;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.C6991d;
import com.ironsource.mediationsdk.bidding.C6992e;
import com.ironsource.mediationsdk.bidding.CallableC6988a;
import com.ironsource.mediationsdk.events.C7034e;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.C7082m;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.C7142d;
import com.ironsource.mediationsdk.utils.C7151m;
import com.ironsource.mediationsdk.utils.C7154p;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.services.C7304e;
import com.ironsource.services.InterfaceC7301b;
import com.ironsource.services.InterfaceC7302c;
import com.ironsource.services.InterfaceC7303d;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.u0 */
/* loaded from: classes3.dex */
class C7137u0 extends AbstractC7136u implements InterfaceC7157v0, InterfaceC7027e, InterfaceC7164z {

    /* renamed from: A */
    boolean f16688A;

    /* renamed from: B */
    private final InterfaceC7303d f16689B;

    /* renamed from: C */
    private final InterfaceC7303d.a f16690C;

    /* renamed from: e */
    private C7154p f16691e;

    /* renamed from: f */
    private e f16692f;

    /* renamed from: g */
    private final ConcurrentHashMap<String, C7159w0> f16693g;

    /* renamed from: h */
    private CopyOnWriteArrayList<C7159w0> f16694h;

    /* renamed from: i */
    private ConcurrentHashMap<String, C7098p> f16695i;

    /* renamed from: j */
    private ConcurrentHashMap<String, C7058k.a> f16696j;

    /* renamed from: k */
    private C7098p f16697k;

    /* renamed from: l */
    private String f16698l;

    /* renamed from: m */
    private String f16699m;

    /* renamed from: n */
    private JSONObject f16700n;

    /* renamed from: o */
    private int f16701o;

    /* renamed from: p */
    private boolean f16702p;

    /* renamed from: q */
    private final boolean f16703q;

    /* renamed from: r */
    private final long f16704r;

    /* renamed from: s */
    private boolean f16705s;

    /* renamed from: t */
    private C7048h f16706t;

    /* renamed from: u */
    private C7058k f16707u;

    /* renamed from: v */
    private long f16708v;

    /* renamed from: w */
    private long f16709w;

    /* renamed from: x */
    private long f16710x;

    /* renamed from: y */
    private int f16711y;

    /* renamed from: z */
    private String f16712z;

    /* renamed from: com.ironsource.mediationsdk.u0$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ NetworkSettings f16713a;

        /* renamed from: b */
        final /* synthetic */ C7082m f16714b;

        /* renamed from: c */
        final /* synthetic */ String f16715c;

        /* renamed from: d */
        final /* synthetic */ String f16716d;

        a(NetworkSettings networkSettings, C7082m c7082m, String str, String str2) {
            this.f16713a = networkSettings;
            this.f16714b = c7082m;
            this.f16715c = str;
            this.f16716d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7137u0.this.m22528a(this.f16713a, this.f16714b, this.f16715c, this.f16716d);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.u0$b */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7137u0.this.f16699m = "";
            C7137u0.this.f16700n = null;
            if (C7137u0.this.m22560m()) {
                return;
            }
            C7137u0.this.m22526a(2000, (Object[][]) null);
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            C7137u0.this.m22549b(hashMap, arrayList, sb, arrayList2);
            if (C7137u0.this.f16703q) {
                C7137u0.this.m22541a(hashMap, arrayList, sb, arrayList2);
            } else {
                C7137u0.this.m22540a(hashMap, arrayList, sb.toString());
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.u0$c */
    class c implements C6991d.b {

        /* renamed from: a */
        final /* synthetic */ Map f16719a;

        /* renamed from: b */
        final /* synthetic */ StringBuilder f16720b;

        /* renamed from: c */
        final /* synthetic */ List f16721c;

        c(Map map, StringBuilder sb, List list) {
            this.f16719a = map;
            this.f16720b = sb;
            this.f16721c = list;
        }

        @Override // com.ironsource.mediationsdk.bidding.C6991d.b
        /* renamed from: a */
        public void mo21009a(List<C6992e> list, long j2, List<String> list2) {
            C7137u0.this.m22526a(IronSourceConstants.IS_COLLECT_TOKENS_COMPLETED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}});
            for (C6992e c6992e : list) {
                if (c6992e.m21187a() != null) {
                    this.f16719a.put(c6992e.m21189c(), c6992e.m21187a());
                    StringBuilder sb = this.f16720b;
                    sb.append(c6992e.m21190d());
                    sb.append(c6992e.m21189c());
                    sb.append(",");
                    C7137u0 c7137u0 = C7137u0.this;
                    c7137u0.m22524a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_SUCCESS, (C7159w0) c7137u0.f16693g.get(c6992e.m21189c()), new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(c6992e.m21191e())}});
                } else {
                    C7137u0 c7137u02 = C7137u0.this;
                    c7137u02.m22524a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_FAILED, (C7159w0) c7137u02.f16693g.get(c6992e.m21189c()), new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(c6992e.m21191e())}, new Object[]{"reason", c6992e.m21188b()}});
                }
            }
            for (String str : list2) {
                C7137u0 c7137u03 = C7137u0.this;
                c7137u03.m22524a(IronSourceConstants.IS_INSTANCE_COLLECT_TOKEN_TIMED_OUT, (C7159w0) c7137u03.f16693g.get(str), new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}});
            }
            C7137u0.this.m22540a((Map<String, Object>) this.f16719a, (List<String>) this.f16721c, this.f16720b.toString());
        }

        @Override // com.ironsource.mediationsdk.bidding.C6991d.b
        public void onFailure(String str) {
            C7137u0.this.m22526a(IronSourceConstants.IS_COLLECT_TOKENS_FAILED, new Object[][]{new Object[]{"reason", str}});
            C7137u0.this.m22540a((Map<String, Object>) this.f16719a, (List<String>) this.f16721c, this.f16720b.toString());
        }
    }

    /* renamed from: com.ironsource.mediationsdk.u0$d */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7137u0.this.m22558k();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.u0$e */
    enum e {
        STATE_NOT_INITIALIZED,
        STATE_READY_TO_LOAD,
        STATE_AUCTION,
        STATE_LOADING_SMASHES,
        STATE_READY_TO_SHOW,
        STATE_SHOWING
    }

    C7137u0(InterfaceC7302c interfaceC7302c, InterfaceC7301b interfaceC7301b, List<NetworkSettings> list, C7082m c7082m, String str, String str2, int i2, HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        super(hashSet, ironSourceSegment);
        this.f16712z = "";
        this.f16688A = false;
        this.f16689B = interfaceC7302c.mo23948b();
        this.f16690C = interfaceC7301b.mo23947a();
        long time = new Date().getTime();
        m22526a(IronSourceConstants.IS_MANAGER_INIT_STARTED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, IronSourceConstants.PROG_IS_MANAGER_NAME}});
        m22529a(e.STATE_NOT_INITIALIZED);
        ConcurrentHashMap<String, C7159w0> concurrentHashMap = new ConcurrentHashMap<>();
        this.f16693g = concurrentHashMap;
        this.f16694h = new CopyOnWriteArrayList<>();
        this.f16695i = new ConcurrentHashMap<>();
        this.f16696j = new ConcurrentHashMap<>();
        this.f16698l = "";
        this.f16699m = "";
        this.f16700n = null;
        this.f16701o = c7082m.m22015c();
        this.f16702p = c7082m.m22018f();
        this.f16703q = c7082m.m22020h();
        this.f16704r = c7082m.m22021i();
        C7158w m22744a = C7158w.m22744a();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
        m22744a.m22748a(ad_unit, i2);
        C7142d m22019g = c7082m.m22019g();
        this.f16709w = m22019g.m22601k();
        boolean z = m22019g.m22597g() > 0;
        this.f16705s = z;
        if (z) {
            this.f16706t = new C7048h(ad_unit, m22019g, this);
        }
        m22539a(list, c7082m, str, str2);
        this.f16707u = new C7058k(list, m22019g.m22593c());
        this.f16691e = new C7154p(new ArrayList(concurrentHashMap.values()));
        for (C7159w0 c7159w0 : concurrentHashMap.values()) {
            if (c7159w0.m22782r()) {
                c7159w0.m22763t();
            }
        }
        this.f16708v = new Date().getTime();
        m22529a(e.STATE_READY_TO_LOAD);
        m22526a(IronSourceConstants.IS_MANAGER_INIT_ENDED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(new Date().getTime() - time)}});
    }

    public C7137u0(List<NetworkSettings> list, C7082m c7082m, String str, String str2, int i2, HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        this(C7304e.m23953e(), C7304e.m23952d(), list, c7082m, str, str2, i2, hashSet, ironSourceSegment);
    }

    /* renamed from: a */
    private String m22519a(C7098p c7098p) {
        C7159w0 c7159w0 = this.f16693g.get(c7098p.m22208c());
        return (c7159w0 != null ? Integer.toString(c7159w0.m22774g()) : TextUtils.isEmpty(c7098p.m22215j()) ? "1" : "2") + c7098p.m22208c();
    }

    /* renamed from: a */
    private void m22522a(int i2) {
        m22527a(i2, (Object[][]) null, false);
    }

    /* renamed from: a */
    private void m22523a(int i2, C7159w0 c7159w0) {
        m22525a(i2, c7159w0, (Object[][]) null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22524a(int i2, C7159w0 c7159w0, Object[][] objArr) {
        m22525a(i2, c7159w0, objArr, false);
    }

    /* renamed from: a */
    private void m22525a(int i2, C7159w0 c7159w0, Object[][] objArr, boolean z) {
        Map<String, Object> m22778m = c7159w0.m22778m();
        if (!TextUtils.isEmpty(this.f16699m)) {
            m22778m.put("auctionId", this.f16699m);
        }
        JSONObject jSONObject = this.f16700n;
        if (jSONObject != null && jSONObject.length() > 0) {
            m22778m.put("genericParams", this.f16700n);
        }
        if (z && !TextUtils.isEmpty(this.f16698l)) {
            m22778m.put("placement", this.f16698l);
        }
        if (m22551c(i2)) {
            C7034e.m21481i().m21457a(m22778m, this.f16711y, this.f16712z);
        }
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    m22778m.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e2) {
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "IS sendProviderEvent " + Log.getStackTraceString(e2), 3);
            }
        }
        C7034e.m21481i().mo20696a(new C6924b(i2, new JSONObject(m22778m)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22526a(int i2, Object[][] objArr) {
        m22527a(i2, objArr, false);
    }

    /* renamed from: a */
    private void m22527a(int i2, Object[][] objArr, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
        hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
        if (!TextUtils.isEmpty(this.f16699m)) {
            hashMap.put("auctionId", this.f16699m);
        }
        JSONObject jSONObject = this.f16700n;
        if (jSONObject != null && jSONObject.length() > 0) {
            hashMap.put("genericParams", this.f16700n);
        }
        if (z && !TextUtils.isEmpty(this.f16698l)) {
            hashMap.put("placement", this.f16698l);
        }
        if (m22551c(i2)) {
            C7034e.m21481i().m21457a(hashMap, this.f16711y, this.f16712z);
        }
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    hashMap.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e2) {
                m22548b("sendMediationEvent " + e2.getMessage());
            }
        }
        C7034e.m21481i().mo20696a(new C6924b(i2, new JSONObject(hashMap)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22528a(NetworkSettings networkSettings, C7082m c7082m, String str, String str2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(String.format("Start initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
        AbstractAdapter m21228a = C6996d.m21220b().m21228a(networkSettings, networkSettings.getInterstitialSettings(), false);
        if (m21228a != null) {
            C7159w0 c7159w0 = new C7159w0(str, str2, networkSettings, this, c7082m.m22016d(), m21228a);
            this.f16693g.put(c7159w0.mo21080c(), c7159w0);
        }
        ironLog.verbose(String.format("Done initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
    }

    /* renamed from: a */
    private void m22529a(e eVar) {
        this.f16692f = eVar;
        m22548b("state=" + eVar);
    }

    /* renamed from: a */
    private void m22536a(C7159w0 c7159w0, String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "ProgIsManager " + c7159w0.mo21080c() + " : " + str, 0);
    }

    /* renamed from: a */
    private void m22537a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, str, 3);
    }

    /* renamed from: a */
    private void m22538a(List<C7098p> list) {
        this.f16694h.clear();
        this.f16695i.clear();
        this.f16696j.clear();
        StringBuilder sb = new StringBuilder();
        for (C7098p c7098p : list) {
            sb.append(m22519a(c7098p) + ",");
            C7159w0 c7159w0 = this.f16693g.get(c7098p.m22208c());
            if (c7159w0 != null) {
                c7159w0.m22769a(true);
                this.f16694h.add(c7159w0);
                this.f16695i.put(c7159w0.mo21080c(), c7098p);
                this.f16696j.put(c7098p.m22208c(), C7058k.a.ISAuctionPerformanceDidntAttemptToLoad);
            } else {
                m22548b("updateWaterfall() - could not find matching smash for auction response item " + c7098p.m22208c());
            }
        }
        m22548b("updateWaterfall() - next waterfall is " + sb.toString());
        if (sb.length() == 0) {
            m22548b("Updated waterfall is empty");
        }
        m22526a(IronSourceConstants.IS_RESULT_WATERFALL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, sb.toString()}});
    }

    /* renamed from: a */
    private void m22539a(List<NetworkSettings> list, C7082m c7082m, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        Iterator<NetworkSettings> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new a(it.next(), c7082m, str, str2));
        }
        IronSourceThreadManager.INSTANCE.executeTasks(c7082m.m22024l(), c7082m.m22027o(), arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22540a(Map<String, Object> map, List<String> list, String str) {
        if (map.size() == 0 && list.size() == 0) {
            m22526a(IronSourceConstants.IS_AUCTION_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1005}, new Object[]{IronSourceConstants.EVENTS_DURATION, 0}});
            m22548b("makeAuction() failed - No candidates available for auctioning");
            C7158w.m22744a().m22749a(IronSource.AD_UNIT.INTERSTITIAL, new IronSourceError(1005, "No candidates available for auctioning"));
            m22526a(IronSourceConstants.IS_CALLBACK_LOAD_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1005}});
            m22529a(e.STATE_READY_TO_LOAD);
            return;
        }
        m22526a(IronSourceConstants.IS_AUCTION_REQUEST_WATERFALL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, str}});
        int mo23949a = this.f16689B.mo23949a(IronSource.AD_UNIT.INTERSTITIAL);
        C7048h c7048h = this.f16706t;
        if (c7048h != null) {
            c7048h.m21717a(ContextProvider.getInstance().getApplicationContext(), map, list, this.f16707u, mo23949a, this.f16686c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22541a(Map<String, Object> map, List<String> list, StringBuilder sb, List<CallableC6988a> list2) {
        if (list2.isEmpty()) {
            m22540a(map, list, sb.toString());
            return;
        }
        C6991d c6991d = new C6991d();
        c cVar = new c(map, sb, list);
        m22522a(IronSourceConstants.IS_COLLECT_TOKENS);
        c6991d.m21186a(list2, cVar, this.f16704r, TimeUnit.MILLISECONDS);
    }

    /* renamed from: b */
    private void m22542b(int i2) {
        m22527a(i2, (Object[][]) null, true);
    }

    /* renamed from: b */
    private void m22543b(int i2, C7159w0 c7159w0) {
        m22525a(i2, c7159w0, (Object[][]) null, true);
    }

    /* renamed from: b */
    private void m22544b(int i2, C7159w0 c7159w0, Object[][] objArr) {
        m22525a(i2, c7159w0, objArr, true);
    }

    /* renamed from: b */
    private void m22545b(int i2, Object[][] objArr) {
        m22527a(i2, objArr, true);
    }

    /* renamed from: b */
    private void m22547b(C7159w0 c7159w0, String str) {
        m22529a(e.STATE_SHOWING);
        c7159w0.m22766x();
        m22543b(2201, c7159w0);
        this.f16691e.m22718a(c7159w0);
        if (this.f16691e.m22720b(c7159w0)) {
            m22523a(IronSourceConstants.IS_CAP_SESSION, c7159w0);
            IronSourceUtils.sendAutomationLog(c7159w0.mo21080c() + " was session capped");
        }
        C7151m.m22676b(ContextProvider.getInstance().getApplicationContext(), str);
        if (C7151m.m22682e(ContextProvider.getInstance().getApplicationContext(), str)) {
            m22542b(IronSourceConstants.IS_CAP_PLACEMENT);
        }
    }

    /* renamed from: b */
    private void m22548b(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "ProgIsManager " + str, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m22549b(Map<String, Object> map, List<String> list, StringBuilder sb, List<CallableC6988a> list2) {
        for (C7159w0 c7159w0 : this.f16693g.values()) {
            if (m22556h(c7159w0)) {
                if (!c7159w0.m22781p()) {
                    list.add(c7159w0.mo21080c());
                    sb.append(c7159w0.m22774g() + c7159w0.mo21080c() + ",");
                } else if (this.f16703q) {
                    list2.add(new CallableC6988a(c7159w0.m22774g(), c7159w0.mo21080c(), null, c7159w0, null, null));
                } else {
                    try {
                        Map<String, Object> mo21182a = c7159w0.mo21182a((AdData) null);
                        if (mo21182a != null) {
                            map.put(c7159w0.mo21080c(), mo21182a);
                            sb.append(c7159w0.m22774g() + c7159w0.mo21080c() + ",");
                        } else {
                            m22524a(IronSourceConstants.TROUBLESHOOTING_IS_BIDDING_DATA_MISSING, c7159w0, new Object[][]{new Object[]{"reason", "Missing bidding data"}});
                        }
                    } catch (Exception e2) {
                        String str = "prepareAuctionCandidates - exception while calling smash.getBiddingData - " + e2.getMessage();
                        IronLog.INTERNAL.error(str);
                        c7159w0.m22761a(IronSourceConstants.TROUBLESHOOTING_IS_INTERNAL_ERROR, new Object[][]{new Object[]{"reason", str}});
                    } catch (NoClassDefFoundError e3) {
                        String str2 = "prepareAuctionCandidates - error while calling smash.getBiddingData - " + e3.getMessage();
                        IronLog.INTERNAL.error(str2);
                        c7159w0.m22761a(IronSourceConstants.TROUBLESHOOTING_IS_INTERNAL_ERROR, new Object[][]{new Object[]{"reason", str2}});
                    }
                }
            }
        }
    }

    /* renamed from: c */
    private boolean m22551c(int i2) {
        return i2 == 2002 || i2 == 2003 || i2 == 2200 || i2 == 2213 || i2 == 2005 || i2 == 2204 || i2 == 2201 || i2 == 2203 || i2 == 2006 || i2 == 2004 || i2 == 2110 || i2 == 2301 || i2 == 2300 || i2 == 2303;
    }

    /* renamed from: g */
    private List<C7098p> m22554g() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (C7159w0 c7159w0 : this.f16693g.values()) {
            if (!c7159w0.m22781p() && m22556h(c7159w0)) {
                copyOnWriteArrayList.add(new C7098p(c7159w0.mo21080c()));
            }
        }
        return copyOnWriteArrayList;
    }

    /* renamed from: g */
    private void m22555g(C7159w0 c7159w0) {
        String m22215j = this.f16695i.get(c7159w0.mo21080c()).m22215j();
        JSONObject m22206a = this.f16695i.get(c7159w0.mo21080c()).m22206a();
        c7159w0.m22771c(m22215j);
        m22523a(2002, c7159w0);
        c7159w0.m22762a(m22215j, m22206a);
    }

    /* renamed from: h */
    private boolean m22556h(C7159w0 c7159w0) {
        IronLog.INTERNAL.verbose();
        return (c7159w0 == null || c7159w0.m22780o() || this.f16691e.m22720b(c7159w0)) ? false : true;
    }

    /* renamed from: j */
    private void m22557j() {
        if (this.f16694h.isEmpty()) {
            m22529a(e.STATE_READY_TO_LOAD);
            m22526a(IronSourceConstants.IS_CALLBACK_LOAD_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_IS_LOAD_FAILED_NO_CANDIDATES)}, new Object[]{"reason", "Empty waterfall"}});
            C7158w.m22744a().m22749a(IronSource.AD_UNIT.INTERSTITIAL, new IronSourceError(IronSourceError.ERROR_IS_LOAD_FAILED_NO_CANDIDATES, "Empty waterfall"));
            return;
        }
        m22529a(e.STATE_LOADING_SMASHES);
        int i2 = 0;
        for (int i3 = 0; i3 < this.f16694h.size() && i2 < this.f16701o; i3++) {
            C7159w0 c7159w0 = this.f16694h.get(i3);
            if (c7159w0.m22775h()) {
                if (this.f16702p && c7159w0.m22781p()) {
                    if (i2 != 0) {
                        String str = "Advanced Loading: Won't start loading bidder " + c7159w0.mo21080c() + " as a non bidder is being loaded";
                        m22548b(str);
                        IronSourceUtils.sendAutomationLog(str);
                        return;
                    }
                    String str2 = "Advanced Loading: Starting to load bidder " + c7159w0.mo21080c() + ". No other instances will be loaded at the same time.";
                    m22548b(str2);
                    IronSourceUtils.sendAutomationLog(str2);
                    m22555g(c7159w0);
                    return;
                }
                m22555g(c7159w0);
                i2++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m22558k() {
        m22529a(e.STATE_AUCTION);
        AsyncTask.execute(new b());
    }

    /* renamed from: l */
    private void m22559l() {
        List<C7098p> m22554g = m22554g();
        this.f16699m = m22517e();
        m22538a(m22554g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public boolean m22560m() {
        long time = this.f16709w - (new Date().getTime() - this.f16708v);
        if (time <= 0) {
            return false;
        }
        IronLog.INTERNAL.verbose("delaying auction by " + time);
        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new d(), time);
        return true;
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7027e
    /* renamed from: a */
    public void mo20975a(int i2, String str, int i3, String str2, long j2) {
        String str3 = "Auction failed | moving to fallback waterfall (error " + i2 + " - " + str + ")";
        m22548b(str3);
        IronSourceUtils.sendAutomationLog("IS: " + str3);
        this.f16711y = i3;
        this.f16712z = str2;
        this.f16700n = null;
        m22559l();
        if (TextUtils.isEmpty(str)) {
            m22526a(IronSourceConstants.IS_AUCTION_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}});
        } else {
            m22526a(IronSourceConstants.IS_AUCTION_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2)}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}});
        }
        m22557j();
    }

    /* renamed from: a */
    public synchronized void m22561a(Activity activity, String str) {
        e eVar = this.f16692f;
        if (eVar == e.STATE_SHOWING) {
            m22537a("showInterstitial error: can't show ad while an ad is already showing");
            C6986b0.m21137a().m21167a(new IronSourceError(IronSourceError.ERROR_IS_SHOW_CALLED_DURING_SHOW, "showInterstitial error: can't show ad while an ad is already showing"), this.f16687d);
            m22526a(IronSourceConstants.IS_CALLBACK_AD_SHOW_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_IS_SHOW_CALLED_DURING_SHOW)}, new Object[]{"reason", "showInterstitial error: can't show ad while an ad is already showing"}});
            return;
        }
        if (eVar != e.STATE_READY_TO_SHOW) {
            m22548b("showInterstitial() error state=" + this.f16692f.toString());
            m22537a("showInterstitial error: show called while no ads are available");
            C6986b0.m21137a().m21167a(new IronSourceError(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "showInterstitial error: show called while no ads are available"), this.f16687d);
            m22526a(IronSourceConstants.IS_CALLBACK_AD_SHOW_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW)}, new Object[]{"reason", "showInterstitial error: show called while no ads are available"}});
            return;
        }
        if (str == null) {
            m22537a("showInterstitial error: empty default placement");
            C6986b0.m21137a().m21167a(new IronSourceError(1020, "showInterstitial error: empty default placement"), this.f16687d);
            m22526a(IronSourceConstants.IS_CALLBACK_AD_SHOW_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1020}, new Object[]{"reason", "showInterstitial error: empty default placement"}});
            return;
        }
        this.f16698l = str;
        m22545b(2100, activity != null ? new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, IronSourceConstants.EVENTS_INIT_CONTEXT_FLOW}} : null);
        if (C7151m.m22682e(ContextProvider.getInstance().getApplicationContext(), str)) {
            String str2 = "placement " + this.f16698l + " is capped";
            m22537a(str2);
            C6986b0.m21137a().m21167a(new IronSourceError(IronSourceError.ERROR_REACHED_CAP_LIMIT_PER_PLACEMENT, str2), this.f16687d);
            m22545b(IronSourceConstants.IS_CALLBACK_AD_SHOW_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_REACHED_CAP_LIMIT_PER_PLACEMENT)}, new Object[]{"reason", str2}});
            return;
        }
        Iterator<C7159w0> it = this.f16694h.iterator();
        while (it.hasNext()) {
            C7159w0 next = it.next();
            if (next.m22765v()) {
                m22547b(next, str);
                return;
            }
            m22548b("showInterstitial " + next.mo21080c() + " isReadyToShow() == false");
        }
        C6986b0.m21137a().m21167a(ErrorBuilder.buildNoAdsToShowError("Interstitial"), this.f16687d);
        m22545b(IronSourceConstants.IS_CALLBACK_AD_SHOW_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW)}, new Object[]{"reason", "Show Fail - No ads to show"}});
    }

    /* renamed from: a */
    void m22562a(Context context, boolean z) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "Should Track Network State: " + z, 0);
        this.f16688A = z;
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7157v0
    /* renamed from: a */
    public void mo22563a(IronSourceError ironSourceError, C7159w0 c7159w0) {
        m22524a(IronSourceConstants.IS_INSTANCE_INIT_FAILED, c7159w0, new Object[][]{new Object[]{"reason", ironSourceError.getErrorMessage()}});
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7157v0
    /* renamed from: a */
    public void mo22564a(IronSourceError ironSourceError, C7159w0 c7159w0, long j2) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        synchronized (this) {
            m22536a(c7159w0, "onInterstitialAdLoadFailed error=" + ironSourceError.getErrorMessage() + " state=" + this.f16692f.name());
            if (ironSourceError.getErrorCode() == 1158) {
                m22524a(2213, c7159w0, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}});
            } else {
                m22524a(2200, c7159w0, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}});
            }
            if (c7159w0 != null && this.f16696j.containsKey(c7159w0.mo21080c())) {
                this.f16696j.put(c7159w0.mo21080c(), C7058k.a.ISAuctionPerformanceFailedToLoad);
            }
            Iterator<C7159w0> it = this.f16694h.iterator();
            boolean z = false;
            boolean z2 = false;
            while (it.hasNext()) {
                C7159w0 next = it.next();
                if (next.m22775h()) {
                    if (this.f16702p && next.m22781p()) {
                        if (!z && !z2) {
                            String str = "Advanced Loading: Starting to load bidder " + next.mo21080c() + ". No other instances will be loaded at the same time.";
                            m22548b(str);
                            IronSourceUtils.sendAutomationLog(str);
                        }
                        String str2 = "Advanced Loading: Won't start loading bidder " + next.mo21080c() + " as " + (z ? "a non bidder is being loaded" : "a non bidder was already loaded successfully");
                        m22548b(str2);
                        IronSourceUtils.sendAutomationLog(str2);
                    }
                    copyOnWriteArrayList.add(next);
                    if (!this.f16702p || !c7159w0.m22781p() || next.m22781p() || copyOnWriteArrayList.size() >= this.f16701o) {
                        break;
                    }
                } else if (!next.m22764u()) {
                    if (next.m22765v()) {
                        z2 = true;
                    }
                }
                z = true;
            }
            if (copyOnWriteArrayList.size() == 0 && this.f16692f == e.STATE_LOADING_SMASHES && !z) {
                C7158w.m22744a().m22749a(IronSource.AD_UNIT.INTERSTITIAL, new IronSourceError(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "No ads to show"));
                m22526a(IronSourceConstants.IS_CALLBACK_LOAD_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW)}});
                m22529a(e.STATE_READY_TO_LOAD);
            }
        }
        IronLog.INTERNAL.verbose("smashesToLoad.size() = " + copyOnWriteArrayList.size());
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            m22555g((C7159w0) it2.next());
        }
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7157v0
    /* renamed from: a */
    public void mo22565a(C7159w0 c7159w0) {
        synchronized (this) {
            m22536a(c7159w0, "onInterstitialAdOpened");
            m22543b(2005, c7159w0);
            if (this.f16705s) {
                C7098p c7098p = this.f16695i.get(c7159w0.mo21080c());
                if (c7098p != null) {
                    m22511a(c7098p.m22205a(this.f16698l));
                    this.f16706t.m21720a(c7098p, c7159w0.m22774g(), this.f16697k, this.f16698l);
                    this.f16696j.put(c7159w0.mo21080c(), C7058k.a.ISAuctionPerformanceShowedSuccessfully);
                    m22513a(c7098p, this.f16698l);
                } else {
                    String mo21080c = c7159w0.mo21080c();
                    m22548b("onInterstitialAdOpened showing instance " + mo21080c + " missing from waterfall");
                    m22526a(IronSourceConstants.TROUBLESHOOTING_IS_NOTIFICATIONS_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1011}, new Object[]{"reason", "Showing missing " + this.f16692f}, new Object[]{IronSourceConstants.EVENTS_EXT1, mo21080c}});
                }
            }
            C6986b0.m21137a().m21174d(this.f16687d);
        }
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7157v0
    /* renamed from: a */
    public void mo22566a(C7159w0 c7159w0, long j2) {
        synchronized (this) {
            m22536a(c7159w0, "onInterstitialAdReady");
            m22524a(2003, c7159w0, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}});
            if (c7159w0 != null && this.f16696j.containsKey(c7159w0.mo21080c())) {
                this.f16696j.put(c7159w0.mo21080c(), C7058k.a.ISAuctionPerformanceLoadedSuccessfully);
            }
            if (this.f16692f == e.STATE_LOADING_SMASHES) {
                m22529a(e.STATE_READY_TO_SHOW);
                m22526a(2004, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(new Date().getTime() - this.f16710x)}});
                if (this.f16705s) {
                    C7098p c7098p = this.f16695i.get(c7159w0.mo21080c());
                    if (c7098p != null) {
                        m22511a(c7098p.m22205a(""));
                        this.f16706t.m21719a(c7098p, c7159w0.m22774g(), this.f16697k);
                        this.f16706t.m21722a(this.f16694h, this.f16695i, c7159w0.m22774g(), this.f16697k, c7098p);
                    } else {
                        String mo21080c = c7159w0.mo21080c();
                        m22548b("onInterstitialAdReady winner instance " + mo21080c + " missing from waterfall");
                        m22526a(IronSourceConstants.TROUBLESHOOTING_IS_NOTIFICATIONS_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}, new Object[]{"reason", "Loaded missing"}, new Object[]{IronSourceConstants.EVENTS_EXT1, mo21080c}});
                    }
                }
                C6986b0.m21137a().m21175e(this.f16687d);
            }
        }
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7027e
    /* renamed from: a */
    public void mo20987a(List<C7098p> list, String str, C7098p c7098p, JSONObject jSONObject, JSONObject jSONObject2, int i2, long j2, int i3, String str2) {
        this.f16699m = str;
        this.f16697k = c7098p;
        this.f16700n = jSONObject;
        this.f16711y = i2;
        this.f16712z = "";
        if (!TextUtils.isEmpty(str2)) {
            m22526a(88002, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i3)}, new Object[]{"reason", str2}});
        }
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
        m22514a(jSONObject2, ad_unit);
        if (this.f16685b.m22578a(ad_unit)) {
            m22526a(2303, new Object[][]{new Object[]{"auctionId", str}});
            m22529a(e.STATE_READY_TO_LOAD);
            C7158w.m22744a().m22749a(ad_unit, new IronSourceError(IronSourceError.ERROR_AD_UNIT_CAPPED, "Ad unit is capped"));
        } else {
            m22526a(IronSourceConstants.IS_AUCTION_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}});
            m22538a(list);
            m22557j();
        }
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7157v0
    /* renamed from: b */
    public void mo22567b(IronSourceError ironSourceError, C7159w0 c7159w0) {
        C7098p c7098p;
        synchronized (this) {
            if (this.f16705s && (c7098p = this.f16695i.get(c7159w0.mo21080c())) != null) {
                m22511a(c7098p.m22205a(this.f16698l));
            }
            m22536a(c7159w0, "onInterstitialAdShowFailed error=" + ironSourceError.getErrorMessage());
            C6986b0.m21137a().m21167a(ironSourceError, this.f16687d);
            m22544b(2203, c7159w0, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}});
            this.f16696j.put(c7159w0.mo21080c(), C7058k.a.ISAuctionPerformanceFailedToShow);
            m22529a(e.STATE_READY_TO_LOAD);
        }
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7157v0
    /* renamed from: b */
    public void mo22568b(C7159w0 c7159w0) {
        m22523a(IronSourceConstants.IS_INSTANCE_INIT_SUCCESS, c7159w0);
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7157v0
    /* renamed from: c */
    public void mo22569c(C7159w0 c7159w0) {
        synchronized (this) {
            m22536a(c7159w0, "onInterstitialAdClosed");
            InterfaceC7303d interfaceC7303d = this.f16689B;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
            m22544b(2204, c7159w0, new Object[][]{new Object[]{"sessionDepth", Integer.valueOf(interfaceC7303d.mo23949a(ad_unit))}});
            this.f16690C.mo23950b(ad_unit);
            C6986b0.m21137a().m21173c(this.f16687d);
            m22529a(e.STATE_READY_TO_LOAD);
        }
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7157v0
    /* renamed from: d */
    public void mo22570d(C7159w0 c7159w0) {
        m22536a(c7159w0, "onInterstitialAdClicked");
        C6986b0.m21137a().m21171b(this.f16687d);
        m22543b(2006, c7159w0);
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7157v0
    /* renamed from: e */
    public void mo22571e(C7159w0 c7159w0) {
        m22536a(c7159w0, "onInterstitialAdVisible");
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7157v0
    /* renamed from: f */
    public void mo22572f(C7159w0 c7159w0) {
        m22536a(c7159w0, "onInterstitialAdShowSucceeded");
        C6986b0.m21137a().m21176f(this.f16687d);
        m22543b(2202, c7159w0);
    }

    /* renamed from: h */
    public synchronized boolean m22573h() {
        if ((this.f16688A && !IronSourceUtils.isNetworkConnected(ContextProvider.getInstance().getApplicationContext())) || this.f16692f != e.STATE_READY_TO_SHOW) {
            return false;
        }
        Iterator<C7159w0> it = this.f16694h.iterator();
        while (it.hasNext()) {
            if (it.next().m22765v()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public synchronized void m22574i() {
        e eVar = this.f16692f;
        if (eVar == e.STATE_SHOWING) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "loadInterstitial: load cannot be invoked while showing an ad", 3);
            C6986b0.m21137a().m21166a(new IronSourceError(IronSourceError.ERROR_IS_LOAD_DURING_SHOW, "loadInterstitial: load cannot be invoked while showing an ad"));
            return;
        }
        if (eVar == e.STATE_READY_TO_LOAD || eVar == e.STATE_READY_TO_SHOW) {
            C7158w m22744a = C7158w.m22744a();
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
            if (!m22744a.m22751b(ad_unit)) {
                this.f16699m = "";
                this.f16698l = "";
                this.f16700n = null;
                m22509a(ad_unit);
                m22518f();
                m22522a(2001);
                this.f16710x = new Date().getTime();
                if (this.f16705s) {
                    if (!this.f16696j.isEmpty()) {
                        this.f16707u.m21833a(this.f16696j);
                        this.f16696j.clear();
                    }
                    m22558k();
                } else {
                    m22559l();
                    m22557j();
                }
                return;
            }
        }
        m22548b("loadInterstitial: load is already in progress");
    }
}
