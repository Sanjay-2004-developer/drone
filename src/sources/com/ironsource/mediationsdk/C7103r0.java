package com.ironsource.mediationsdk;

import android.graphics.Rect;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.eventsmodule.C6924b;
import com.ironsource.lifecycle.C6933d;
import com.ironsource.lifecycle.timer.C6937a;
import com.ironsource.lifecycle.timer.C6938b;
import com.ironsource.mediationsdk.C7058k;
import com.ironsource.mediationsdk.C7119t;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.C6991d;
import com.ironsource.mediationsdk.bidding.C6992e;
import com.ironsource.mediationsdk.bidding.CallableC6988a;
import com.ironsource.mediationsdk.events.C7034e;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.C7078i;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.C7143e;
import com.ironsource.mediationsdk.utils.C7151m;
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
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.r0 */
/* loaded from: classes3.dex */
public class C7103r0 extends AbstractC7136u implements InterfaceC7105s0, InterfaceC7027e {

    /* renamed from: A */
    private final Object f16458A;

    /* renamed from: B */
    private C7143e f16459B;

    /* renamed from: C */
    private boolean f16460C;

    /* renamed from: D */
    private final boolean f16461D;

    /* renamed from: E */
    private final long f16462E;

    /* renamed from: F */
    private final Runnable f16463F;

    /* renamed from: e */
    private final InterfaceC7303d f16464e;

    /* renamed from: f */
    private final InterfaceC7303d.a f16465f;

    /* renamed from: g */
    private C7104s f16466g;

    /* renamed from: h */
    private h f16467h;

    /* renamed from: i */
    private C6937a f16468i;

    /* renamed from: j */
    private IronSourceBannerLayout f16469j;

    /* renamed from: k */
    private C7078i f16470k;

    /* renamed from: l */
    private int f16471l;

    /* renamed from: m */
    private C7120t0 f16472m;

    /* renamed from: n */
    private int f16473n;

    /* renamed from: o */
    private final ConcurrentHashMap<String, C7120t0> f16474o;

    /* renamed from: p */
    private CopyOnWriteArrayList<C7120t0> f16475p;

    /* renamed from: q */
    private String f16476q;

    /* renamed from: r */
    private JSONObject f16477r;

    /* renamed from: s */
    private String f16478s;

    /* renamed from: t */
    private int f16479t;

    /* renamed from: u */
    private C7048h f16480u;

    /* renamed from: v */
    private C7098p f16481v;

    /* renamed from: w */
    private C7058k f16482w;

    /* renamed from: x */
    private ConcurrentHashMap<String, C7098p> f16483x;

    /* renamed from: y */
    private ConcurrentHashMap<String, C7058k.a> f16484y;

    /* renamed from: z */
    private long f16485z;

    /* renamed from: com.ironsource.mediationsdk.r0$a */
    class a implements C7119t.c {

        /* renamed from: a */
        final /* synthetic */ C7078i f16486a;

        /* renamed from: b */
        final /* synthetic */ IronSourceBannerLayout f16487b;

        a(C7078i c7078i, IronSourceBannerLayout ironSourceBannerLayout) {
            this.f16486a = c7078i;
            this.f16487b = ironSourceBannerLayout;
        }

        @Override // com.ironsource.mediationsdk.C7119t.c
        /* renamed from: a */
        public void mo22331a() {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("placement = " + this.f16486a.getPlacementName());
            C7103r0.this.f16469j = this.f16487b;
            C7103r0.this.f16470k = this.f16486a;
            if (!C7151m.m22681d(ContextProvider.getInstance().getApplicationContext(), this.f16486a.getPlacementName())) {
                C7103r0.this.m22289b(false);
                return;
            }
            ironLog.verbose("placement is capped");
            C7158w.m22744a().m22749a(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_LOAD_PLACEMENT_CAPPED, "placement " + this.f16486a.getPlacementName() + " is capped"));
            C7103r0.this.m22265a(IronSourceConstants.BN_CALLBACK_LOAD_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_BN_LOAD_PLACEMENT_CAPPED)}});
            C7103r0.this.m22270a(h.READY_TO_LOAD);
        }

        @Override // com.ironsource.mediationsdk.C7119t.c
        /* renamed from: a */
        public void mo22332a(String str) {
            IronLog.API.error("can't load banner - errorMessage = " + str);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.r0$b */
    class b implements C7119t.c {

        /* renamed from: a */
        final /* synthetic */ IronSourceBannerLayout f16489a;

        b(IronSourceBannerLayout ironSourceBannerLayout) {
            this.f16489a = ironSourceBannerLayout;
        }

        @Override // com.ironsource.mediationsdk.C7119t.c
        /* renamed from: a */
        public void mo22331a() {
            IronLog.INTERNAL.verbose("destroying banner");
            C7103r0.this.f16468i.m20756b();
            C7103r0.this.m22266a(IronSourceConstants.BN_DESTROY, (Object[][]) null, C7103r0.this.f16472m != null ? C7103r0.this.f16472m.m22779n() : C7103r0.this.f16473n);
            C7103r0.this.m22298h();
            this.f16489a.m20765a();
            C7103r0.this.f16469j = null;
            C7103r0.this.f16470k = null;
            C7103r0.this.m22270a(h.READY_TO_LOAD);
        }

        @Override // com.ironsource.mediationsdk.C7119t.c
        /* renamed from: a */
        public void mo22332a(String str) {
            IronLog.API.error("destroy banner failed - errorMessage = " + str);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.r0$c */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (C7103r0.this.f16469j == null) {
                    IronLog.INTERNAL.verbose("mIronSourceBanner is null");
                    C7103r0.this.m22265a(IronSourceConstants.BN_SKIP_RELOAD, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_BN_RELOAD_SKIP_BANNER_LAYOUT_IS_NULL)}});
                } else {
                    if (C7103r0.this.m22330o()) {
                        C7103r0.this.m22316v();
                        return;
                    }
                    IronLog.INTERNAL.verbose("banner is not visible, reload skipped");
                    C7103r0.this.m22265a(IronSourceConstants.BN_SKIP_RELOAD, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_BN_RELOAD_SKIP_INVISIBLE)}});
                    C7103r0.this.f16468i.m20755a(TimeUnit.SECONDS.toMillis(C7103r0.this.f16466g.m22338f()));
                }
            } catch (Throwable th) {
                C7103r0.this.m22265a(IronSourceConstants.TROUBLESHOOTING_BN_RELOAD_EXCEPTION, new Object[][]{new Object[]{"reason", th.getMessage()}});
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.r0$d */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7103r0.this.m22317w();
            if (C7103r0.this.m22319y()) {
                return;
            }
            C7103r0.this.m22264a(IronSourceConstants.BN_AUCTION_REQUEST);
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            C7103r0.this.m22288b(hashMap, arrayList, sb, arrayList2);
            if (C7103r0.this.f16461D) {
                C7103r0.this.m22282a(hashMap, arrayList, sb, arrayList2);
            } else {
                C7103r0.this.m22281a(hashMap, arrayList, sb);
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.r0$e */
    class e implements C6991d.b {

        /* renamed from: a */
        final /* synthetic */ Map f16493a;

        /* renamed from: b */
        final /* synthetic */ StringBuilder f16494b;

        /* renamed from: c */
        final /* synthetic */ List f16495c;

        e(Map map, StringBuilder sb, List list) {
            this.f16493a = map;
            this.f16494b = sb;
            this.f16495c = list;
        }

        @Override // com.ironsource.mediationsdk.bidding.C6991d.b
        /* renamed from: a */
        public void mo21009a(List<C6992e> list, long j2, List<String> list2) {
            C7103r0.this.m22265a(IronSourceConstants.BN_COLLECT_TOKENS_COMPLETED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}});
            for (C6992e c6992e : list) {
                if (c6992e.m21187a() != null) {
                    this.f16493a.put(c6992e.m21189c(), c6992e.m21187a());
                    StringBuilder sb = this.f16494b;
                    sb.append(c6992e.m21190d());
                    sb.append(c6992e.m21189c());
                    sb.append(",");
                    ((C7120t0) C7103r0.this.f16474o.get(c6992e.m21189c())).m22404a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(c6992e.m21191e())}});
                } else {
                    ((C7120t0) C7103r0.this.f16474o.get(c6992e.m21189c())).m22404a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(c6992e.m21191e())}, new Object[]{"reason", c6992e.m21188b()}});
                }
            }
            Iterator<String> it = list2.iterator();
            while (it.hasNext()) {
                ((C7120t0) C7103r0.this.f16474o.get(it.next())).m22404a(IronSourceConstants.BN_INSTANCE_COLLECT_TOKEN_TIMED_OUT, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}});
            }
            C7103r0.this.m22281a((Map<String, Object>) this.f16493a, (List<String>) this.f16495c, this.f16494b);
        }

        @Override // com.ironsource.mediationsdk.bidding.C6991d.b
        public void onFailure(String str) {
            C7103r0.this.m22265a(IronSourceConstants.BN_COLLECT_TOKENS_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, str}});
            C7103r0.this.m22281a((Map<String, Object>) this.f16493a, (List<String>) this.f16495c, this.f16494b);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.r0$f */
    class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ NetworkSettings f16497a;

        f(NetworkSettings networkSettings) {
            this.f16497a = networkSettings;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7103r0.this.m22268a(this.f16497a);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.r0$g */
    class g extends TimerTask {
        g() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C7103r0.this.m22315u();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.r0$h */
    enum h {
        NONE,
        READY_TO_LOAD,
        STARTED_LOADING,
        FIRST_AUCTION,
        AUCTION,
        LOADING,
        RELOADING,
        LOADED
    }

    C7103r0(InterfaceC7302c interfaceC7302c, InterfaceC7301b interfaceC7301b, List<NetworkSettings> list, C7104s c7104s, HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        super(hashSet, ironSourceSegment);
        this.f16467h = h.NONE;
        this.f16478s = "";
        this.f16458A = new Object();
        this.f16460C = false;
        c cVar = new c();
        this.f16463F = cVar;
        InterfaceC7303d mo23948b = interfaceC7302c.mo23948b();
        this.f16464e = mo23948b;
        this.f16465f = interfaceC7301b.mo23947a();
        long time = new Date().getTime();
        m22265a(IronSourceConstants.BN_MANAGER_INIT_STARTED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, IronSourceConstants.PROG_BN_MANAGER_NAME}});
        IronLog.INTERNAL.verbose("isAuctionEnabled = " + c7104s.m22343k());
        this.f16466g = c7104s;
        this.f16474o = new ConcurrentHashMap<>();
        this.f16475p = new CopyOnWriteArrayList<>();
        this.f16483x = new ConcurrentHashMap<>();
        this.f16484y = new ConcurrentHashMap<>();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        this.f16473n = mo23948b.mo23949a(ad_unit);
        C7158w.m22744a().m22748a(ad_unit, this.f16466g.m22336d());
        if (this.f16466g.m22343k()) {
            this.f16480u = new C7048h(ad_unit, this.f16466g.m22334b(), this);
        }
        this.f16482w = new C7058k(list, this.f16466g.m22334b().m22593c());
        m22280a(list, c7104s);
        this.f16485z = new Date().getTime();
        m22270a(h.READY_TO_LOAD);
        this.f16461D = c7104s.m22339g();
        this.f16462E = c7104s.m22340h();
        this.f16468i = new C6937a(cVar, C6933d.m20729d(), new C6938b());
        m22265a(IronSourceConstants.BN_MANAGER_INIT_ENDED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(new Date().getTime() - time)}});
    }

    public C7103r0(List<NetworkSettings> list, C7104s c7104s, HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        this(C7304e.m23953e(), C7304e.m23952d(), list, c7104s, hashSet, ironSourceSegment);
    }

    /* renamed from: a */
    private String m22263a(List<C7098p> list) {
        IronLog.INTERNAL.verbose("waterfall.size() = " + list.size());
        this.f16475p.clear();
        this.f16483x.clear();
        this.f16484y.clear();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            C7098p c7098p = list.get(i2);
            m22269a(c7098p);
            sb.append(m22285b(c7098p));
            if (i2 != list.size() - 1) {
                sb.append(",");
            }
        }
        IronLog.INTERNAL.verbose("updateWaterfall() - next waterfall is " + sb.toString());
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22264a(int i2) {
        m22265a(i2, (Object[][]) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22265a(int i2, Object[][] objArr) {
        m22266a(i2, objArr, this.f16473n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22266a(int i2, Object[][] objArr, int i3) {
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
        try {
            ISBannerSize m22305k = m22305k();
            if (m22305k != null) {
                m22283a(mediationAdditionalData, m22305k);
            }
            if (this.f16470k != null) {
                mediationAdditionalData.put("placement", m22306l());
            }
            mediationAdditionalData.put("sessionDepth", i3);
            if (!TextUtils.isEmpty(this.f16476q)) {
                mediationAdditionalData.put("auctionId", this.f16476q);
            }
            JSONObject jSONObject = this.f16477r;
            if (jSONObject != null && jSONObject.length() > 0) {
                mediationAdditionalData.put("genericParams", this.f16477r);
            }
            if (m22290b(i2)) {
                mediationAdditionalData.put(IronSourceConstants.AUCTION_TRIALS, this.f16479t);
                if (!TextUtils.isEmpty(this.f16478s)) {
                    mediationAdditionalData.put(IronSourceConstants.AUCTION_FALLBACK, this.f16478s);
                }
            }
            if (objArr != null) {
                for (Object[] objArr2 : objArr) {
                    mediationAdditionalData.put(objArr2[0].toString(), objArr2[1]);
                }
            }
        } catch (Exception e2) {
            IronLog.INTERNAL.error(Log.getStackTraceString(e2));
        }
        C7034e.m21481i().mo20696a(new C6924b(i2, mediationAdditionalData));
    }

    /* renamed from: a */
    private void m22267a(View view, FrameLayout.LayoutParams layoutParams) {
        IronSourceBannerLayout ironSourceBannerLayout = this.f16469j;
        if (ironSourceBannerLayout != null) {
            C7119t.m22387a(ironSourceBannerLayout, view, layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22268a(NetworkSettings networkSettings) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(String.format("Start initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
        AbstractAdapter m21228a = C6996d.m21220b().m21228a(networkSettings, networkSettings.getBannerSettings(), false);
        if (m21228a != null) {
            C7120t0 c7120t0 = new C7120t0(this.f16466g, this, networkSettings, m21228a, this.f16473n, m22310p());
            this.f16474o.put(c7120t0.mo21080c(), c7120t0);
        } else {
            ironLog.verbose(networkSettings.getProviderInstanceName() + " can't load adapter");
        }
        ironLog.verbose(String.format("Done initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
    }

    /* renamed from: a */
    private void m22269a(C7098p c7098p) {
        C7120t0 c7120t0 = this.f16474o.get(c7098p.m22208c());
        if (c7120t0 == null) {
            IronLog.INTERNAL.error("could not find matching smash for auction response item - item = " + c7098p.m22208c());
            return;
        }
        AbstractAdapter m21227a = C6996d.m21220b().m21227a(c7120t0.f17050b.m21888h());
        if (m21227a != null) {
            C7120t0 c7120t02 = new C7120t0(this.f16466g, this, c7120t0.f17050b.m21888h(), m21227a, this.f16473n, this.f16476q, this.f16477r, this.f16479t, this.f16478s, m22310p());
            c7120t02.m22769a(true);
            this.f16475p.add(c7120t02);
            this.f16483x.put(c7120t02.mo21080c(), c7098p);
            this.f16484y.put(c7098p.m22208c(), C7058k.a.ISAuctionPerformanceDidntAttemptToLoad);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22270a(h hVar) {
        IronLog.INTERNAL.verbose("from '" + this.f16467h + "' to '" + hVar + "'");
        synchronized (this.f16458A) {
            this.f16467h = hVar;
        }
    }

    /* renamed from: a */
    private void m22279a(C7120t0 c7120t0, C7098p c7098p) {
        this.f16480u.m21720a(c7098p, c7120t0.m22774g(), this.f16481v, m22306l());
        m22513a(this.f16483x.get(c7120t0.mo21080c()), m22306l());
    }

    /* renamed from: a */
    private void m22280a(List<NetworkSettings> list, C7104s c7104s) {
        ArrayList arrayList = new ArrayList();
        Iterator<NetworkSettings> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new f(it.next()));
        }
        IronSourceThreadManager.INSTANCE.executeTasks(c7104s.m22335c().m21954l(), c7104s.m22335c().m21957o(), arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22281a(Map<String, Object> map, List<String> list, StringBuilder sb) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("auction waterfallString = " + ((Object) sb));
        if (map.size() != 0 || list.size() != 0) {
            m22265a(IronSourceConstants.BN_AUCTION_REQUEST_WATERFALL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, sb.toString()}});
            C7048h c7048h = this.f16480u;
            if (c7048h != null) {
                c7048h.m21718a(ContextProvider.getInstance().getApplicationContext(), map, list, this.f16482w, this.f16473n, this.f16686c, m22302j());
                return;
            } else {
                ironLog.error("mAuctionHandler is null");
                return;
            }
        }
        m22265a(IronSourceConstants.BN_AUCTION_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1005}, new Object[]{IronSourceConstants.EVENTS_DURATION, 0}});
        if (m22284a(h.AUCTION, h.LOADED)) {
            this.f16468i.m20755a(TimeUnit.SECONDS.toMillis(this.f16466g.m22338f()));
            return;
        }
        C7158w.m22744a().m22749a(IronSource.AD_UNIT.BANNER, new IronSourceError(1005, "No candidates available for auctioning"));
        m22265a(IronSourceConstants.BN_CALLBACK_LOAD_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1005}});
        m22270a(h.READY_TO_LOAD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22282a(Map<String, Object> map, List<String> list, StringBuilder sb, List<CallableC6988a> list2) {
        if (list2.isEmpty()) {
            m22281a(map, list, sb);
            return;
        }
        C6991d c6991d = new C6991d();
        e eVar = new e(map, sb, list);
        m22264a(IronSourceConstants.BN_COLLECT_TOKENS);
        c6991d.m21186a(list2, eVar, this.f16462E, TimeUnit.MILLISECONDS);
    }

    /* renamed from: a */
    private static void m22283a(JSONObject jSONObject, ISBannerSize iSBannerSize) {
        char c2;
        try {
            String description = iSBannerSize.getDescription();
            switch (description.hashCode()) {
                case -387072689:
                    if (description.equals(C7119t.f16573c)) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 72205083:
                    if (description.equals(C7119t.f16572b)) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 79011241:
                    if (description.equals(C7119t.f16575e)) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1951953708:
                    if (description.equals(C7119t.f16571a)) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1999208305:
                    if (description.equals(C7119t.f16576f)) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            if (c2 == 0) {
                jSONObject.put(C7119t.f16577g, 1);
            } else if (c2 == 1) {
                jSONObject.put(C7119t.f16577g, 2);
            } else if (c2 == 2) {
                jSONObject.put(C7119t.f16577g, 3);
            } else if (c2 == 3) {
                jSONObject.put(C7119t.f16577g, 5);
            } else if (c2 == 4) {
                jSONObject.put(C7119t.f16577g, 6);
                jSONObject.put("custom_banner_size", iSBannerSize.getWidth() + "x" + iSBannerSize.getHeight());
            }
            if (iSBannerSize.isAdaptive()) {
                String str = C7119t.f16583m;
                if (jSONObject.has(IronSourceConstants.EVENTS_EXT1)) {
                    str = jSONObject.optString(IronSourceConstants.EVENTS_EXT1) + " , Adaptive=true";
                }
                jSONObject.put(IronSourceConstants.EVENTS_EXT1, str);
            }
        } catch (Exception e2) {
            IronLog.INTERNAL.error(Log.getStackTraceString(e2));
        }
    }

    /* renamed from: a */
    private boolean m22284a(h hVar, h hVar2) {
        boolean z;
        synchronized (this.f16458A) {
            if (this.f16467h == hVar) {
                IronLog.INTERNAL.verbose("set state from '" + this.f16467h + "' to '" + hVar2 + "'");
                this.f16467h = hVar2;
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: b */
    private String m22285b(C7098p c7098p) {
        C7120t0 c7120t0 = this.f16474o.get(c7098p.m22208c());
        return ((c7120t0 == null ? !TextUtils.isEmpty(c7098p.m22215j()) : c7120t0.m22781p()) ? "2" : "1") + c7098p.m22208c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m22288b(Map<String, Object> map, List<String> list, StringBuilder sb, List<CallableC6988a> list2) {
        if (C7151m.m22681d(ContextProvider.getInstance().getApplicationContext(), m22306l())) {
            return;
        }
        for (C7120t0 c7120t0 : this.f16474o.values()) {
            AdData createAdDataForNetworkAdapter = AdData.createAdDataForNetworkAdapter(c7120t0.f17052d, IronSource.AD_UNIT.BANNER, null, this.f16469j);
            if (c7120t0.m22781p()) {
                if (this.f16461D) {
                    list2.add(new CallableC6988a(c7120t0.m22774g(), c7120t0.mo21080c(), createAdDataForNetworkAdapter, c7120t0, null, null));
                } else {
                    try {
                        Map<String, Object> mo21182a = c7120t0.mo21182a(createAdDataForNetworkAdapter);
                        if (mo21182a != null) {
                            map.put(c7120t0.mo21080c(), mo21182a);
                            sb.append(c7120t0.m22774g() + c7120t0.mo21080c() + ",");
                        } else {
                            c7120t0.m22404a(IronSourceConstants.TROUBLESHOOTING_BN_BIDDING_DATA_MISSING, new Object[][]{new Object[]{"reason", "Missing bidding data"}});
                        }
                    } catch (Exception e2) {
                        String str = "prepareAuctionCandidates - exception while calling smash.getBiddingData - " + e2.getMessage();
                        IronLog.INTERNAL.error(str);
                        c7120t0.m22404a(IronSourceConstants.TROUBLESHOOTING_BN_INTERNAL_ERROR, new Object[][]{new Object[]{"reason", str}});
                    } catch (NoClassDefFoundError e3) {
                        String str2 = "prepareAuctionCandidates - error while calling smash.getBiddingData - " + e3.getMessage();
                        IronLog.INTERNAL.error(str2);
                        c7120t0.m22404a(IronSourceConstants.TROUBLESHOOTING_BN_INTERNAL_ERROR, new Object[][]{new Object[]{"reason", str2}});
                    }
                }
            } else if (!c7120t0.m22781p()) {
                list.add(c7120t0.mo21080c());
                sb.append(c7120t0.m22774g() + c7120t0.mo21080c() + ",");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m22289b(boolean z) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("current state = " + this.f16467h);
        if (!m22284a(h.STARTED_LOADING, this.f16466g.m22343k() ? z ? h.AUCTION : h.FIRST_AUCTION : z ? h.RELOADING : h.LOADING)) {
            ironLog.error("wrong state - " + this.f16467h);
            return;
        }
        this.f16459B = new C7143e();
        this.f16476q = "";
        this.f16477r = null;
        this.f16471l = 0;
        this.f16473n = this.f16464e.mo23949a(IronSource.AD_UNIT.BANNER);
        m22264a(z ? IronSourceConstants.BN_RELOAD : 3001);
        if (this.f16466g.m22343k()) {
            m22315u();
        } else {
            m22318x();
            m22314t();
        }
    }

    /* renamed from: b */
    private boolean m22290b(int i2) {
        return i2 == 3201 || i2 == 3110 || i2 == 3111 || i2 == 3116 || i2 == 3119 || i2 == 3112 || i2 == 3115 || i2 == 3501 || i2 == 3502 || i2 == 3506;
    }

    /* renamed from: f */
    private void m22294f(C7120t0 c7120t0) {
        String str;
        IronSourceBannerLayout ironSourceBannerLayout = this.f16469j;
        if (ironSourceBannerLayout == null || ironSourceBannerLayout.isDestroyed()) {
            return;
        }
        IronSourceBannerLayout ironSourceBannerLayout2 = null;
        if (c7120t0.m22781p()) {
            str = this.f16483x.get(c7120t0.mo21080c()).m22215j();
            c7120t0.m22771c(str);
        } else {
            str = null;
        }
        JSONObject m22206a = this.f16483x.get(c7120t0.mo21080c()).m22206a();
        try {
            ironSourceBannerLayout2 = this.f16469j.m20769b();
        } catch (Exception e2) {
            IronLog.INTERNAL.verbose("Failed to make copy of banner layout: " + e2.getMessage());
        }
        c7120t0.m22405a(ironSourceBannerLayout2, this.f16470k, str, m22206a);
    }

    /* renamed from: g */
    private boolean m22297g() {
        IronSourceBannerLayout ironSourceBannerLayout = this.f16469j;
        return (ironSourceBannerLayout == null || ironSourceBannerLayout.isDestroyed()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m22298h() {
        if (this.f16472m != null) {
            IronLog.INTERNAL.verbose("mActiveSmash = " + this.f16472m.m22773f());
            this.f16472m.m22407t();
            this.f16472m = null;
        }
    }

    /* renamed from: i */
    private List<C7098p> m22301i() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (C7120t0 c7120t0 : this.f16474o.values()) {
            if (!c7120t0.m22781p() && !C7151m.m22681d(ContextProvider.getInstance().getApplicationContext(), m22306l())) {
                copyOnWriteArrayList.add(new C7098p(c7120t0.mo21080c()));
            }
        }
        return copyOnWriteArrayList;
    }

    /* renamed from: j */
    private ISBannerSize m22302j() {
        IronSourceBannerLayout ironSourceBannerLayout = this.f16469j;
        if (ironSourceBannerLayout == null || ironSourceBannerLayout.getSize() == null) {
            return null;
        }
        return this.f16469j.getSize().isSmart() ? AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext()) ? ISBannerSize.f15010e : ISBannerSize.BANNER : this.f16469j.getSize();
    }

    /* renamed from: k */
    private ISBannerSize m22305k() {
        IronSourceBannerLayout ironSourceBannerLayout = this.f16469j;
        if (ironSourceBannerLayout != null) {
            return ironSourceBannerLayout.getSize();
        }
        return null;
    }

    /* renamed from: l */
    private String m22306l() {
        C7078i c7078i = this.f16470k;
        return c7078i != null ? c7078i.getPlacementName() : "";
    }

    /* renamed from: m */
    private void m22308m() {
        String str = this.f16475p.isEmpty() ? "Empty waterfall" : "Mediation No fill";
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("errorReason = ".concat(str));
        m22329g((C7120t0) null);
        h hVar = h.LOADING;
        h hVar2 = h.READY_TO_LOAD;
        if (m22284a(hVar, hVar2)) {
            m22265a(IronSourceConstants.BN_CALLBACK_LOAD_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 606}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7143e.m22607a(this.f16459B))}});
            C7158w.m22744a().m22749a(IronSource.AD_UNIT.BANNER, new IronSourceError(606, str));
        } else if (m22284a(h.RELOADING, h.LOADED)) {
            m22265a(IronSourceConstants.BN_CALLBACK_RELOAD_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7143e.m22607a(this.f16459B))}});
            C7158w.m22744a().m22750b(IronSource.AD_UNIT.BANNER, new IronSourceError(606, str), true);
            this.f16468i.m20755a(TimeUnit.SECONDS.toMillis(this.f16466g.m22338f()));
        } else {
            m22270a(hVar2);
            ironLog.error("wrong state = " + this.f16467h);
        }
    }

    /* renamed from: n */
    private void m22309n() {
        String m22306l = m22306l();
        C7151m.m22669a(ContextProvider.getInstance().getApplicationContext(), m22306l);
        if (C7151m.m22681d(ContextProvider.getInstance().getApplicationContext(), m22306l)) {
            m22264a(IronSourceConstants.BN_PLACEMENT_CAPPED);
        }
    }

    /* renamed from: p */
    private boolean m22310p() {
        h hVar = this.f16467h;
        return hVar == h.RELOADING || hVar == h.AUCTION;
    }

    /* renamed from: q */
    private boolean m22311q() {
        boolean z;
        synchronized (this.f16458A) {
            z = this.f16467h == h.LOADED;
        }
        return z;
    }

    /* renamed from: r */
    private boolean m22312r() {
        boolean z;
        synchronized (this.f16458A) {
            h hVar = this.f16467h;
            z = hVar == h.FIRST_AUCTION || hVar == h.AUCTION;
        }
        return z;
    }

    /* renamed from: s */
    private boolean m22313s() {
        boolean z;
        synchronized (this.f16458A) {
            h hVar = this.f16467h;
            z = hVar == h.LOADING || hVar == h.RELOADING;
        }
        return z;
    }

    /* renamed from: t */
    private void m22314t() {
        try {
            for (int i2 = this.f16471l; i2 < this.f16475p.size(); i2++) {
                C7120t0 c7120t0 = this.f16475p.get(i2);
                if (c7120t0.m22775h()) {
                    IronLog.INTERNAL.verbose("loading smash - " + c7120t0.m22773f());
                    this.f16471l = i2 + 1;
                    m22294f(c7120t0);
                    return;
                }
            }
            m22308m();
        } catch (Exception e2) {
            m22265a(IronSourceConstants.TROUBLESHOOTING_BN_INTERNAL_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, "loadNextSmash"}, new Object[]{"reason", Log.getStackTraceString(e2)}});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m22315u() {
        IronLog.INTERNAL.verbose();
        AsyncTask.execute(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void m22316v() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("");
        if (m22284a(h.LOADED, h.STARTED_LOADING)) {
            m22289b(true);
            return;
        }
        ironLog.error("wrong state = " + this.f16467h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public void m22317w() {
        if (this.f16484y.isEmpty()) {
            return;
        }
        this.f16482w.m21833a(this.f16484y);
        this.f16484y.clear();
    }

    /* renamed from: x */
    private void m22318x() {
        List<C7098p> m22301i = m22301i();
        this.f16476q = m22517e();
        m22263a(m22301i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public boolean m22319y() {
        long m22383a = C7119t.m22383a(this.f16485z, this.f16466g.m22341i());
        if (m22383a <= 0) {
            return false;
        }
        IronLog.INTERNAL.verbose("waiting before auction - timeToWaitBeforeAuction = " + m22383a);
        new Timer().schedule(new g(), m22383a);
        return true;
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7027e
    /* renamed from: a */
    public void mo20975a(int i2, String str, int i3, String str2, long j2) {
        String str3 = "Auction failed | moving to fallback waterfall (error " + i2 + " - " + str + ")";
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(str3);
        IronSourceUtils.sendAutomationLog("BN: " + str3);
        if (!m22312r()) {
            ironLog.warning("wrong state - mCurrentState = " + this.f16467h);
            return;
        }
        this.f16478s = str2;
        this.f16479t = i3;
        this.f16477r = null;
        m22318x();
        m22265a(IronSourceConstants.BN_AUCTION_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}, new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2)}, new Object[]{"reason", str}});
        m22270a(this.f16467h == h.FIRST_AUCTION ? h.LOADING : h.RELOADING);
        m22314t();
    }

    /* renamed from: a */
    public void m22320a(IronSourceBannerLayout ironSourceBannerLayout) {
        IronLog.INTERNAL.verbose();
        C7119t.m22389a(ironSourceBannerLayout, new b(ironSourceBannerLayout));
    }

    /* renamed from: a */
    public void m22321a(IronSourceBannerLayout ironSourceBannerLayout, C7078i c7078i) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        m22509a(ad_unit);
        m22518f();
        if (!m22284a(h.READY_TO_LOAD, h.STARTED_LOADING)) {
            IronLog.API.error("can't load banner - loadBanner already called and still in progress");
        } else if (C7158w.m22744a().m22751b(ad_unit)) {
            ironLog.verbose("can't load banner - already has pending invocation");
        } else {
            C7119t.m22388a(ironSourceBannerLayout, c7078i, new a(c7078i, ironSourceBannerLayout));
        }
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7105s0
    /* renamed from: a */
    public void mo22322a(IronSourceError ironSourceError, C7120t0 c7120t0, boolean z) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("error = " + ironSourceError);
        if (c7120t0.m22410x() == this.f16476q) {
            if (m22313s()) {
                this.f16484y.put(c7120t0.mo21080c(), C7058k.a.ISAuctionPerformanceFailedToLoad);
                m22314t();
                return;
            } else {
                ironLog.warning("wrong state - mCurrentState = " + this.f16467h);
                return;
            }
        }
        ironLog.error("invoked with auctionId: " + c7120t0.m22410x() + " and the current id is " + this.f16476q);
        c7120t0.m22404a(IronSourceConstants.TROUBLESHOOTING_BN_MANAGER_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 3}, new Object[]{"reason", "Wrong auction " + c7120t0.m22410x() + " State - " + this.f16467h}, new Object[]{IronSourceConstants.EVENTS_EXT1, c7120t0.mo21080c()}});
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7105s0
    /* renamed from: a */
    public void mo22323a(C7120t0 c7120t0) {
        C7098p c7098p;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(c7120t0.m22773f());
        if (m22311q()) {
            if (this.f16466g.m22343k() && this.f16466g.m22334b().m22606p() && (c7098p = this.f16483x.get(c7120t0.mo21080c())) != null) {
                m22279a(c7120t0, c7098p);
            }
            m22264a(IronSourceConstants.BN_CALLBACK_SHOW);
            return;
        }
        ironLog.warning("wrong state - mCurrentState = " + this.f16467h);
        String mo21080c = c7120t0.mo21080c();
        m22265a(IronSourceConstants.TROUBLESHOOTING_BN_MANAGER_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1}, new Object[]{"reason", "Wrong State - " + this.f16467h}, new Object[]{IronSourceConstants.EVENTS_EXT1, mo21080c}});
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7105s0
    /* renamed from: a */
    public void mo22324a(C7120t0 c7120t0, View view, FrameLayout.LayoutParams layoutParams) {
        Object[][] objArr;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("smash = " + c7120t0.m22773f());
        if (c7120t0.m22410x() != this.f16476q) {
            ironLog.error("invoked with auctionId: " + c7120t0.m22410x() + " and the current id is " + this.f16476q);
            c7120t0.m22404a(IronSourceConstants.TROUBLESHOOTING_BN_MANAGER_UNEXPECTED_STATE, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 2}, new Object[]{"reason", "Wrong auction id " + c7120t0.m22410x() + " State - " + this.f16467h}, new Object[]{IronSourceConstants.EVENTS_EXT1, c7120t0.mo21080c()}});
            return;
        }
        if (!m22313s()) {
            ironLog.warning("wrong state - mCurrentState = " + this.f16467h);
            return;
        }
        C7120t0 c7120t02 = this.f16472m;
        if (c7120t02 != null) {
            c7120t02.mo22406q();
        }
        m22329g(c7120t0);
        this.f16472m = c7120t0;
        m22267a(view, layoutParams);
        this.f16484y.put(c7120t0.mo21080c(), C7058k.a.ISAuctionPerformanceShowedSuccessfully);
        if (this.f16466g.m22343k()) {
            C7098p c7098p = this.f16483x.get(c7120t0.mo21080c());
            if (c7098p != null) {
                m22511a(c7098p.m22205a(m22306l()));
                this.f16480u.m21719a(c7098p, c7120t0.m22774g(), this.f16481v);
                this.f16480u.m21722a(this.f16475p, this.f16483x, c7120t0.m22774g(), this.f16481v, c7098p);
                if (!this.f16466g.m22334b().m22606p()) {
                    m22279a(c7120t0, c7098p);
                }
            } else {
                String mo21080c = c7120t0.mo21080c();
                ironLog.error("onLoadSuccess winner instance " + mo21080c + " missing from waterfall. auctionId = " + this.f16476q);
                m22265a(IronSourceConstants.TROUBLESHOOTING_BN_NOTIFICATIONS_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}, new Object[]{"reason", "Loaded missing"}, new Object[]{IronSourceConstants.EVENTS_EXT1, mo21080c}});
            }
        }
        if (this.f16467h == h.LOADING) {
            if (m22297g()) {
                C7100q.m22220a().m22243a(this.f16687d, false);
                objArr = new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7143e.m22607a(this.f16459B))}};
            } else {
                objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7143e.m22607a(this.f16459B))}};
            }
            m22265a(IronSourceConstants.BN_CALLBACK_LOAD_SUCCESS, objArr);
        } else {
            if (m22297g()) {
                C7100q.m22220a().m22243a(this.f16687d, true);
            }
            IronSourceUtils.sendAutomationLog("bannerReloadSucceeded");
            m22265a(IronSourceConstants.BN_CALLBACK_RELOAD_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(C7143e.m22607a(this.f16459B))}});
        }
        m22309n();
        this.f16465f.mo23950b(IronSource.AD_UNIT.BANNER);
        m22270a(h.LOADED);
        this.f16468i.m20755a(TimeUnit.SECONDS.toMillis(this.f16466g.m22338f()));
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7027e
    /* renamed from: a */
    public void mo20987a(List<C7098p> list, String str, C7098p c7098p, JSONObject jSONObject, JSONObject jSONObject2, int i2, long j2, int i3, String str2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("auctionId = " + str);
        if (!m22312r()) {
            ironLog.warning("wrong state - mCurrentState = " + this.f16467h);
            return;
        }
        this.f16478s = "";
        this.f16476q = str;
        this.f16479t = i2;
        this.f16481v = c7098p;
        this.f16477r = jSONObject;
        if (!TextUtils.isEmpty(str2)) {
            m22265a(88002, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i3)}, new Object[]{"reason", str2}});
        }
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        m22514a(jSONObject2, ad_unit);
        if (!this.f16685b.m22578a(ad_unit)) {
            m22265a(IronSourceConstants.BN_AUCTION_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}});
            m22270a(this.f16467h == h.FIRST_AUCTION ? h.LOADING : h.RELOADING);
            m22265a(IronSourceConstants.BN_AUCTION_RESPONSE_WATERFALL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, m22263a(list)}});
            m22314t();
            return;
        }
        m22265a(IronSourceConstants.BN_AD_UNIT_CAPPED, new Object[][]{new Object[]{"auctionId", str}});
        h hVar = this.f16467h;
        m22270a(h.READY_TO_LOAD);
        if (hVar == h.FIRST_AUCTION) {
            C7158w.m22744a().m22749a(ad_unit, new IronSourceError(IronSourceError.ERROR_AD_UNIT_CAPPED, "Ad unit is capped"));
        }
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7105s0
    /* renamed from: b */
    public void mo22325b(C7120t0 c7120t0) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(c7120t0.m22773f());
        if (m22297g()) {
            C7100q.m22220a().m22248b(this.f16687d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        m22266a(IronSourceConstants.BN_CALLBACK_CLICK, objArr, c7120t0.m22779n());
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7105s0
    /* renamed from: c */
    public void mo22326c(C7120t0 c7120t0) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(c7120t0.m22773f());
        if (m22297g()) {
            C7100q.m22220a().m22251c(this.f16687d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        m22266a(IronSourceConstants.BN_CALLBACK_LEAVE_APP, objArr, c7120t0.m22779n());
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7105s0
    /* renamed from: d */
    public void mo22327d(C7120t0 c7120t0) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(c7120t0.m22773f());
        if (m22297g()) {
            C7100q.m22220a().m22253e(this.f16687d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        m22266a(IronSourceConstants.BN_CALLBACK_PRESENT_SCREEN, objArr, c7120t0.m22779n());
    }

    @Override // com.ironsource.mediationsdk.InterfaceC7105s0
    /* renamed from: e */
    public void mo22328e(C7120t0 c7120t0) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(c7120t0.m22773f());
        if (m22297g()) {
            C7100q.m22220a().m22252d(this.f16687d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        m22266a(IronSourceConstants.BN_CALLBACK_DISMISS_SCREEN, objArr, c7120t0.m22779n());
    }

    /* renamed from: g */
    public void m22329g(C7120t0 c7120t0) {
        Iterator<C7120t0> it = this.f16475p.iterator();
        while (it.hasNext()) {
            C7120t0 next = it.next();
            if (!next.equals(c7120t0)) {
                next.mo22406q();
            }
        }
    }

    /* renamed from: o */
    public boolean m22330o() {
        IronLog ironLog;
        String str;
        if (!this.f16469j.isShown()) {
            ironLog = IronLog.INTERNAL;
            str = "banner or one of its parents are INVISIBLE or GONE";
        } else {
            if (this.f16469j.hasWindowFocus()) {
                boolean globalVisibleRect = this.f16469j.getGlobalVisibleRect(new Rect());
                IronLog.INTERNAL.verbose("visible = " + globalVisibleRect);
                return globalVisibleRect;
            }
            ironLog = IronLog.INTERNAL;
            str = "banner has no window focus";
        }
        ironLog.verbose(str);
        return false;
    }
}
