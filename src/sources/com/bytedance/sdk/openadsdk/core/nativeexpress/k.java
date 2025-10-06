package com.bytedance.sdk.openadsdk.core.nativeexpress;

import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.ironsource.sdk.constants.a;
import org.json.JSONObject;

/* compiled from: ExpressRenderEventMonitor.java */
/* loaded from: classes2.dex */
public class k implements com.bytedance.sdk.component.adexpress.b.i {

    /* renamed from: a, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.b.c.e f6631a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6632b;

    /* renamed from: c, reason: collision with root package name */
    private final q f6633c;

    /* renamed from: d, reason: collision with root package name */
    private final String f6634d;

    /* renamed from: e, reason: collision with root package name */
    private long f6635e;

    public k(com.bytedance.sdk.openadsdk.b.c.e eVar, String str, q qVar, String str2) {
        this.f6631a = eVar;
        this.f6632b = str;
        this.f6634d = str2;
        this.f6633c = qVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.b.i
    public void a() {
        this.f6631a.a();
        com.bytedance.sdk.component.utils.l.b("ExpressRenderEventMonitor", "start render ");
    }

    @Override // com.bytedance.sdk.component.adexpress.b.i
    public void a(boolean z) {
        this.f6631a.a(z ? 1 : 0);
        com.bytedance.sdk.component.utils.l.b("ExpressRenderEventMonitor", "webview start request");
    }

    @Override // com.bytedance.sdk.component.adexpress.b.i
    public void b() {
        com.bytedance.sdk.component.utils.l.b("ExpressRenderEventMonitor", "WebView start load");
    }

    @Override // com.bytedance.sdk.component.adexpress.b.i
    public void c() {
        com.bytedance.sdk.component.utils.l.b("ExpressRenderEventMonitor", "webview render success");
        this.f6631a.b();
    }

    @Override // com.bytedance.sdk.component.adexpress.b.i
    public void a(int i2) {
        this.f6631a.a(i2, null);
        i.a(i2, this.f6632b, this.f6634d, this.f6633c);
        com.bytedance.sdk.component.utils.l.b("ExpressRenderEventMonitor", "onWebViewFail() called with: errorCode = [" + i2 + a.i.f11176e);
    }

    @Override // com.bytedance.sdk.component.adexpress.b.i
    public void b(int i2) {
        com.bytedance.sdk.component.utils.l.b("ExpressRenderEventMonitor", "onDynamicStart() called with: renderType = [" + i2 + a.i.f11176e);
        this.f6635e = System.currentTimeMillis();
        if (i2 == 3) {
            this.f6631a.c("dynamic_render2_start");
        } else {
            this.f6631a.c("dynamic_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.b.i
    public void c(int i2) {
        com.bytedance.sdk.component.utils.l.b("ExpressRenderEventMonitor", "onDynamicParseStart() called with: renderType = [" + i2 + a.i.f11176e);
        if (i2 == 3) {
            this.f6631a.d("dynamic_sub_analysis2_start");
        } else {
            this.f6631a.d("dynamic_sub_analysis_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.b.i
    public void d(int i2) {
        com.bytedance.sdk.component.utils.l.b("ExpressRenderEventMonitor", "onDynamicParseEnd() called with: renderType = [" + i2 + a.i.f11176e);
        if (i2 == 3) {
            this.f6631a.d("dynamic_sub_analysis2_end");
        } else {
            this.f6631a.d("dynamic_sub_analysis_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.b.i
    public void e(int i2) {
        com.bytedance.sdk.component.utils.l.b("ExpressRenderEventMonitor", "onDynamicRealRenderStart() called with: renderType = [" + i2 + a.i.f11176e);
        if (i2 == 3) {
            this.f6631a.d("dynamic_sub_render2_start");
        } else {
            this.f6631a.d("dynamic_sub_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.b.i
    public void f(int i2) {
        com.bytedance.sdk.component.utils.l.b("ExpressRenderEventMonitor", "onDynamicRealRenderEnd() called with: renderType = [" + i2 + a.i.f11176e);
        if (i2 == 3) {
            this.f6631a.d("dynamic_sub_render2_end");
        } else {
            this.f6631a.d("dynamic_sub_render_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.b.i
    public void g(int i2) {
        final String str;
        com.bytedance.sdk.component.utils.l.b("ExpressRenderEventMonitor", "dynamic render success render type: " + i2 + "; ****cost time(ms): " + (System.currentTimeMillis() - this.f6635e) + "****");
        if (i2 == 3) {
            this.f6631a.e("dynamic_render2_success");
            str = "dynamic2_render";
        } else {
            this.f6631a.e("dynamic_render_success");
            str = "dynamic_backup_native_render";
        }
        this.f6631a.a(true);
        aa.b(new com.bytedance.sdk.component.g.h("dynamic_success") { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.k.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.b.c.b(k.this.f6633c, k.this.f6632b, str, (JSONObject) null);
            }
        }, 10);
    }

    @Override // com.bytedance.sdk.component.adexpress.b.i
    public void a(int i2, int i3, boolean z) {
        com.bytedance.sdk.component.utils.l.b("ExpressRenderEventMonitor", "onDynamicFail() called with: renderType = [" + i2 + "], errorCode = [" + i3 + "], hasNext = [" + z + a.i.f11176e);
        if (!z) {
            this.f6631a.a(true);
        }
        if (i2 == 3) {
            this.f6631a.b(i3, "dynamic_render2_error");
        } else {
            this.f6631a.b(i3, "dynamic_render_error");
        }
        i.a(i3, this.f6632b, this.f6634d, this.f6633c);
    }

    @Override // com.bytedance.sdk.component.adexpress.b.i
    public void d() {
        com.bytedance.sdk.component.utils.l.b("ExpressRenderEventMonitor", "native render start");
        this.f6631a.c();
    }

    @Override // com.bytedance.sdk.component.adexpress.b.i
    public void e() {
        com.bytedance.sdk.component.utils.l.b("ExpressRenderEventMonitor", "native success");
        this.f6631a.a(true);
        this.f6631a.m();
        aa.b(new com.bytedance.sdk.component.g.h("native_success") { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.k.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.b.c.b(k.this.f6633c, k.this.f6632b, "dynamic_backup_render", (JSONObject) null);
            }
        }, 10);
    }

    @Override // com.bytedance.sdk.component.adexpress.b.i
    public void f() {
        com.bytedance.sdk.component.utils.l.b("ExpressRenderEventMonitor", "no native render");
        this.f6631a.n();
    }

    @Override // com.bytedance.sdk.component.adexpress.b.i
    public void g() {
        com.bytedance.sdk.component.utils.l.b("ExpressRenderEventMonitor", "render fail");
        this.f6631a.o();
    }

    @Override // com.bytedance.sdk.component.adexpress.b.i
    public void h() {
        com.bytedance.sdk.component.utils.l.b("ExpressRenderEventMonitor", "render success");
        this.f6631a.b();
    }

    public void i() {
        this.f6631a.k();
        this.f6631a.l();
    }
}
