package com.bytedance.sdk.component.adexpress.p164b;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j;

/* compiled from: NativeRenderInterceptor.java */
/* renamed from: com.bytedance.sdk.component.adexpress.b.f */
/* loaded from: classes2.dex */
public class C2154f implements InterfaceC2158j {

    /* renamed from: a */
    private Context f6980a;

    /* renamed from: b */
    private AbstractC2149a f6981b;

    /* renamed from: c */
    private C2161m f6982c;

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j
    /* renamed from: a */
    public void mo11413a() {
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j
    /* renamed from: b */
    public void mo11415b() {
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j
    /* renamed from: c */
    public void mo11416c() {
    }

    public C2154f(Context context, C2161m c2161m, AbstractC2149a abstractC2149a) {
        this.f6980a = context;
        this.f6981b = abstractC2149a;
        this.f6982c = c2161m;
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2158j
    /* renamed from: a */
    public boolean mo11414a(final InterfaceC2158j.a aVar) {
        this.f6982c.m11457e().mo11435d();
        this.f6981b.mo11421a(new InterfaceC2155g() { // from class: com.bytedance.sdk.component.adexpress.b.f.1
            @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2155g
            /* renamed from: a */
            public void mo11419a(View view, C2162n c2162n) {
                if (aVar.mo11450c()) {
                    return;
                }
                InterfaceC2163o mo11448b = aVar.mo11448b();
                if (mo11448b != null) {
                    mo11448b.mo11545a(C2154f.this.f6981b, c2162n);
                }
                aVar.mo11447a(true);
            }

            @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2155g
            /* renamed from: a */
            public void mo11418a(int i2) {
                InterfaceC2163o mo11448b = aVar.mo11448b();
                if (mo11448b != null) {
                    mo11448b.mo11546a_(i2);
                }
            }
        });
        return true;
    }

    /* renamed from: a */
    public void m11425a(InterfaceC2151c interfaceC2151c) {
        this.f6981b.mo11408a(interfaceC2151c);
    }
}
