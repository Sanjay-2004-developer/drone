package com.adcolony.sdk;

import android.content.Context;
import com.adcolony.sdk.C0666e0;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: com.adcolony.sdk.u0 */
/* loaded from: classes.dex */
class C0701u0 {

    /* renamed from: a */
    private final ScheduledExecutorService f831a = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: b */
    private ScheduledFuture<?> f832b;

    /* renamed from: c */
    private ScheduledFuture<?> f833c;

    /* renamed from: d */
    private final C0699t0 f834d;

    /* renamed from: com.adcolony.sdk.u0$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0701u0.this.f832b = null;
            C0701u0.this.m936e();
        }
    }

    /* renamed from: com.adcolony.sdk.u0$b */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C0701u0.this.f834d.m915g()) {
                C0653a.m159b().m667r().m566i();
                C0701u0.this.f833c = null;
            }
        }
    }

    C0701u0(C0699t0 c0699t0) {
        this.f834d = c0699t0;
    }

    /* renamed from: d */
    private void m935d() {
        if (this.f832b == null) {
            try {
                this.f832b = this.f831a.schedule(new a(), this.f834d.m901a(), TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e2) {
                new C0666e0.a().m427a("RejectedExecutionException when scheduling session stop ").m427a(e2.toString()).m428a(C0666e0.f464i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m936e() {
        new C0666e0.a().m427a("AdColony session ending, releasing Context.").m428a(C0666e0.f459d);
        C0653a.m159b().m648c(true);
        C0653a.m154a((Context) null);
        this.f834d.m912f(true);
        this.f834d.m914g(true);
        this.f834d.m916j();
        if (C0653a.m159b().m667r().m564f()) {
            ScheduledFuture<?> scheduledFuture = this.f833c;
            if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                this.f833c.cancel(false);
            }
            try {
                this.f833c = this.f831a.schedule(new b(), 10L, TimeUnit.SECONDS);
            } catch (RejectedExecutionException e2) {
                new C0666e0.a().m427a("RejectedExecutionException when scheduling message pumping stop ").m427a(e2.toString()).m428a(C0666e0.f464i);
            }
        }
    }

    /* renamed from: c */
    void m938c() {
        m931a();
    }

    /* renamed from: a */
    private void m931a() {
        ScheduledFuture<?> scheduledFuture = this.f832b;
        if (scheduledFuture == null || scheduledFuture.isCancelled()) {
            return;
        }
        this.f832b.cancel(false);
        this.f832b = null;
    }

    /* renamed from: b */
    void m937b() {
        m935d();
    }
}
