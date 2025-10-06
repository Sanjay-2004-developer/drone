package com.bytedance.sdk.component.adexpress.b;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.b.j;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;

/* compiled from: DynamicRenderInterceptor.java */
/* loaded from: classes2.dex */
public class b implements j {

    /* renamed from: a, reason: collision with root package name */
    private Context f2438a;

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.dynamic.a.a f2439b;

    /* renamed from: c, reason: collision with root package name */
    private ThemeStatusBroadcastReceiver f2440c;

    /* renamed from: d, reason: collision with root package name */
    private h f2441d;

    /* renamed from: e, reason: collision with root package name */
    private m f2442e;

    /* renamed from: f, reason: collision with root package name */
    private int f2443f;

    @Override // com.bytedance.sdk.component.adexpress.b.j
    public void b() {
    }

    @Override // com.bytedance.sdk.component.adexpress.b.j
    public void c() {
    }

    public b(Context context, m mVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.bytedance.sdk.component.adexpress.dynamic.c.g gVar, h hVar, com.bytedance.sdk.component.adexpress.dynamic.d.a aVar, com.bytedance.sdk.component.adexpress.dynamic.a.a aVar2) {
        this.f2438a = context;
        this.f2442e = mVar;
        this.f2440c = themeStatusBroadcastReceiver;
        this.f2441d = hVar;
        if (aVar2 != null) {
            this.f2439b = aVar2;
        } else {
            this.f2439b = new com.bytedance.sdk.component.adexpress.dynamic.a.a(context, themeStatusBroadcastReceiver, z, gVar, mVar, aVar);
        }
        this.f2439b.a(this.f2441d);
        if (gVar instanceof com.bytedance.sdk.component.adexpress.dynamic.c.f) {
            this.f2443f = 3;
        } else {
            this.f2443f = 2;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.b.j
    public boolean a(final j.a aVar) {
        this.f2442e.e().b(this.f2443f);
        this.f2439b.a(new g() { // from class: com.bytedance.sdk.component.adexpress.b.b.1
            @Override // com.bytedance.sdk.component.adexpress.b.g
            public void a(View view, n nVar) {
                if (aVar.c()) {
                    return;
                }
                b.this.f2442e.e().f(b.this.f2443f);
                b.this.f2442e.e().g(b.this.f2443f);
                b.this.f2442e.e().h();
                o b2 = aVar.b();
                if (b2 == null) {
                    return;
                }
                b2.a(b.this.f2439b, nVar);
                aVar.a(true);
            }

            @Override // com.bytedance.sdk.component.adexpress.b.g
            public void a(int i2) {
                b.this.f2442e.e().a(b.this.f2443f, i2, aVar.b(b.this));
                if (aVar.b(b.this)) {
                    aVar.a(b.this);
                    return;
                }
                o b2 = aVar.b();
                if (b2 == null) {
                    return;
                }
                b2.a_(i2);
            }
        });
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.b.j
    public void a() {
        com.bytedance.sdk.component.adexpress.dynamic.a.a aVar = this.f2439b;
        if (aVar != null) {
            aVar.b();
        }
    }

    public com.bytedance.sdk.component.adexpress.dynamic.d d() {
        com.bytedance.sdk.component.adexpress.dynamic.a.a aVar = this.f2439b;
        if (aVar != null) {
            return aVar.d();
        }
        return null;
    }
}
