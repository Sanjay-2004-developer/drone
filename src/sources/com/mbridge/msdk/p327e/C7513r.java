package com.mbridge.msdk.p327e;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ReportManager.java */
/* renamed from: com.mbridge.msdk.e.r */
/* loaded from: classes3.dex */
final class C7513r {

    /* renamed from: a */
    private final C7498c f20028a;

    /* renamed from: b */
    private final int f20029b;

    /* renamed from: c */
    private final int f20030c;

    /* renamed from: d */
    private final int f20031d;

    /* renamed from: e */
    private final C7506k f20032e;

    /* renamed from: i */
    private Handler f20036i;

    /* renamed from: f */
    private final AtomicInteger f20033f = new AtomicInteger(0);

    /* renamed from: g */
    private final AtomicInteger f20034g = new AtomicInteger(0);

    /* renamed from: h */
    private final Object f20035h = new Object();

    /* renamed from: j */
    private boolean f20037j = true;

    /* renamed from: k */
    private long f20038k = 0;

    /* renamed from: l */
    private volatile boolean f20039l = false;

    /* renamed from: m */
    private volatile boolean f20040m = false;

    public C7513r(C7506k c7506k) {
        this.f20028a = c7506k.m24957g();
        this.f20029b = c7506k.m24962l();
        this.f20030c = c7506k.m24963m();
        this.f20031d = c7506k.m24964n();
        this.f20032e = c7506k;
    }

    /* renamed from: a */
    public final void m25004a() {
        HandlerThread handlerThread = new HandlerThread("report_timer");
        handlerThread.start();
        b bVar = new b(handlerThread.getLooper(), this);
        this.f20036i = bVar;
        bVar.sendMessageDelayed(Message.obtain(bVar, 5), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        Handler handler = this.f20036i;
        handler.sendMessageDelayed(Message.obtain(handler, 1), this.f20030c);
        this.f20037j = false;
    }

    /* renamed from: b */
    public final void m25006b() {
        this.f20036i.removeMessages(1);
        Handler handler = this.f20036i;
        handler.sendMessage(Message.obtain(handler, 7));
    }

    /* renamed from: a */
    public final void m25005a(C7500e c7500e) {
        Handler handler = this.f20036i;
        handler.sendMessage(Message.obtain(handler, 6, c7500e));
    }

    /* renamed from: c */
    public final void m25007c() {
        synchronized (this.f20035h) {
            if (!this.f20039l) {
                this.f20039l = true;
                this.f20028a.m24903c();
            }
            if (!this.f20040m) {
                this.f20040m = true;
                this.f20034g.set(this.f20028a.m24897a());
            }
        }
    }

    /* renamed from: d */
    protected final boolean m25008d() {
        return this.f20034g.get() >= this.f20029b;
    }

    /* renamed from: e */
    final boolean m25009e() {
        return this.f20037j;
    }

    /* compiled from: ReportManager.java */
    /* renamed from: com.mbridge.msdk.e.r$b */
    private static final class b extends Handler {

        /* renamed from: a */
        private final C7513r f20043a;

        public b(Looper looper, C7513r c7513r) {
            super(looper);
            this.f20043a = c7513r;
        }

        @Override // android.os.Handler
        public final void dispatchMessage(Message message) {
            super.dispatchMessage(message);
            int i2 = message.what;
            if (i2 == 2 || i2 == 3) {
                m25012b();
                if (C7462a.f19844a) {
                    m25011a("触发上报（report result）当前 Event 数量：");
                }
                m25010a();
                return;
            }
            if (i2 == 5) {
                if (C7462a.f19844a) {
                    m25011a("触发删除 当前 Event 数量：");
                }
                C7513r.m24995c(this.f20043a);
                sendMessageDelayed(Message.obtain(this, 5), 120000L);
                return;
            }
            if (i2 != 6) {
                if (i2 == 7) {
                    this.f20043a.m25007c();
                    m25012b();
                    if (C7462a.f19844a) {
                        m25011a("触发上报（flush）当前 Event 数量：");
                    }
                    m25010a();
                    return;
                }
                m25012b();
                if (!C7520y.m25048a(this.f20043a.f20032e.m24955e())) {
                    if (C7462a.f19844a) {
                        Log.d("TrackManager", "当前网络不可用");
                        return;
                    }
                    return;
                } else {
                    if (C7462a.f19844a) {
                        m25011a("触发上报（timer）当前 Event 数量：");
                    }
                    m25010a();
                    return;
                }
            }
            C7513r.m24991a(this.f20043a);
            C7500e c7500e = message.obj instanceof C7500e ? (C7500e) message.obj : null;
            boolean z = false;
            if (C7462a.f19844a && !C7520y.m25049a(c7500e)) {
                m25011a(String.format("收到 Event( %s )，当前 Event 数量：", c7500e.m24906a()));
            }
            if (C7520y.m25052b(c7500e) && c7500e.m24916c() == 1) {
                z = true;
            }
            if (z || this.f20043a.m25008d()) {
                m25012b();
                if (C7462a.f19844a) {
                    m25011a("触发上报（notice check）当前 Event 数量：");
                }
                if (!C7520y.m25048a(this.f20043a.f20032e.m24955e())) {
                    if (C7462a.f19844a) {
                        Log.d("TrackManager", "当前网络不可用");
                        return;
                    }
                    return;
                }
                m25010a();
            }
        }

        /* renamed from: a */
        private void m25011a(String str) {
            Log.d("TrackManager", str + this.f20043a.f20034g.get() + " 数据库记录数：" + this.f20043a.f20028a.m24897a());
        }

        /* renamed from: a */
        private void m25010a() {
            try {
                C7513r.m24998f(this.f20043a);
            } catch (Exception e2) {
                if (C7462a.f19844a) {
                    Log.e("TrackManager", "report failed ", e2);
                }
            }
        }

        /* renamed from: b */
        private void m25012b() {
            try {
                removeMessages(1);
                removeMessages(6);
                removeMessages(2);
                removeMessages(3);
            } catch (Exception e2) {
                if (C7462a.f19844a) {
                    Log.e("TrackManager", "removeMessages failed ", e2);
                }
            }
            if (this.f20043a.m25009e()) {
                return;
            }
            try {
                sendMessageDelayed(Message.obtain(this, 1), C7520y.m25046a(this.f20043a.f20033f.get(), this.f20043a.f20038k, this.f20043a.f20030c));
            } catch (Exception e3) {
                if (C7462a.f19844a) {
                    Log.e("TrackManager", "sendMessageDelayed failed ", e3);
                }
            }
        }
    }

    /* compiled from: ReportManager.java */
    /* renamed from: com.mbridge.msdk.e.r$a */
    private static final class a implements InterfaceC7512q {

        /* renamed from: a */
        private final Handler f20041a;

        /* renamed from: b */
        private final C7513r f20042b;

        public a(Handler handler, C7513r c7513r) {
            this.f20041a = handler;
            this.f20042b = c7513r;
        }

        @Override // com.mbridge.msdk.p327e.InterfaceC7512q
        /* renamed from: a */
        public final void mo24988a(C7514s c7514s) {
            C7513r.m24992a(this.f20042b, c7514s.m25013a());
            C7513r.m25002j(this.f20042b);
            this.f20042b.f20038k = 0L;
            Handler handler = this.f20041a;
            handler.sendMessage(Message.obtain(handler, 2));
            if (C7462a.f19844a) {
                Log.d("TrackManager", "report success " + c7514s.m25013a().size() + " 剩余事件数：" + this.f20042b.f20034g.get() + " 个，数据库记录数：" + this.f20042b.f20028a.m24897a() + " 个");
            }
        }

        @Override // com.mbridge.msdk.p327e.InterfaceC7512q
        /* renamed from: a */
        public final void mo24989a(C7514s c7514s, int i2, String str) {
            C7513r.m24994b(this.f20042b, c7514s.m25013a());
            this.f20042b.f20038k = System.currentTimeMillis();
            int m25003k = C7513r.m25003k(this.f20042b);
            if (m25003k <= 10) {
                Handler handler = this.f20041a;
                handler.sendMessageDelayed(Message.obtain(handler, 3), m25003k * 1000);
            }
            if (C7462a.f19844a) {
                Log.d("TrackManager", "report failed " + c7514s.m25013a().size() + " 剩余事件数：" + this.f20042b.f20034g.get() + " 个，数据库记录数：" + this.f20042b.f20028a.m24897a() + " 个 连续失败次数： " + m25003k);
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m24991a(C7513r c7513r) {
        c7513r.f20034g.incrementAndGet();
    }

    /* renamed from: c */
    static /* synthetic */ void m24995c(C7513r c7513r) {
        int m24901b = c7513r.f20028a.m24901b();
        if (C7462a.f19844a) {
            Log.d("TrackManager", "删除无效数据的数量 = " + m24901b + " 当前剩余事件数 = " + c7513r.f20034g.get() + " 数据库中剩余事件数 = " + c7513r.f20028a.m24897a());
        }
    }

    /* renamed from: f */
    static /* synthetic */ void m24998f(C7513r c7513r) {
        boolean z;
        List<C7504i> m24899a = c7513r.f20028a.m24899a(c7513r.f20029b);
        if (C7520y.m25050a((List<?>) m24899a)) {
            if (C7462a.f19844a) {
                Log.d("TrackManager", "report: 没有可以上报的数据");
                return;
            }
            return;
        }
        c7513r.f20028a.m24900a(m24899a);
        AtomicInteger atomicInteger = c7513r.f20034g;
        atomicInteger.set(atomicInteger.get() - m24899a.size());
        if (C7462a.f19844a) {
            Log.d("TrackManager", "report: 上报的数量 = " + m24899a.size() + " 当前剩余事件数 = " + c7513r.f20034g.get() + " 数据库中剩余事件数 = " + c7513r.f20028a.m24897a());
        }
        try {
            z = c7513r.f20032e.m24966p();
        } catch (IllegalStateException e2) {
            if (C7462a.f19844a) {
                Log.e("TrackManager", "report environment check failed ", e2);
            }
            z = false;
        }
        if (!z) {
            if (C7462a.f19844a) {
                Log.e("TrackManager", "report 失败，请检查 TrackConfig 配置是否正确");
                return;
            }
            return;
        }
        C7509n m24967q = c7513r.f20032e.m24967q();
        m24967q.m24983a(new a(c7513r.f20036i, c7513r));
        Map<String, String> hashMap = new HashMap<>();
        try {
            hashMap = c7513r.f20032e.m24960j().mo24905a(c7513r.f20032e.m24961k(), m24899a, c7513r.f20032e.m24956f());
        } catch (Exception e3) {
            if (C7462a.f19844a) {
                Log.e("TrackManager", "report decorate request params failed ", e3);
            }
        }
        m24967q.m24984a(new C7514s(m24899a), hashMap, C7520y.m25053b(m24899a));
    }

    /* renamed from: a */
    static /* synthetic */ void m24992a(C7513r c7513r, List list) {
        if (C7520y.m25050a((List<?>) list)) {
            return;
        }
        c7513r.f20028a.m24902b((List<C7504i>) list);
    }

    /* renamed from: j */
    static /* synthetic */ void m25002j(C7513r c7513r) {
        c7513r.f20033f.set(0);
    }

    /* renamed from: b */
    static /* synthetic */ void m24994b(C7513r c7513r, List list) {
        if (C7520y.m25050a((List<?>) list)) {
            return;
        }
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            C7504i c7504i = (C7504i) it.next();
            if (!C7520y.m25049a(c7504i)) {
                boolean z = !c7504i.m24939b() && c7504i.m24941d() >= c7513r.f20031d;
                boolean z2 = !c7504i.m24936a() && c7504i.m24944g() < System.currentTimeMillis();
                if (z || z2) {
                    c7504i.m24937b(-1);
                } else {
                    c7504i.m24933a(c7504i.m24941d() + 1);
                    c7504i.m24937b(3);
                    i2++;
                }
            }
        }
        c7513r.f20028a.m24904c((List<C7504i>) list);
        AtomicInteger atomicInteger = c7513r.f20034g;
        atomicInteger.set(atomicInteger.get() + i2);
    }

    /* renamed from: k */
    static /* synthetic */ int m25003k(C7513r c7513r) {
        return c7513r.f20033f.getAndIncrement();
    }
}
