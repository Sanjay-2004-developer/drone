package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.InterfaceC6902k;
import com.ironsource.environment.NetworkStateReceiver;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.eventsmodule.C6924b;
import com.ironsource.mediationsdk.C7058k;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.C6991d;
import com.ironsource.mediationsdk.bidding.C6992e;
import com.ironsource.mediationsdk.bidding.CallableC6988a;
import com.ironsource.mediationsdk.events.C7038i;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.C7091v;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.C7142d;
import com.ironsource.mediationsdk.utils.C7151m;
import com.ironsource.mediationsdk.utils.C7154p;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import p441p.C8904d;

/* renamed from: com.ironsource.mediationsdk.i0 */
/* loaded from: classes3.dex */
class C7051i0 extends AbstractC7136u implements InterfaceC7059k0, InterfaceC6987b1, InterfaceC7027e, InterfaceC6942a0, InterfaceC6902k, InterfaceC6985b {

    /* renamed from: A */
    private long f15962A;

    /* renamed from: B */
    private Boolean f15963B;

    /* renamed from: C */
    private final Object f15964C;

    /* renamed from: D */
    private C7162y f15965D;

    /* renamed from: E */
    private final boolean f15966E;

    /* renamed from: F */
    private final long f15967F;

    /* renamed from: e */
    private C7061l0 f15968e;

    /* renamed from: f */
    private ConcurrentHashMap<String, C7098p> f15969f;

    /* renamed from: g */
    private ConcurrentHashMap<String, C7058k.a> f15970g;

    /* renamed from: h */
    private C7098p f15971h;

    /* renamed from: i */
    private C7058k f15972i;

    /* renamed from: j */
    private C7048h f15973j;

    /* renamed from: k */
    private JSONObject f15974k;

    /* renamed from: l */
    private C6943a1 f15975l;

    /* renamed from: m */
    private boolean f15976m;

    /* renamed from: n */
    private long f15977n;

    /* renamed from: o */
    private String f15978o;

    /* renamed from: p */
    private int f15979p;

    /* renamed from: q */
    private NetworkStateReceiver f15980q;

    /* renamed from: r */
    private boolean f15981r;

    /* renamed from: s */
    private final ConcurrentHashMap<String, C7057j0> f15982s;

    /* renamed from: t */
    private C7154p f15983t;

    /* renamed from: u */
    private int f15984u;

    /* renamed from: v */
    private String f15985v;

    /* renamed from: w */
    private int f15986w;

    /* renamed from: x */
    private boolean f15987x;

    /* renamed from: y */
    private boolean f15988y;

    /* renamed from: z */
    private e f15989z;

    /* renamed from: com.ironsource.mediationsdk.i0$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ NetworkSettings f15990a;

        /* renamed from: b */
        final /* synthetic */ C7091v f15991b;

        /* renamed from: c */
        final /* synthetic */ String f15992c;

        /* renamed from: d */
        final /* synthetic */ String f15993d;

        a(NetworkSettings networkSettings, C7091v c7091v, String str, String str2) {
            this.f15990a = networkSettings;
            this.f15991b = c7091v;
            this.f15992c = str;
            this.f15993d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7051i0.this.m21758a(this.f15990a, this.f15991b, this.f15992c, this.f15993d);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.i0$b */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C7051i0.this.m21783j();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.i0$c */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7051i0.this.m21778d("makeAuction()");
            C7051i0.this.f15977n = new Date().getTime();
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            C7051i0.this.m21769b(hashMap, arrayList, sb, arrayList2);
            if (C7051i0.this.f15966E) {
                C7051i0.this.m21763a(hashMap, arrayList, sb, arrayList2);
            } else {
                C7051i0.this.m21762a(hashMap, arrayList, sb.toString());
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.i0$d */
    class d implements C6991d.b {

        /* renamed from: a */
        final /* synthetic */ Map f15997a;

        /* renamed from: b */
        final /* synthetic */ StringBuilder f15998b;

        /* renamed from: c */
        final /* synthetic */ List f15999c;

        d(Map map, StringBuilder sb, List list) {
            this.f15997a = map;
            this.f15998b = sb;
            this.f15999c = list;
        }

        @Override // com.ironsource.mediationsdk.bidding.C6991d.b
        /* renamed from: a */
        public void mo21009a(List<C6992e> list, long j2, List<String> list2) {
            C7051i0.this.m21773c(IronSourceConstants.RV_COLLECT_TOKENS_COMPLETED, C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}}));
            for (C6992e c6992e : list) {
                C7057j0 c7057j0 = (C7057j0) C7051i0.this.f15982s.get(c6992e.m21189c());
                if (c6992e.m21187a() != null) {
                    this.f15997a.put(c6992e.m21189c(), c6992e.m21187a());
                    StringBuilder sb = this.f15998b;
                    sb.append(c6992e.m21190d());
                    sb.append(c6992e.m21189c());
                    sb.append(",");
                    if (c7057j0 != null) {
                        c7057j0.m21819a(1021, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(c6992e.m21191e())}});
                    }
                } else if (c7057j0 != null) {
                    c7057j0.m21819a(1022, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(c6992e.m21191e())}, new Object[]{"reason", c6992e.m21188b()}});
                }
            }
            Iterator<String> it = list2.iterator();
            while (it.hasNext()) {
                C7057j0 c7057j02 = (C7057j0) C7051i0.this.f15982s.get(it.next());
                if (c7057j02 != null) {
                    c7057j02.m21819a(1023, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}});
                }
            }
            C7051i0.this.m21762a((Map<String, Object>) this.f15997a, (List<String>) this.f15999c, this.f15998b.toString());
        }

        @Override // com.ironsource.mediationsdk.bidding.C6991d.b
        public void onFailure(String str) {
            C7051i0.this.m21773c(IronSourceConstants.RV_COLLECT_TOKENS_FAILED, C8904d.m29419a(new Object[][]{new Object[]{"reason", str}}));
            C7051i0.this.m21762a((Map<String, Object>) this.f15997a, (List<String>) this.f15999c, this.f15998b.toString());
        }
    }

    /* renamed from: com.ironsource.mediationsdk.i0$e */
    private enum e {
        RV_STATE_INITIATING,
        RV_STATE_AUCTION_IN_PROGRESS,
        RV_STATE_NOT_LOADED,
        RV_STATE_LOADING_SMASHES,
        RV_STATE_READY_TO_SHOW
    }

    public C7051i0(List<NetworkSettings> list, C7091v c7091v, String str, String str2, HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        super(hashSet, ironSourceSegment);
        this.f15978o = "";
        this.f15981r = false;
        this.f15984u = 1;
        this.f15964C = new Object();
        long time = new Date().getTime();
        m21773c(IronSourceConstants.RV_MANAGER_INIT_STARTED, C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, IronSourceConstants.LWS_RV_MANAGER_NAME}}));
        m21750a(e.RV_STATE_INITIATING);
        this.f15963B = null;
        this.f15986w = c7091v.m22092g();
        this.f15987x = c7091v.m22095j();
        this.f15985v = "";
        this.f15974k = null;
        C7142d m22096k = c7091v.m22096k();
        this.f15988y = false;
        this.f15968e = new C7061l0(c7091v.m22096k().m22596f(), c7091v.m22096k().m22599i());
        this.f15969f = new ConcurrentHashMap<>();
        this.f15970g = new ConcurrentHashMap<>();
        this.f15962A = new Date().getTime();
        boolean z = m22096k.m22597g() > 0;
        this.f15976m = z;
        if (z) {
            this.f15973j = new C7048h(IronSource.AD_UNIT.REWARDED_VIDEO, m22096k, this);
        }
        this.f15975l = new C6943a1(m22096k, this);
        ConcurrentHashMap<String, C7057j0> concurrentHashMap = new ConcurrentHashMap<>();
        this.f15982s = concurrentHashMap;
        m21760a(list, c7091v, str, str2);
        this.f15972i = new C7058k(list, m22096k.m22593c());
        this.f15983t = new C7154p(new ArrayList(concurrentHashMap.values()));
        this.f15965D = new C7162y(c7091v.m22088c(), this);
        this.f15966E = c7091v.m22097l();
        this.f15967F = c7091v.m22098m();
        m21773c(IronSourceConstants.RV_MANAGER_INIT_ENDED, C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(new Date().getTime() - time)}}));
        m21749a(m22096k.m22601k());
    }

    /* renamed from: a */
    private String m21745a(C7098p c7098p) {
        C7057j0 c7057j0 = this.f15982s.get(c7098p.m22208c());
        return (c7057j0 != null ? Integer.toString(c7057j0.m22774g()) : TextUtils.isEmpty(c7098p.m22215j()) ? "1" : "2") + c7098p.m22208c();
    }

    /* renamed from: a */
    private void m21746a(int i2) {
        m21748a(i2, (Map<String, Object>) null, true, true);
    }

    /* renamed from: a */
    private void m21747a(int i2, Map<String, Object> map) {
        m21748a(i2, map, false, true);
    }

    /* renamed from: a */
    private void m21748a(int i2, Map<String, Object> map, boolean z, boolean z2) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
        hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 2);
        if (z2 && !TextUtils.isEmpty(this.f15968e.m21858d())) {
            hashMap.put("auctionId", this.f15968e.m21858d());
        }
        JSONObject jSONObject = this.f15974k;
        if (jSONObject != null && jSONObject.length() > 0) {
            hashMap.put("genericParams", this.f15974k);
        }
        if (z && !TextUtils.isEmpty(this.f15985v)) {
            hashMap.put("placement", this.f15985v);
        }
        if (m21776c(i2)) {
            C7038i.m21482i().m21457a(hashMap, this.f15979p, this.f15978o);
        }
        hashMap.put("sessionDepth", Integer.valueOf(this.f15984u));
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    hashMap.putAll(map);
                }
            } catch (Exception e2) {
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "LWSProgRvManager: RV sendMediationEvent " + Log.getStackTraceString(e2), 3);
            }
        }
        C7038i.m21482i().mo20696a(new C6924b(i2, new JSONObject(hashMap)));
    }

    /* renamed from: a */
    private void m21749a(long j2) {
        Map<String, Object> m29419a;
        if (this.f15983t.m22719a()) {
            m21778d("all smashes are capped");
            m29419a = C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceConstants.TROUBLESHOOTING_MEDIATION_TCS_CALCULATED)}, new Object[]{"reason", "all smashes are capped"}});
        } else {
            m22509a(IronSource.AD_UNIT.REWARDED_VIDEO);
            if (this.f15976m) {
                if (!this.f15970g.isEmpty()) {
                    this.f15972i.m21833a(this.f15970g);
                    this.f15970g.clear();
                }
                new Timer().schedule(new b(), j2);
                return;
            }
            m21778d("auction fallback flow starting");
            m21784k();
            if (!this.f15968e.m21857c().isEmpty()) {
                m21765b(1000);
                m21782i();
                return;
            } else {
                m21778d("loadSmashes -  waterfall is empty");
                m29419a = C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 80004}, new Object[]{"reason", "waterfall is empty"}});
            }
        }
        m21747a(IronSourceConstants.TROUBLESHOOTING_RV_LOAD_FAILED, m29419a);
        m21781h();
    }

    /* renamed from: a */
    private void m21750a(e eVar) {
        m21778d("current state=" + this.f15989z + ", new state=" + eVar);
        this.f15989z = eVar;
    }

    /* renamed from: a */
    private void m21757a(C7057j0 c7057j0, String str) {
        String str2 = c7057j0.mo21080c() + " : " + str;
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK, "LWSProgRvManager: " + str2, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m21758a(NetworkSettings networkSettings, C7091v c7091v, String str, String str2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(String.format("Start initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
        AbstractAdapter m21228a = C6996d.m21220b().m21228a(networkSettings, networkSettings.getRewardedVideoSettings(), false);
        if (m21228a != null) {
            C7057j0 c7057j0 = new C7057j0(str, str2, networkSettings, this, c7091v.m22093h(), m21228a, this.f15984u);
            this.f15982s.put(c7057j0.mo21080c(), c7057j0);
        }
        ironLog.verbose(String.format("Done initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
    }

    /* renamed from: a */
    private void m21759a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, str, 3);
    }

    /* renamed from: a */
    private void m21760a(List<NetworkSettings> list, C7091v c7091v, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        Iterator<NetworkSettings> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new a(it.next(), c7091v, str, str2));
        }
        IronSourceThreadManager.INSTANCE.executeTasks(c7091v.m22091f(), c7091v.m22102q(), arrayList);
    }

    /* renamed from: a */
    private void m21761a(List<C7098p> list, String str, JSONObject jSONObject) {
        this.f15969f.clear();
        this.f15970g.clear();
        CopyOnWriteArrayList<C7057j0> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        StringBuilder sb = new StringBuilder();
        for (C7098p c7098p : list) {
            sb.append(m21745a(c7098p) + ",");
            C7057j0 c7057j0 = this.f15982s.get(c7098p.m22208c());
            if (c7057j0 != null) {
                AbstractAdapter m21227a = C6996d.m21220b().m21227a(c7057j0.f17050b.m21888h());
                if (m21227a != null) {
                    C7057j0 c7057j02 = new C7057j0(c7057j0, this, m21227a, this.f15984u, str, jSONObject, this.f15979p, this.f15978o);
                    c7057j02.m22769a(true);
                    copyOnWriteArrayList.add(c7057j02);
                    this.f15969f.put(c7057j02.mo21080c(), c7098p);
                    this.f15970g.put(c7098p.m22208c(), C7058k.a.ISAuctionPerformanceDidntAttemptToLoad);
                }
            } else {
                m21778d("updateWaterfall() - could not find matching smash for auction response item " + c7098p.m22208c());
            }
        }
        this.f15968e.m21854a(copyOnWriteArrayList, str);
        if (this.f15968e.m21855a()) {
            m21747a(IronSourceConstants.TROUBLESHOOTING_RV_WATERFALL_OVERHEAD, C8904d.m29419a(new Object[][]{new Object[]{"reason", "waterfalls hold too many with size=" + this.f15968e.m21859e()}}));
        }
        m21778d("updateWaterfall() - next waterfall is " + sb.toString());
        if (sb.length() == 0) {
            m21778d("Updated waterfall is empty");
        }
        m21747a(IronSourceConstants.RV_AUCTION_RESPONSE_WATERFALL, C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, sb.toString()}}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m21762a(Map<String, Object> map, List<String> list, String str) {
        if (map.keySet().size() == 0 && list.size() == 0) {
            m21773c(IronSourceConstants.RV_AUCTION_FAILED, C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1005}, new Object[]{IronSourceConstants.EVENTS_DURATION, 0}}));
            m21778d("makeAuction() failed - No candidates available for auctioning");
            m21781h();
            return;
        }
        m21778d("makeAuction() - request waterfall is: " + str);
        m21765b(1000);
        m21765b(IronSourceConstants.RV_AUCTION_REQUEST);
        m21773c(IronSourceConstants.RV_AUCTION_REQUEST_WATERFALL, C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, str.toString()}}));
        this.f15973j.m21717a(ContextProvider.getInstance().getApplicationContext(), map, list, this.f15972i, this.f15984u, this.f16686c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m21763a(Map<String, Object> map, List<String> list, StringBuilder sb, List<CallableC6988a> list2) {
        if (list2.isEmpty()) {
            m21762a(map, list, sb.toString());
            return;
        }
        C6991d c6991d = new C6991d();
        d dVar = new d(map, sb, list);
        m21765b(IronSourceConstants.RV_COLLECT_TOKENS);
        c6991d.m21186a(list2, dVar, this.f15967F, TimeUnit.MILLISECONDS);
    }

    /* renamed from: a */
    private void m21764a(boolean z, Map<String, Object> map) {
        synchronized (this.f15964C) {
            Boolean bool = this.f15963B;
            if (bool == null || bool.booleanValue() != z) {
                this.f15963B = Boolean.valueOf(z);
                long time = new Date().getTime() - this.f15962A;
                this.f15962A = new Date().getTime();
                if (map == null) {
                    map = new HashMap<>();
                }
                map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(time));
                m21747a(z ? IronSourceConstants.RV_CALLBACK_AVAILABILITY_TRUE : IronSourceConstants.RV_CALLBACK_AVAILABILITY_FALSE, map);
                C7163y0 m22792a = C7163y0.m22792a();
                C7061l0 c7061l0 = this.f15968e;
                m22792a.m22827a(z, c7061l0.m21851a(c7061l0.m21858d()));
            }
        }
    }

    /* renamed from: b */
    private void m21765b(int i2) {
        m21748a(i2, (Map<String, Object>) null, false, false);
    }

    /* renamed from: b */
    private void m21766b(int i2, Map<String, Object> map) {
        m21748a(i2, map, true, true);
    }

    /* renamed from: b */
    private void m21768b(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, str, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m21769b(Map<String, Object> map, List<String> list, StringBuilder sb, List<CallableC6988a> list2) {
        for (C7057j0 c7057j0 : this.f15982s.values()) {
            if (!this.f15983t.m22720b(c7057j0) && this.f15968e.m21856b(c7057j0)) {
                if (!c7057j0.m22781p()) {
                    list.add(c7057j0.mo21080c());
                    sb.append(c7057j0.m22774g() + c7057j0.mo21080c() + ",");
                } else if (this.f15966E) {
                    list2.add(new CallableC6988a(c7057j0.m22774g(), c7057j0.mo21080c(), null, c7057j0, null, null));
                } else {
                    try {
                        Map<String, Object> mo21182a = c7057j0.mo21182a((AdData) null);
                        if (mo21182a != null) {
                            map.put(c7057j0.mo21080c(), mo21182a);
                            sb.append(c7057j0.m22774g() + c7057j0.mo21080c() + ",");
                        } else {
                            c7057j0.m21819a(IronSourceConstants.TROUBLESHOOTING_RV_BIDDING_DATA_MISSING, new Object[][]{new Object[]{"reason", "Missing bidding data"}});
                        }
                    } catch (Exception e2) {
                        String str = "prepareAuctionCandidates - exception while calling smash.getBiddingData - " + e2.getMessage();
                        IronLog.INTERNAL.error(str);
                        c7057j0.m21819a(IronSourceConstants.TROUBLESHOOTING_RV_INTERNAL_ERROR, new Object[][]{new Object[]{"reason", str}});
                    } catch (NoClassDefFoundError e3) {
                        String str2 = "prepareAuctionCandidates - error while calling smash.getBiddingData - " + e3.getMessage();
                        IronLog.INTERNAL.error(str2);
                        c7057j0.m21819a(IronSourceConstants.TROUBLESHOOTING_RV_INTERNAL_ERROR, new Object[][]{new Object[]{"reason", str2}});
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private void m21770b(boolean z) {
        m21764a(z, (Map<String, Object>) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m21773c(int i2, Map<String, Object> map) {
        m21748a(i2, map, false, false);
    }

    /* renamed from: c */
    private void m21774c(C7057j0 c7057j0, Placement placement) {
        m21778d("showVideo()");
        this.f15983t.m22718a(c7057j0);
        if (this.f15983t.m22720b(c7057j0)) {
            c7057j0.m21817B();
            IronSourceUtils.sendAutomationLog(c7057j0.mo21080c() + " rewarded video is now session capped");
        }
        C7151m.m22680c(ContextProvider.getInstance().getApplicationContext(), placement.getPlacementName());
        if (C7151m.m22683f(ContextProvider.getInstance().getApplicationContext(), placement.getPlacementName())) {
            m21746a(IronSourceConstants.RV_CAP_PLACEMENT);
        }
        this.f15965D.m22785a();
        c7057j0.m21820a(placement);
    }

    /* renamed from: c */
    private void m21775c(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "LWSProgRvManager: " + str, 3);
    }

    /* renamed from: c */
    private boolean m21776c(int i2) {
        return i2 == 1003 || i2 == 1302 || i2 == 1301 || i2 == 1303;
    }

    /* renamed from: c */
    private boolean m21777c(boolean z) {
        Boolean bool = this.f15963B;
        if (bool == null) {
            return false;
        }
        return (z && !bool.booleanValue() && mo20784d()) || (!z && this.f15963B.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m21778d(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "LWSProgRvManager: " + str, 0);
    }

    /* renamed from: g */
    private List<C7098p> m21779g() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (C7057j0 c7057j0 : this.f15982s.values()) {
            if (!c7057j0.m22781p() && !this.f15983t.m22720b(c7057j0) && this.f15968e.m21856b(c7057j0)) {
                copyOnWriteArrayList.add(new C7098p(c7057j0.mo21080c()));
            }
        }
        return copyOnWriteArrayList;
    }

    /* renamed from: g */
    private void m21780g(C7057j0 c7057j0) {
        String m22215j = this.f15969f.get(c7057j0.mo21080c()).m22215j();
        JSONObject m22206a = this.f15969f.get(c7057j0.mo21080c()).m22206a();
        c7057j0.m22771c(m22215j);
        c7057j0.m21821a(m22215j, m22206a);
    }

    /* renamed from: h */
    private void m21781h() {
        m21750a(e.RV_STATE_NOT_LOADED);
        if (!this.f15988y) {
            m21770b(false);
        }
        this.f15975l.m20787a();
    }

    /* renamed from: i */
    private void m21782i() {
        if (this.f15968e.m21857c().isEmpty()) {
            m21778d("loadSmashes -  waterfall is empty");
            m21747a(IronSourceConstants.TROUBLESHOOTING_RV_LOAD_FAILED, C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 80004}, new Object[]{"reason", "waterfall is empty"}}));
            m21781h();
            return;
        }
        m21750a(e.RV_STATE_LOADING_SMASHES);
        int i2 = 0;
        for (int i3 = 0; i3 < this.f15968e.m21857c().size() && i2 < this.f15986w; i3++) {
            C7057j0 c7057j0 = this.f15968e.m21857c().get(i3);
            if (c7057j0.m22775h()) {
                if (this.f15987x && c7057j0.m22781p()) {
                    if (i2 != 0) {
                        String str = "Advanced Loading: Won't start loading bidder " + c7057j0.mo21080c() + " as a non bidder is being loaded";
                        m21778d(str);
                        IronSourceUtils.sendAutomationLog(str);
                        return;
                    }
                    String str2 = "Advanced Loading: Starting to load bidder " + c7057j0.mo21080c() + ". No other instances will be loaded at the same time.";
                    m21778d(str2);
                    IronSourceUtils.sendAutomationLog(str2);
                    m21780g(c7057j0);
                    return;
                }
                m21780g(c7057j0);
                i2++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m21783j() {
        synchronized (this.f15964C) {
            e eVar = this.f15989z;
            e eVar2 = e.RV_STATE_AUCTION_IN_PROGRESS;
            if (eVar != eVar2) {
                m21750a(eVar2);
                AsyncTask.execute(new c());
            }
        }
    }

    /* renamed from: k */
    private void m21784k() {
        m21761a(m21779g(), "fallback_" + System.currentTimeMillis(), this.f15974k);
    }

    @Override // com.ironsource.mediationsdk.InterfaceC6987b1
    /* renamed from: a */
    public void mo21177a() {
        m21778d("onLoadTriggered: RV load was triggered in " + this.f15989z + " state");
        m21749a(0L);
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7027e
    /* renamed from: a */
    public void mo20975a(int i2, String str, int i3, String str2, long j2) {
        String str3 = "Auction failed | moving to fallback waterfall (error " + i2 + " - " + str + ")";
        m21778d(str3);
        IronSourceUtils.sendAutomationLog("RV: " + str3);
        this.f15979p = i3;
        this.f15978o = str2;
        this.f15974k = null;
        m21784k();
        m21747a(IronSourceConstants.RV_AUCTION_FAILED, TextUtils.isEmpty(str) ? C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}}) : C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2)}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}}));
        m21782i();
    }

    @Override // com.ironsource.mediationsdk.InterfaceC6942a0
    /* renamed from: a */
    public void mo20782a(Activity activity, Placement placement) {
        synchronized (this.f15964C) {
            if (placement == null) {
                m21759a("showRewardedVideo error: empty default placement");
                IronSourceError ironSourceError = new IronSourceError(1021, "showRewardedVideo error: empty default placement");
                C7163y0 m22792a = C7163y0.m22792a();
                C7061l0 c7061l0 = this.f15968e;
                m22792a.m22823a(ironSourceError, c7061l0.m21851a(c7061l0.m21858d()));
                m21748a(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1021}, new Object[]{"reason", "showRewardedVideo error: empty default placement"}}), false, true);
                return;
            }
            this.f15985v = placement.getPlacementName();
            m21768b("showRewardedVideo(" + placement + ")");
            C7057j0 c7057j0 = null;
            m21766b(IronSourceConstants.RV_API_SHOW_CALLED, activity != null ? C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, IronSourceConstants.EVENTS_INIT_CONTEXT_FLOW}}) : null);
            if (this.f15988y) {
                m21759a("showRewardedVideo error: can't show ad while an ad is already showing");
                IronSourceError ironSourceError2 = new IronSourceError(1022, "showRewardedVideo error: can't show ad while an ad is already showing");
                C7163y0 m22792a2 = C7163y0.m22792a();
                C7061l0 c7061l02 = this.f15968e;
                m22792a2.m22823a(ironSourceError2, c7061l02.m21851a(c7061l02.m21858d()));
                m21766b(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1022}, new Object[]{"reason", "showRewardedVideo error: can't show ad while an ad is already showing"}}));
                return;
            }
            if (this.f15989z != e.RV_STATE_READY_TO_SHOW) {
                m21759a("showRewardedVideo error: show called while no ads are available");
                IronSourceError ironSourceError3 = new IronSourceError(1023, "showRewardedVideo error: show called while no ads are available");
                C7163y0 m22792a3 = C7163y0.m22792a();
                C7061l0 c7061l03 = this.f15968e;
                m22792a3.m22823a(ironSourceError3, c7061l03.m21851a(c7061l03.m21858d()));
                m21766b(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1023}, new Object[]{"reason", "showRewardedVideo error: show called while no ads are available"}}));
                return;
            }
            if (C7151m.m22683f(ContextProvider.getInstance().getApplicationContext(), this.f15985v)) {
                String str = "showRewardedVideo error: placement " + this.f15985v + " is capped";
                m21759a(str);
                IronSourceError ironSourceError4 = new IronSourceError(IronSourceError.ERROR_REACHED_CAP_LIMIT_PER_PLACEMENT, str);
                C7163y0 m22792a4 = C7163y0.m22792a();
                C7061l0 c7061l04 = this.f15968e;
                m22792a4.m22823a(ironSourceError4, c7061l04.m21851a(c7061l04.m21858d()));
                m21766b(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_REACHED_CAP_LIMIT_PER_PLACEMENT)}, new Object[]{"reason", str}}));
                return;
            }
            StringBuffer stringBuffer = new StringBuffer();
            Iterator<C7057j0> it = this.f15968e.m21857c().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C7057j0 next = it.next();
                if (next.m21816A()) {
                    this.f15988y = true;
                    next.m21823b(true);
                    m21750a(e.RV_STATE_NOT_LOADED);
                    c7057j0 = next;
                    break;
                }
                if (next.m22772e() != null) {
                    stringBuffer.append(next.mo21080c() + ":" + next.m22772e() + ",");
                }
                next.m21823b(false);
            }
            if (c7057j0 != null) {
                m21774c(c7057j0, placement);
                return;
            }
            m21778d("showRewardedVideo(): No ads to show");
            C7163y0 m22792a5 = C7163y0.m22792a();
            IronSourceError buildNoAdsToShowError = ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT);
            C7061l0 c7061l05 = this.f15968e;
            m22792a5.m22823a(buildNoAdsToShowError, c7061l05.m21851a(c7061l05.m21858d()));
            HashMap hashMap = new HashMap();
            hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW));
            hashMap.put("reason", "showRewardedVideo(): No ads to show");
            if (stringBuffer.length() != 0) {
                hashMap.put(IronSourceConstants.EVENTS_EXT1, stringBuffer.toString());
            }
            m21766b(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, hashMap);
            this.f15975l.m20788b();
        }
    }

    @Override // com.ironsource.mediationsdk.InterfaceC6942a0
    /* renamed from: a */
    public void mo20783a(Context context, boolean z) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "LWSProgRvManager Should Track Network State: " + z, 0);
        try {
            this.f15981r = z;
            if (z) {
                if (this.f15980q == null) {
                    this.f15980q = new NetworkStateReceiver(context, this);
                }
                context.getApplicationContext().registerReceiver(this.f15980q, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            } else if (this.f15980q != null) {
                context.getApplicationContext().unregisterReceiver(this.f15980q);
            }
        } catch (Exception e2) {
            IronLog.INTERNAL.error("Got an error from receiver with message: " + e2.getMessage());
        }
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7059k0
    /* renamed from: a */
    public void mo21785a(C7057j0 c7057j0) {
        m21757a(c7057j0, "onRewardedVideoAdStarted");
        C7163y0.m22792a().m22832c();
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7059k0
    /* renamed from: a */
    public void mo21786a(C7057j0 c7057j0, Placement placement) {
        m21757a(c7057j0, "onRewardedVideoAdRewarded");
        C7163y0.m22792a().m22830b(placement, this.f15968e.m21851a(c7057j0.m21827u()));
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7059k0
    /* renamed from: a */
    public void mo21787a(IronSourceError ironSourceError, C7057j0 c7057j0) {
        C7098p c7098p;
        if (this.f15976m && (c7098p = this.f15969f.get(c7057j0.mo21080c())) != null) {
            C7061l0 c7061l0 = this.f15968e;
            c7061l0.m21853a(c7061l0.m21858d(), c7098p.m22205a(this.f15985v));
        }
        m21757a(c7057j0, "onRewardedVideoAdShowFailed error=" + ironSourceError.getErrorMessage());
        this.f15988y = false;
        m21766b(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}}));
        C7163y0.m22792a().m22823a(ironSourceError, this.f15968e.m21851a(c7057j0.m21827u()));
        this.f15970g.put(c7057j0.mo21080c(), C7058k.a.ISAuctionPerformanceFailedToShow);
        if (this.f15989z != e.RV_STATE_READY_TO_SHOW) {
            m21770b(false);
        }
        this.f15975l.m20788b();
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7027e
    /* renamed from: a */
    public void mo20987a(List<C7098p> list, String str, C7098p c7098p, JSONObject jSONObject, JSONObject jSONObject2, int i2, long j2, int i3, String str2) {
        m21778d("makeAuction(): success");
        this.f15971h = c7098p;
        this.f15979p = i2;
        this.f15974k = jSONObject;
        this.f15978o = "";
        if (!TextUtils.isEmpty(str2)) {
            m21747a(88002, C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i3)}, new Object[]{"reason", str2}}));
        }
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        m22514a(jSONObject2, ad_unit);
        if (this.f16685b.m22578a(ad_unit)) {
            m21747a(IronSourceConstants.RV_AD_UNIT_CAPPED, C8904d.m29419a(new Object[][]{new Object[]{"auctionId", str}}));
            m21781h();
        } else {
            m21761a(list, str, this.f15974k);
            m21747a(IronSourceConstants.RV_AUCTION_SUCCESS, C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}}));
            m21782i();
        }
    }

    @Override // com.ironsource.environment.InterfaceC6902k
    /* renamed from: a */
    public void mo20608a(boolean z) {
        if (this.f15981r) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "Network Availability Changed To: " + z, 0);
            if (m21777c(z)) {
                m21770b(z);
            }
        }
    }

    @Override // com.ironsource.mediationsdk.InterfaceC6985b
    /* renamed from: b */
    public void mo20992b() {
        m21750a(e.RV_STATE_NOT_LOADED);
        m21764a(false, C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_RV_EXPIRED_ADS)}, new Object[]{"reason", "loaded ads are expired"}}));
        m21749a(0L);
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7059k0
    /* renamed from: b */
    public void mo21788b(C7057j0 c7057j0) {
        String str;
        m21757a(c7057j0, "onRewardedVideoAdClosed, mediation state: " + this.f15989z.name());
        C7163y0.m22792a().m22829b(this.f15968e.m21851a(c7057j0.m21827u()));
        this.f15988y = false;
        boolean z = this.f15989z == e.RV_STATE_READY_TO_SHOW;
        StringBuilder sb = new StringBuilder();
        if (z) {
            Iterator<C7057j0> it = this.f15968e.m21857c().iterator();
            while (it.hasNext()) {
                C7057j0 next = it.next();
                if (next.m21830y()) {
                    sb.append(next.mo21080c() + ";");
                }
            }
        }
        Object[][] objArr = new Object[1][];
        Object[] objArr2 = new Object[2];
        objArr2[0] = IronSourceConstants.EVENTS_EXT1;
        StringBuilder sb2 = new StringBuilder("otherRVAvailable = ");
        if (sb.length() > 0) {
            str = "true|" + ((Object) sb);
        } else {
            str = "false";
        }
        sb2.append(str);
        objArr2[1] = sb2.toString();
        objArr[0] = objArr2;
        c7057j0.m21822b(1203, objArr);
        if (c7057j0.equals(this.f15968e.m21860f())) {
            this.f15968e.m21852a((C7057j0) null);
            if (this.f15989z != e.RV_STATE_READY_TO_SHOW) {
                m21770b(false);
            }
        }
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7059k0
    /* renamed from: b */
    public void mo21789b(C7057j0 c7057j0, Placement placement) {
        m21757a(c7057j0, "onRewardedVideoAdClicked");
        C7163y0.m22792a().m22824a(placement, this.f15968e.m21851a(c7057j0.m21827u()));
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7059k0
    /* renamed from: c */
    public void mo21790c(C7057j0 c7057j0) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        synchronized (this.f15964C) {
            m21757a(c7057j0, "onLoadError mState=" + this.f15989z);
            if (c7057j0.m21827u() == this.f15968e.m21858d() && this.f15989z != e.RV_STATE_AUCTION_IN_PROGRESS) {
                this.f15970g.put(c7057j0.mo21080c(), C7058k.a.ISAuctionPerformanceFailedToLoad);
                e eVar = this.f15989z;
                if (eVar == e.RV_STATE_LOADING_SMASHES || eVar == e.RV_STATE_READY_TO_SHOW) {
                    Iterator<C7057j0> it = this.f15968e.m21857c().iterator();
                    boolean z = false;
                    boolean z2 = false;
                    while (it.hasNext()) {
                        C7057j0 next = it.next();
                        if (next.m22775h()) {
                            if (this.f15987x && next.m22781p()) {
                                if (!z && !z2) {
                                    String str = "Advanced Loading: Starting to load bidder " + next.mo21080c() + ". No other instances will be loaded at the same time.";
                                    m21778d(str);
                                    IronSourceUtils.sendAutomationLog(str);
                                }
                                String str2 = "Advanced Loading: Won't start loading bidder " + next.mo21080c() + " as " + (z ? "a non bidder is being loaded" : "a non bidder was already loaded successfully");
                                m21778d(str2);
                                IronSourceUtils.sendAutomationLog(str2);
                            }
                            if (this.f15969f.get(next.mo21080c()) != null) {
                                copyOnWriteArrayList.add(next);
                                if (!this.f15987x || !c7057j0.m22781p() || next.m22781p() || copyOnWriteArrayList.size() >= this.f15986w) {
                                    break;
                                } else {
                                    z = true;
                                }
                            } else {
                                continue;
                            }
                        } else if (next.m21831z()) {
                            z = true;
                        } else if (next.m21816A()) {
                            z2 = true;
                        }
                    }
                    if (copyOnWriteArrayList.size() == 0 && !z2 && !z) {
                        m21778d("onLoadError(): No other available smashes");
                        if (!this.f15988y) {
                            m21770b(false);
                        }
                        m21747a(IronSourceConstants.TROUBLESHOOTING_RV_LOAD_FAILED, C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW)}, new Object[]{"reason", "Mediation No fill"}}));
                        m21750a(e.RV_STATE_NOT_LOADED);
                        this.f15975l.m20787a();
                    }
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    while (it2.hasNext()) {
                        m21780g((C7057j0) it2.next());
                    }
                    return;
                }
                return;
            }
            m21778d("onLoadError was invoked with auctionId:" + c7057j0.m21827u() + " and the current id is " + this.f15968e.m21858d());
            Object[] objArr = {IronSourceConstants.EVENTS_ERROR_CODE, 4};
            StringBuilder sb = new StringBuilder("loadError wrong auction ID ");
            sb.append(this.f15989z);
            c7057j0.m21819a(IronSourceConstants.RV_MANAGER_UNEXPECTED_STATE, new Object[][]{objArr, new Object[]{"reason", sb.toString()}});
        }
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7059k0
    /* renamed from: d */
    public void mo21791d(C7057j0 c7057j0) {
        this.f15968e.m21852a(c7057j0);
        this.f15984u++;
        m21757a(c7057j0, "onRewardedVideoAdOpened");
        if (this.f15976m) {
            C7098p c7098p = this.f15969f.get(c7057j0.mo21080c());
            if (c7098p != null) {
                C7061l0 c7061l0 = this.f15968e;
                c7061l0.m21853a(c7061l0.m21858d(), c7098p.m22205a(this.f15985v));
                this.f15973j.m21720a(c7098p, c7057j0.m22774g(), this.f15971h, this.f15985v);
                this.f15970g.put(c7057j0.mo21080c(), C7058k.a.ISAuctionPerformanceShowedSuccessfully);
                m22513a(c7098p, this.f15985v);
            } else {
                String mo21080c = c7057j0.mo21080c();
                m21775c("onRewardedVideoAdOpened showing instance " + mo21080c + " missing from waterfall");
                m21747a(IronSourceConstants.TROUBLESHOOTING_RV_NOTIFICATIONS_ERROR, C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1011}, new Object[]{"reason", "Showing missing " + this.f15989z}, new Object[]{IronSourceConstants.EVENTS_EXT1, mo21080c}}));
            }
        }
        C7163y0.m22792a().m22833c(this.f15968e.m21851a(c7057j0.m21827u()));
        m21770b(false);
        this.f15975l.m20789c();
    }

    @Override // com.ironsource.mediationsdk.InterfaceC6942a0
    /* renamed from: d */
    public boolean mo20784d() {
        if ((!this.f15981r || IronSourceUtils.isNetworkConnected(ContextProvider.getInstance().getApplicationContext())) && this.f15989z == e.RV_STATE_READY_TO_SHOW && !this.f15988y) {
            Iterator<C7057j0> it = this.f15968e.m21857c().iterator();
            while (it.hasNext()) {
                if (it.next().m21816A()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7059k0
    /* renamed from: e */
    public void mo21792e(C7057j0 c7057j0) {
        synchronized (this.f15964C) {
            m21757a(c7057j0, "onLoadSuccess mState=" + this.f15989z);
            if (c7057j0.m21827u() == this.f15968e.m21858d() && this.f15989z != e.RV_STATE_AUCTION_IN_PROGRESS) {
                this.f15970g.put(c7057j0.mo21080c(), C7058k.a.ISAuctionPerformanceLoadedSuccessfully);
                e eVar = this.f15989z;
                e eVar2 = e.RV_STATE_LOADING_SMASHES;
                if (eVar == eVar2) {
                    m21750a(e.RV_STATE_READY_TO_SHOW);
                    m21747a(1003, C8904d.m29419a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(new Date().getTime() - this.f15977n)}}));
                    this.f15965D.m22786a(0L);
                    if (this.f15976m) {
                        C7098p c7098p = this.f15969f.get(c7057j0.mo21080c());
                        if (c7098p != null) {
                            C7061l0 c7061l0 = this.f15968e;
                            c7061l0.m21853a(c7061l0.m21858d(), c7098p.m22205a(""));
                            this.f15973j.m21719a(c7098p, c7057j0.m22774g(), this.f15971h);
                            this.f15973j.m21722a(this.f15968e.m21857c(), this.f15969f, c7057j0.m22774g(), this.f15971h, c7098p);
                        } else {
                            String mo21080c = c7057j0.mo21080c();
                            m21775c("onLoadSuccess winner instance " + mo21080c + " missing from waterfall. auctionId: " + c7057j0.m21827u() + " and the current id is " + this.f15968e.m21858d());
                            Object[] objArr = {IronSourceConstants.EVENTS_ERROR_CODE, 1010};
                            StringBuilder sb = new StringBuilder("Loaded missing ");
                            sb.append(eVar2);
                            m21747a(IronSourceConstants.TROUBLESHOOTING_RV_NOTIFICATIONS_ERROR, C8904d.m29419a(new Object[][]{objArr, new Object[]{"reason", sb.toString()}, new Object[]{IronSourceConstants.EVENTS_EXT1, mo21080c}}));
                        }
                    }
                    m21770b(true);
                }
                return;
            }
            m21778d("onLoadSuccess was invoked with auctionId: " + c7057j0.m21827u() + " and the current id is " + this.f15968e.m21858d());
            Object[] objArr2 = {IronSourceConstants.EVENTS_ERROR_CODE, 2};
            StringBuilder sb2 = new StringBuilder("onLoadSuccess wrong auction ID ");
            sb2.append(this.f15989z);
            c7057j0.m21819a(IronSourceConstants.RV_MANAGER_UNEXPECTED_STATE, new Object[][]{objArr2, new Object[]{"reason", sb2.toString()}});
        }
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7059k0
    /* renamed from: f */
    public void mo21793f(C7057j0 c7057j0) {
        m21757a(c7057j0, "onRewardedVideoAdEnded");
        C7163y0.m22792a().m22828b();
    }
}
