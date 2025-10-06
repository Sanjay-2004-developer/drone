package com.bytedance.sdk.component.e.a.b.c;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.sdk.component.e.a.a.d;
import com.bytedance.sdk.component.e.a.e.e;
import com.bytedance.sdk.component.e.a.f;
import com.bytedance.sdk.component.e.a.i;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AdPriorityLogThread.java */
/* loaded from: classes2.dex */
public class c extends HandlerThread implements Handler.Callback {

    /* renamed from: q, reason: collision with root package name */
    private static int f3710q = 10;

    /* renamed from: r, reason: collision with root package name */
    private static int f3711r = 200;

    /* renamed from: a, reason: collision with root package name */
    protected d f3712a;

    /* renamed from: b, reason: collision with root package name */
    private volatile boolean f3713b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f3714c;

    /* renamed from: d, reason: collision with root package name */
    private com.bytedance.sdk.component.e.a.b.c f3715d;

    /* renamed from: e, reason: collision with root package name */
    private final PriorityBlockingQueue<com.bytedance.sdk.component.e.a.d.a> f3716e;

    /* renamed from: f, reason: collision with root package name */
    private volatile int f3717f;

    /* renamed from: g, reason: collision with root package name */
    private volatile long f3718g;

    /* renamed from: h, reason: collision with root package name */
    private volatile long f3719h;

    /* renamed from: i, reason: collision with root package name */
    private final AtomicInteger f3720i;

    /* renamed from: j, reason: collision with root package name */
    private final long f3721j;

    /* renamed from: k, reason: collision with root package name */
    private final long f3722k;

    /* renamed from: l, reason: collision with root package name */
    private final AtomicInteger f3723l;

    /* renamed from: m, reason: collision with root package name */
    private volatile Handler f3724m;

    /* renamed from: n, reason: collision with root package name */
    private final List<com.bytedance.sdk.component.e.a.d.a> f3725n;

    /* renamed from: o, reason: collision with root package name */
    private final AtomicInteger f3726o;

    /* renamed from: p, reason: collision with root package name */
    private final AtomicInteger f3727p;

    /* renamed from: s, reason: collision with root package name */
    private final int f3728s;
    private final int t;
    private final int u;

    public static void a(int i2) {
        f3710q = i2;
        com.bytedance.sdk.component.e.a.c.c.b("PADLT", "config size=" + i2);
    }

    public static void b(int i2) {
        f3711r = i2;
        com.bytedance.sdk.component.e.a.c.c.b("PADLT", "applog_interval=" + i2);
    }

    public c(PriorityBlockingQueue<com.bytedance.sdk.component.e.a.d.a> priorityBlockingQueue) {
        super("csj_log");
        this.f3713b = true;
        this.f3714c = new Object();
        this.f3718g = 0L;
        this.f3719h = 0L;
        this.f3720i = new AtomicInteger(0);
        this.f3721j = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        this.f3722k = 5000000000L;
        this.f3723l = new AtomicInteger(0);
        this.f3725n = new ArrayList();
        this.f3726o = new AtomicInteger(0);
        this.f3727p = new AtomicInteger(0);
        this.f3728s = 1;
        this.t = 2;
        this.u = 3;
        this.f3716e = priorityBlockingQueue;
        this.f3712a = new com.bytedance.sdk.component.e.a.a.b();
    }

    public void a(boolean z) {
        this.f3713b = z;
    }

    public boolean a() {
        return this.f3713b;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i2 = message.what;
        try {
        } catch (Throwable th) {
            com.bytedance.sdk.component.e.a.c.c.d("error:" + th.getMessage());
        }
        if (i2 == 1) {
            com.bytedance.sdk.component.e.a.c.c.a("HANDLER_MESSAGE_INIT");
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.i(), 1);
            a(true);
            d();
        } else {
            if (i2 != 2 && i2 != 3) {
                if (i2 == 11) {
                    com.bytedance.sdk.component.e.a.c.c.a("_opt", "do upload");
                    ArrayList arrayList = new ArrayList(this.f3725n);
                    this.f3725n.clear();
                    a((List<com.bytedance.sdk.component.e.a.d.a>) arrayList, false, "timeout_dispatch");
                    i();
                }
                return true;
            }
            com.bytedance.sdk.component.e.a.c.c.a("-----------------server busy handleMessage---------------- ");
            b();
        }
        return true;
    }

    private void b() {
        com.bytedance.sdk.component.e.a.c.c.a("sendServerBusyOrRoutineErrorRetryMessage");
        c();
        com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.I(), 1);
        c(1);
    }

    private void c() {
        if (!isAlive()) {
            com.bytedance.sdk.component.e.a.c.c.a("th dead");
            com.bytedance.sdk.component.e.a.b.d.f3739a.d();
        } else {
            if (a()) {
                return;
            }
            com.bytedance.sdk.component.e.a.c.c.a("monitor  mLogThread ");
            c(6);
        }
    }

    @Override // android.os.HandlerThread
    protected void onLooperPrepared() {
        super.onLooperPrepared();
        this.f3724m = new Handler(getLooper(), this);
        com.bytedance.sdk.component.e.a.b.d.f3739a.a(this.f3724m);
        this.f3724m.sendEmptyMessage(1);
        com.bytedance.sdk.component.e.a.c.c.a("onLooperPrepared");
    }

    public boolean a(int i2, boolean z) {
        f p2 = i.g().p();
        if (p2 == null || !p2.a(i.g().f())) {
            com.bytedance.sdk.component.e.a.c.c.d("AdThread NET IS NOT AVAILABLE!!!");
            return false;
        }
        return this.f3712a.a(i2, z);
    }

    public void a(com.bytedance.sdk.component.e.a.d.a aVar, boolean z) {
        if (aVar == null) {
            return;
        }
        com.bytedance.sdk.component.e.a.c.c.a("ignore result : " + z + ":" + this.f3713b + " adType: " + ((int) aVar.d()));
        if (z) {
            if (this.f3724m != null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(aVar);
                a((List<com.bytedance.sdk.component.e.a.d.a>) arrayList, true, "ignore_result_dispatch");
                return;
            }
            com.bytedance.sdk.component.e.a.c.c.d("handler is null，ignore is true");
            return;
        }
        this.f3716e.add(aVar);
        e(2);
    }

    public void c(int i2) {
        try {
            boolean a2 = a(i2, com.bytedance.sdk.component.e.a.b.d.f3739a.f3745b);
            com.bytedance.sdk.component.e.a.c.c.c("notify flush : " + a2 + " " + i2);
            if (i2 == 6 || a2) {
                com.bytedance.sdk.component.e.a.d.b bVar = new com.bytedance.sdk.component.e.a.d.b();
                bVar.b(i2);
                this.f3716e.add(bVar);
                e(3);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.e.a.c.c.d(th.getMessage());
        }
    }

    private void a(com.bytedance.sdk.component.e.a.d.a aVar, int i2) {
        this.f3720i.set(0);
        com.bytedance.sdk.component.e.a.c.c.a("handleThreadMessage()");
        if (i2 == 0) {
            this.f3717f = ((com.bytedance.sdk.component.e.a.d.b) aVar).k();
            if (this.f3717f != 6) {
                com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.N(), 1);
                b(aVar);
                return;
            }
            return;
        }
        com.bytedance.sdk.component.e.a.d.b bVar = (com.bytedance.sdk.component.e.a.d.b) aVar;
        if (bVar.k() == 1) {
            this.f3717f = 1;
            b(aVar);
            return;
        }
        if (bVar.k() == 2) {
            com.bytedance.sdk.component.e.a.c.c.a("before size:" + i2);
            f();
            com.bytedance.sdk.component.e.a.c.c.a("after size :" + i2);
            this.f3717f = 2;
            b(aVar);
        }
    }

    private void d() {
        while (a()) {
            try {
                com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.h(), 1);
                com.bytedance.sdk.component.e.a.d.a poll = this.f3716e.poll(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS, TimeUnit.MILLISECONDS);
                int size = this.f3716e.size();
                com.bytedance.sdk.component.e.a.c.c.a("poll size:" + size);
                if (poll instanceof com.bytedance.sdk.component.e.a.d.b) {
                    a(poll, size);
                } else if (poll == null) {
                    int incrementAndGet = this.f3720i.incrementAndGet();
                    com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.O(), 1);
                    if (d(incrementAndGet)) {
                        e();
                        return;
                    } else if (incrementAndGet < 4) {
                        com.bytedance.sdk.component.e.a.c.c.a("timeoutCount:" + incrementAndGet);
                        this.f3717f = 1;
                        b((com.bytedance.sdk.component.e.a.d.a) null);
                    }
                } else {
                    a(poll);
                    b(poll);
                }
            } catch (Throwable th) {
                th.printStackTrace();
                com.bytedance.sdk.component.e.a.c.c.d("run exception:" + th.getMessage());
                com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.K(), 1);
            }
        }
    }

    private boolean d(int i2) {
        return i2 >= 4 && this.f3723l.get() == 0 && !com.bytedance.sdk.component.e.a.b.d.f3739a.f3745b && !com.bytedance.sdk.component.e.a.b.d.f3739a.f3746c;
    }

    private void e() {
        com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.v(), 1);
        a(false);
        com.bytedance.sdk.component.e.a.b.d.f3739a.c();
        com.bytedance.sdk.component.e.a.c.c.c("exit log thread");
    }

    private void f() {
        if (this.f3716e.size() >= 100) {
            for (int i2 = 0; i2 < 100; i2++) {
                com.bytedance.sdk.component.e.a.d.a poll = this.f3716e.poll();
                if (poll instanceof com.bytedance.sdk.component.e.a.d.b) {
                    com.bytedance.sdk.component.e.a.c.c.a("ignore tm");
                } else if (poll != null) {
                    a(poll);
                } else {
                    com.bytedance.sdk.component.e.a.c.c.d("event == null");
                }
            }
        }
    }

    private void a(com.bytedance.sdk.component.e.a.d.a aVar) {
        this.f3720i.set(0);
        if (com.bytedance.sdk.component.e.a.b.d.f3739a.f3745b) {
            this.f3717f = 5;
        } else if (com.bytedance.sdk.component.e.a.b.d.f3739a.f3746c) {
            this.f3717f = 7;
        } else {
            this.f3717f = 4;
        }
        com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.U(), 1);
        this.f3712a.a(aVar, this.f3717f);
        com.bytedance.sdk.component.e.a.c.a.g(aVar);
    }

    private boolean g() {
        return com.bytedance.sdk.component.e.a.b.d.f3739a.f3745b && (this.f3717f == 4 || this.f3717f == 7 || this.f3717f == 6 || this.f3717f == 5 || this.f3717f == 2);
    }

    private void b(com.bytedance.sdk.component.e.a.d.a aVar) {
        if (com.bytedance.sdk.component.e.a.c.a.b() && i.g().a()) {
            com.bytedance.sdk.component.e.a.c.c.c("upload cancel meet delay");
            return;
        }
        int i2 = 0;
        if (g()) {
            com.bytedance.sdk.component.e.a.c.c.c("upload cancel:" + com.bytedance.sdk.component.e.a.c.a.a(this.f3717f));
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.l(), 1);
            if (this.f3716e.size() != 0) {
                return;
            }
            if (!this.f3724m.hasMessages(2)) {
                com.bytedance.sdk.component.e.a.b.d.f3739a.f3745b = false;
                this.f3719h = 0L;
                this.f3718g = 0L;
                this.f3726o.set(0);
                this.f3727p.set(0);
            } else {
                a(false);
                return;
            }
        }
        do {
            boolean a2 = a(this.f3717f, com.bytedance.sdk.component.e.a.b.d.f3739a.f3745b);
            com.bytedance.sdk.component.e.a.c.a.a(a2, this.f3717f, aVar);
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.m(), 1);
            if (a2) {
                List<com.bytedance.sdk.component.e.a.d.a> a3 = this.f3712a.a(this.f3717f, -1, null);
                if (a3 != null) {
                    com.bytedance.sdk.component.e.a.c.c.b("_opt", "prepare upload size=" + a3.size() + "  times=" + i2);
                    a(a3);
                } else {
                    com.bytedance.sdk.component.e.a.c.c.b("_opt", " no event need upload");
                    h();
                }
            } else {
                h();
            }
            i2++;
            com.bytedance.sdk.component.e.a.c.c.b("_opt", "loop times=" + i2 + " needupload:" + a2);
            if (!a2) {
                return;
            }
        } while (i2 <= 6);
    }

    private void h() {
        try {
            if (this.f3716e.size() == 0 && this.f3724m.hasMessages(11) && a()) {
                a(false);
                com.bytedance.sdk.component.e.a.c.c.a("_opt", "on handler block");
            } else {
                com.bytedance.sdk.component.e.a.c.c.a("_opt", "on eventLoop block");
            }
        } catch (Exception e2) {
            com.bytedance.sdk.component.e.a.c.c.d(e2.getMessage());
        }
    }

    private void a(List<com.bytedance.sdk.component.e.a.d.a> list, String str) {
        a(str);
        a(list, false, str);
        i();
    }

    private void a(List<com.bytedance.sdk.component.e.a.d.a> list) {
        if (list.size() != 0) {
            com.bytedance.sdk.component.e.a.c.a.a(list, this.f3716e.size());
            if (list.size() > 1 || com.bytedance.sdk.component.e.a.c.a.c()) {
                com.bytedance.sdk.component.e.a.c.c.b("PADLT", "Batch report（ local or stats ）");
                a(list, "batchRead");
                return;
            }
            com.bytedance.sdk.component.e.a.d.a aVar = list.get(0);
            if (aVar != null) {
                if (aVar.e() == 1) {
                    a(list, "highPriority");
                    com.bytedance.sdk.component.e.a.c.c.b("PADLT", "Single high priority （ applog ）");
                    return;
                }
                if (aVar.d() == 0 && aVar.e() == 2) {
                    if (aVar.b() == 3) {
                        a(list, "version_v3");
                        return;
                    } else {
                        b(list);
                        return;
                    }
                }
                if (aVar.d() == 1) {
                    com.bytedance.sdk.component.e.a.c.c.b("PADLT", "Stats batch report （ stats ）");
                    a(list, "stats");
                    return;
                } else if (aVar.d() == 3) {
                    a(list, "adType_v3");
                    return;
                } else if (aVar.d() == 2) {
                    com.bytedance.sdk.component.e.a.c.c.b("PADLT", "Single high priority （ stats ）");
                    a(list, "other");
                    return;
                } else {
                    com.bytedance.sdk.component.e.a.c.c.a("_opt", "adLogEvent adType error");
                    return;
                }
            }
            com.bytedance.sdk.component.e.a.c.c.a("_opt", "adLogEvent is null");
            return;
        }
        h();
        com.bytedance.sdk.component.e.a.c.c.a("_opt", "list is empty");
    }

    private void b(List<com.bytedance.sdk.component.e.a.d.a> list) {
        this.f3725n.addAll(list);
        com.bytedance.sdk.component.e.a.c.c.b("PADLT", "a batch applog generation cur=" + this.f3725n.size());
        f p2 = i.g().p();
        if (p2 != null && p2.m() != null) {
            f3710q = p2.m().b();
        }
        if (this.f3725n.size() >= f3710q) {
            if (this.f3724m.hasMessages(11)) {
                this.f3724m.removeMessages(11);
            }
            ArrayList arrayList = new ArrayList(this.f3725n);
            this.f3725n.clear();
            a((List<com.bytedance.sdk.component.e.a.d.a>) arrayList, false, "max_size_dispatch");
            i();
            com.bytedance.sdk.component.e.a.c.c.b("PADLT", "batch applog report ( size ) " + f3710q);
            return;
        }
        if (this.f3716e.size() == 0) {
            a(false);
            if (this.f3724m.hasMessages(11)) {
                this.f3724m.removeMessages(11);
            }
            if (this.f3724m.hasMessages(1)) {
                this.f3724m.removeMessages(1);
            }
            long j2 = f3711r;
            if (p2 != null && p2.m() != null) {
                j2 = p2.m().a();
            }
            this.f3724m.sendEmptyMessageDelayed(11, j2);
            com.bytedance.sdk.component.e.a.c.c.b("PADLT", "batch applog report delay ( time )" + j2);
            return;
        }
        com.bytedance.sdk.component.e.a.c.c.a("_opt", "continue save event until size >= 10 ：" + this.f3713b + " " + this.f3725n.size());
    }

    private void a(String str) {
        if (this.f3724m.hasMessages(11)) {
            this.f3724m.removeMessages(11);
            com.bytedance.sdk.component.e.a.c.c.a("_opt", "handler remove delay opt message");
        }
        if (this.f3725n.size() != 0) {
            ArrayList arrayList = new ArrayList(this.f3725n);
            this.f3725n.clear();
            a((List<com.bytedance.sdk.component.e.a.d.a>) arrayList, false, "before_" + str);
            i();
            com.bytedance.sdk.component.e.a.c.c.c("PADLT", "applog batch reporting size = " + arrayList.size());
            return;
        }
        com.bytedance.sdk.component.e.a.c.c.a("_opt", " delayList is empty ：" + str);
    }

    private void a(List<com.bytedance.sdk.component.e.a.d.a> list, boolean z, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.component.e.a.c.a.a(list, this.f3717f, str);
        com.bytedance.sdk.component.e.a.b.c h2 = i.g().h();
        this.f3715d = h2;
        if (h2 != null) {
            b(list, z, currentTimeMillis);
        } else {
            a(list, z, currentTimeMillis);
        }
    }

    private void a(final List<com.bytedance.sdk.component.e.a.d.a> list, final boolean z, final long j2) {
        f p2 = i.g().p();
        if (p2 != null) {
            Executor f2 = p2.f();
            if (list.get(0).e() == 1) {
                f2 = p2.e();
            }
            if (f2 == null) {
                return;
            }
            this.f3723l.incrementAndGet();
            f2.execute(new e("csj_log_upload") { // from class: com.bytedance.sdk.component.e.a.b.c.c.1
                @Override // java.lang.Runnable
                public void run() {
                    c cVar = c.this;
                    cVar.a((List<com.bytedance.sdk.component.e.a.d.a>) list, z, j2, cVar.f3717f);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<com.bytedance.sdk.component.e.a.d.a> list, boolean z, long j2, int i2) {
        b a2;
        try {
            com.bytedance.sdk.component.e.a.d.a aVar = list.get(0);
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.ad(), 1);
            if (aVar.d() == 0) {
                a2 = i.e().a(list);
                a(a2, list);
                if (a2 != null) {
                    com.bytedance.sdk.component.e.a.c.a.a(list, a2.f3708d);
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<com.bytedance.sdk.component.e.a.d.a> it = list.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next().g());
                    }
                    jSONObject.put("stats_list", jSONArray);
                } catch (Exception e2) {
                    com.bytedance.sdk.component.e.a.c.c.d("json exception:" + e2.getMessage());
                }
                a2 = i.e().a(jSONObject);
            }
            b bVar = a2;
            this.f3723l.decrementAndGet();
            a(z, bVar, list, j2);
        } catch (Throwable th) {
            com.bytedance.sdk.component.e.a.c.c.d("inner exception:" + th.getMessage());
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.K(), 1);
            this.f3723l.decrementAndGet();
        }
    }

    private void b(List<com.bytedance.sdk.component.e.a.d.a> list, final boolean z, final long j2) {
        this.f3723l.incrementAndGet();
        com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.ad(), 1);
        try {
            HashMap hashMap = new HashMap();
            Iterator<com.bytedance.sdk.component.e.a.d.a> it = list.iterator();
            while (it.hasNext()) {
                com.bytedance.sdk.component.e.a.d.a next = it.next();
                int j3 = next == null ? 0 : next.j();
                if (hashMap.get(Integer.valueOf(j3)) == null) {
                    hashMap.put(Integer.valueOf(j3), new ArrayList());
                }
                ((List) hashMap.get(Integer.valueOf(j3))).add(next);
            }
            Iterator it2 = hashMap.keySet().iterator();
            while (it2.hasNext()) {
                int intValue = ((Integer) it2.next()).intValue();
                if (intValue != 0 && i.g().c() != null && i.g().c().get(Integer.valueOf(intValue)) != null) {
                    i.g().c().get(Integer.valueOf(intValue)).a(list, new com.bytedance.sdk.component.e.a.b.b() { // from class: com.bytedance.sdk.component.e.a.b.c.c.3
                        @Override // com.bytedance.sdk.component.e.a.b.b
                        public void a(List<a> list2) {
                            try {
                                c.this.f3723l.decrementAndGet();
                                if (list2 == null || list2.size() == 0) {
                                    return;
                                }
                                int size = list2.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    a aVar = list2.get(i2);
                                    if (aVar != null) {
                                        c.this.a(z, aVar.a(), aVar.b(), j2);
                                    }
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    });
                }
                this.f3715d.a(list, new com.bytedance.sdk.component.e.a.b.b() { // from class: com.bytedance.sdk.component.e.a.b.c.c.2
                    @Override // com.bytedance.sdk.component.e.a.b.b
                    public void a(List<a> list2) {
                        try {
                            c.this.f3723l.decrementAndGet();
                            if (list2 == null || list2.size() == 0) {
                                return;
                            }
                            int size = list2.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                a aVar = list2.get(i2);
                                if (aVar != null) {
                                    c.this.a(z, aVar.a(), aVar.b(), j2);
                                }
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                });
            }
        } catch (Exception e2) {
            com.bytedance.sdk.component.e.a.c.c.d("outer exception：" + e2.getMessage());
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.K(), 1);
            this.f3723l.decrementAndGet();
        }
    }

    private void e(int i2) {
        if (!a()) {
            if (this.f3724m == null) {
                return;
            }
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.c(), 1);
            if (this.f3724m.hasMessages(1)) {
                return;
            }
            if (i2 == 1) {
                com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.f(), 1);
            } else if (i2 == 2) {
                com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.d(), 1);
            } else if (i2 == 3) {
                com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.e(), 1);
            }
            this.f3724m.sendEmptyMessage(1);
            return;
        }
        com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.a(), 1);
    }

    private void a(b bVar, List<com.bytedance.sdk.component.e.a.d.a> list) {
        if (bVar == null || !bVar.f3705a) {
            return;
        }
        List<com.bytedance.sdk.component.e.a.e> a2 = com.bytedance.sdk.component.e.a.b.a();
        if (list == null || a2 == null || a2.size() == 0) {
            return;
        }
        for (com.bytedance.sdk.component.e.a.d.a aVar : list) {
            if (aVar.e() == 1) {
                String a3 = com.bytedance.sdk.component.e.a.c.a.a(aVar);
                String e2 = com.bytedance.sdk.component.e.a.c.a.e(aVar);
                for (com.bytedance.sdk.component.e.a.e eVar : a2) {
                    if (eVar != null) {
                        eVar.a(a3, e2);
                    }
                }
            }
        }
    }

    private void i() {
        long nanoTime;
        StringBuilder sb;
        boolean z;
        if (this.f3724m.hasMessages(11)) {
            h();
        } else {
            e(1);
        }
        com.bytedance.sdk.component.e.a.c.c.a("afterUpload message:" + this.f3717f);
        com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.b(), 1);
        if (this.f3717f == 2) {
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.g(), 1);
            synchronized (this.f3714c) {
                try {
                    try {
                        long nanoTime2 = System.nanoTime();
                        this.f3714c.wait(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                        nanoTime = System.nanoTime() - nanoTime2;
                        sb = new StringBuilder("afterUpload delta:");
                        sb.append(nanoTime);
                        sb.append(" start:");
                        sb.append(nanoTime2);
                        sb.append(" condition:");
                    } catch (InterruptedException e2) {
                        com.bytedance.sdk.component.e.a.c.c.d("wait exception:" + e2.getMessage());
                        e2.printStackTrace();
                    }
                    if (!com.bytedance.sdk.component.e.a.b.d.f3739a.f3745b && !com.bytedance.sdk.component.e.a.b.d.f3739a.f3746c) {
                        z = false;
                        sb.append(z);
                        com.bytedance.sdk.component.e.a.c.c.a(sb.toString());
                        if (nanoTime < 5000000000L && 5000000000L - nanoTime >= 50000000) {
                            if (!com.bytedance.sdk.component.e.a.b.d.f3739a.f3745b && !com.bytedance.sdk.component.e.a.b.d.f3739a.f3746c) {
                                com.bytedance.sdk.component.e.a.c.c.c("afterUpload meet notifyRunOnce again");
                                com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.J(), 1);
                                c(2);
                                return;
                            }
                            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.k(), 1);
                            com.bytedance.sdk.component.e.a.c.c.d("afterUpload wait serverBusy");
                            return;
                        }
                        com.bytedance.sdk.component.e.a.c.c.d("afterUpload wait timeout");
                        com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.j(), 1);
                    }
                    z = true;
                    sb.append(z);
                    com.bytedance.sdk.component.e.a.c.c.a(sb.toString());
                    if (nanoTime < 5000000000L) {
                        if (!com.bytedance.sdk.component.e.a.b.d.f3739a.f3745b) {
                            com.bytedance.sdk.component.e.a.c.c.c("afterUpload meet notifyRunOnce again");
                            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.J(), 1);
                            c(2);
                            return;
                        }
                        com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.k(), 1);
                        com.bytedance.sdk.component.e.a.c.c.d("afterUpload wait serverBusy");
                        return;
                    }
                    com.bytedance.sdk.component.e.a.c.c.d("afterUpload wait timeout");
                    com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.j(), 1);
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, b bVar, List<com.bytedance.sdk.component.e.a.d.a> list, long j2) {
        if (z || bVar == null) {
            return;
        }
        int i2 = bVar.f3706b;
        int i3 = -2;
        if (bVar.f3709e) {
            i2 = -1;
        } else if (i2 < 0) {
            i2 = -2;
        }
        if (i2 == 510 || i2 == 511) {
            i2 = -2;
        }
        if (bVar.f3705a || ((i2 < 500 || i2 >= 509) && i2 <= 513)) {
            i3 = i2;
        }
        if (list != null) {
            com.bytedance.sdk.component.e.a.c.c.a("preprocessResult code is " + i3 + " sz:" + list.size() + "  count:" + this.f3723l.get());
        }
        a(i3, list, j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x011e A[Catch: all -> 0x0157, TryCatch #0 {, blocks: (B:8:0x0005, B:11:0x000b, B:13:0x001d, B:15:0x0023, B:26:0x011a, B:28:0x011e, B:29:0x0128, B:32:0x003c, B:34:0x0051, B:35:0x0056, B:37:0x0058, B:39:0x0065, B:40:0x006a, B:42:0x006c, B:44:0x007f, B:45:0x0084, B:46:0x0089, B:48:0x008f, B:50:0x0095, B:52:0x00a5, B:53:0x00aa, B:55:0x00b2, B:56:0x00b7, B:57:0x00d9, B:59:0x00e9, B:60:0x00ee, B:62:0x00f0, B:64:0x00fd, B:65:0x0102, B:67:0x0104, B:69:0x0112, B:70:0x0117, B:4:0x0155), top: B:7:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(int r6, java.util.List<com.bytedance.sdk.component.e.a.d.a> r7, long r8) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.e.a.b.c.c.a(int, java.util.List, long):void");
    }

    public void a(int i2, long j2) {
        if (this.f3724m == null) {
            com.bytedance.sdk.component.e.a.c.c.d("mHandler == null");
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = i2;
        if (i2 == 2) {
            long j3 = (((r1 - 1) % 4) + 1) * j2;
            com.bytedance.sdk.component.e.a.c.c.a("sendMonitorMessage:" + i2 + "  busy:" + this.f3726o.incrementAndGet() + "  l:" + j3);
            this.f3724m.sendMessageDelayed(obtain, j3);
            return;
        }
        if (i2 == 3) {
            int incrementAndGet = this.f3727p.incrementAndGet();
            com.bytedance.sdk.component.e.a.c.c.a("sendMonitorMessage:" + i2 + "  error:" + incrementAndGet);
            this.f3724m.sendMessageDelayed(obtain, ((long) (((incrementAndGet + (-1)) % 4) + 1)) * j2);
            return;
        }
        com.bytedance.sdk.component.e.a.c.c.d("sendMonitorMessage error state");
    }
}
