package com.bytedance.sdk.component.e.a.b;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.e.a.e.e;
import com.bytedance.sdk.component.e.a.f;
import com.bytedance.sdk.component.e.a.i;
import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: LogThreadCenter.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f3739a = new d();

    /* renamed from: d, reason: collision with root package name */
    public static final com.bytedance.sdk.component.e.a.b.a.a f3740d = new com.bytedance.sdk.component.e.a.b.a.a();

    /* renamed from: e, reason: collision with root package name */
    public static final AtomicLong f3741e = new AtomicLong(0);

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicLong f3742f = new AtomicLong(0);

    /* renamed from: g, reason: collision with root package name */
    public static final long f3743g = System.currentTimeMillis();

    /* renamed from: h, reason: collision with root package name */
    public static long f3744h = 0;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f3745b = false;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f3746c = false;

    /* renamed from: i, reason: collision with root package name */
    private volatile com.bytedance.sdk.component.e.a.b.c.c f3747i;

    /* renamed from: j, reason: collision with root package name */
    private volatile Handler f3748j;

    /* renamed from: k, reason: collision with root package name */
    private final Comparator<com.bytedance.sdk.component.e.a.d.a> f3749k;

    /* renamed from: l, reason: collision with root package name */
    private final PriorityBlockingQueue<com.bytedance.sdk.component.e.a.d.a> f3750l;

    public PriorityBlockingQueue<com.bytedance.sdk.component.e.a.d.a> a() {
        return this.f3750l;
    }

    private d() {
        Comparator<com.bytedance.sdk.component.e.a.d.a> comparator = new Comparator<com.bytedance.sdk.component.e.a.d.a>() { // from class: com.bytedance.sdk.component.e.a.b.d.1
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(com.bytedance.sdk.component.e.a.d.a aVar, com.bytedance.sdk.component.e.a.d.a aVar2) {
                return d.this.a(aVar, aVar2);
            }
        };
        this.f3749k = comparator;
        this.f3750l = new PriorityBlockingQueue<>(8, comparator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(com.bytedance.sdk.component.e.a.d.a aVar, com.bytedance.sdk.component.e.a.d.a aVar2) {
        long j2;
        long j3;
        long j4;
        long j5;
        if (aVar == null) {
            return aVar2 == null ? 0 : -1;
        }
        if (aVar2 == null) {
            return 1;
        }
        if (aVar.e() == aVar2.e()) {
            if (aVar.a() != null) {
                j2 = aVar.a().a();
                j3 = aVar.a().b();
            } else {
                j2 = 0;
                j3 = 0;
            }
            if (aVar2.a() != null) {
                j5 = aVar2.a().a();
                j4 = aVar2.a().b();
            } else {
                j4 = 0;
                j5 = 0;
            }
            if (j2 == 0 || j5 == 0) {
                return 0;
            }
            long j6 = j2 - j5;
            if (Math.abs(j6) > 2147483647L) {
                return 0;
            }
            if (j6 != 0) {
                return (int) j6;
            }
            if (j3 == 0 || j4 == 0) {
                return 0;
            }
            return (int) (j3 - j4);
        }
        return aVar.e() - aVar2.e();
    }

    public void b() {
        d();
        e();
    }

    public void a(Handler handler) {
        this.f3748j = handler;
    }

    public void c() {
        if (this.f3747i == null || !this.f3747i.isAlive()) {
            return;
        }
        synchronized (this) {
            if (this.f3747i != null && this.f3747i.isAlive()) {
                if (this.f3748j != null) {
                    this.f3748j.removeCallbacksAndMessages(null);
                }
                this.f3747i.a(false);
                this.f3747i.quitSafely();
                this.f3747i = null;
            }
        }
    }

    public boolean d() {
        try {
            if (this.f3747i != null || com.bytedance.sdk.component.e.a.b.b()) {
                return false;
            }
            synchronized (this) {
                if (this.f3747i != null) {
                    return false;
                }
                com.bytedance.sdk.component.e.a.c.c.a("--start LogThread--");
                this.f3747i = new com.bytedance.sdk.component.e.a.b.c.c(this.f3750l);
                this.f3747i.start();
                return true;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.e.a.c.c.d(th.getMessage());
            return false;
        }
    }

    public void a(com.bytedance.sdk.component.e.a.d.a aVar, int i2) {
        d();
        f p2 = i.g().p();
        com.bytedance.sdk.component.e.a.b.c.c cVar = this.f3747i;
        if (cVar != null) {
            a(p2, aVar);
            cVar.a(aVar, aVar.e() == 4);
        }
    }

    private void a(final f fVar, com.bytedance.sdk.component.e.a.d.a aVar) {
        if (fVar != null) {
            try {
                if (fVar.h()) {
                    final long b2 = (aVar == null || aVar.a() == null) ? 0L : aVar.a().b();
                    if (b2 == 1) {
                        f3744h = System.currentTimeMillis();
                    }
                    AtomicLong aa = f3740d.aa();
                    com.bytedance.sdk.component.e.a.c.b.a(aa, 1);
                    if (aa.get() == 200) {
                        if (Looper.getMainLooper() == Looper.myLooper()) {
                            Executor e2 = fVar.e();
                            if (e2 == null) {
                                e2 = fVar.f();
                            }
                            if (e2 != null) {
                                e2.execute(new e("report") { // from class: com.bytedance.sdk.component.e.a.b.d.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        d.this.a(fVar, b2);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        com.bytedance.sdk.component.e.a.c.c.a("==> monitor upload index1:" + b2);
                        a(fVar, b2);
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(f fVar, long j2) {
        com.bytedance.sdk.component.e.a.b.c.c cVar = this.f3747i;
        if (fVar == null || cVar == null) {
            return;
        }
        com.bytedance.sdk.component.e.a.b.a.a aVar = f3740d;
        cVar.a(fVar.a(aVar.b(j2)), true);
        aVar.P();
    }

    public void e() {
        com.bytedance.sdk.component.e.a.c.b.a(f3740d.H(), 1);
        com.bytedance.sdk.component.e.a.c.c.c("flushMemoryAndDB()");
        final com.bytedance.sdk.component.e.a.b.c.c cVar = this.f3747i;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            if (cVar != null) {
                cVar.c(2);
                return;
            }
            return;
        }
        f p2 = i.g().p();
        if (p2 != null) {
            Executor e2 = p2.e();
            if (e2 == null) {
                e2 = p2.f();
            }
            if (e2 != null) {
                e2.execute(new e("flush") { // from class: com.bytedance.sdk.component.e.a.b.d.3
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.component.e.a.b.c.c cVar2 = cVar;
                        if (cVar2 != null) {
                            cVar2.c(2);
                        }
                    }
                });
                return;
            }
            return;
        }
        com.bytedance.sdk.component.e.a.c.c.c("discard flush");
    }
}
