package com.adcolony.sdk;

import android.util.Log;
import com.applovin.sdk.AppLovinEventTypes;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
class g0 {

    /* renamed from: f, reason: collision with root package name */
    static boolean f385f = false;

    /* renamed from: g, reason: collision with root package name */
    static int f386g = 3;

    /* renamed from: h, reason: collision with root package name */
    static int f387h = 1;

    /* renamed from: a, reason: collision with root package name */
    private f1 f388a = c0.b();

    /* renamed from: b, reason: collision with root package name */
    private e1 f389b = null;

    /* renamed from: c, reason: collision with root package name */
    private ExecutorService f390c = null;

    /* renamed from: d, reason: collision with root package name */
    private final Queue<Runnable> f391d = new ConcurrentLinkedQueue();

    /* renamed from: e, reason: collision with root package name */
    s0 f392e;

    class a implements j0 {
        a() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            g0.this.b(c0.d(h0Var.a(), "module"), 0, c0.h(h0Var.a(), "message"), true);
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f394a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f395b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f396c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f397d;

        b(int i2, String str, int i3, boolean z) {
            this.f394a = i2;
            this.f395b = str;
            this.f396c = i3;
            this.f397d = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            g0.this.a(this.f394a, this.f395b, this.f396c);
            int i2 = 0;
            while (i2 <= this.f395b.length() / 4000) {
                int i3 = i2 * 4000;
                i2++;
                int min = Math.min(i2 * 4000, this.f395b.length());
                if (this.f396c == 3) {
                    g0 g0Var = g0.this;
                    if (g0Var.a(c0.f(g0Var.f388a, Integer.toString(this.f394a)), 3, this.f397d)) {
                        Log.d("AdColony [TRACE]", this.f395b.substring(i3, min));
                    }
                }
                if (this.f396c == 2) {
                    g0 g0Var2 = g0.this;
                    if (g0Var2.a(c0.f(g0Var2.f388a, Integer.toString(this.f394a)), 2, this.f397d)) {
                        Log.i("AdColony [INFO]", this.f395b.substring(i3, min));
                    }
                }
                if (this.f396c == 1) {
                    g0 g0Var3 = g0.this;
                    if (g0Var3.a(c0.f(g0Var3.f388a, Integer.toString(this.f394a)), 1, this.f397d)) {
                        Log.w("AdColony [WARNING]", this.f395b.substring(i3, min));
                    }
                }
                if (this.f396c == 0) {
                    g0 g0Var4 = g0.this;
                    if (g0Var4.a(c0.f(g0Var4.f388a, Integer.toString(this.f394a)), 0, this.f397d)) {
                        Log.e("AdColony [ERROR]", this.f395b.substring(i3, min));
                    }
                }
                if (this.f396c == -1 && g0.f386g >= -1) {
                    Log.e("AdColony [FATAL]", this.f395b.substring(i3, min));
                }
            }
        }
    }

    class c implements j0 {
        c(g0 g0Var) {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            g0.f386g = c0.d(h0Var.a(), AppLovinEventTypes.USER_COMPLETED_LEVEL);
        }
    }

    class d implements j0 {
        d() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            g0.this.b(c0.d(h0Var.a(), "module"), 3, c0.h(h0Var.a(), "message"), false);
        }
    }

    class e implements j0 {
        e() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            g0.this.b(c0.d(h0Var.a(), "module"), 3, c0.h(h0Var.a(), "message"), true);
        }
    }

    class f implements j0 {
        f() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            g0.this.b(c0.d(h0Var.a(), "module"), 2, c0.h(h0Var.a(), "message"), false);
        }
    }

    class g implements j0 {
        g() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            g0.this.b(c0.d(h0Var.a(), "module"), 2, c0.h(h0Var.a(), "message"), true);
        }
    }

    class h implements j0 {
        h() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            g0.this.b(c0.d(h0Var.a(), "module"), 1, c0.h(h0Var.a(), "message"), false);
        }
    }

    class i implements j0 {
        i() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            g0.this.b(c0.d(h0Var.a(), "module"), 1, c0.h(h0Var.a(), "message"), true);
        }
    }

    class j implements j0 {
        j() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            g0.this.b(c0.d(h0Var.a(), "module"), 0, c0.h(h0Var.a(), "message"), false);
        }
    }

    g0() {
    }

    void b(int i2, int i3, String str, boolean z) {
        if (a(a(i2, i3, str, z))) {
            return;
        }
        synchronized (this.f391d) {
            this.f391d.add(a(i2, i3, str, z));
        }
    }

    void c() {
        com.adcolony.sdk.a.a("Log.set_log_level", new c(this));
        com.adcolony.sdk.a.a("Log.public.trace", new d());
        com.adcolony.sdk.a.a("Log.private.trace", new e());
        com.adcolony.sdk.a.a("Log.public.info", new f());
        com.adcolony.sdk.a.a("Log.private.info", new g());
        com.adcolony.sdk.a.a("Log.public.warning", new h());
        com.adcolony.sdk.a.a("Log.private.warning", new i());
        com.adcolony.sdk.a.a("Log.public.error", new j());
        com.adcolony.sdk.a.a("Log.private.error", new a());
    }

    void d() {
        ExecutorService executorService = this.f390c;
        if (executorService == null || executorService.isShutdown() || this.f390c.isTerminated()) {
            this.f390c = Executors.newSingleThreadExecutor();
        }
        synchronized (this.f391d) {
            while (!this.f391d.isEmpty()) {
                a(this.f391d.poll());
            }
        }
    }

    void a(int i2, String str, boolean z) {
        b(0, i2, str, z);
    }

    private Runnable a(int i2, int i3, String str, boolean z) {
        return new b(i2, str, i3, z);
    }

    boolean a(f1 f1Var, int i2, boolean z) {
        int d2 = c0.d(f1Var, "print_level");
        boolean b2 = c0.b(f1Var, "log_private");
        if (f1Var.b()) {
            d2 = f386g;
            b2 = f385f;
        }
        return (!z || b2) && d2 != 4 && d2 >= i2;
    }

    void b(e1 e1Var) {
        this.f388a = a(e1Var);
    }

    e1 b() {
        return this.f389b;
    }

    boolean a(f1 f1Var, int i2) {
        int d2 = c0.d(f1Var, "send_level");
        if (f1Var.b()) {
            d2 = f387h;
        }
        return d2 >= i2 && d2 != 4;
    }

    void a(HashMap<String, Object> hashMap) {
        try {
            s0 s0Var = new s0(new d0(new URL("https://wd.adcolony.com/logs")), Executors.newSingleThreadScheduledExecutor(), hashMap);
            this.f392e = s0Var;
            s0Var.a(5L, TimeUnit.SECONDS);
        } catch (MalformedURLException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, String str, int i3) {
        if (this.f392e == null) {
            return;
        }
        if (i3 == 3 && a(c0.f(this.f388a, Integer.toString(i2)), 3)) {
            this.f392e.a(str);
            return;
        }
        if (i3 == 2 && a(c0.f(this.f388a, Integer.toString(i2)), 2)) {
            this.f392e.c(str);
            return;
        }
        if (i3 == 1 && a(c0.f(this.f388a, Integer.toString(i2)), 1)) {
            this.f392e.d(str);
        } else if (i3 == 0 && a(c0.f(this.f388a, Integer.toString(i2)), 0)) {
            this.f392e.b(str);
        }
    }

    f1 a(e1 e1Var) {
        f1 b2 = c0.b();
        for (int i2 = 0; i2 < e1Var.b(); i2++) {
            f1 a2 = c0.a(e1Var, i2);
            c0.a(b2, Integer.toString(c0.d(a2, "id")), a2);
        }
        return b2;
    }

    private boolean a(Runnable runnable) {
        try {
            ExecutorService executorService = this.f390c;
            if (executorService == null || executorService.isShutdown() || this.f390c.isTerminated()) {
                return false;
            }
            this.f390c.submit(runnable);
            return true;
        } catch (RejectedExecutionException unused) {
            Log.e("ADCLogError", "Internal error when submitting log to executor service.");
            return false;
        }
    }

    void c(e1 e1Var) {
        if (e1Var != null) {
            e1Var.b(AppLovinEventTypes.USER_COMPLETED_LEVEL);
            e1Var.b("message");
        }
        this.f389b = e1Var;
    }

    s0 a() {
        return this.f392e;
    }
}
