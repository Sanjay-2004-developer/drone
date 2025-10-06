package com.adcolony.sdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.adcolony.sdk.C0666e0;
import com.ironsource.network.C7167b;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: com.adcolony.sdk.m0 */
/* loaded from: classes.dex */
class C0685m0 {

    /* renamed from: a */
    private ScheduledExecutorService f644a;

    /* renamed from: b */
    private ScheduledFuture<?> f645b;

    /* renamed from: c */
    private String f646c;

    /* renamed from: com.adcolony.sdk.m0$a */
    class a implements InterfaceC0679j0 {
        a() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0685m0.this.m692c();
        }
    }

    /* renamed from: com.adcolony.sdk.m0$b */
    class b implements InterfaceC0679j0 {
        b() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0685m0.this.m695f();
        }
    }

    /* renamed from: com.adcolony.sdk.m0$c */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0685m0.this.m694d();
        }
    }

    C0685m0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m694d() {
        String m697e = m697e();
        if (m697e.equals(this.f646c)) {
            return;
        }
        this.f646c = m697e;
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m320a(m323b, "network_type", m697e);
        new C0675h0("Network.on_status_change", 1, m323b).m541c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m695f() {
        ScheduledFuture<?> scheduledFuture = this.f645b;
        if (scheduledFuture != null) {
            if (!scheduledFuture.isCancelled()) {
                this.f645b.cancel(false);
            }
            this.f645b = null;
        }
    }

    /* renamed from: e */
    String m697e() {
        return m689a();
    }

    /* renamed from: a */
    private String m689a() {
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return "none";
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) m152a.getApplicationContext().getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager == null ? null : connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return "none";
            }
            int type = activeNetworkInfo.getType();
            return type == 1 ? C7167b.f17126b : (type == 0 || type >= 2) ? "cell" : "none";
        } catch (SecurityException e2) {
            new C0666e0.a().m427a("SecurityException - please ensure you added the ").m427a("ACCESS_NETWORK_STATE permission: ").m427a(e2.toString()).m428a(C0666e0.f463h);
            return "none";
        } catch (Exception e3) {
            new C0666e0.a().m427a("Exception occurred when retrieving activeNetworkInfo in ").m427a("ADCNetwork.getConnectivityStatus(): ").m427a(e3.toString()).m428a(C0666e0.f464i);
            return "none";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m692c() {
        if (this.f644a == null) {
            this.f644a = Executors.newSingleThreadScheduledExecutor();
        }
        if (this.f645b == null) {
            try {
                this.f645b = this.f644a.scheduleAtFixedRate(new c(), 0L, 1000L, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e2) {
                new C0666e0.a().m427a("Error when scheduling network checks: ").m427a(e2.toString()).m428a(C0666e0.f464i);
            }
            m694d();
        }
    }

    /* renamed from: b */
    void m696b() {
        this.f646c = m697e();
        C0653a.m158a("Network.start_notifications", new a());
        C0653a.m158a("Network.stop_notifications", new b());
    }
}
