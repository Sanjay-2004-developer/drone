package com.bytedance.sdk.component.adexpress.p166d;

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
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.InterfaceC2134a;
import com.bytedance.sdk.component.adexpress.InterfaceC2165c;
import com.bytedance.sdk.component.adexpress.p160a.p162b.C2139a;
import com.bytedance.sdk.component.adexpress.p160a.p163c.C2146b;
import com.bytedance.sdk.component.adexpress.p164b.C2161m;
import com.bytedance.sdk.component.adexpress.p164b.C2162n;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2155g;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2156h;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2159k;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.theme.InterfaceC2278a;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.utils.C2518b;
import com.bytedance.sdk.component.utils.C2527k;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.widget.SSWebView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: BaseWebViewRender.java */
/* renamed from: com.bytedance.sdk.component.adexpress.d.a */
/* loaded from: classes2.dex */
public abstract class AbstractC2173a implements InterfaceC2134a, InterfaceC2152d<SSWebView>, InterfaceC2159k, InterfaceC2278a {

    /* renamed from: a */
    protected boolean f7073a;

    /* renamed from: b */
    protected SSWebView f7074b;

    /* renamed from: d */
    protected C2146b f7076d;

    /* renamed from: f */
    private Context f7078f;

    /* renamed from: g */
    private String f7079g;

    /* renamed from: h */
    private JSONObject f7080h;

    /* renamed from: i */
    private String f7081i;

    /* renamed from: j */
    private volatile InterfaceC2155g f7082j;

    /* renamed from: k */
    private boolean f7083k;

    /* renamed from: l */
    private InterfaceC2156h f7084l;

    /* renamed from: m */
    private C2161m f7085m;

    /* renamed from: n */
    private boolean f7086n;

    /* renamed from: o */
    private int f7087o;

    /* renamed from: c */
    protected int f7075c = 8;

    /* renamed from: e */
    protected AtomicBoolean f7077e = new AtomicBoolean(false);

    /* renamed from: a */
    public abstract void mo11577a(int i2);

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d
    /* renamed from: c */
    public int mo11409c() {
        return 0;
    }

    /* renamed from: g */
    public abstract void mo11585g();

    /* renamed from: h */
    public void m11586h() {
    }

    /* renamed from: i */
    public void m11587i() {
    }

    /* renamed from: k */
    protected void mo11589k() {
    }

    /* renamed from: l */
    protected void mo11590l() {
    }

    public AbstractC2173a(Context context, C2161m c2161m, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver) {
        this.f7083k = false;
        this.f7078f = context;
        this.f7085m = c2161m;
        this.f7079g = c2161m.m11456d();
        themeStatusBroadcastReceiver.m12147a(this);
        if (C2172d.m11569b()) {
            m11575n();
            return;
        }
        SSWebView m11598a = C2177e.m11596a().m11598a(this.f7078f, this.f7079g);
        this.f7074b = m11598a;
        if (m11598a == null) {
            Log.d("WebViewRender", "initWebView: create WebView");
            if (C2172d.m11568a() != null) {
                this.f7074b = new SSWebView(C2172d.m11568a());
                return;
            }
            return;
        }
        this.f7083k = true;
        Log.d("WebViewRender", "initWebView: reuse WebView");
    }

    /* renamed from: n */
    private void m11575n() {
        if (this.f7078f != null) {
            SSWebView m11598a = C2177e.m11596a().m11598a(this.f7078f, this.f7079g);
            this.f7074b = m11598a;
            if (m11598a == null) {
                Log.d("WebViewRender", "initWebView: create WebView by act");
                this.f7074b = new SSWebView(new MutableContextWrapper(this.f7078f));
                return;
            } else {
                this.f7083k = true;
                Log.d("WebViewRender", "initWebView: reuse WebView");
                return;
            }
        }
        if (C2172d.m11568a() != null) {
            Log.d("WebViewRender", "initWebView: create  WebView by global context");
            this.f7074b = new SSWebView(new MutableContextWrapper(C2172d.m11568a()));
        }
    }

    /* renamed from: a */
    public void m11579a(String str) {
        this.f7081i = str;
    }

    /* renamed from: a */
    public SSWebView mo11576a() {
        return this.f7074b;
    }

    /* renamed from: a */
    public void m11578a(InterfaceC2156h interfaceC2156h) {
        this.f7084l = interfaceC2156h;
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d
    /* renamed from: a */
    public void mo11421a(InterfaceC2155g interfaceC2155g) {
        this.f7082j = interfaceC2155g;
        if (mo11576a() == null || mo11576a().getWebView() == null) {
            this.f7082j.mo11418a(102);
            return;
        }
        if (!C2139a.m11246f()) {
            this.f7082j.mo11418a(102);
            return;
        }
        if (TextUtils.isEmpty(this.f7081i)) {
            this.f7082j.mo11418a(102);
            return;
        }
        if (this.f7076d == null && !C2139a.m11237a(this.f7080h)) {
            this.f7082j.mo11418a(103);
            return;
        }
        this.f7085m.m11457e().mo11430a(this.f7083k);
        if (this.f7083k) {
            try {
                this.f7074b.m13603m();
                this.f7085m.m11457e().mo11431b();
                C2527k.m13465a(this.f7074b.getWebView(), "javascript:window.SDK_RESET_RENDER();window.SDK_TRIGGER_RENDER();");
                return;
            } catch (Exception unused) {
                C2528l.m13477b("WebViewRender", "reuse webview load fail ");
                C2177e.m11596a().m11607c(this.f7074b);
                this.f7082j.mo11418a(102);
                return;
            }
        }
        SSWebView mo11576a = mo11576a();
        mo11576a.m13603m();
        this.f7085m.m11457e().mo11431b();
        mo11576a.m13589a_(this.f7081i);
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public SSWebView mo11422e() {
        return mo11576a();
    }

    /* renamed from: d */
    public void mo11583d() {
        if (this.f7077e.get()) {
            return;
        }
        this.f7077e.set(true);
        mo11585g();
        if (this.f7074b.getParent() != null) {
            ((ViewGroup) this.f7074b.getParent()).removeView(this.f7074b);
        }
        if (this.f7073a) {
            C2177e.m11596a().m11602a(this.f7074b);
        } else {
            C2177e.m11596a().m11607c(this.f7074b);
        }
    }

    /* renamed from: f */
    public void mo11584f() {
        if (mo11576a() == null) {
            return;
        }
        try {
            mo11576a().getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m11581a(boolean z) {
        this.f7086n = z;
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2159k
    /* renamed from: a */
    public void mo11452a(final C2162n c2162n) {
        if (c2162n == null) {
            if (this.f7082j != null) {
                this.f7082j.mo11418a(105);
                return;
            }
            return;
        }
        boolean m11529c = c2162n.m11529c();
        final float m11530d = (float) c2162n.m11530d();
        final float m11533e = (float) c2162n.m11533e();
        if (m11530d <= 0.0f || m11533e <= 0.0f) {
            if (this.f7082j != null) {
                this.f7082j.mo11418a(105);
            }
        } else {
            this.f7073a = m11529c;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                m11572a(c2162n, m11530d, m11533e);
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.d.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractC2173a.this.m11572a(c2162n, m11530d, m11533e);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11572a(C2162n c2162n, float f2, float f3) {
        boolean z = this.f7073a;
        if (!z || this.f7086n) {
            if (!z) {
                C2177e.m11596a().m11607c(this.f7074b);
                return;
            } else {
                m11574c(c2162n.m11540j());
                return;
            }
        }
        m11571a(f2, f3);
        mo11577a(this.f7075c);
        if (this.f7082j != null) {
            this.f7082j.mo11419a(mo11576a(), c2162n);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2159k
    /* renamed from: a */
    public void mo11451a(View view, int i2, InterfaceC2165c interfaceC2165c) {
        InterfaceC2156h interfaceC2156h = this.f7084l;
        if (interfaceC2156h != null) {
            interfaceC2156h.mo11426a(view, i2, interfaceC2165c);
        }
    }

    /* renamed from: a */
    private void m11571a(float f2, float f3) {
        this.f7085m.m11457e().mo11433c();
        int m11558a = (int) C2170e.m11558a(this.f7078f, f2);
        int m11558a2 = (int) C2170e.m11558a(this.f7078f, f3);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mo11576a().getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(m11558a, m11558a2);
        }
        layoutParams.width = m11558a;
        layoutParams.height = m11558a2;
        mo11576a().setLayoutParams(layoutParams);
    }

    /* renamed from: c */
    private void m11574c(int i2) {
        if (this.f7082j != null) {
            this.f7082j.mo11418a(i2);
        }
    }

    /* renamed from: j */
    public void mo11588j() {
        mo11589k();
        Activity m13431a = C2518b.m13431a(this.f7074b);
        if (m13431a != null) {
            this.f7087o = m13431a.hashCode();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.InterfaceC2134a
    /* renamed from: a */
    public void mo11205a(Activity activity) {
        if (this.f7087o == 0 || activity == null || activity.hashCode() != this.f7087o) {
            return;
        }
        C2528l.m13477b("WebViewRender", "release from activity onDestroy");
        mo11583d();
        mo11590l();
    }

    /* renamed from: a */
    public void m11580a(JSONObject jSONObject) {
        this.f7080h = jSONObject;
    }

    /* renamed from: m */
    public C2161m m11591m() {
        return this.f7085m;
    }
}
