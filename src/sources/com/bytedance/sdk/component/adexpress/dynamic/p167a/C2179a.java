package com.bytedance.sdk.component.adexpress.dynamic.p167a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.InterfaceC2165c;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2248e;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2204f;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.dynamic.p170c.C2214f;
import com.bytedance.sdk.component.adexpress.dynamic.p170c.InterfaceC2215g;
import com.bytedance.sdk.component.adexpress.dynamic.p171d.InterfaceC2220a;
import com.bytedance.sdk.component.adexpress.dynamic.p171d.InterfaceC2221b;
import com.bytedance.sdk.component.adexpress.p160a.p162b.C2139a;
import com.bytedance.sdk.component.adexpress.p164b.C2161m;
import com.bytedance.sdk.component.adexpress.p164b.C2162n;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2155g;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2156h;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2159k;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.p211g.C2511f;
import com.bytedance.sdk.component.utils.C2524h;
import com.bytedance.sdk.component.utils.C2528l;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: DynamicRender.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.a.a */
/* loaded from: classes2.dex */
public class C2179a implements InterfaceC2152d<DynamicRootView>, InterfaceC2159k {

    /* renamed from: a */
    private DynamicRootView f7124a;

    /* renamed from: b */
    private InterfaceC2215g f7125b;

    /* renamed from: c */
    private Context f7126c;

    /* renamed from: d */
    private InterfaceC2155g f7127d;

    /* renamed from: e */
    private InterfaceC2156h f7128e;

    /* renamed from: f */
    private C2161m f7129f;

    /* renamed from: g */
    private ScheduledFuture<?> f7130g;

    /* renamed from: h */
    private AtomicBoolean f7131h = new AtomicBoolean(false);

    public C2179a(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, InterfaceC2215g interfaceC2215g, C2161m c2161m, InterfaceC2220a interfaceC2220a) {
        this.f7126c = context;
        DynamicRootView dynamicRootView = new DynamicRootView(context, themeStatusBroadcastReceiver, z, c2161m, interfaceC2220a);
        this.f7124a = dynamicRootView;
        this.f7125b = interfaceC2215g;
        this.f7129f = c2161m;
        dynamicRootView.setRenderListener(this);
        this.f7129f = c2161m;
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d
    /* renamed from: a */
    public void mo11421a(InterfaceC2155g interfaceC2155g) {
        this.f7127d = interfaceC2155g;
        int m11458f = this.f7129f.m11458f();
        if (m11458f < 0) {
            this.f7124a.m12084a(this.f7125b instanceof C2214f ? 127 : 117);
        } else {
            this.f7130g = C2511f.m13411f().schedule(new a(2), m11458f, TimeUnit.MILLISECONDS);
            C2524h.m13460b().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.a.a.1
                @Override // java.lang.Runnable
                public void run() {
                    C2179a.this.m11623f();
                }
            }, this.f7129f.m11461i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m11623f() {
        this.f7129f.m11457e().mo11434c(mo11409c());
        if (!C2139a.m11237a(this.f7129f.m11455c())) {
            this.f7124a.m12084a(this.f7125b instanceof C2214f ? 123 : 113);
        } else {
            this.f7125b.mo12025a(new InterfaceC2221b() { // from class: com.bytedance.sdk.component.adexpress.dynamic.a.a.2
                @Override // com.bytedance.sdk.component.adexpress.dynamic.p171d.InterfaceC2221b
                /* renamed from: a */
                public void mo11630a(final C2206h c2206h) {
                    C2179a.this.m11625h();
                    C2179a.this.f7129f.m11457e().mo11436d(C2179a.this.mo11409c());
                    C2179a.this.m11614a(c2206h);
                    C2179a.this.m11617b(c2206h);
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.a.a.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C2179a.this.m11620c(c2206h);
                        }
                    });
                    if (C2179a.this.f7124a == null || c2206h == null) {
                        return;
                    }
                    C2179a.this.f7124a.setBgColor(c2206h.m11938a());
                    C2179a.this.f7124a.setBgMaterialCenterCalcColor(c2206h.m11946b());
                }
            });
            this.f7125b.mo12024a(this.f7129f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11614a(C2206h c2206h) {
        List<C2206h> m11964k;
        if (c2206h == null || (m11964k = c2206h.m11964k()) == null || m11964k.size() <= 0) {
            return;
        }
        Collections.sort(m11964k, new Comparator<C2206h>() { // from class: com.bytedance.sdk.component.adexpress.dynamic.a.a.3
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(C2206h c2206h2, C2206h c2206h3) {
                C2204f m11700e = c2206h2.m11963j().m11700e();
                C2204f m11700e2 = c2206h3.m11963j().m11700e();
                if (m11700e == null || m11700e2 == null) {
                    return 0;
                }
                return m11700e.m11766ap() >= m11700e2.m11766ap() ? 1 : -1;
            }
        });
        for (C2206h c2206h2 : m11964k) {
            if (c2206h2 != null) {
                m11614a(c2206h2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m11617b(C2206h c2206h) {
        float f2;
        float f3;
        List<C2206h> m11964k;
        if (c2206h == null) {
            return;
        }
        List<C2206h> m11964k2 = c2206h.m11964k();
        if (m11964k2 == null || m11964k2.size() <= 0) {
            f2 = 0.0f;
        } else {
            f2 = 0.0f;
            for (C2206h c2206h2 : m11964k2) {
                if (c2206h2.m11959g() > c2206h.m11959g() - c2206h2.m11962i() || (m11964k = c2206h2.m11964k()) == null || m11964k.size() <= 0) {
                    f3 = 0.0f;
                } else {
                    f3 = 0.0f;
                    for (C2206h c2206h3 : m11964k) {
                        if (c2206h3.m11963j().m11694b().equals("logo-union")) {
                            f3 = c2206h3.m11963j().m11701f();
                            f2 = (((-f3) + c2206h.m11959g()) - c2206h2.m11959g()) + c2206h2.m11963j().m11700e().m11772av();
                        }
                    }
                }
                m11617b(c2206h2);
                if (f3 <= -15.0f) {
                    c2206h2.m11958f(c2206h2.m11962i() - f3);
                    c2206h2.m11954d(c2206h2.m11959g() + f3);
                    for (C2206h c2206h4 : c2206h2.m11964k()) {
                        c2206h4.m11954d(c2206h4.m11959g() - f3);
                    }
                }
            }
        }
        C2206h m11965l = c2206h.m11965l();
        if (m11965l == null) {
            return;
        }
        float m11957f = c2206h.m11957f() - m11965l.m11957f();
        float m11959g = c2206h.m11959g() - m11965l.m11959g();
        c2206h.m11951c(m11957f);
        c2206h.m11954d(m11959g);
        if (f2 > 0.0f) {
            c2206h.m11954d(c2206h.m11959g() - f2);
            c2206h.m11958f(c2206h.m11962i() + f2);
            for (C2206h c2206h5 : c2206h.m11964k()) {
                c2206h5.m11954d(c2206h5.m11959g() + f2);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DynamicRootView mo11422e() {
        return m11629d();
    }

    /* renamed from: b */
    public void mo11628b() {
        m11611a(mo11422e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m11611a(View view) {
        if (view == 0) {
            return;
        }
        if (view instanceof ViewGroup) {
            int i2 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i2 >= viewGroup.getChildCount()) {
                    break;
                }
                m11611a(viewGroup.getChildAt(i2));
                i2++;
            }
        }
        if (view instanceof InterfaceC2248e) {
            ((InterfaceC2248e) view).mo11635b();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d
    /* renamed from: c */
    public int mo11409c() {
        return this.f7125b instanceof C2214f ? 3 : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m11620c(C2206h c2206h) {
        if (c2206h == null) {
            this.f7124a.m12084a(this.f7125b instanceof C2214f ? 123 : 113);
            return;
        }
        this.f7129f.m11457e().mo11438e(mo11409c());
        try {
            this.f7124a.m12085a(c2206h, mo11409c());
        } catch (Exception unused) {
            this.f7124a.m12084a(this.f7125b instanceof C2214f ? 128 : 118);
        }
    }

    /* renamed from: d */
    public DynamicRootView m11629d() {
        return this.f7124a;
    }

    /* renamed from: a */
    public void m11627a(InterfaceC2156h interfaceC2156h) {
        this.f7128e = interfaceC2156h;
    }

    /* renamed from: g */
    private boolean m11624g() {
        DynamicRootView dynamicRootView = this.f7124a;
        return (dynamicRootView == null || dynamicRootView.getChildCount() == 0) ? false : true;
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2159k
    /* renamed from: a */
    public void mo11452a(C2162n c2162n) {
        if (this.f7131h.get()) {
            return;
        }
        this.f7131h.set(true);
        if (c2162n.m11529c() && m11624g()) {
            this.f7124a.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.f7127d.mo11419a(mo11422e(), c2162n);
            return;
        }
        this.f7127d.mo11418a(c2162n.m11540j());
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2159k
    /* renamed from: a */
    public void mo11451a(View view, int i2, InterfaceC2165c interfaceC2165c) {
        InterfaceC2156h interfaceC2156h = this.f7128e;
        if (interfaceC2156h != null) {
            interfaceC2156h.mo11426a(view, i2, interfaceC2165c);
        }
    }

    /* compiled from: DynamicRender.java */
    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.a.a$a */
    private class a implements Runnable {

        /* renamed from: b */
        private int f7138b;

        public a(int i2) {
            this.f7138b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f7138b == 2) {
                C2528l.m13477b("DynamicRender", "Dynamic parse time out");
                C2179a.this.f7124a.m12084a(C2179a.this.f7125b instanceof C2214f ? 127 : 117);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m11625h() {
        try {
            ScheduledFuture<?> scheduledFuture = this.f7130g;
            if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                this.f7130g.cancel(false);
                this.f7130g = null;
            }
            C2528l.m13477b("DynamicRender", "WebView Render cancel timeout timer");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
