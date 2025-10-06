package com.bytedance.sdk.component.p189e.p190a.p195b;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.p189e.p190a.C2443b;
import com.bytedance.sdk.component.p189e.p190a.C2480i;
import com.bytedance.sdk.component.p189e.p190a.InterfaceC2470f;
import com.bytedance.sdk.component.p189e.p190a.p195b.p196a.C2445a;
import com.bytedance.sdk.component.p189e.p190a.p195b.p198c.HandlerThreadC2452c;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2456b;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2457c;
import com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a;
import com.bytedance.sdk.component.p189e.p190a.p203e.AbstractRunnableC2469e;
import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: LogThreadCenter.java */
/* renamed from: com.bytedance.sdk.component.e.a.b.d */
/* loaded from: classes2.dex */
public class C2453d {

    /* renamed from: a */
    public static final C2453d f8437a = new C2453d();

    /* renamed from: d */
    public static final C2445a f8438d = new C2445a();

    /* renamed from: e */
    public static final AtomicLong f8439e = new AtomicLong(0);

    /* renamed from: f */
    public static final AtomicLong f8440f = new AtomicLong(0);

    /* renamed from: g */
    public static final long f8441g = System.currentTimeMillis();

    /* renamed from: h */
    public static long f8442h = 0;

    /* renamed from: b */
    public volatile boolean f8443b = false;

    /* renamed from: c */
    public volatile boolean f8444c = false;

    /* renamed from: i */
    private volatile HandlerThreadC2452c f8445i;

    /* renamed from: j */
    private volatile Handler f8446j;

    /* renamed from: k */
    private final Comparator<InterfaceC2459a> f8447k;

    /* renamed from: l */
    private final PriorityBlockingQueue<InterfaceC2459a> f8448l;

    /* renamed from: a */
    public PriorityBlockingQueue<InterfaceC2459a> m13001a() {
        return this.f8448l;
    }

    private C2453d() {
        Comparator<InterfaceC2459a> comparator = new Comparator<InterfaceC2459a>() { // from class: com.bytedance.sdk.component.e.a.b.d.1
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(InterfaceC2459a interfaceC2459a, InterfaceC2459a interfaceC2459a2) {
                return C2453d.this.m12997a(interfaceC2459a, interfaceC2459a2);
            }
        };
        this.f8447k = comparator;
        this.f8448l = new PriorityBlockingQueue<>(8, comparator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m12997a(InterfaceC2459a interfaceC2459a, InterfaceC2459a interfaceC2459a2) {
        long j2;
        long j3;
        long j4;
        long j5;
        if (interfaceC2459a == null) {
            return interfaceC2459a2 == null ? 0 : -1;
        }
        if (interfaceC2459a2 == null) {
            return 1;
        }
        if (interfaceC2459a.mo13084e() == interfaceC2459a2.mo13084e()) {
            if (interfaceC2459a.mo13071a() != null) {
                j2 = interfaceC2459a.mo13071a().mo13094a();
                j3 = interfaceC2459a.mo13071a().mo13096b();
            } else {
                j2 = 0;
                j3 = 0;
            }
            if (interfaceC2459a2.mo13071a() != null) {
                j5 = interfaceC2459a2.mo13071a().mo13094a();
                j4 = interfaceC2459a2.mo13071a().mo13096b();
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
        return interfaceC2459a.mo13084e() - interfaceC2459a2.mo13084e();
    }

    /* renamed from: b */
    public void m13004b() {
        m13006d();
        m13007e();
    }

    /* renamed from: a */
    public void m13002a(Handler handler) {
        this.f8446j = handler;
    }

    /* renamed from: c */
    public void m13005c() {
        if (this.f8445i == null || !this.f8445i.isAlive()) {
            return;
        }
        synchronized (this) {
            if (this.f8445i != null && this.f8445i.isAlive()) {
                if (this.f8446j != null) {
                    this.f8446j.removeCallbacksAndMessages(null);
                }
                this.f8445i.m12992a(false);
                this.f8445i.quitSafely();
                this.f8445i = null;
            }
        }
    }

    /* renamed from: d */
    public boolean m13006d() {
        try {
            if (this.f8445i != null || C2443b.m12861b()) {
                return false;
            }
            synchronized (this) {
                if (this.f8445i != null) {
                    return false;
                }
                C2457c.m13041a("--start LogThread--");
                this.f8445i = new HandlerThreadC2452c(this.f8448l);
                this.f8445i.start();
                return true;
            }
        } catch (Throwable th) {
            C2457c.m13047d(th.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public void m13003a(InterfaceC2459a interfaceC2459a, int i2) {
        m13006d();
        InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        HandlerThreadC2452c handlerThreadC2452c = this.f8445i;
        if (handlerThreadC2452c != null) {
            m13000a(m13201p, interfaceC2459a);
            handlerThreadC2452c.m12991a(interfaceC2459a, interfaceC2459a.mo13084e() == 4);
        }
    }

    /* renamed from: a */
    private void m13000a(final InterfaceC2470f interfaceC2470f, InterfaceC2459a interfaceC2459a) {
        if (interfaceC2470f != null) {
            try {
                if (interfaceC2470f.mo13129h()) {
                    final long mo13096b = (interfaceC2459a == null || interfaceC2459a.mo13071a() == null) ? 0L : interfaceC2459a.mo13071a().mo13096b();
                    if (mo13096b == 1) {
                        f8442h = System.currentTimeMillis();
                    }
                    AtomicLong m12901aa = f8438d.m12901aa();
                    C2456b.m13040a(m12901aa, 1);
                    if (m12901aa.get() == 200) {
                        if (Looper.getMainLooper() == Looper.myLooper()) {
                            Executor mo13126e = interfaceC2470f.mo13126e();
                            if (mo13126e == null) {
                                mo13126e = interfaceC2470f.mo13127f();
                            }
                            if (mo13126e != null) {
                                mo13126e.execute(new AbstractRunnableC2469e("report") { // from class: com.bytedance.sdk.component.e.a.b.d.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        C2453d.this.m12999a(interfaceC2470f, mo13096b);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        C2457c.m13041a("==> monitor upload index1:" + mo13096b);
                        m12999a(interfaceC2470f, mo13096b);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12999a(InterfaceC2470f interfaceC2470f, long j2) {
        HandlerThreadC2452c handlerThreadC2452c = this.f8445i;
        if (interfaceC2470f == null || handlerThreadC2452c == null) {
            return;
        }
        C2445a c2445a = f8438d;
        handlerThreadC2452c.m12991a(interfaceC2470f.mo13116a(c2445a.m12910b(j2)), true);
        c2445a.m12888P();
    }

    /* renamed from: e */
    public void m13007e() {
        C2456b.m13040a(f8438d.m12880H(), 1);
        C2457c.m13045c("flushMemoryAndDB()");
        final HandlerThreadC2452c handlerThreadC2452c = this.f8445i;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            if (handlerThreadC2452c != null) {
                handlerThreadC2452c.m12995c(2);
                return;
            }
            return;
        }
        InterfaceC2470f m13201p = C2480i.m13173g().m13201p();
        if (m13201p != null) {
            Executor mo13126e = m13201p.mo13126e();
            if (mo13126e == null) {
                mo13126e = m13201p.mo13127f();
            }
            if (mo13126e != null) {
                mo13126e.execute(new AbstractRunnableC2469e("flush") { // from class: com.bytedance.sdk.component.e.a.b.d.3
                    @Override // java.lang.Runnable
                    public void run() {
                        HandlerThreadC2452c handlerThreadC2452c2 = handlerThreadC2452c;
                        if (handlerThreadC2452c2 != null) {
                            handlerThreadC2452c2.m12995c(2);
                        }
                    }
                });
                return;
            }
            return;
        }
        C2457c.m13045c("discard flush");
    }
}
