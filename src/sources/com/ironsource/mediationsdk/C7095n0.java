package com.ironsource.mediationsdk;

import android.content.Context;
import android.content.IntentFilter;
import android.os.CountDownTimer;
import android.os.Handler;
import android.text.TextUtils;
import com.ironsource.environment.C6891e;
import com.ironsource.environment.C6893g;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.InterfaceC6902k;
import com.ironsource.environment.NetworkStateReceiver;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.C7044g0;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.globalData.C7046a;
import com.ironsource.mediationsdk.integration.IntegrationHelper;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.C7072c;
import com.ironsource.mediationsdk.model.C7073d;
import com.ironsource.mediationsdk.model.C7092w;
import com.ironsource.mediationsdk.sdk.C7109d;
import com.ironsource.mediationsdk.sdk.SegmentListener;
import com.ironsource.mediationsdk.utils.C7140b;
import com.ironsource.mediationsdk.utils.C7152n;
import com.ironsource.mediationsdk.utils.InterfaceC7148j;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.ironsource.mediationsdk.n0 */
/* loaded from: classes3.dex */
class C7095n0 implements InterfaceC6902k {

    /* renamed from: A */
    private static C7095n0 f16323A;

    /* renamed from: a */
    private C6995c1 f16324a;

    /* renamed from: o */
    private NetworkStateReceiver f16338o;

    /* renamed from: p */
    private CountDownTimer f16339p;

    /* renamed from: s */
    private String f16342s;

    /* renamed from: t */
    private C7152n f16343t;

    /* renamed from: v */
    private SegmentListener f16345v;

    /* renamed from: x */
    private long f16347x;

    /* renamed from: b */
    private int f16325b = e.f16363e;

    /* renamed from: c */
    private final String f16326c = "appKey";

    /* renamed from: d */
    private final String f16327d = getClass().getSimpleName();

    /* renamed from: k */
    private boolean f16334k = false;

    /* renamed from: m */
    private boolean f16336m = false;

    /* renamed from: q */
    private List<InterfaceC7148j> f16340q = new ArrayList();

    /* renamed from: r */
    private String f16341r = "";

    /* renamed from: z */
    private f f16349z = new a();

    /* renamed from: u */
    private d f16344u = d.NOT_INIT;

    /* renamed from: l */
    private Handler f16335l = IronSourceThreadManager.INSTANCE.getInitHandler();

    /* renamed from: e */
    private int f16328e = 1;

    /* renamed from: f */
    private int f16329f = 0;

    /* renamed from: g */
    private int f16330g = 62;

    /* renamed from: h */
    private int f16331h = 12;

    /* renamed from: i */
    private int f16332i = 5;

    /* renamed from: n */
    private AtomicBoolean f16337n = new AtomicBoolean(true);

    /* renamed from: j */
    private boolean f16333j = false;

    /* renamed from: w */
    private boolean f16346w = false;

    /* renamed from: y */
    private C7046a f16348y = new C7046a();

    /* renamed from: com.ironsource.mediationsdk.n0$a */
    class a extends f {
        a() {
            super();
        }

        @Override // java.lang.Runnable
        public void run() {
            C7092w m21904i;
            try {
                C7044g0 m21602o = C7044g0.m21602o();
                C7029e1.m21396f().m21397a();
                if (!TextUtils.isEmpty(C7095n0.this.f16341r)) {
                    C7109d.m22360a().m22362a("userId", C7095n0.this.f16341r);
                }
                if (!TextUtils.isEmpty(C7095n0.this.f16342s)) {
                    C7109d.m22360a().m22362a("appKey", C7095n0.this.f16342s);
                }
                C7095n0.this.f16348y.m21710h(C7095n0.this.f16341r);
                C7095n0.this.f16347x = new Date().getTime();
                C7095n0.this.f16343t = m21602o.m21650b(ContextProvider.getInstance().getApplicationContext(), C7095n0.this.f16341r, this.f16366c);
                if (C7095n0.this.f16343t == null) {
                    if (C7095n0.this.f16329f == 3) {
                        C7095n0.this.f16346w = true;
                        Iterator it = C7095n0.this.f16340q.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC7148j) it.next()).mo21621a();
                        }
                    }
                    if (this.f16364a && C7095n0.this.f16329f < C7095n0.this.f16330g) {
                        C7095n0.this.f16333j = true;
                        C7095n0.this.f16335l.postDelayed(this, C7095n0.this.f16328e * 1000);
                        if (C7095n0.this.f16329f < C7095n0.this.f16331h) {
                            C7095n0.m22127a(C7095n0.this, 2);
                        }
                    }
                    if ((!this.f16364a || C7095n0.this.f16329f == C7095n0.this.f16332i) && !C7095n0.this.f16334k) {
                        C7095n0.this.f16334k = true;
                        if (TextUtils.isEmpty(this.f16365b)) {
                            this.f16365b = IronSourceConstants.FALSE_AVAILABILITY_REASON_NO_SERVER_RESPONSE;
                        }
                        Iterator it2 = C7095n0.this.f16340q.iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC7148j) it2.next()).mo21665d(this.f16365b);
                        }
                        C7095n0.this.m22134a(d.INIT_FAILED);
                        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "Mediation availability false reason: No server response", 1);
                    }
                    C7095n0.m22144f(C7095n0.this);
                    return;
                }
                C7095n0.this.f16335l.removeCallbacks(this);
                if (!C7095n0.this.f16343t.m22717m()) {
                    if (C7095n0.this.f16334k) {
                        return;
                    }
                    C7095n0.this.m22134a(d.INIT_FAILED);
                    C7095n0.this.f16334k = true;
                    Iterator it3 = C7095n0.this.f16340q.iterator();
                    while (it3.hasNext()) {
                        ((InterfaceC7148j) it3.next()).mo21665d(IronSourceConstants.FALSE_AVAILABILITY_REASON_SERVER_RESPONSE_IS_NOT_VALID);
                    }
                    return;
                }
                C7095n0.this.m22134a(d.INITIATED);
                C7095n0 c7095n0 = C7095n0.this;
                c7095n0.m22162a(c7095n0.f16343t);
                C7095n0.this.m22165b(m21602o.m21613A());
                C7140b m21900e = C7095n0.this.f16343t.m22708b().getApplicationConfigurations().m21900e();
                if (m21900e != null) {
                    C6893g c6893g = C6893g.f14594a;
                    c6893g.m20565c(m21900e.getShouldUseAppSet());
                    c6893g.m20561a(m21900e.getShouldReuseAdvId());
                    c6893g.m20560a(m21900e.getUserAgentExpirationThresholdInHours());
                    IronSourceThreadManager.INSTANCE.setUseSharedExecutorService(m21900e.getShouldUseSharedThreadPool());
                }
                C7095n0.this.m22158a(ContextProvider.getInstance().getApplicationContext(), C7095n0.this.f16343t);
                m21602o.m21622a(new Date().getTime() - C7095n0.this.f16347x);
                C7095n0.this.f16324a = new C6995c1();
                C7095n0.this.f16324a.m21208a();
                if (C7095n0.this.f16343t.m22708b().getApplicationConfigurations().m21901f() && ContextProvider.getInstance().getApplicationContext() != null) {
                    IntegrationHelper.validateIntegration(ContextProvider.getInstance().getApplicationContext());
                }
                List<IronSource.AD_UNIT> m22710e = C7095n0.this.f16343t.m22710e();
                Iterator it4 = C7095n0.this.f16340q.iterator();
                while (it4.hasNext()) {
                    ((InterfaceC7148j) it4.next()).mo21646a(m22710e, C7095n0.this.m22145f(), C7095n0.this.f16343t.m22708b());
                }
                if (C7095n0.this.f16345v != null && (m21904i = C7095n0.this.f16343t.m22708b().getApplicationConfigurations().m21904i()) != null && !TextUtils.isEmpty(m21904i.m22105c())) {
                    C7095n0.this.f16345v.onSegmentReceived(m21904i.m22105c());
                }
                C7073d m21898c = C7095n0.this.f16343t.m22708b().getApplicationConfigurations().m21898c();
                if (m21898c.m21918f()) {
                    C6891e.m20549d().m20551a(ContextProvider.getInstance().getApplicationContext(), m21898c.m21910b(), m21898c.m21916d(), m21898c.m21913c(), m21898c.m21917e(), IronSourceUtils.getSessionId(), m21898c.m21906a(), m21898c.m21919g());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.n0$b */
    class b implements Runnable {

        /* renamed from: com.ironsource.mediationsdk.n0$b$a */
        class a extends CountDownTimer {
            a(long j2, long j3) {
                super(j2, j3);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (C7095n0.this.f16334k) {
                    return;
                }
                C7095n0.this.f16334k = true;
                Iterator it = C7095n0.this.f16340q.iterator();
                while (it.hasNext()) {
                    ((InterfaceC7148j) it.next()).mo21665d(IronSourceConstants.FALSE_AVAILABILITY_REASON_NO_INTERNET);
                }
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "Mediation availability false reason: No internet connection", 1);
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j2) {
                if (j2 <= 45000) {
                    C7095n0.this.f16346w = true;
                    Iterator it = C7095n0.this.f16340q.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC7148j) it.next()).mo21621a();
                    }
                }
            }
        }

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7095n0.this.f16339p = new a(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS, MBInterstitialActivity.WEB_LOAD_TIME).start();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.n0$c */
    static /* synthetic */ class c {

        /* renamed from: a */
        static final /* synthetic */ int[] f16353a;

        static {
            int[] iArr = new int[d.values().length];
            f16353a = iArr;
            try {
                iArr[d.INIT_IN_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16353a[d.NOT_INIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16353a[d.INITIATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.n0$d */
    enum d {
        NOT_INIT,
        INIT_IN_PROGRESS,
        INIT_FAILED,
        INITIATED
    }

    /* renamed from: com.ironsource.mediationsdk.n0$e */
    public static class e {

        /* renamed from: a */
        public static int f16359a = 0;

        /* renamed from: b */
        public static int f16360b = 1;

        /* renamed from: c */
        public static int f16361c = 2;

        /* renamed from: d */
        public static int f16362d = 3;

        /* renamed from: e */
        public static int f16363e = 4;
    }

    /* renamed from: com.ironsource.mediationsdk.n0$f */
    abstract class f implements Runnable {

        /* renamed from: b */
        String f16365b;

        /* renamed from: a */
        boolean f16364a = true;

        /* renamed from: c */
        protected C7044g0.c f16366c = new a();

        /* renamed from: com.ironsource.mediationsdk.n0$f$a */
        class a implements C7044g0.c {
            a() {
            }

            @Override // com.ironsource.mediationsdk.C7044g0.c
            /* renamed from: a */
            public void mo21690a(String str) {
                f fVar = f.this;
                fVar.f16364a = false;
                fVar.f16365b = str;
            }
        }

        f() {
        }
    }

    private C7095n0() {
    }

    /* renamed from: a */
    static /* synthetic */ int m22127a(C7095n0 c7095n0, int i2) {
        int i3 = c7095n0.f16328e * i2;
        c7095n0.f16328e = i3;
        return i3;
    }

    /* renamed from: a */
    private static int m22128a(C7152n.a aVar, d dVar) {
        if (aVar == C7152n.a.CACHE) {
            return e.f16361c;
        }
        int i2 = c.f16353a[dVar.ordinal()];
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? e.f16359a : e.f16360b : e.f16363e : e.f16362d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m22134a(d dVar) {
        IronLog.INTERNAL.verbose("old status: " + this.f16344u + ", new status: " + dVar + ")");
        this.f16344u = dVar;
    }

    /* renamed from: c */
    public static synchronized C7095n0 m22139c() {
        C7095n0 c7095n0;
        synchronized (C7095n0.class) {
            if (f16323A == null) {
                f16323A = new C7095n0();
            }
            c7095n0 = f16323A;
        }
        return c7095n0;
    }

    /* renamed from: f */
    static /* synthetic */ int m22144f(C7095n0 c7095n0) {
        int i2 = c7095n0.f16329f;
        c7095n0.f16329f = i2 + 1;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public boolean m22145f() {
        return this.f16333j;
    }

    /* renamed from: a */
    public synchronized d m22157a() {
        return this.f16344u;
    }

    /* renamed from: a */
    public void m22158a(Context context, C7152n c7152n) {
        this.f16348y.m21710h(c7152n.m22709d().m21207d());
        this.f16348y.m21702b(c7152n.m22709d().m21206c());
        C7072c applicationConfigurations = c7152n.m22708b().getApplicationConfigurations();
        this.f16348y.m21698a(applicationConfigurations.m21896a());
        this.f16348y.m21705c(applicationConfigurations.m21897b().m21895b());
        this.f16348y.m21703b(applicationConfigurations.m21905j().m22726b());
        this.f16348y.m21697a(Boolean.valueOf(IronSourceUtils.getFirstSession(context)));
    }

    /* renamed from: a */
    public synchronized void m22159a(Context context, String str, String str2, IronSource.AD_UNIT... ad_unitArr) {
        try {
            AtomicBoolean atomicBoolean = this.f16337n;
            if (atomicBoolean == null || !atomicBoolean.compareAndSet(true, false)) {
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, this.f16327d + ": Multiple calls to init are not allowed", 2);
            } else {
                m22134a(d.INIT_IN_PROGRESS);
                this.f16341r = str2;
                this.f16342s = str;
                if (IronSourceUtils.isNetworkConnected(context)) {
                    this.f16335l.post(this.f16349z);
                } else {
                    this.f16336m = true;
                    if (this.f16338o == null) {
                        this.f16338o = new NetworkStateReceiver(context, this);
                    }
                    context.registerReceiver(this.f16338o, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new b());
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m22160a(SegmentListener segmentListener) {
        this.f16345v = segmentListener;
    }

    /* renamed from: a */
    public void m22161a(InterfaceC7148j interfaceC7148j) {
        if (interfaceC7148j == null) {
            return;
        }
        this.f16340q.add(interfaceC7148j);
    }

    /* renamed from: a */
    public synchronized void m22162a(C7152n c7152n) {
        int m22128a = m22128a(C7152n.m22687a(c7152n), this.f16344u);
        this.f16325b = m22128a;
        this.f16348y.m21701b(m22128a);
    }

    @Override // com.ironsource.environment.InterfaceC6902k
    /* renamed from: a */
    public void mo20608a(boolean z) {
        if (this.f16336m && z) {
            CountDownTimer countDownTimer = this.f16339p;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.f16336m = false;
            this.f16333j = true;
            this.f16335l.post(this.f16349z);
        }
    }

    /* renamed from: b */
    public int m22163b() {
        return this.f16325b;
    }

    /* renamed from: b */
    public void m22164b(InterfaceC7148j interfaceC7148j) {
        if (interfaceC7148j == null || this.f16340q.size() == 0) {
            return;
        }
        this.f16340q.remove(interfaceC7148j);
    }

    /* renamed from: b */
    public void m22165b(boolean z) {
        Map<String, String> m21936b;
        if (z && TextUtils.isEmpty(C7044g0.m21602o().m21683r()) && (m21936b = this.f16343t.m22708b().getApplicationConfigurations().m21899d().m21936b()) != null && !m21936b.isEmpty()) {
            for (String str : m21936b.keySet()) {
                if (IronSourceUtils.doesClassExist(str)) {
                    String str2 = m21936b.get(str);
                    if (!TextUtils.isEmpty(str2)) {
                        str = str2;
                    }
                    C7044g0.m21602o().mo21672h(str);
                    return;
                }
            }
        }
    }

    /* renamed from: d */
    public synchronized boolean m22166d() {
        return this.f16346w;
    }

    /* renamed from: e */
    void m22167e() {
        m22134a(d.INIT_FAILED);
    }
}
