package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.apm.insight.C0761c;
import com.apm.insight.C0790i;
import com.apm.insight.p008b.C0756g;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: com.apm.insight.runtime.u */
/* loaded from: classes.dex */
public class C0877u {

    /* renamed from: a */
    static final b<d, Runnable> f1523a = new b<d, Runnable>() { // from class: com.apm.insight.runtime.u.1
    };

    /* renamed from: b */
    static final b<Message, Runnable> f1524b = new b<Message, Runnable>() { // from class: com.apm.insight.runtime.u.2
    };

    /* renamed from: c */
    private final HandlerThread f1525c;

    /* renamed from: f */
    private volatile Handler f1528f;

    /* renamed from: d */
    private final Queue<d> f1526d = new ConcurrentLinkedQueue();

    /* renamed from: e */
    private final Queue<Message> f1527e = new ConcurrentLinkedQueue();

    /* renamed from: g */
    private final Object f1529g = new Object();

    /* renamed from: com.apm.insight.runtime.u$a */
    class a implements Runnable {
        a() {
        }

        /* renamed from: a */
        void m2201a() {
            while (!C0877u.this.f1526d.isEmpty()) {
                d dVar = (d) C0877u.this.f1526d.poll();
                if (C0877u.this.f1528f != null) {
                    try {
                        C0877u.this.f1528f.sendMessageAtTime(dVar.f1534a, dVar.f1535b);
                    } catch (Throwable unused) {
                    }
                }
            }
        }

        /* renamed from: b */
        void m2202b() {
            while (!C0877u.this.f1527e.isEmpty()) {
                if (C0877u.this.f1528f != null) {
                    try {
                        C0877u.this.f1528f.sendMessageAtFrontOfQueue((Message) C0877u.this.f1527e.poll());
                    } catch (Throwable unused) {
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            m2202b();
            m2201a();
        }
    }

    /* renamed from: com.apm.insight.runtime.u$b */
    public interface b<A, B> {
    }

    /* renamed from: com.apm.insight.runtime.u$c */
    class c extends HandlerThread {

        /* renamed from: a */
        volatile int f1531a;

        /* renamed from: b */
        volatile boolean f1532b;

        c(String str) {
            super(str);
            this.f1531a = 0;
            this.f1532b = false;
        }

        @Override // android.os.HandlerThread
        protected void onLooperPrepared() {
            super.onLooperPrepared();
            synchronized (C0877u.this.f1529g) {
                C0877u.this.f1528f = new Handler();
            }
            C0877u.this.f1528f.post(C0877u.this.new a());
            while (true) {
                try {
                    Looper.loop();
                } catch (Throwable th) {
                    try {
                        C0756g.m1208a(C0790i.m1486g()).m1210a().m1183c();
                        if (this.f1531a < 5) {
                            C0761c.m1259a().m1267a("NPTH_CATCH", th);
                        } else if (!this.f1532b) {
                            this.f1532b = true;
                            C0761c.m1259a().m1267a("NPTH_ERR_MAX", new RuntimeException());
                        }
                        this.f1531a++;
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* renamed from: com.apm.insight.runtime.u$d */
    static class d {

        /* renamed from: a */
        Message f1534a;

        /* renamed from: b */
        long f1535b;

        d(Message message, long j2) {
            this.f1534a = message;
            this.f1535b = j2;
        }
    }

    public C0877u(String str) {
        this.f1525c = new c(str);
    }

    /* renamed from: b */
    private Message m2191b(Runnable runnable) {
        return Message.obtain(this.f1528f, runnable);
    }

    /* renamed from: a */
    public Handler m2194a() {
        return this.f1528f;
    }

    /* renamed from: a */
    public final boolean m2195a(Message message, long j2) {
        if (j2 < 0) {
            j2 = 0;
        }
        return m2199b(message, SystemClock.uptimeMillis() + j2);
    }

    /* renamed from: a */
    public final boolean m2196a(Runnable runnable) {
        return m2195a(m2191b(runnable), 0L);
    }

    /* renamed from: a */
    public final boolean m2197a(Runnable runnable, long j2) {
        return m2195a(m2191b(runnable), j2);
    }

    /* renamed from: b */
    public void m2198b() {
        this.f1525c.start();
    }

    /* renamed from: b */
    public final boolean m2199b(Message message, long j2) {
        if (this.f1528f == null) {
            synchronized (this.f1529g) {
                if (this.f1528f == null) {
                    this.f1526d.add(new d(message, j2));
                    return true;
                }
            }
        }
        try {
            return this.f1528f.sendMessageAtTime(message, j2);
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: c */
    public HandlerThread m2200c() {
        return this.f1525c;
    }
}
