package com.adcolony.sdk;

import com.adcolony.sdk.C0666e0;
import com.adcolony.sdk.RunnableC0696s;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.adcolony.sdk.t */
/* loaded from: classes.dex */
class C0698t implements RunnableC0696s.a {

    /* renamed from: a */
    private LinkedBlockingQueue<Runnable> f778a = new LinkedBlockingQueue<>();

    /* renamed from: b */
    private int f779b = 4;

    /* renamed from: c */
    private int f780c = 16;

    /* renamed from: d */
    private double f781d = 1.0d;

    /* renamed from: e */
    private ThreadPoolExecutor f782e = new ThreadPoolExecutor(this.f779b, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, this.f778a);

    /* renamed from: com.adcolony.sdk.t$a */
    class a implements InterfaceC0679j0 {
        a() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0698t c0698t = C0698t.this;
            c0698t.m892a(new RunnableC0696s(c0675h0, c0698t));
        }
    }

    /* renamed from: com.adcolony.sdk.t$b */
    class b implements InterfaceC0679j0 {
        b() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0698t c0698t = C0698t.this;
            c0698t.m892a(new RunnableC0696s(c0675h0, c0698t));
        }
    }

    /* renamed from: com.adcolony.sdk.t$c */
    class c implements InterfaceC0679j0 {
        c() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            C0698t c0698t = C0698t.this;
            c0698t.m892a(new RunnableC0696s(c0675h0, c0698t));
        }
    }

    C0698t() {
    }

    /* renamed from: b */
    private void m888b() {
        int corePoolSize = this.f782e.getCorePoolSize();
        int size = this.f778a.size();
        int i2 = this.f779b;
        if (size * this.f781d > (corePoolSize - i2) + 1 && corePoolSize < this.f780c) {
            this.f782e.setCorePoolSize(corePoolSize + 1);
        } else {
            if (size != 0 || corePoolSize <= i2) {
                return;
            }
            this.f782e.setCorePoolSize(i2);
        }
    }

    /* renamed from: a */
    void m889a() {
        this.f782e.allowCoreThreadTimeOut(true);
        C0653a.m158a("WebServices.download", new a());
        C0653a.m158a("WebServices.get", new b());
        C0653a.m158a("WebServices.post", new c());
    }

    /* renamed from: c */
    void m894c(int i2) {
        this.f782e.setKeepAliveTime(i2, TimeUnit.SECONDS);
    }

    /* renamed from: b */
    void m893b(int i2) {
        this.f780c = i2;
        int corePoolSize = this.f782e.getCorePoolSize();
        int i3 = this.f780c;
        if (corePoolSize > i3) {
            this.f782e.setCorePoolSize(i3);
        }
    }

    /* renamed from: a */
    void m892a(RunnableC0696s runnableC0696s) {
        m888b();
        try {
            this.f782e.execute(runnableC0696s);
        } catch (RejectedExecutionException unused) {
            new C0666e0.a().m427a("RejectedExecutionException: ThreadPoolExecutor unable to ").m427a("execute download for url " + runnableC0696s.f765l).m428a(C0666e0.f464i);
            mo679a(runnableC0696s, runnableC0696s.m875b(), null);
        }
    }

    /* renamed from: a */
    void m891a(int i2) {
        this.f779b = i2;
        int corePoolSize = this.f782e.getCorePoolSize();
        int i3 = this.f779b;
        if (corePoolSize < i3) {
            this.f782e.setCorePoolSize(i3);
        }
    }

    /* renamed from: a */
    void m890a(double d2) {
        this.f781d = d2;
    }

    @Override // com.adcolony.sdk.RunnableC0696s.a
    /* renamed from: a */
    public void mo679a(RunnableC0696s runnableC0696s, C0675h0 c0675h0, Map<String, List<String>> map) {
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m320a(m323b, "url", runnableC0696s.f765l);
        C0660c0.m329b(m323b, "success", runnableC0696s.f767n);
        C0660c0.m327b(m323b, "status", runnableC0696s.f769p);
        C0660c0.m320a(m323b, "body", runnableC0696s.f766m);
        C0660c0.m327b(m323b, "size", runnableC0696s.f768o);
        if (map != null) {
            C0670f1 m323b2 = C0660c0.m323b();
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String obj = entry.getValue().toString();
                String substring = obj.substring(1, obj.length() - 1);
                if (entry.getKey() != null) {
                    C0660c0.m320a(m323b2, entry.getKey(), substring);
                }
            }
            C0660c0.m319a(m323b, "headers", m323b2);
        }
        c0675h0.m538a(m323b).m541c();
    }
}
