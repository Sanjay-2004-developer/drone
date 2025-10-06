package com.adcolony.sdk;

import com.adcolony.sdk.e0;
import com.adcolony.sdk.z0;
import java.util.Date;

/* loaded from: classes.dex */
class z {

    /* renamed from: a, reason: collision with root package name */
    private boolean f787a = true;

    /* renamed from: b, reason: collision with root package name */
    private final Runnable f788b = new a();

    /* renamed from: c, reason: collision with root package name */
    private Runnable f789c;

    /* renamed from: d, reason: collision with root package name */
    private c f790d;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            new h0("AdColony.heartbeat", 1).c();
            z.this.c();
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ z0.c f792a;

        b(z0.c cVar) {
            this.f792a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            z.this.f789c = null;
            if (com.adcolony.sdk.a.d()) {
                k b2 = com.adcolony.sdk.a.b();
                if (!this.f792a.a() || !b2.I()) {
                    if (b2.F()) {
                        z.this.a();
                        return;
                    } else {
                        z0.a(z.this.f788b, b2.h());
                        return;
                    }
                }
                b2.a();
                new e0.a().a("Controller heartbeat timeout occurred. ").a("Timeout set to: " + this.f792a.b() + " ms. ").a("Interval set to: " + b2.h() + " ms. ").a("Heartbeat last reply: ").a(z.this.f790d).a(e0.f366i);
                z.this.a();
            }
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        private final f1 f794a;

        /* synthetic */ c(f1 f1Var, a aVar) {
            this(f1Var);
        }

        public String toString() {
            return this.f794a.toString();
        }

        private c(f1 f1Var) {
            f1 m2 = f1Var != null ? f1Var.m("payload") : c0.b();
            this.f794a = m2;
            c0.a(m2, "heartbeatLastTimestamp", f0.f372e.format(new Date()));
        }
    }

    z() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (com.adcolony.sdk.a.d()) {
            z0.c cVar = new z0.c(com.adcolony.sdk.a.b().i());
            b bVar = new b(cVar);
            this.f789c = bVar;
            z0.a(bVar, cVar.d());
        }
    }

    void b() {
        a();
        this.f787a = false;
        z0.a(this.f788b, com.adcolony.sdk.a.b().h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        this.f787a = true;
        z0.c(this.f788b);
        z0.c(this.f789c);
        this.f789c = null;
    }

    void a(h0 h0Var) {
        if (!com.adcolony.sdk.a.d() || this.f787a) {
            return;
        }
        this.f790d = new c(h0Var.a(), null);
        Runnable runnable = this.f789c;
        if (runnable != null) {
            z0.c(runnable);
            z0.b(this.f789c);
        } else {
            z0.c(this.f788b);
            z0.a(this.f788b, com.adcolony.sdk.a.b().h());
        }
    }
}
