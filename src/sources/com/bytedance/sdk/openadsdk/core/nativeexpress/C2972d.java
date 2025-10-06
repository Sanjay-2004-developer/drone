package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.dynamic.p167a.C2179a;
import com.bytedance.sdk.component.adexpress.dynamic.p170c.InterfaceC2215g;
import com.bytedance.sdk.component.adexpress.dynamic.p171d.InterfaceC2220a;
import com.bytedance.sdk.component.adexpress.p164b.C2161m;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2155g;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.utils.C3162aa;

/* compiled from: DynamicViewRender.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.d */
/* loaded from: classes2.dex */
public class C2972d extends C2179a {

    /* renamed from: a */
    private final C2161m f11709a;

    /* renamed from: b */
    private InterfaceC2155g f11710b;

    /* renamed from: c */
    private final AbstractRunnableC2513h f11711c;

    /* renamed from: d */
    private final Runnable f11712d;

    public C2972d(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, InterfaceC2215g interfaceC2215g, C2161m c2161m, InterfaceC2220a interfaceC2220a) {
        super(context, themeStatusBroadcastReceiver, z, interfaceC2215g, c2161m, interfaceC2220a);
        this.f11711c = new AbstractRunnableC2513h("dynamic_render_template") { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.d.1
            @Override // java.lang.Runnable
            public void run() {
                C2972d.this.f11709a.m11455c();
                C2926l.m15961c().post(C2972d.this.f11712d);
            }
        };
        this.f11712d = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.d.2
            @Override // java.lang.Runnable
            public void run() {
                if (C2972d.this.f11710b != null) {
                    C2972d c2972d = C2972d.this;
                    C2972d.super.mo11421a(c2972d.f11710b);
                }
            }
        };
        this.f11709a = c2161m;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p167a.C2179a, com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d
    /* renamed from: a */
    public void mo11421a(InterfaceC2155g interfaceC2155g) {
        this.f11710b = interfaceC2155g;
        C3162aa.m18255b(this.f11711c);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p167a.C2179a
    /* renamed from: b */
    public void mo11628b() {
        super.mo11628b();
        C2926l.m15961c().removeCallbacks(this.f11712d);
    }
}
