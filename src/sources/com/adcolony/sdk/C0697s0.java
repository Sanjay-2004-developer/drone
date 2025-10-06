package com.adcolony.sdk;

import android.util.Log;
import com.adcolony.sdk.C0669f0;
import com.applovin.sdk.AppLovinEventTypes;
import com.ironsource.environment.C6905n;
import com.ironsource.environment.globaldata.C6894a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* renamed from: com.adcolony.sdk.s0 */
/* loaded from: classes.dex */
class C0697s0 {

    /* renamed from: a */
    C0663d0 f770a;

    /* renamed from: b */
    ScheduledExecutorService f771b;

    /* renamed from: d */
    HashMap<String, Object> f773d;

    /* renamed from: c */
    List<C0669f0> f772c = new ArrayList();

    /* renamed from: e */
    private C0657b0 f774e = new C0657b0("adcolony_android", "4.8.0", "Production");

    /* renamed from: com.adcolony.sdk.s0$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0697s0.this.m878a();
        }
    }

    /* renamed from: com.adcolony.sdk.s0$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C0669f0 f776a;

        b(C0669f0 c0669f0) {
            this.f776a = c0669f0;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0697s0.this.f772c.add(this.f776a);
        }
    }

    C0697s0(C0663d0 c0663d0, ScheduledExecutorService scheduledExecutorService, HashMap<String, Object> hashMap) {
        this.f770a = c0663d0;
        this.f771b = scheduledExecutorService;
        this.f773d = hashMap;
    }

    /* renamed from: a */
    synchronized void m879a(long j2, TimeUnit timeUnit) {
        try {
            if (!this.f771b.isShutdown() && !this.f771b.isTerminated()) {
                this.f771b.scheduleAtFixedRate(new a(), j2, j2, timeUnit);
            }
        } catch (RuntimeException unused) {
            Log.e("ADCLogError", "Internal error when submitting remote log to executor service");
        }
    }

    /* renamed from: b */
    synchronized void m881b() {
        this.f771b.shutdown();
        try {
            ScheduledExecutorService scheduledExecutorService = this.f771b;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (!scheduledExecutorService.awaitTermination(1L, timeUnit)) {
                this.f771b.shutdownNow();
                if (!this.f771b.awaitTermination(1L, timeUnit)) {
                    System.err.println("s0: ScheduledExecutorService did not terminate");
                }
            }
        } catch (InterruptedException unused) {
            this.f771b.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: c */
    synchronized void m884c(String str) {
        m882b(new C0669f0.a().m453a(2).m454a(this.f774e).m455a(str).m456a());
    }

    /* renamed from: d */
    synchronized void m885d(String str) {
        m882b(new C0669f0.a().m453a(1).m454a(this.f774e).m455a(str).m456a());
    }

    /* renamed from: e */
    synchronized void m886e(String str) {
        this.f773d.put("controllerVersion", str);
    }

    /* renamed from: f */
    synchronized void m887f(String str) {
        this.f773d.put(C6905n.f14840j0, str);
    }

    /* renamed from: a */
    void m878a() {
        synchronized (this) {
            try {
                if (this.f772c.size() > 0) {
                    this.f770a.m417a(m877a(this.f774e, this.f772c));
                    this.f772c.clear();
                }
            } catch (IOException unused) {
                this.f772c.clear();
            } catch (JSONException unused2) {
                this.f772c.clear();
            }
        }
    }

    /* renamed from: b */
    synchronized void m883b(String str) {
        m882b(new C0669f0.a().m453a(0).m454a(this.f774e).m455a(str).m456a());
    }

    /* renamed from: b */
    synchronized void m882b(C0669f0 c0669f0) {
        try {
            if (!this.f771b.isShutdown() && !this.f771b.isTerminated()) {
                this.f771b.submit(new b(c0669f0));
            }
        } catch (RejectedExecutionException unused) {
            Log.e("ADCLogError", "Internal error when submitting remote log to executor service");
        }
    }

    /* renamed from: a */
    synchronized void m880a(String str) {
        m882b(new C0669f0.a().m453a(3).m454a(this.f774e).m455a(str).m456a());
    }

    /* renamed from: a */
    String m877a(C0657b0 c0657b0, List<C0669f0> list) throws JSONException {
        C0670f1 c0670f1 = new C0670f1();
        c0670f1.m463a("index", c0657b0.m235b());
        c0670f1.m463a("environment", c0657b0.m234a());
        c0670f1.m463a("version", c0657b0.m236c());
        C0667e1 c0667e1 = new C0667e1();
        Iterator<C0669f0> it = list.iterator();
        while (it.hasNext()) {
            c0667e1.m429a(m876a(it.next()));
        }
        c0670f1.m461a("logs", c0667e1);
        return c0670f1.toString();
    }

    /* renamed from: a */
    private synchronized C0670f1 m876a(C0669f0 c0669f0) throws JSONException {
        C0670f1 c0670f1;
        c0670f1 = new C0670f1(this.f773d);
        c0670f1.m463a("environment", c0669f0.m449a().m234a());
        c0670f1.m463a(AppLovinEventTypes.USER_COMPLETED_LEVEL, c0669f0.m450b());
        c0670f1.m463a("message", c0669f0.m451c());
        c0670f1.m463a(C6905n.f14809Y0, c0669f0.m452d());
        C0670f1 c0670f12 = new C0670f1(C0653a.m159b().m670u().getMediationInfo());
        C0670f1 c0670f13 = new C0670f1(C0653a.m159b().m670u().getPluginInfo());
        c0670f1.m463a("mediation_network", C0660c0.m337h(c0670f12, "name"));
        c0670f1.m463a("mediation_network_version", C0660c0.m337h(c0670f12, "version"));
        c0670f1.m463a(C6894a.f14601B, C0660c0.m337h(c0670f13, "name"));
        c0670f1.m463a("plugin_version", C0660c0.m337h(c0670f13, "version"));
        C0667e1 m520b = C0653a.m159b().m666q().m520b();
        if (m520b == null || m520b.m432a("batteryInfo")) {
            c0670f1.m471b("batteryInfo", C0653a.m159b().m663n().m839l());
        }
        if (m520b != null) {
            c0670f1.m465a(m520b);
        }
        return c0670f1;
    }
}
