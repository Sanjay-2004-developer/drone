package com.bytedance.sdk.component.adexpress.b;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.b.j;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: WebViewRenderInterceptor.java */
/* loaded from: classes2.dex */
public class p implements j {

    /* renamed from: a, reason: collision with root package name */
    private Context f2509a;

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.d.a f2510b;

    /* renamed from: c, reason: collision with root package name */
    private h f2511c;

    /* renamed from: d, reason: collision with root package name */
    private m f2512d;

    /* renamed from: e, reason: collision with root package name */
    private ScheduledFuture<?> f2513e;

    /* renamed from: f, reason: collision with root package name */
    private AtomicBoolean f2514f = new AtomicBoolean(false);

    public p(Context context, m mVar, com.bytedance.sdk.component.adexpress.d.a aVar, h hVar) {
        this.f2509a = context;
        this.f2512d = mVar;
        this.f2511c = hVar;
        this.f2510b = aVar;
        aVar.a(this.f2511c);
    }

    @Override // com.bytedance.sdk.component.adexpress.b.j
    public boolean a(final j.a aVar) {
        int f2 = this.f2512d.f();
        if (f2 < 0) {
            a(aVar, 107);
        } else {
            this.f2513e = com.bytedance.sdk.component.g.f.f().schedule(new a(1, aVar), f2, TimeUnit.MILLISECONDS);
            this.f2510b.a(new g() { // from class: com.bytedance.sdk.component.adexpress.b.p.1
                @Override // com.bytedance.sdk.component.adexpress.b.g
                public void a(View view, n nVar) {
                    o b2;
                    p.this.e();
                    if (aVar.c() || (b2 = aVar.b()) == null) {
                        return;
                    }
                    b2.a(p.this.f2510b, nVar);
                    aVar.a(true);
                }

                @Override // com.bytedance.sdk.component.adexpress.b.g
                public void a(int i2) {
                    p.this.a(aVar, i2);
                }
            });
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.b.j
    public void a() {
        this.f2510b.d();
        e();
    }

    @Override // com.bytedance.sdk.component.adexpress.b.j
    public void b() {
        this.f2510b.h();
    }

    @Override // com.bytedance.sdk.component.adexpress.b.j
    public void c() {
        this.f2510b.i();
    }

    public com.bytedance.sdk.component.adexpress.d.a d() {
        return this.f2510b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        try {
            ScheduledFuture<?> scheduledFuture = this.f2513e;
            if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                this.f2513e.cancel(false);
                this.f2513e = null;
            }
            com.bytedance.sdk.component.utils.l.b("RenderInterceptor", "WebView Render cancel timeout timer");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* compiled from: WebViewRenderInterceptor.java */
    private class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        j.a f2517a;

        /* renamed from: c, reason: collision with root package name */
        private int f2519c;

        public a(int i2, j.a aVar) {
            this.f2519c = i2;
            this.f2517a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f2519c == 1) {
                com.bytedance.sdk.component.utils.l.b("RenderInterceptor", "WebView Render timeout");
                p.this.f2510b.a(true);
                p.this.a(this.f2517a, 107);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(j.a aVar, int i2) {
        if (aVar.c() || this.f2514f.get()) {
            return;
        }
        e();
        this.f2512d.e().a(i2);
        if (aVar.b(this)) {
            aVar.a(this);
        } else {
            o b2 = aVar.b();
            if (b2 == null) {
                return;
            } else {
                b2.a_(i2);
            }
        }
        this.f2514f.getAndSet(true);
    }
}
