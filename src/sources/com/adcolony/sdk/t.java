package com.adcolony.sdk;

import com.adcolony.sdk.e0;
import com.adcolony.sdk.s;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
class t implements s.a {

    /* renamed from: a, reason: collision with root package name */
    private LinkedBlockingQueue<Runnable> f635a = new LinkedBlockingQueue<>();

    /* renamed from: b, reason: collision with root package name */
    private int f636b = 4;

    /* renamed from: c, reason: collision with root package name */
    private int f637c = 16;

    /* renamed from: d, reason: collision with root package name */
    private double f638d = 1.0d;

    /* renamed from: e, reason: collision with root package name */
    private ThreadPoolExecutor f639e = new ThreadPoolExecutor(this.f636b, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, this.f635a);

    class a implements j0 {
        a() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            t tVar = t.this;
            tVar.a(new s(h0Var, tVar));
        }
    }

    class b implements j0 {
        b() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            t tVar = t.this;
            tVar.a(new s(h0Var, tVar));
        }
    }

    class c implements j0 {
        c() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            t tVar = t.this;
            tVar.a(new s(h0Var, tVar));
        }
    }

    t() {
    }

    private void b() {
        int corePoolSize = this.f639e.getCorePoolSize();
        int size = this.f635a.size();
        int i2 = this.f636b;
        if (size * this.f638d > (corePoolSize - i2) + 1 && corePoolSize < this.f637c) {
            this.f639e.setCorePoolSize(corePoolSize + 1);
        } else {
            if (size != 0 || corePoolSize <= i2) {
                return;
            }
            this.f639e.setCorePoolSize(i2);
        }
    }

    void a() {
        this.f639e.allowCoreThreadTimeOut(true);
        com.adcolony.sdk.a.a("WebServices.download", new a());
        com.adcolony.sdk.a.a("WebServices.get", new b());
        com.adcolony.sdk.a.a("WebServices.post", new c());
    }

    void c(int i2) {
        this.f639e.setKeepAliveTime(i2, TimeUnit.SECONDS);
    }

    void b(int i2) {
        this.f637c = i2;
        int corePoolSize = this.f639e.getCorePoolSize();
        int i3 = this.f637c;
        if (corePoolSize > i3) {
            this.f639e.setCorePoolSize(i3);
        }
    }

    void a(s sVar) {
        b();
        try {
            this.f639e.execute(sVar);
        } catch (RejectedExecutionException unused) {
            new e0.a().a("RejectedExecutionException: ThreadPoolExecutor unable to ").a("execute download for url " + sVar.f622l).a(e0.f366i);
            a(sVar, sVar.b(), null);
        }
    }

    void a(int i2) {
        this.f636b = i2;
        int corePoolSize = this.f639e.getCorePoolSize();
        int i3 = this.f636b;
        if (corePoolSize < i3) {
            this.f639e.setCorePoolSize(i3);
        }
    }

    void a(double d2) {
        this.f638d = d2;
    }

    @Override // com.adcolony.sdk.s.a
    public void a(s sVar, h0 h0Var, Map<String, List<String>> map) {
        f1 b2 = c0.b();
        c0.a(b2, "url", sVar.f622l);
        c0.b(b2, "success", sVar.f624n);
        c0.b(b2, "status", sVar.f626p);
        c0.a(b2, "body", sVar.f623m);
        c0.b(b2, "size", sVar.f625o);
        if (map != null) {
            f1 b3 = c0.b();
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String obj = entry.getValue().toString();
                String substring = obj.substring(1, obj.length() - 1);
                if (entry.getKey() != null) {
                    c0.a(b3, entry.getKey(), substring);
                }
            }
            c0.a(b2, "headers", b3);
        }
        h0Var.a(b2).c();
    }
}
