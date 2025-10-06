package com.adcolony.sdk;

import android.content.Context;
import com.adcolony.sdk.e0;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
class u0 {

    /* renamed from: a, reason: collision with root package name */
    private final ScheduledExecutorService f688a = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: b, reason: collision with root package name */
    private ScheduledFuture<?> f689b;

    /* renamed from: c, reason: collision with root package name */
    private ScheduledFuture<?> f690c;

    /* renamed from: d, reason: collision with root package name */
    private final t0 f691d;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u0.this.f689b = null;
            u0.this.e();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.this.f691d.g()) {
                com.adcolony.sdk.a.b().r().i();
                u0.this.f690c = null;
            }
        }
    }

    u0(t0 t0Var) {
        this.f691d = t0Var;
    }

    private void d() {
        if (this.f689b == null) {
            try {
                this.f689b = this.f688a.schedule(new a(), this.f691d.a(), TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e2) {
                new e0.a().a("RejectedExecutionException when scheduling session stop ").a(e2.toString()).a(e0.f366i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        new e0.a().a("AdColony session ending, releasing Context.").a(e0.f361d);
        com.adcolony.sdk.a.b().c(true);
        com.adcolony.sdk.a.a((Context) null);
        this.f691d.f(true);
        this.f691d.g(true);
        this.f691d.j();
        if (com.adcolony.sdk.a.b().r().f()) {
            ScheduledFuture<?> scheduledFuture = this.f690c;
            if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                this.f690c.cancel(false);
            }
            try {
                this.f690c = this.f688a.schedule(new b(), 10L, TimeUnit.SECONDS);
            } catch (RejectedExecutionException e2) {
                new e0.a().a("RejectedExecutionException when scheduling message pumping stop ").a(e2.toString()).a(e0.f366i);
            }
        }
    }

    void c() {
        a();
    }

    private void a() {
        ScheduledFuture<?> scheduledFuture = this.f689b;
        if (scheduledFuture == null || scheduledFuture.isCancelled()) {
            return;
        }
        this.f689b.cancel(false);
        this.f689b = null;
    }

    void b() {
        d();
    }
}
