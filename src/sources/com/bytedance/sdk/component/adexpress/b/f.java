package com.bytedance.sdk.component.adexpress.b;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.b.j;

/* compiled from: NativeRenderInterceptor.java */
/* loaded from: classes2.dex */
public class f implements j {

    /* renamed from: a, reason: collision with root package name */
    private Context f2446a;

    /* renamed from: b, reason: collision with root package name */
    private a f2447b;

    /* renamed from: c, reason: collision with root package name */
    private m f2448c;

    @Override // com.bytedance.sdk.component.adexpress.b.j
    public void a() {
    }

    @Override // com.bytedance.sdk.component.adexpress.b.j
    public void b() {
    }

    @Override // com.bytedance.sdk.component.adexpress.b.j
    public void c() {
    }

    public f(Context context, m mVar, a aVar) {
        this.f2446a = context;
        this.f2447b = aVar;
        this.f2448c = mVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.b.j
    public boolean a(final j.a aVar) {
        this.f2448c.e().d();
        this.f2447b.a(new g() { // from class: com.bytedance.sdk.component.adexpress.b.f.1
            @Override // com.bytedance.sdk.component.adexpress.b.g
            public void a(View view, n nVar) {
                if (aVar.c()) {
                    return;
                }
                o b2 = aVar.b();
                if (b2 != null) {
                    b2.a(f.this.f2447b, nVar);
                }
                aVar.a(true);
            }

            @Override // com.bytedance.sdk.component.adexpress.b.g
            public void a(int i2) {
                o b2 = aVar.b();
                if (b2 != null) {
                    b2.a_(i2);
                }
            }
        });
        return true;
    }

    public void a(c cVar) {
        this.f2447b.a(cVar);
    }
}
