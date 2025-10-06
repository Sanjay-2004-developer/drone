package com.bytedance.sdk.component.adexpress.p164b;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j;
import com.bytedance.sdk.component.adexpress.p166d.AbstractC2173a;
import com.bytedance.sdk.component.p211g.C2511f;
import com.bytedance.sdk.component.utils.C2528l;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: WebViewRenderInterceptor.java */
/* renamed from: com.bytedance.sdk.component.adexpress.b.p */
/* loaded from: classes2.dex */
public class C2164p implements InterfaceC2158j {

    /* renamed from: a */
    private Context f7055a;

    /* renamed from: b */
    private AbstractC2173a f7056b;

    /* renamed from: c */
    private InterfaceC2156h f7057c;

    /* renamed from: d */
    private C2161m f7058d;

    /* renamed from: e */
    private ScheduledFuture<?> f7059e;

    /* renamed from: f */
    private AtomicBoolean f7060f = new AtomicBoolean(false);

    public C2164p(Context context, C2161m c2161m, AbstractC2173a abstractC2173a, InterfaceC2156h interfaceC2156h) {
        this.f7055a = context;
        this.f7058d = c2161m;
        this.f7057c = interfaceC2156h;
        this.f7056b = abstractC2173a;
        abstractC2173a.m11578a(this.f7057c);
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j
    /* renamed from: a */
    public boolean mo11414a(final InterfaceC2158j.a aVar) {
        int m11458f = this.f7058d.m11458f();
        if (m11458f < 0) {
            m11547a(aVar, 107);
        } else {
            this.f7059e = C2511f.m13411f().schedule(new a(1, aVar), m11458f, TimeUnit.MILLISECONDS);
            this.f7056b.mo11421a(new InterfaceC2155g() { // from class: com.bytedance.sdk.component.adexpress.b.p.1
                @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2155g
                /* renamed from: a */
                public void mo11419a(View view, C2162n c2162n) {
                    InterfaceC2163o mo11448b;
                    C2164p.this.m11551e();
                    if (aVar.mo11450c() || (mo11448b = aVar.mo11448b()) == null) {
                        return;
                    }
                    mo11448b.mo11545a(C2164p.this.f7056b, c2162n);
                    aVar.mo11447a(true);
                }

                @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2155g
                /* renamed from: a */
                public void mo11418a(int i2) {
                    C2164p.this.m11547a(aVar, i2);
                }
            });
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j
    /* renamed from: a */
    public void mo11413a() {
        this.f7056b.mo11583d();
        m11551e();
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j
    /* renamed from: b */
    public void mo11415b() {
        this.f7056b.m11586h();
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j
    /* renamed from: c */
    public void mo11416c() {
        this.f7056b.m11587i();
    }

    /* renamed from: d */
    public AbstractC2173a m11552d() {
        return this.f7056b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m11551e() {
        try {
            ScheduledFuture<?> scheduledFuture = this.f7059e;
            if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                this.f7059e.cancel(false);
                this.f7059e = null;
            }
            C2528l.m13477b("RenderInterceptor", "WebView Render cancel timeout timer");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* compiled from: WebViewRenderInterceptor.java */
    /* renamed from: com.bytedance.sdk.component.adexpress.b.p$a */
    private class a implements Runnable {

        /* renamed from: a */
        InterfaceC2158j.a f7063a;

        /* renamed from: c */
        private int f7065c;

        public a(int i2, InterfaceC2158j.a aVar) {
            this.f7065c = i2;
            this.f7063a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f7065c == 1) {
                C2528l.m13477b("RenderInterceptor", "WebView Render timeout");
                C2164p.this.f7056b.m11581a(true);
                C2164p.this.m11547a(this.f7063a, 107);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11547a(InterfaceC2158j.a aVar, int i2) {
        if (aVar.mo11450c() || this.f7060f.get()) {
            return;
        }
        m11551e();
        this.f7058d.m11457e().mo11428a(i2);
        if (aVar.mo11449b(this)) {
            aVar.mo11445a(this);
        } else {
            InterfaceC2163o mo11448b = aVar.mo11448b();
            if (mo11448b == null) {
                return;
            } else {
                mo11448b.mo11546a_(i2);
            }
        }
        this.f7060f.getAndSet(true);
    }
}
