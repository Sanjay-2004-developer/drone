package com.adcolony.sdk;

import android.os.SystemClock;
import com.adcolony.sdk.C0666e0;
import java.util.LinkedHashMap;

/* renamed from: com.adcolony.sdk.t0 */
/* loaded from: classes.dex */
class C0699t0 {

    /* renamed from: b */
    private int f787b;

    /* renamed from: c */
    private long f788c;

    /* renamed from: f */
    private boolean f791f;

    /* renamed from: i */
    private boolean f794i;

    /* renamed from: j */
    private boolean f795j;

    /* renamed from: k */
    private boolean f796k;

    /* renamed from: l */
    private C0701u0 f797l;

    /* renamed from: a */
    private long f786a = 1800000;

    /* renamed from: d */
    private boolean f789d = true;

    /* renamed from: e */
    private boolean f790e = true;

    /* renamed from: g */
    private boolean f792g = false;

    /* renamed from: h */
    private boolean f793h = false;

    /* renamed from: com.adcolony.sdk.t0$a */
    class a implements InterfaceC0679j0 {
        a() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0699t0.this.f795j = true;
        }
    }

    /* renamed from: com.adcolony.sdk.t0$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C0682l f799a;

        /* renamed from: b */
        final /* synthetic */ C0680k f800b;

        b(C0699t0 c0699t0, C0682l c0682l, C0680k c0680k) {
            this.f799a = c0682l;
            this.f800b = c0680k;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f799a.mo362b();
            this.f800b.m666q().m525d();
        }
    }

    /* renamed from: com.adcolony.sdk.t0$c */
    class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f801a;

        c(boolean z) {
            this.f801a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            LinkedHashMap<Integer, InterfaceC0681k0> m562d = C0653a.m159b().m667r().m562d();
            synchronized (m562d) {
                for (InterfaceC0681k0 interfaceC0681k0 : m562d.values()) {
                    C0670f1 m323b = C0660c0.m323b();
                    C0660c0.m329b(m323b, "from_window_focus", this.f801a);
                    if (C0699t0.this.f793h && !C0699t0.this.f792g) {
                        C0660c0.m329b(m323b, "app_in_foreground", false);
                        C0699t0.this.f793h = false;
                    }
                    new C0675h0("SessionInfo.on_pause", interfaceC0681k0.getAdc3ModuleId(), m323b).m541c();
                }
            }
            C0653a.m164f();
        }
    }

    /* renamed from: com.adcolony.sdk.t0$d */
    class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f803a;

        d(boolean z) {
            this.f803a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0680k m159b = C0653a.m159b();
            LinkedHashMap<Integer, InterfaceC0681k0> m562d = m159b.m667r().m562d();
            synchronized (m562d) {
                for (InterfaceC0681k0 interfaceC0681k0 : m562d.values()) {
                    C0670f1 m323b = C0660c0.m323b();
                    C0660c0.m329b(m323b, "from_window_focus", this.f803a);
                    if (C0699t0.this.f793h && C0699t0.this.f792g) {
                        C0660c0.m329b(m323b, "app_in_foreground", true);
                        C0699t0.this.f793h = false;
                    }
                    new C0675h0("SessionInfo.on_resume", interfaceC0681k0.getAdc3ModuleId(), m323b).m541c();
                }
            }
            m159b.m666q().m525d();
        }
    }

    C0699t0() {
    }

    /* renamed from: h */
    private void m899h() {
        m903a(false);
    }

    /* renamed from: i */
    private void m900i() {
        m905b(false);
    }

    /* renamed from: c */
    void m907c(boolean z) {
        C0680k m159b = C0653a.m159b();
        if (this.f791f) {
            return;
        }
        if (this.f794i) {
            m159b.m648c(false);
            this.f794i = false;
        }
        this.f787b = 0;
        this.f788c = SystemClock.uptimeMillis();
        this.f789d = true;
        this.f791f = true;
        this.f792g = true;
        this.f793h = false;
        AdColony.m64c();
        if (z) {
            C0670f1 m323b = C0660c0.m323b();
            C0660c0.m320a(m323b, "id", C0711z0.m1047a());
            new C0675h0("SessionInfo.on_start", 1, m323b).m541c();
            C0682l m560c = C0653a.m159b().m667r().m560c();
            if (m560c != null && !AdColony.m60a(new b(this, m560c, m159b))) {
                new C0666e0.a().m427a("RejectedExecutionException on controller update.").m428a(C0666e0.f464i);
            }
        }
        m159b.m667r().m565h();
        C0702v.m939a().m950b();
    }

    /* renamed from: d */
    public void m908d() {
        C0653a.m158a("SessionInfo.stopped", new a());
        this.f797l = new C0701u0(this);
    }

    /* renamed from: e */
    boolean m911e() {
        return this.f789d;
    }

    /* renamed from: f */
    public void m912f(boolean z) {
        this.f794i = z;
    }

    /* renamed from: g */
    void m914g(boolean z) {
        this.f796k = z;
    }

    /* renamed from: j */
    void m916j() {
        C0697s0 m515a = C0653a.m159b().m666q().m515a();
        this.f791f = false;
        this.f789d = false;
        if (m515a != null) {
            m515a.m881b();
        }
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m317a(m323b, "session_length", (SystemClock.uptimeMillis() - this.f788c) / 1000.0d);
        new C0675h0("SessionInfo.on_stop", 1, m323b).m541c();
        C0653a.m164f();
        AdColony.m68g();
    }

    /* renamed from: e */
    void m910e(boolean z) {
        if (this.f792g != z) {
            this.f792g = z;
            this.f793h = true;
            if (z) {
                return;
            }
            m899h();
        }
    }

    /* renamed from: f */
    boolean m913f() {
        return this.f791f;
    }

    /* renamed from: g */
    boolean m915g() {
        return this.f796k;
    }

    /* renamed from: a */
    void m903a(boolean z) {
        this.f790e = true;
        this.f797l.m937b();
        if (AdColony.m60a(new c(z))) {
            return;
        }
        new C0666e0.a().m427a("RejectedExecutionException on session pause.").m428a(C0666e0.f464i);
    }

    /* renamed from: b */
    void m905b(boolean z) {
        this.f790e = false;
        this.f797l.m938c();
        if (AdColony.m60a(new d(z))) {
            return;
        }
        new C0666e0.a().m427a("RejectedExecutionException on session resume.").m428a(C0666e0.f464i);
    }

    /* renamed from: d */
    void m909d(boolean z) {
        if (z && this.f790e) {
            m900i();
        } else if (!z && !this.f790e) {
            m899h();
        }
        this.f789d = z;
    }

    /* renamed from: a */
    long m901a() {
        return this.f786a;
    }

    /* renamed from: a */
    void m902a(int i2) {
        this.f786a = i2 <= 0 ? this.f786a : i2 * 1000;
    }

    /* renamed from: b */
    int m904b() {
        return this.f787b;
    }

    /* renamed from: c */
    void m906c() {
        this.f787b++;
    }
}
