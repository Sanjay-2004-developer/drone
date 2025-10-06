package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2524h;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2970b;
import com.bytedance.sdk.openadsdk.core.p246g.C2916e;
import com.bytedance.sdk.openadsdk.core.p246g.C2917f;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class DspHtmlWebView extends SSWebView implements C2970b.c {

    /* renamed from: a */
    protected boolean f11583a;

    /* renamed from: b */
    protected boolean f11584b;

    /* renamed from: c */
    AtomicBoolean f11585c;

    /* renamed from: d */
    AtomicBoolean f11586d;

    /* renamed from: e */
    private C2983o f11587e;

    /* renamed from: f */
    private C2959c f11588f;

    /* renamed from: g */
    private AbstractC2944q f11589g;

    /* renamed from: h */
    private String f11590h;

    /* renamed from: i */
    private int f11591i;

    /* renamed from: j */
    private List<String> f11592j;

    /* renamed from: k */
    private InterfaceC2958b f11593k;

    /* renamed from: l */
    private int f11594l;

    /* renamed from: m */
    private long f11595m;

    /* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView$b */
    public interface InterfaceC2958b {
        /* renamed from: a */
        View mo15404a();

        /* renamed from: a */
        void mo15405a(int i2, int i3);

        /* renamed from: a */
        void mo15406a(View view, int i2);

        /* renamed from: b */
        View mo15407b();

        /* renamed from: b_ */
        void mo15408b_();
    }

    public DspHtmlWebView(Context context) {
        super(context);
        this.f11583a = false;
        this.f11584b = false;
        this.f11585c = new AtomicBoolean(false);
        this.f11586d = new AtomicBoolean(false);
        this.f11591i = 0;
    }

    /* renamed from: a */
    public void m16552a(AbstractC2944q abstractC2944q, InterfaceC2958b interfaceC2958b, String str) {
        this.f11593k = interfaceC2958b;
        this.f11589g = abstractC2944q;
        this.f11590h = str;
        this.f11588f = new C2959c();
        this.f11587e = new C2983o(getContext());
        setWebViewClient(new C2957a(this));
        setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i2) {
                DspHtmlWebView.this.f11594l = i2;
                super.onProgressChanged(webView, i2);
                if (i2 >= 100) {
                    DspHtmlWebView.this.mo16549a();
                }
            }
        });
        C2524h.m13460b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.2
            @Override // java.lang.Runnable
            public void run() {
                WebView webView = DspHtmlWebView.this.getWebView();
                if (webView != null) {
                    webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.2.1
                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            DspHtmlWebView.this.f11587e.onTouchEvent(motionEvent);
                            return false;
                        }
                    });
                }
            }
        });
    }

    /* renamed from: q */
    private void m16548q() {
        if (this.f11592j == null) {
            C2703c.m14240b(this.f11589g, this.f11590h, "dsp_html_success_url", (JSONObject) null);
        } else {
            C2703c.m14204a(new AbstractRunnableC2513h("dsp_html_error_url") { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (DspHtmlWebView.this.f11592j != null && DspHtmlWebView.this.f11586d.compareAndSet(false, true)) {
                            JSONObject jSONObject = new JSONObject();
                            JSONArray jSONArray = new JSONArray();
                            Iterator it = DspHtmlWebView.this.f11592j.iterator();
                            while (it.hasNext()) {
                                jSONArray.put((String) it.next());
                            }
                            jSONObject.put("url", jSONArray);
                            C2703c.m14240b(DspHtmlWebView.this.f11589g, DspHtmlWebView.this.f11590h, "dsp_html_error_url", jSONObject);
                            DspHtmlWebView.this.f11592j = null;
                        }
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.widget.SSWebView
    /* renamed from: l */
    public void mo13602l() {
        super.mo13602l();
        this.f11588f.m16563b();
    }

    /* renamed from: a */
    public void m16551a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        this.f11588f.m16560a(view, friendlyObstructionPurpose);
    }

    @Override // com.bytedance.sdk.component.widget.SSWebView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f11583a) {
            this.f11588f.m16561a(getWebView());
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        boolean z = i2 == 0;
        this.f11584b = z;
        this.f11588f.m16562a(z);
    }

    @Override // com.bytedance.sdk.component.widget.SSWebView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rate", this.f11594l / 100.0f);
        } catch (Throwable unused) {
        }
        C2703c.m14240b(this.f11589g, this.f11590h, "load_rate", jSONObject);
        this.f11588f.m16559a();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.C2970b.c
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo16553a(java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.mo16553a(java.lang.String):void");
    }

    /* renamed from: o */
    public void m16555o() {
        InterfaceC2958b interfaceC2958b = this.f11593k;
        if (interfaceC2958b != null) {
            interfaceC2958b.mo15408b_();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.f11595m);
        } catch (Throwable unused) {
        }
        C2703c.m14240b(this.f11589g, this.f11590h, "render_html_success", jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.C2970b.c
    /* renamed from: a */
    public void mo16550a(int i2, int i3) {
        InterfaceC2958b interfaceC2958b = this.f11593k;
        if (interfaceC2958b != null) {
            interfaceC2958b.mo15405a(i2, i3);
        }
        this.f11591i = i3;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", i3);
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.f11595m);
        } catch (Throwable unused) {
        }
        C2703c.m14240b(this.f11589g, this.f11590h, "render_html_fail", jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.C2970b.c
    /* renamed from: b */
    public void mo16554b(String str) {
        if (this.f11592j == null) {
            this.f11592j = new ArrayList();
        }
        this.f11592j.add(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.C2970b.c
    /* renamed from: a */
    public void mo16549a() {
        if (this.f11585c.compareAndSet(false, true)) {
            this.f11583a = true;
            this.f11588f.m16561a(getWebView());
            this.f11588f.m16562a(this.f11584b);
            m16555o();
            m16548q();
        }
    }

    /* renamed from: p */
    public void m16556p() {
        this.f11585c.set(false);
        String mo16323aw = this.f11589g.mo16323aw();
        if (TextUtils.isEmpty(mo16323aw)) {
            return;
        }
        String m15832a = C2916e.m15832a(mo16323aw);
        String str = TextUtils.isEmpty(m15832a) ? mo16323aw : m15832a;
        this.f11591i = 0;
        m13586a(null, str, "text/html", C7963C.UTF8_NAME, null);
        this.f11595m = SystemClock.elapsedRealtime();
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView$a */
    static class C2957a extends SSWebView.C2543a {

        /* renamed from: a */
        public static final Set<String> f11600a = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.a.1
            {
                add(".jpeg");
                add(".png");
                add(".bmp");
                add(".gif");
                add(".jpg");
                add(".webp");
            }
        };

        /* renamed from: b */
        C2970b.c f11601b;

        public C2957a(C2970b.c cVar) {
            this.f11601b = cVar;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            this.f11601b.mo16553a(str);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest == null || webResourceResponse == null || webResourceRequest.getUrl() == null) {
                return;
            }
            if (webResourceRequest.isForMainFrame()) {
                m16558a(webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode(), "");
            }
            m16557a(webResourceRequest.getUrl().toString());
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i2, String str, String str2) {
            super.onReceivedError(webView, i2, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
                return;
            }
            m16557a(webResourceRequest.getUrl().toString());
        }

        /* renamed from: a */
        private void m16557a(String str) {
            int lastIndexOf;
            C2970b.c cVar;
            if (!TextUtils.isEmpty(str) && (lastIndexOf = str.lastIndexOf(".")) > 0) {
                if (!f11600a.contains(str.substring(lastIndexOf).toLowerCase()) || (cVar = this.f11601b) == null) {
                    return;
                }
                cVar.mo16554b(str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            C2970b.c cVar = this.f11601b;
            if (cVar != null) {
                cVar.mo16549a();
            }
        }

        /* renamed from: a */
        private void m16558a(String str, int i2, String str2) {
            C2970b.c cVar = this.f11601b;
            if (cVar != null) {
                cVar.mo16550a(106, i2);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView$c */
    public static class C2959c {

        /* renamed from: a */
        protected int f11602a = 0;

        /* renamed from: b */
        private C2917f f11603b = C2917f.m15839a();

        C2959c() {
        }

        /* renamed from: a */
        public void m16561a(WebView webView) {
            if (webView != null && this.f11602a == 0) {
                if (this.f11603b == null) {
                    this.f11603b = C2917f.m15839a();
                }
                this.f11603b.m15863a(webView);
                this.f11603b.m15866b();
                this.f11602a = 1;
            }
        }

        /* renamed from: a */
        public void m16562a(boolean z) {
            C2917f c2917f;
            if (this.f11602a == 1 && z && (c2917f = this.f11603b) != null) {
                c2917f.m15868c();
                this.f11602a = 3;
            }
        }

        /* renamed from: a */
        public void m16560a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
            C2917f c2917f = this.f11603b;
            if (c2917f != null) {
                c2917f.m15861a(view, friendlyObstructionPurpose);
            }
        }

        /* renamed from: a */
        public void m16559a() {
            C2917f c2917f;
            int i2 = this.f11602a;
            if (i2 != 0 && i2 != 4 && (c2917f = this.f11603b) != null) {
                c2917f.m15869d();
            }
            this.f11602a = 4;
            this.f11603b = null;
        }

        /* renamed from: b */
        public void m16563b() {
            m16559a();
        }
    }
}
