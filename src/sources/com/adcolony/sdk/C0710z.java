package com.adcolony.sdk;

import com.adcolony.sdk.C0666e0;
import com.adcolony.sdk.C0711z0;
import java.util.Date;

/* renamed from: com.adcolony.sdk.z */
/* loaded from: classes.dex */
class C0710z {

    /* renamed from: a */
    private boolean f930a = true;

    /* renamed from: b */
    private final Runnable f931b = new a();

    /* renamed from: c */
    private Runnable f932c;

    /* renamed from: d */
    private c f933d;

    /* renamed from: com.adcolony.sdk.z$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            new C0675h0("AdColony.heartbeat", 1).m541c();
            C0710z.this.m1034c();
        }
    }

    /* renamed from: com.adcolony.sdk.z$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C0711z0.c f935a;

        b(C0711z0.c cVar) {
            this.f935a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0710z.this.f932c = null;
            if (C0653a.m162d()) {
                C0680k m159b = C0653a.m159b();
                if (!this.f935a.m1090a() || !m159b.m629I()) {
                    if (m159b.m626F()) {
                        C0710z.this.m1031a();
                        return;
                    } else {
                        C0711z0.m1056a(C0710z.this.f931b, m159b.m657h());
                        return;
                    }
                }
                m159b.m635a();
                new C0666e0.a().m427a("Controller heartbeat timeout occurred. ").m427a("Timeout set to: " + this.f935a.m1091b() + " ms. ").m427a("Interval set to: " + m159b.m657h() + " ms. ").m427a("Heartbeat last reply: ").m426a(C0710z.this.f933d).m428a(C0666e0.f464i);
                C0710z.this.m1031a();
            }
        }
    }

    /* renamed from: com.adcolony.sdk.z$c */
    private static class c {

        /* renamed from: a */
        private final C0670f1 f937a;

        /* synthetic */ c(C0670f1 c0670f1, a aVar) {
            this(c0670f1);
        }

        public String toString() {
            return this.f937a.toString();
        }

        private c(C0670f1 c0670f1) {
            C0670f1 m490m = c0670f1 != null ? c0670f1.m490m("payload") : C0660c0.m323b();
            this.f937a = m490m;
            C0660c0.m320a(m490m, "heartbeatLastTimestamp", C0669f0.f470e.format(new Date()));
        }
    }

    C0710z() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m1034c() {
        if (C0653a.m162d()) {
            C0711z0.c cVar = new C0711z0.c(C0653a.m159b().m658i());
            b bVar = new b(cVar);
            this.f932c = bVar;
            C0711z0.m1056a(bVar, cVar.m1093d());
        }
    }

    /* renamed from: b */
    void m1038b() {
        m1031a();
        this.f930a = false;
        C0711z0.m1056a(this.f931b, C0653a.m159b().m657h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m1031a() {
        this.f930a = true;
        C0711z0.m1075c(this.f931b);
        C0711z0.m1075c(this.f932c);
        this.f932c = null;
    }

    /* renamed from: a */
    void m1037a(C0675h0 c0675h0) {
        if (!C0653a.m162d() || this.f930a) {
            return;
        }
        this.f933d = new c(c0675h0.m537a(), null);
        Runnable runnable = this.f932c;
        if (runnable != null) {
            C0711z0.m1075c(runnable);
            C0711z0.m1071b(this.f932c);
        } else {
            C0711z0.m1075c(this.f931b);
            C0711z0.m1056a(this.f931b, C0653a.m159b().m657h());
        }
    }
}
