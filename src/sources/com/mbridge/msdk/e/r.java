package com.mbridge.msdk.e;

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
/* loaded from: classes3.dex */
final class r {

    /* renamed from: a, reason: collision with root package name */
    private final c f13219a;

    /* renamed from: b, reason: collision with root package name */
    private final int f13220b;

    /* renamed from: c, reason: collision with root package name */
    private final int f13221c;

    /* renamed from: d, reason: collision with root package name */
    private final int f13222d;

    /* renamed from: e, reason: collision with root package name */
    private final k f13223e;

    /* renamed from: i, reason: collision with root package name */
    private Handler f13227i;

    /* renamed from: f, reason: collision with root package name */
    private final AtomicInteger f13224f = new AtomicInteger(0);

    /* renamed from: g, reason: collision with root package name */
    private final AtomicInteger f13225g = new AtomicInteger(0);

    /* renamed from: h, reason: collision with root package name */
    private final Object f13226h = new Object();

    /* renamed from: j, reason: collision with root package name */
    private boolean f13228j = true;

    /* renamed from: k, reason: collision with root package name */
    private long f13229k = 0;

    /* renamed from: l, reason: collision with root package name */
    private volatile boolean f13230l = false;

    /* renamed from: m, reason: collision with root package name */
    private volatile boolean f13231m = false;

    public r(k kVar) {
        this.f13219a = kVar.g();
        this.f13220b = kVar.l();
        this.f13221c = kVar.m();
        this.f13222d = kVar.n();
        this.f13223e = kVar;
    }

    public final void a() {
        HandlerThread handlerThread = new HandlerThread("report_timer");
        handlerThread.start();
        b bVar = new b(handlerThread.getLooper(), this);
        this.f13227i = bVar;
        bVar.sendMessageDelayed(Message.obtain(bVar, 5), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        Handler handler = this.f13227i;
        handler.sendMessageDelayed(Message.obtain(handler, 1), this.f13221c);
        this.f13228j = false;
    }

    public final void b() {
        this.f13227i.removeMessages(1);
        Handler handler = this.f13227i;
        handler.sendMessage(Message.obtain(handler, 7));
    }

    public final void a(e eVar) {
        Handler handler = this.f13227i;
        handler.sendMessage(Message.obtain(handler, 6, eVar));
    }

    public final void c() {
        synchronized (this.f13226h) {
            if (!this.f13230l) {
                this.f13230l = true;
                this.f13219a.c();
            }
            if (!this.f13231m) {
                this.f13231m = true;
                this.f13225g.set(this.f13219a.a());
            }
        }
    }

    protected final boolean d() {
        return this.f13225g.get() >= this.f13220b;
    }

    final boolean e() {
        return this.f13228j;
    }

    /* compiled from: ReportManager.java */
    private static final class b extends Handler {

        /* renamed from: a, reason: collision with root package name */
        private final r f13234a;

        public b(Looper looper, r rVar) {
            super(looper);
            this.f13234a = rVar;
        }

        @Override // android.os.Handler
        public final void dispatchMessage(Message message) {
            super.dispatchMessage(message);
            int i2 = message.what;
            if (i2 == 2 || i2 == 3) {
                b();
                if (com.mbridge.msdk.e.a.f13036a) {
                    a("触发上报（report result）当前 Event 数量：");
                }
                a();
                return;
            }
            if (i2 == 5) {
                if (com.mbridge.msdk.e.a.f13036a) {
                    a("触发删除 当前 Event 数量：");
                }
                r.c(this.f13234a);
                sendMessageDelayed(Message.obtain(this, 5), 120000L);
                return;
            }
            if (i2 != 6) {
                if (i2 == 7) {
                    this.f13234a.c();
                    b();
                    if (com.mbridge.msdk.e.a.f13036a) {
                        a("触发上报（flush）当前 Event 数量：");
                    }
                    a();
                    return;
                }
                b();
                if (!y.a(this.f13234a.f13223e.e())) {
                    if (com.mbridge.msdk.e.a.f13036a) {
                        Log.d("TrackManager", "当前网络不可用");
                        return;
                    }
                    return;
                } else {
                    if (com.mbridge.msdk.e.a.f13036a) {
                        a("触发上报（timer）当前 Event 数量：");
                    }
                    a();
                    return;
                }
            }
            r.a(this.f13234a);
            e eVar = message.obj instanceof e ? (e) message.obj : null;
            boolean z = false;
            if (com.mbridge.msdk.e.a.f13036a && !y.a(eVar)) {
                a(String.format("收到 Event( %s )，当前 Event 数量：", eVar.a()));
            }
            if (y.b(eVar) && eVar.c() == 1) {
                z = true;
            }
            if (z || this.f13234a.d()) {
                b();
                if (com.mbridge.msdk.e.a.f13036a) {
                    a("触发上报（notice check）当前 Event 数量：");
                }
                if (!y.a(this.f13234a.f13223e.e())) {
                    if (com.mbridge.msdk.e.a.f13036a) {
                        Log.d("TrackManager", "当前网络不可用");
                        return;
                    }
                    return;
                }
                a();
            }
        }

        private void a(String str) {
            Log.d("TrackManager", str + this.f13234a.f13225g.get() + " 数据库记录数：" + this.f13234a.f13219a.a());
        }

        private void a() {
            try {
                r.f(this.f13234a);
            } catch (Exception e2) {
                if (com.mbridge.msdk.e.a.f13036a) {
                    Log.e("TrackManager", "report failed ", e2);
                }
            }
        }

        private void b() {
            try {
                removeMessages(1);
                removeMessages(6);
                removeMessages(2);
                removeMessages(3);
            } catch (Exception e2) {
                if (com.mbridge.msdk.e.a.f13036a) {
                    Log.e("TrackManager", "removeMessages failed ", e2);
                }
            }
            if (this.f13234a.e()) {
                return;
            }
            try {
                sendMessageDelayed(Message.obtain(this, 1), y.a(this.f13234a.f13224f.get(), this.f13234a.f13229k, this.f13234a.f13221c));
            } catch (Exception e3) {
                if (com.mbridge.msdk.e.a.f13036a) {
                    Log.e("TrackManager", "sendMessageDelayed failed ", e3);
                }
            }
        }
    }

    /* compiled from: ReportManager.java */
    private static final class a implements q {

        /* renamed from: a, reason: collision with root package name */
        private final Handler f13232a;

        /* renamed from: b, reason: collision with root package name */
        private final r f13233b;

        public a(Handler handler, r rVar) {
            this.f13232a = handler;
            this.f13233b = rVar;
        }

        @Override // com.mbridge.msdk.e.q
        public final void a(s sVar) {
            r.a(this.f13233b, sVar.a());
            r.j(this.f13233b);
            this.f13233b.f13229k = 0L;
            Handler handler = this.f13232a;
            handler.sendMessage(Message.obtain(handler, 2));
            if (com.mbridge.msdk.e.a.f13036a) {
                Log.d("TrackManager", "report success " + sVar.a().size() + " 剩余事件数：" + this.f13233b.f13225g.get() + " 个，数据库记录数：" + this.f13233b.f13219a.a() + " 个");
            }
        }

        @Override // com.mbridge.msdk.e.q
        public final void a(s sVar, int i2, String str) {
            r.b(this.f13233b, sVar.a());
            this.f13233b.f13229k = System.currentTimeMillis();
            int k2 = r.k(this.f13233b);
            if (k2 <= 10) {
                Handler handler = this.f13232a;
                handler.sendMessageDelayed(Message.obtain(handler, 3), k2 * 1000);
            }
            if (com.mbridge.msdk.e.a.f13036a) {
                Log.d("TrackManager", "report failed " + sVar.a().size() + " 剩余事件数：" + this.f13233b.f13225g.get() + " 个，数据库记录数：" + this.f13233b.f13219a.a() + " 个 连续失败次数： " + k2);
            }
        }
    }

    static /* synthetic */ void a(r rVar) {
        rVar.f13225g.incrementAndGet();
    }

    static /* synthetic */ void c(r rVar) {
        int b2 = rVar.f13219a.b();
        if (com.mbridge.msdk.e.a.f13036a) {
            Log.d("TrackManager", "删除无效数据的数量 = " + b2 + " 当前剩余事件数 = " + rVar.f13225g.get() + " 数据库中剩余事件数 = " + rVar.f13219a.a());
        }
    }

    static /* synthetic */ void f(r rVar) {
        boolean z;
        List<i> a2 = rVar.f13219a.a(rVar.f13220b);
        if (y.a((List<?>) a2)) {
            if (com.mbridge.msdk.e.a.f13036a) {
                Log.d("TrackManager", "report: 没有可以上报的数据");
                return;
            }
            return;
        }
        rVar.f13219a.a(a2);
        AtomicInteger atomicInteger = rVar.f13225g;
        atomicInteger.set(atomicInteger.get() - a2.size());
        if (com.mbridge.msdk.e.a.f13036a) {
            Log.d("TrackManager", "report: 上报的数量 = " + a2.size() + " 当前剩余事件数 = " + rVar.f13225g.get() + " 数据库中剩余事件数 = " + rVar.f13219a.a());
        }
        try {
            z = rVar.f13223e.p();
        } catch (IllegalStateException e2) {
            if (com.mbridge.msdk.e.a.f13036a) {
                Log.e("TrackManager", "report environment check failed ", e2);
            }
            z = false;
        }
        if (!z) {
            if (com.mbridge.msdk.e.a.f13036a) {
                Log.e("TrackManager", "report 失败，请检查 TrackConfig 配置是否正确");
                return;
            }
            return;
        }
        n q2 = rVar.f13223e.q();
        q2.a(new a(rVar.f13227i, rVar));
        Map<String, String> hashMap = new HashMap<>();
        try {
            hashMap = rVar.f13223e.j().a(rVar.f13223e.k(), a2, rVar.f13223e.f());
        } catch (Exception e3) {
            if (com.mbridge.msdk.e.a.f13036a) {
                Log.e("TrackManager", "report decorate request params failed ", e3);
            }
        }
        q2.a(new s(a2), hashMap, y.b(a2));
    }

    static /* synthetic */ void a(r rVar, List list) {
        if (y.a((List<?>) list)) {
            return;
        }
        rVar.f13219a.b((List<i>) list);
    }

    static /* synthetic */ void j(r rVar) {
        rVar.f13224f.set(0);
    }

    static /* synthetic */ void b(r rVar, List list) {
        if (y.a((List<?>) list)) {
            return;
        }
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i iVar = (i) it.next();
            if (!y.a(iVar)) {
                boolean z = !iVar.b() && iVar.d() >= rVar.f13222d;
                boolean z2 = !iVar.a() && iVar.g() < System.currentTimeMillis();
                if (z || z2) {
                    iVar.b(-1);
                } else {
                    iVar.a(iVar.d() + 1);
                    iVar.b(3);
                    i2++;
                }
            }
        }
        rVar.f13219a.c((List<i>) list);
        AtomicInteger atomicInteger = rVar.f13225g;
        atomicInteger.set(atomicInteger.get() + i2);
    }

    static /* synthetic */ int k(r rVar) {
        return rVar.f13224f.getAndIncrement();
    }
}
