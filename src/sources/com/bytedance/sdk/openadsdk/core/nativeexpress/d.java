package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.aa;

/* compiled from: DynamicViewRender.java */
/* loaded from: classes2.dex */
public class d extends com.bytedance.sdk.component.adexpress.dynamic.a.a {

    /* renamed from: a, reason: collision with root package name */
    private final com.bytedance.sdk.component.adexpress.b.m f6603a;

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.b.g f6604b;

    /* renamed from: c, reason: collision with root package name */
    private final com.bytedance.sdk.component.g.h f6605c;

    /* renamed from: d, reason: collision with root package name */
    private final Runnable f6606d;

    public d(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.bytedance.sdk.component.adexpress.dynamic.c.g gVar, com.bytedance.sdk.component.adexpress.b.m mVar, com.bytedance.sdk.component.adexpress.dynamic.d.a aVar) {
        super(context, themeStatusBroadcastReceiver, z, gVar, mVar, aVar);
        this.f6605c = new com.bytedance.sdk.component.g.h("dynamic_render_template") { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.d.1
            @Override // java.lang.Runnable
            public void run() {
                d.this.f6603a.c();
                com.bytedance.sdk.openadsdk.core.l.c().post(d.this.f6606d);
            }
        };
        this.f6606d = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.d.2
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f6604b != null) {
                    d dVar = d.this;
                    d.super.a(dVar.f6604b);
                }
            }
        };
        this.f6603a = mVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.a.a, com.bytedance.sdk.component.adexpress.b.d
    public void a(com.bytedance.sdk.component.adexpress.b.g gVar) {
        this.f6604b = gVar;
        aa.b(this.f6605c);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.a.a
    public void b() {
        super.b();
        com.bytedance.sdk.openadsdk.core.l.c().removeCallbacks(this.f6606d);
    }
}
