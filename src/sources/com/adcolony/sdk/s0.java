package com.adcolony.sdk;

import android.util.Log;
import com.adcolony.sdk.f0;
import com.applovin.sdk.AppLovinEventTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* loaded from: classes.dex */
class s0 {

    /* renamed from: a, reason: collision with root package name */
    d0 f627a;

    /* renamed from: b, reason: collision with root package name */
    ScheduledExecutorService f628b;

    /* renamed from: d, reason: collision with root package name */
    HashMap<String, Object> f630d;

    /* renamed from: c, reason: collision with root package name */
    List<f0> f629c = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private b0 f631e = new b0("adcolony_android", "4.8.0", "Production");

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s0.this.a();
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ f0 f633a;

        b(f0 f0Var) {
            this.f633a = f0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            s0.this.f629c.add(this.f633a);
        }
    }

    s0(d0 d0Var, ScheduledExecutorService scheduledExecutorService, HashMap<String, Object> hashMap) {
        this.f627a = d0Var;
        this.f628b = scheduledExecutorService;
        this.f630d = hashMap;
    }

    synchronized void a(long j2, TimeUnit timeUnit) {
        try {
            if (!this.f628b.isShutdown() && !this.f628b.isTerminated()) {
                this.f628b.scheduleAtFixedRate(new a(), j2, j2, timeUnit);
            }
        } catch (RuntimeException unused) {
            Log.e("ADCLogError", "Internal error when submitting remote log to executor service");
        }
    }

    synchronized void b() {
        this.f628b.shutdown();
        try {
            ScheduledExecutorService scheduledExecutorService = this.f628b;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (!scheduledExecutorService.awaitTermination(1L, timeUnit)) {
                this.f628b.shutdownNow();
                if (!this.f628b.awaitTermination(1L, timeUnit)) {
                    System.err.println("s0: ScheduledExecutorService did not terminate");
                }
            }
        } catch (InterruptedException unused) {
            this.f628b.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    synchronized void c(String str) {
        b(new f0.a().a(2).a(this.f631e).a(str).a());
    }

    synchronized void d(String str) {
        b(new f0.a().a(1).a(this.f631e).a(str).a());
    }

    synchronized void e(String str) {
        this.f630d.put("controllerVersion", str);
    }

    synchronized void f(String str) {
        this.f630d.put(com.ironsource.environment.n.j0, str);
    }

    void a() {
        synchronized (this) {
            try {
                if (this.f629c.size() > 0) {
                    this.f627a.a(a(this.f631e, this.f629c));
                    this.f629c.clear();
                }
            } catch (IOException unused) {
                this.f629c.clear();
            } catch (JSONException unused2) {
                this.f629c.clear();
            }
        }
    }

    synchronized void b(String str) {
        b(new f0.a().a(0).a(this.f631e).a(str).a());
    }

    synchronized void b(f0 f0Var) {
        try {
            if (!this.f628b.isShutdown() && !this.f628b.isTerminated()) {
                this.f628b.submit(new b(f0Var));
            }
        } catch (RejectedExecutionException unused) {
            Log.e("ADCLogError", "Internal error when submitting remote log to executor service");
        }
    }

    synchronized void a(String str) {
        b(new f0.a().a(3).a(this.f631e).a(str).a());
    }

    String a(b0 b0Var, List<f0> list) throws JSONException {
        f1 f1Var = new f1();
        f1Var.a("index", b0Var.b());
        f1Var.a("environment", b0Var.a());
        f1Var.a("version", b0Var.c());
        e1 e1Var = new e1();
        Iterator<f0> it = list.iterator();
        while (it.hasNext()) {
            e1Var.a(a(it.next()));
        }
        f1Var.a("logs", e1Var);
        return f1Var.toString();
    }

    private synchronized f1 a(f0 f0Var) throws JSONException {
        f1 f1Var;
        f1Var = new f1(this.f630d);
        f1Var.a("environment", f0Var.a().a());
        f1Var.a(AppLovinEventTypes.USER_COMPLETED_LEVEL, f0Var.b());
        f1Var.a("message", f0Var.c());
        f1Var.a(com.ironsource.environment.n.Y0, f0Var.d());
        f1 f1Var2 = new f1(com.adcolony.sdk.a.b().u().getMediationInfo());
        f1 f1Var3 = new f1(com.adcolony.sdk.a.b().u().getPluginInfo());
        f1Var.a("mediation_network", c0.h(f1Var2, "name"));
        f1Var.a("mediation_network_version", c0.h(f1Var2, "version"));
        f1Var.a(com.ironsource.environment.globaldata.a.B, c0.h(f1Var3, "name"));
        f1Var.a("plugin_version", c0.h(f1Var3, "version"));
        e1 b2 = com.adcolony.sdk.a.b().q().b();
        if (b2 == null || b2.a("batteryInfo")) {
            f1Var.b("batteryInfo", com.adcolony.sdk.a.b().n().l());
        }
        if (b2 != null) {
            f1Var.a(b2);
        }
        return f1Var;
    }
}
