package com.bytedance.sdk.component.adexpress.d;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.b.g;
import com.bytedance.sdk.component.adexpress.b.h;
import com.bytedance.sdk.component.adexpress.b.k;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.b.n;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.widget.SSWebView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: BaseWebViewRender.java */
/* loaded from: classes2.dex */
public abstract class a implements com.bytedance.sdk.component.adexpress.a, com.bytedance.sdk.component.adexpress.b.d<SSWebView>, k, com.bytedance.sdk.component.adexpress.theme.a {

    /* renamed from: a, reason: collision with root package name */
    protected boolean f2527a;

    /* renamed from: b, reason: collision with root package name */
    protected SSWebView f2528b;

    /* renamed from: d, reason: collision with root package name */
    protected com.bytedance.sdk.component.adexpress.a.c.b f2530d;

    /* renamed from: f, reason: collision with root package name */
    private Context f2532f;

    /* renamed from: g, reason: collision with root package name */
    private String f2533g;

    /* renamed from: h, reason: collision with root package name */
    private JSONObject f2534h;

    /* renamed from: i, reason: collision with root package name */
    private String f2535i;

    /* renamed from: j, reason: collision with root package name */
    private volatile g f2536j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f2537k;

    /* renamed from: l, reason: collision with root package name */
    private h f2538l;

    /* renamed from: m, reason: collision with root package name */
    private m f2539m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f2540n;

    /* renamed from: o, reason: collision with root package name */
    private int f2541o;

    /* renamed from: c, reason: collision with root package name */
    protected int f2529c = 8;

    /* renamed from: e, reason: collision with root package name */
    protected AtomicBoolean f2531e = new AtomicBoolean(false);

    public abstract void a(int i2);

    @Override // com.bytedance.sdk.component.adexpress.b.d
    public int c() {
        return 0;
    }

    public abstract void g();

    public void h() {
    }

    public void i() {
    }

    protected void k() {
    }

    protected void l() {
    }

    public a(Context context, m mVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver) {
        this.f2537k = false;
        this.f2532f = context;
        this.f2539m = mVar;
        this.f2533g = mVar.d();
        themeStatusBroadcastReceiver.a(this);
        if (com.bytedance.sdk.component.adexpress.d.b()) {
            n();
            return;
        }
        SSWebView a2 = e.a().a(this.f2532f, this.f2533g);
        this.f2528b = a2;
        if (a2 == null) {
            Log.d("WebViewRender", "initWebView: create WebView");
            if (com.bytedance.sdk.component.adexpress.d.a() != null) {
                this.f2528b = new SSWebView(com.bytedance.sdk.component.adexpress.d.a());
                return;
            }
            return;
        }
        this.f2537k = true;
        Log.d("WebViewRender", "initWebView: reuse WebView");
    }

    private void n() {
        if (this.f2532f != null) {
            SSWebView a2 = e.a().a(this.f2532f, this.f2533g);
            this.f2528b = a2;
            if (a2 == null) {
                Log.d("WebViewRender", "initWebView: create WebView by act");
                this.f2528b = new SSWebView(new MutableContextWrapper(this.f2532f));
                return;
            } else {
                this.f2537k = true;
                Log.d("WebViewRender", "initWebView: reuse WebView");
                return;
            }
        }
        if (com.bytedance.sdk.component.adexpress.d.a() != null) {
            Log.d("WebViewRender", "initWebView: create  WebView by global context");
            this.f2528b = new SSWebView(new MutableContextWrapper(com.bytedance.sdk.component.adexpress.d.a()));
        }
    }

    public void a(String str) {
        this.f2535i = str;
    }

    public SSWebView a() {
        return this.f2528b;
    }

    public void a(h hVar) {
        this.f2538l = hVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.b.d
    public void a(g gVar) {
        this.f2536j = gVar;
        if (a() == null || a().getWebView() == null) {
            this.f2536j.a(102);
            return;
        }
        if (!com.bytedance.sdk.component.adexpress.a.b.a.f()) {
            this.f2536j.a(102);
            return;
        }
        if (TextUtils.isEmpty(this.f2535i)) {
            this.f2536j.a(102);
            return;
        }
        if (this.f2530d == null && !com.bytedance.sdk.component.adexpress.a.b.a.a(this.f2534h)) {
            this.f2536j.a(103);
            return;
        }
        this.f2539m.e().a(this.f2537k);
        if (this.f2537k) {
            try {
                this.f2528b.m();
                this.f2539m.e().b();
                com.bytedance.sdk.component.utils.k.a(this.f2528b.getWebView(), "javascript:window.SDK_RESET_RENDER();window.SDK_TRIGGER_RENDER();");
                return;
            } catch (Exception unused) {
                l.b("WebViewRender", "reuse webview load fail ");
                e.a().c(this.f2528b);
                this.f2536j.a(102);
                return;
            }
        }
        SSWebView a2 = a();
        a2.m();
        this.f2539m.e().b();
        a2.a_(this.f2535i);
    }

    @Override // com.bytedance.sdk.component.adexpress.b.d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public SSWebView e() {
        return a();
    }

    public void d() {
        if (this.f2531e.get()) {
            return;
        }
        this.f2531e.set(true);
        g();
        if (this.f2528b.getParent() != null) {
            ((ViewGroup) this.f2528b.getParent()).removeView(this.f2528b);
        }
        if (this.f2527a) {
            e.a().a(this.f2528b);
        } else {
            e.a().c(this.f2528b);
        }
    }

    public void f() {
        if (a() == null) {
            return;
        }
        try {
            a().getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }

    public void a(boolean z) {
        this.f2540n = z;
    }

    @Override // com.bytedance.sdk.component.adexpress.b.k
    public void a(final n nVar) {
        if (nVar == null) {
            if (this.f2536j != null) {
                this.f2536j.a(105);
                return;
            }
            return;
        }
        boolean c2 = nVar.c();
        final float d2 = (float) nVar.d();
        final float e2 = (float) nVar.e();
        if (d2 <= 0.0f || e2 <= 0.0f) {
            if (this.f2536j != null) {
                this.f2536j.a(105);
            }
        } else {
            this.f2527a = c2;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                a(nVar, d2, e2);
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.d.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.a(nVar, d2, e2);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(n nVar, float f2, float f3) {
        boolean z = this.f2527a;
        if (!z || this.f2540n) {
            if (!z) {
                e.a().c(this.f2528b);
                return;
            } else {
                c(nVar.j());
                return;
            }
        }
        a(f2, f3);
        a(this.f2529c);
        if (this.f2536j != null) {
            this.f2536j.a(a(), nVar);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.b.k
    public void a(View view, int i2, com.bytedance.sdk.component.adexpress.c cVar) {
        h hVar = this.f2538l;
        if (hVar != null) {
            hVar.a(view, i2, cVar);
        }
    }

    private void a(float f2, float f3) {
        this.f2539m.e().c();
        int a2 = (int) com.bytedance.sdk.component.adexpress.c.e.a(this.f2532f, f2);
        int a3 = (int) com.bytedance.sdk.component.adexpress.c.e.a(this.f2532f, f3);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) a().getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(a2, a3);
        }
        layoutParams.width = a2;
        layoutParams.height = a3;
        a().setLayoutParams(layoutParams);
    }

    private void c(int i2) {
        if (this.f2536j != null) {
            this.f2536j.a(i2);
        }
    }

    public void j() {
        k();
        Activity a2 = com.bytedance.sdk.component.utils.b.a(this.f2528b);
        if (a2 != null) {
            this.f2541o = a2.hashCode();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.a
    public void a(Activity activity) {
        if (this.f2541o == 0 || activity == null || activity.hashCode() != this.f2541o) {
            return;
        }
        l.b("WebViewRender", "release from activity onDestroy");
        d();
        l();
    }

    public void a(JSONObject jSONObject) {
        this.f2534h = jSONObject;
    }

    public m m() {
        return this.f2539m;
    }
}
