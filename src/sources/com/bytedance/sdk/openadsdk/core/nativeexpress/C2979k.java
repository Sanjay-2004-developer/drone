package com.bytedance.sdk.openadsdk.core.nativeexpress;

import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2157i;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p221b.p224c.InterfaceC2708e;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.ironsource.sdk.constants.C7198a;
import org.json.JSONObject;

/* compiled from: ExpressRenderEventMonitor.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.k */
/* loaded from: classes2.dex */
public class C2979k implements InterfaceC2157i {

    /* renamed from: a */
    private final InterfaceC2708e f11737a;

    /* renamed from: b */
    private final String f11738b;

    /* renamed from: c */
    private final AbstractC2944q f11739c;

    /* renamed from: d */
    private final String f11740d;

    /* renamed from: e */
    private long f11741e;

    public C2979k(InterfaceC2708e interfaceC2708e, String str, AbstractC2944q abstractC2944q, String str2) {
        this.f11737a = interfaceC2708e;
        this.f11738b = str;
        this.f11740d = str2;
        this.f11739c = abstractC2944q;
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2157i
    /* renamed from: a */
    public void mo11427a() {
        this.f11737a.mo14264a();
        C2528l.m13477b("ExpressRenderEventMonitor", "start render ");
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2157i
    /* renamed from: a */
    public void mo11430a(boolean z) {
        this.f11737a.mo14271a(z ? 1 : 0);
        C2528l.m13477b("ExpressRenderEventMonitor", "webview start request");
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2157i
    /* renamed from: b */
    public void mo11431b() {
        C2528l.m13477b("ExpressRenderEventMonitor", "WebView start load");
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2157i
    /* renamed from: c */
    public void mo11433c() {
        C2528l.m13477b("ExpressRenderEventMonitor", "webview render success");
        this.f11737a.mo14266b();
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2157i
    /* renamed from: a */
    public void mo11428a(int i2) {
        this.f11737a.mo14265a(i2, null);
        C2977i.m16686a(i2, this.f11738b, this.f11740d, this.f11739c);
        C2528l.m13477b("ExpressRenderEventMonitor", "onWebViewFail() called with: errorCode = [" + i2 + C7198a.i.f17669e);
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2157i
    /* renamed from: b */
    public void mo11432b(int i2) {
        C2528l.m13477b("ExpressRenderEventMonitor", "onDynamicStart() called with: renderType = [" + i2 + C7198a.i.f17669e);
        this.f11741e = System.currentTimeMillis();
        if (i2 == 3) {
            this.f11737a.mo14247c("dynamic_render2_start");
        } else {
            this.f11737a.mo14247c("dynamic_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2157i
    /* renamed from: c */
    public void mo11434c(int i2) {
        C2528l.m13477b("ExpressRenderEventMonitor", "onDynamicParseStart() called with: renderType = [" + i2 + C7198a.i.f17669e);
        if (i2 == 3) {
            this.f11737a.mo14248d("dynamic_sub_analysis2_start");
        } else {
            this.f11737a.mo14248d("dynamic_sub_analysis_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2157i
    /* renamed from: d */
    public void mo11436d(int i2) {
        C2528l.m13477b("ExpressRenderEventMonitor", "onDynamicParseEnd() called with: renderType = [" + i2 + C7198a.i.f17669e);
        if (i2 == 3) {
            this.f11737a.mo14248d("dynamic_sub_analysis2_end");
        } else {
            this.f11737a.mo14248d("dynamic_sub_analysis_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2157i
    /* renamed from: e */
    public void mo11438e(int i2) {
        C2528l.m13477b("ExpressRenderEventMonitor", "onDynamicRealRenderStart() called with: renderType = [" + i2 + C7198a.i.f17669e);
        if (i2 == 3) {
            this.f11737a.mo14248d("dynamic_sub_render2_start");
        } else {
            this.f11737a.mo14248d("dynamic_sub_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2157i
    /* renamed from: f */
    public void mo11440f(int i2) {
        C2528l.m13477b("ExpressRenderEventMonitor", "onDynamicRealRenderEnd() called with: renderType = [" + i2 + C7198a.i.f17669e);
        if (i2 == 3) {
            this.f11737a.mo14248d("dynamic_sub_render2_end");
        } else {
            this.f11737a.mo14248d("dynamic_sub_render_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2157i
    /* renamed from: g */
    public void mo11442g(int i2) {
        final String str;
        C2528l.m13477b("ExpressRenderEventMonitor", "dynamic render success render type: " + i2 + "; ****cost time(ms): " + (System.currentTimeMillis() - this.f11741e) + "****");
        if (i2 == 3) {
            this.f11737a.mo14249e("dynamic_render2_success");
            str = "dynamic2_render";
        } else {
            this.f11737a.mo14249e("dynamic_render_success");
            str = "dynamic_backup_native_render";
        }
        this.f11737a.mo14268a(true);
        C3162aa.m18256b(new AbstractRunnableC2513h("dynamic_success") { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.k.1
            @Override // java.lang.Runnable
            public void run() {
                C2703c.m14240b(C2979k.this.f11739c, C2979k.this.f11738b, str, (JSONObject) null);
            }
        }, 10);
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2157i
    /* renamed from: a */
    public void mo11429a(int i2, int i3, boolean z) {
        C2528l.m13477b("ExpressRenderEventMonitor", "onDynamicFail() called with: renderType = [" + i2 + "], errorCode = [" + i3 + "], hasNext = [" + z + C7198a.i.f17669e);
        if (!z) {
            this.f11737a.mo14268a(true);
        }
        if (i2 == 3) {
            this.f11737a.mo14246b(i3, "dynamic_render2_error");
        } else {
            this.f11737a.mo14246b(i3, "dynamic_render_error");
        }
        C2977i.m16686a(i3, this.f11738b, this.f11740d, this.f11739c);
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2157i
    /* renamed from: d */
    public void mo11435d() {
        C2528l.m13477b("ExpressRenderEventMonitor", "native render start");
        this.f11737a.mo14256c();
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2157i
    /* renamed from: e */
    public void mo11437e() {
        C2528l.m13477b("ExpressRenderEventMonitor", "native success");
        this.f11737a.mo14268a(true);
        this.f11737a.mo14257m();
        C3162aa.m18256b(new AbstractRunnableC2513h("native_success") { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.k.2
            @Override // java.lang.Runnable
            public void run() {
                C2703c.m14240b(C2979k.this.f11739c, C2979k.this.f11738b, "dynamic_backup_render", (JSONObject) null);
            }
        }, 10);
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2157i
    /* renamed from: f */
    public void mo11439f() {
        C2528l.m13477b("ExpressRenderEventMonitor", "no native render");
        this.f11737a.mo14258n();
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2157i
    /* renamed from: g */
    public void mo11441g() {
        C2528l.m13477b("ExpressRenderEventMonitor", "render fail");
        this.f11737a.mo14267o();
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2157i
    /* renamed from: h */
    public void mo11443h() {
        C2528l.m13477b("ExpressRenderEventMonitor", "render success");
        this.f11737a.mo14266b();
    }

    /* renamed from: i */
    public void m16692i() {
        this.f11737a.mo14269k();
        this.f11737a.mo14270l();
    }
}
