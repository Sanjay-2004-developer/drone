package com.adcolony.sdk;

import android.os.SystemClock;
import com.adcolony.sdk.e0;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
class t0 {

    /* renamed from: b, reason: collision with root package name */
    private int f644b;

    /* renamed from: c, reason: collision with root package name */
    private long f645c;

    /* renamed from: f, reason: collision with root package name */
    private boolean f648f;

    /* renamed from: i, reason: collision with root package name */
    private boolean f651i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f652j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f653k;

    /* renamed from: l, reason: collision with root package name */
    private u0 f654l;

    /* renamed from: a, reason: collision with root package name */
    private long f643a = 1800000;

    /* renamed from: d, reason: collision with root package name */
    private boolean f646d = true;

    /* renamed from: e, reason: collision with root package name */
    private boolean f647e = true;

    /* renamed from: g, reason: collision with root package name */
    private boolean f649g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f650h = false;

    class a implements j0 {
        a() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            t0.this.f652j = true;
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f656a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ k f657b;

        b(t0 t0Var, l lVar, k kVar) {
            this.f656a = lVar;
            this.f657b = kVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f656a.b();
            this.f657b.q().d();
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f658a;

        c(boolean z) {
            this.f658a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            LinkedHashMap<Integer, k0> d2 = com.adcolony.sdk.a.b().r().d();
            synchronized (d2) {
                for (k0 k0Var : d2.values()) {
                    f1 b2 = c0.b();
                    c0.b(b2, "from_window_focus", this.f658a);
                    if (t0.this.f650h && !t0.this.f649g) {
                        c0.b(b2, "app_in_foreground", false);
                        t0.this.f650h = false;
                    }
                    new h0("SessionInfo.on_pause", k0Var.getAdc3ModuleId(), b2).c();
                }
            }
            com.adcolony.sdk.a.f();
        }
    }

    class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f660a;

        d(boolean z) {
            this.f660a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            k b2 = com.adcolony.sdk.a.b();
            LinkedHashMap<Integer, k0> d2 = b2.r().d();
            synchronized (d2) {
                for (k0 k0Var : d2.values()) {
                    f1 b3 = c0.b();
                    c0.b(b3, "from_window_focus", this.f660a);
                    if (t0.this.f650h && t0.this.f649g) {
                        c0.b(b3, "app_in_foreground", true);
                        t0.this.f650h = false;
                    }
                    new h0("SessionInfo.on_resume", k0Var.getAdc3ModuleId(), b3).c();
                }
            }
            b2.q().d();
        }
    }

    t0() {
    }

    private void h() {
        a(false);
    }

    private void i() {
        b(false);
    }

    void c(boolean z) {
        k b2 = com.adcolony.sdk.a.b();
        if (this.f648f) {
            return;
        }
        if (this.f651i) {
            b2.c(false);
            this.f651i = false;
        }
        this.f644b = 0;
        this.f645c = SystemClock.uptimeMillis();
        this.f646d = true;
        this.f648f = true;
        this.f649g = true;
        this.f650h = false;
        AdColony.c();
        if (z) {
            f1 b3 = c0.b();
            c0.a(b3, "id", z0.a());
            new h0("SessionInfo.on_start", 1, b3).c();
            l c2 = com.adcolony.sdk.a.b().r().c();
            if (c2 != null && !AdColony.a(new b(this, c2, b2))) {
                new e0.a().a("RejectedExecutionException on controller update.").a(e0.f366i);
            }
        }
        b2.r().h();
        v.a().b();
    }

    public void d() {
        com.adcolony.sdk.a.a("SessionInfo.stopped", new a());
        this.f654l = new u0(this);
    }

    boolean e() {
        return this.f646d;
    }

    public void f(boolean z) {
        this.f651i = z;
    }

    void g(boolean z) {
        this.f653k = z;
    }

    void j() {
        s0 a2 = com.adcolony.sdk.a.b().q().a();
        this.f648f = false;
        this.f646d = false;
        if (a2 != null) {
            a2.b();
        }
        f1 b2 = c0.b();
        c0.a(b2, "session_length", (SystemClock.uptimeMillis() - this.f645c) / 1000.0d);
        new h0("SessionInfo.on_stop", 1, b2).c();
        com.adcolony.sdk.a.f();
        AdColony.g();
    }

    void e(boolean z) {
        if (this.f649g != z) {
            this.f649g = z;
            this.f650h = true;
            if (z) {
                return;
            }
            h();
        }
    }

    boolean f() {
        return this.f648f;
    }

    boolean g() {
        return this.f653k;
    }

    void a(boolean z) {
        this.f647e = true;
        this.f654l.b();
        if (AdColony.a(new c(z))) {
            return;
        }
        new e0.a().a("RejectedExecutionException on session pause.").a(e0.f366i);
    }

    void b(boolean z) {
        this.f647e = false;
        this.f654l.c();
        if (AdColony.a(new d(z))) {
            return;
        }
        new e0.a().a("RejectedExecutionException on session resume.").a(e0.f366i);
    }

    void d(boolean z) {
        if (z && this.f647e) {
            i();
        } else if (!z && !this.f647e) {
            h();
        }
        this.f646d = z;
    }

    long a() {
        return this.f643a;
    }

    void a(int i2) {
        this.f643a = i2 <= 0 ? this.f643a : i2 * 1000;
    }

    int b() {
        return this.f644b;
    }

    void c() {
        this.f644b++;
    }
}
