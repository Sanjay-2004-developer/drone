package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    static final b<d, Runnable> f1351a = new b<d, Runnable>() { // from class: com.apm.insight.runtime.u.1
    };

    /* renamed from: b, reason: collision with root package name */
    static final b<Message, Runnable> f1352b = new b<Message, Runnable>() { // from class: com.apm.insight.runtime.u.2
    };

    /* renamed from: c, reason: collision with root package name */
    private final HandlerThread f1353c;

    /* renamed from: f, reason: collision with root package name */
    private volatile Handler f1356f;

    /* renamed from: d, reason: collision with root package name */
    private final Queue<d> f1354d = new ConcurrentLinkedQueue();

    /* renamed from: e, reason: collision with root package name */
    private final Queue<Message> f1355e = new ConcurrentLinkedQueue();

    /* renamed from: g, reason: collision with root package name */
    private final Object f1357g = new Object();

    class a implements Runnable {
        a() {
        }

        void a() {
            while (!u.this.f1354d.isEmpty()) {
                d dVar = (d) u.this.f1354d.poll();
                if (u.this.f1356f != null) {
                    try {
                        u.this.f1356f.sendMessageAtTime(dVar.f1362a, dVar.f1363b);
                    } catch (Throwable unused) {
                    }
                }
            }
        }

        void b() {
            while (!u.this.f1355e.isEmpty()) {
                if (u.this.f1356f != null) {
                    try {
                        u.this.f1356f.sendMessageAtFrontOfQueue((Message) u.this.f1355e.poll());
                    } catch (Throwable unused) {
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            b();
            a();
        }
    }

    public interface b<A, B> {
    }

    class c extends HandlerThread {

        /* renamed from: a, reason: collision with root package name */
        volatile int f1359a;

        /* renamed from: b, reason: collision with root package name */
        volatile boolean f1360b;

        c(String str) {
            super(str);
            this.f1359a = 0;
            this.f1360b = false;
        }

        @Override // android.os.HandlerThread
        protected void onLooperPrepared() {
            super.onLooperPrepared();
            synchronized (u.this.f1357g) {
                u.this.f1356f = new Handler();
            }
            u.this.f1356f.post(u.this.new a());
            while (true) {
                try {
                    Looper.loop();
                } catch (Throwable th) {
                    try {
                        com.apm.insight.b.g.a(com.apm.insight.i.g()).a().c();
                        if (this.f1359a < 5) {
                            com.apm.insight.c.a().a("NPTH_CATCH", th);
                        } else if (!this.f1360b) {
                            this.f1360b = true;
                            com.apm.insight.c.a().a("NPTH_ERR_MAX", new RuntimeException());
                        }
                        this.f1359a++;
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    static class d {

        /* renamed from: a, reason: collision with root package name */
        Message f1362a;

        /* renamed from: b, reason: collision with root package name */
        long f1363b;

        d(Message message, long j2) {
            this.f1362a = message;
            this.f1363b = j2;
        }
    }

    public u(String str) {
        this.f1353c = new c(str);
    }

    private Message b(Runnable runnable) {
        return Message.obtain(this.f1356f, runnable);
    }

    public Handler a() {
        return this.f1356f;
    }

    public final boolean a(Message message, long j2) {
        if (j2 < 0) {
            j2 = 0;
        }
        return b(message, SystemClock.uptimeMillis() + j2);
    }

    public final boolean a(Runnable runnable) {
        return a(b(runnable), 0L);
    }

    public final boolean a(Runnable runnable, long j2) {
        return a(b(runnable), j2);
    }

    public void b() {
        this.f1353c.start();
    }

    public final boolean b(Message message, long j2) {
        if (this.f1356f == null) {
            synchronized (this.f1357g) {
                if (this.f1356f == null) {
                    this.f1354d.add(new d(message, j2));
                    return true;
                }
            }
        }
        try {
            return this.f1356f.sendMessageAtTime(message, j2);
        } catch (Throwable unused) {
            return true;
        }
    }

    public HandlerThread c() {
        return this.f1353c;
    }
}
