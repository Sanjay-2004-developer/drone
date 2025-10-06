package com.bytedance.sdk.component.adexpress.p164b;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2219d;
import com.bytedance.sdk.component.adexpress.dynamic.p167a.C2179a;
import com.bytedance.sdk.component.adexpress.dynamic.p170c.C2214f;
import com.bytedance.sdk.component.adexpress.dynamic.p170c.InterfaceC2215g;
import com.bytedance.sdk.component.adexpress.dynamic.p171d.InterfaceC2220a;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;

/* compiled from: DynamicRenderInterceptor.java */
/* renamed from: com.bytedance.sdk.component.adexpress.b.b */
/* loaded from: classes2.dex */
public class C2150b implements InterfaceC2158j {

    /* renamed from: a */
    private Context f6972a;

    /* renamed from: b */
    private C2179a f6973b;

    /* renamed from: c */
    private ThemeStatusBroadcastReceiver f6974c;

    /* renamed from: d */
    private InterfaceC2156h f6975d;

    /* renamed from: e */
    private C2161m f6976e;

    /* renamed from: f */
    private int f6977f;

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j
    /* renamed from: b */
    public void mo11415b() {
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j
    /* renamed from: c */
    public void mo11416c() {
    }

    public C2150b(Context context, C2161m c2161m, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, InterfaceC2215g interfaceC2215g, InterfaceC2156h interfaceC2156h, InterfaceC2220a interfaceC2220a, C2179a c2179a) {
        this.f6972a = context;
        this.f6976e = c2161m;
        this.f6974c = themeStatusBroadcastReceiver;
        this.f6975d = interfaceC2156h;
        if (c2179a != null) {
            this.f6973b = c2179a;
        } else {
            this.f6973b = new C2179a(context, themeStatusBroadcastReceiver, z, interfaceC2215g, c2161m, interfaceC2220a);
        }
        this.f6973b.m11627a(this.f6975d);
        if (interfaceC2215g instanceof C2214f) {
            this.f6977f = 3;
        } else {
            this.f6977f = 2;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j
    /* renamed from: a */
    public boolean mo11414a(final InterfaceC2158j.a aVar) {
        this.f6976e.m11457e().mo11432b(this.f6977f);
        this.f6973b.mo11421a(new InterfaceC2155g() { // from class: com.bytedance.sdk.component.adexpress.b.b.1
            @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2155g
            /* renamed from: a */
            public void mo11419a(View view, C2162n c2162n) {
                if (aVar.mo11450c()) {
                    return;
                }
                C2150b.this.f6976e.m11457e().mo11440f(C2150b.this.f6977f);
                C2150b.this.f6976e.m11457e().mo11442g(C2150b.this.f6977f);
                C2150b.this.f6976e.m11457e().mo11443h();
                InterfaceC2163o mo11448b = aVar.mo11448b();
                if (mo11448b == null) {
                    return;
                }
                mo11448b.mo11545a(C2150b.this.f6973b, c2162n);
                aVar.mo11447a(true);
            }

            @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2155g
            /* renamed from: a */
            public void mo11418a(int i2) {
                C2150b.this.f6976e.m11457e().mo11429a(C2150b.this.f6977f, i2, aVar.mo11449b(C2150b.this));
                if (aVar.mo11449b(C2150b.this)) {
                    aVar.mo11445a(C2150b.this);
                    return;
                }
                InterfaceC2163o mo11448b = aVar.mo11448b();
                if (mo11448b == null) {
                    return;
                }
                mo11448b.mo11546a_(i2);
            }
        });
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j
    /* renamed from: a */
    public void mo11413a() {
        C2179a c2179a = this.f6973b;
        if (c2179a != null) {
            c2179a.mo11628b();
        }
    }

    /* renamed from: d */
    public InterfaceC2219d m11417d() {
        C2179a c2179a = this.f6973b;
        if (c2179a != null) {
            return c2179a.m11629d();
        }
        return null;
    }
}
