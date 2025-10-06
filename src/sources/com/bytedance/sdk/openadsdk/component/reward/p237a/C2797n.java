package com.bytedance.sdk.openadsdk.component.reward.p237a;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.p179d.EnumC2414u;
import com.bytedance.sdk.component.p179d.InterfaceC2404k;
import com.bytedance.sdk.component.p179d.InterfaceC2408o;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.C2854aa;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractC2860e;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractC2862g;
import com.bytedance.sdk.openadsdk.core.p246g.C2910c;
import com.bytedance.sdk.openadsdk.core.p246g.C2916e;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p259f.C3065b;
import com.bytedance.sdk.openadsdk.p259f.C3067d;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3088g;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import org.json.JSONObject;

/* compiled from: VastEndCardManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.a.n */
/* loaded from: classes2.dex */
public class C2797n implements InterfaceC3088g {

    /* renamed from: a */
    private final Activity f10323a;

    /* renamed from: b */
    private final AbstractC2944q f10324b;

    /* renamed from: c */
    private SSWebView f10325c;

    /* renamed from: d */
    private ImageView f10326d;

    /* renamed from: e */
    private boolean f10327e;

    /* renamed from: f */
    private AbstractC2862g f10328f;

    /* renamed from: g */
    private boolean f10329g;

    /* renamed from: h */
    private volatile boolean f10330h;

    /* renamed from: i */
    private final C2784a f10331i;

    /* renamed from: j */
    private int f10332j;

    public C2797n(C2784a c2784a) {
        this.f10331i = c2784a;
        this.f10324b = c2784a.f10094a;
        this.f10323a = c2784a.f10090V;
    }

    /* renamed from: a */
    public void m15046a() {
        DeviceUtils.AudioInfoReceiver.m18236a(this);
        this.f10332j = DeviceUtils.m18211f();
        if (this.f10324b.mo16321au() != null) {
            this.f10328f = new AbstractC2862g("VAST_END_CARD", this.f10324b.mo16321au()) { // from class: com.bytedance.sdk.openadsdk.component.reward.a.n.1
                @Override // com.bytedance.sdk.openadsdk.core.p240b.AbstractC2862g
                /* renamed from: a */
                public void mo15051a() {
                }
            };
            C2910c m15691c = this.f10324b.mo16321au().m15691c();
            if (m15691c != null) {
                final String m15781e = m15691c.m15781e();
                if (!TextUtils.isEmpty(m15781e)) {
                    this.f10327e = true;
                    this.f10326d = (ImageView) this.f10323a.findViewById(C3174i.f13196h);
                    m15035a(m15691c.m15777b(), m15691c.m15779c());
                    C3067d.m17704a(m15781e).mo12670a(m15691c.m15777b()).mo12678b(m15691c.m15779c()).mo12682d(C3165ad.m18387d(C2985o.m16723a())).mo12680c(C3165ad.m18382c(C2985o.m16723a())).mo12675a(EnumC2414u.BITMAP).mo12668a(new C3065b(this.f10324b, m15781e, new InterfaceC2408o<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.n.2
                        @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
                        /* renamed from: a */
                        public void mo12076a(InterfaceC2404k<Bitmap> interfaceC2404k) {
                            if (C2797n.this.f10326d == null || interfaceC2404k == null) {
                                return;
                            }
                            Bitmap mo12690b = interfaceC2404k.mo12690b();
                            if (mo12690b == null) {
                                C2797n.this.m15036a(-1, m15781e);
                                return;
                            }
                            C2797n.this.f10326d.setImageBitmap(mo12690b);
                            C2797n.this.f10329g = true;
                            C2797n.this.m15044d();
                        }

                        @Override // com.bytedance.sdk.component.p179d.InterfaceC2408o
                        /* renamed from: a */
                        public void mo12075a(int i2, String str, Throwable th) {
                            if (C2797n.this.f10326d != null) {
                                C2797n.this.f10326d.setVisibility(8);
                            }
                            C2797n.this.m15036a(-2, m15781e);
                        }
                    }));
                    return;
                }
                SSWebView sSWebView = (SSWebView) this.f10323a.findViewById(C3174i.f13197i);
                this.f10325c = sSWebView;
                if (sSWebView == null) {
                    return;
                }
                m15045e();
                String m15780d = m15691c.m15780d();
                if (m15780d != null) {
                    this.f10327e = true;
                    if (m15780d.startsWith("http")) {
                        this.f10325c.m13589a_(m15780d);
                        return;
                    }
                    String m15832a = C2916e.m15832a(m15780d);
                    String str = TextUtils.isEmpty(m15832a) ? m15780d : m15832a;
                    this.f10325c.setDefaultTextEncodingName("UTF -8");
                    this.f10325c.m13586a(null, str, "text/html", C7963C.UTF8_NAME, null);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m15044d() {
        m15036a(Integer.MAX_VALUE, (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m15036a(final int i2, final String str) {
        if (this.f10330h) {
            return;
        }
        this.f10330h = true;
        final String m15704k = this.f10324b.mo16321au() != null ? this.f10324b.mo16321au().m15704k() : "";
        if (i2 == Integer.MAX_VALUE) {
            C2703c.m14240b(this.f10324b, m15704k, "load_vast_endcard_success", (JSONObject) null);
        } else {
            C2703c.m14204a(new AbstractRunnableC2513h("load_vast_endcard_fail") { // from class: com.bytedance.sdk.openadsdk.component.reward.a.n.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("reason_code", i2);
                        jSONObject.put("error_code", i2);
                        String str2 = str;
                        if (str2 != null) {
                            jSONObject.put("url", str2);
                        }
                        C2703c.m14240b(C2797n.this.f10324b, m15704k, "load_vast_endcard_fail", jSONObject);
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    /* renamed from: e */
    private void m15045e() {
        this.f10325c.m13593c_();
        m15037a(this.f10325c);
        this.f10325c.setDisplayZoomControls(false);
        this.f10325c.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.n.4
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i2) {
                super.onProgressChanged(webView, i2);
                if (i2 == 100) {
                    C2797n.this.m15044d();
                }
            }
        });
        this.f10325c.setWebViewClient(new SSWebView.C2543a() { // from class: com.bytedance.sdk.openadsdk.component.reward.a.n.5
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (C2797n.this.m15041a(str)) {
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    C2797n.this.m15036a(webResourceResponse.getStatusCode(), webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : null);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                C2797n.this.m15044d();
            }
        });
    }

    /* renamed from: a */
    private void m15037a(SSWebView sSWebView) {
        sSWebView.setVerticalScrollBarEnabled(false);
        sSWebView.setHorizontalScrollBarEnabled(false);
        sSWebView.setMixedContentMode(0);
        sSWebView.setJavaScriptEnabled(true);
        sSWebView.setJavaScriptCanOpenWindowsAutomatically(true);
        sSWebView.setDomStorageEnabled(true);
        sSWebView.setDatabaseEnabled(true);
        sSWebView.setAppCacheEnabled(true);
        sSWebView.setAllowFileAccess(false);
        sSWebView.setSupportZoom(true);
        sSWebView.setBuiltInZoomControls(true);
        sSWebView.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        sSWebView.setUseWideViewPort(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m15041a(String str) {
        AbstractC2944q abstractC2944q;
        if (str == null || (abstractC2944q = this.f10324b) == null || abstractC2944q.mo16321au() == null || this.f10328f == null) {
            return false;
        }
        this.f10324b.mo16321au().m15700g(str);
        this.f10328f.onClick(this.f10325c);
        return true;
    }

    /* renamed from: a */
    private void m15035a(int i2, int i3) {
        if (i2 == 0 || i3 == 0 || this.f10326d == null) {
            return;
        }
        int m18382c = C3165ad.m18382c((Context) this.f10323a);
        int m18387d = C3165ad.m18387d((Context) this.f10323a);
        if (i2 / i3 <= m18382c / m18387d) {
            m18382c = (int) Math.ceil(r5 * r4);
        } else {
            m18387d = (int) Math.ceil(r5 / r4);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f10326d.getLayoutParams();
        layoutParams.width = m18382c;
        layoutParams.height = m18387d;
        this.f10326d.setLayoutParams(layoutParams);
        this.f10326d.setOnClickListener(this.f10328f);
        this.f10326d.setOnTouchListener(this.f10328f);
    }

    /* renamed from: a */
    public boolean m15048a(C2795l c2795l) {
        C2910c m15691c;
        if (!this.f10327e) {
            return false;
        }
        ImageView imageView = this.f10326d;
        if (imageView != null && this.f10329g) {
            imageView.setVisibility(0);
        } else {
            SSWebView sSWebView = this.f10325c;
            if (sSWebView != null) {
                sSWebView.setVisibility(0);
                if (this.f10325c.getWebView() != null) {
                    this.f10325c.getWebView().setOnTouchListener(this.f10328f);
                }
            }
        }
        AbstractC2944q abstractC2944q = this.f10324b;
        if (abstractC2944q == null || abstractC2944q.mo16321au() == null || (m15691c = this.f10324b.mo16321au().m15691c()) == null) {
            return true;
        }
        m15691c.m15778b(c2795l != null ? c2795l.m14901g() : -1L);
        return true;
    }

    /* renamed from: a */
    public void m15047a(AbstractC2860e abstractC2860e) {
        AbstractC2862g abstractC2862g = this.f10328f;
        if (abstractC2862g != null) {
            abstractC2862g.m15502a(abstractC2860e);
        }
    }

    /* renamed from: b */
    public void m15049b() {
        DeviceUtils.AudioInfoReceiver.m18238b(this);
        SSWebView sSWebView = this.f10325c;
        if (sSWebView != null) {
            C2854aa.m15438a(sSWebView.getWebView());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3088g
    /* renamed from: a */
    public void mo13874a(int i2) {
        int i3 = this.f10332j;
        if (i3 == 0 && i2 > 0) {
            this.f10324b.mo16321au().m15680a().m15826i(this.f10331i.f10075G.m14901g());
        } else if (i3 > 0 && i2 == 0) {
            this.f10324b.mo16321au().m15680a().m15824h(this.f10331i.f10075G.m14901g());
        }
        this.f10332j = i2;
    }

    /* renamed from: c */
    public boolean m15050c() {
        if (!this.f10327e) {
            return false;
        }
        ImageView imageView = this.f10326d;
        if (imageView != null) {
            imageView.performClick();
            return true;
        }
        SSWebView sSWebView = this.f10325c;
        if (sSWebView == null) {
            return false;
        }
        this.f10328f.onClick(sSWebView);
        return true;
    }
}
