package com.bytedance.sdk.component.p159a;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;

/* compiled from: WebViewBridge.java */
/* renamed from: com.bytedance.sdk.component.a.z */
/* loaded from: classes2.dex */
public class C2133z extends AbstractC2108a {

    /* renamed from: j */
    static final /* synthetic */ boolean f6908j = true;

    /* renamed from: h */
    protected String f6909h;

    /* renamed from: i */
    protected WebView f6910i;

    @Override // com.bytedance.sdk.component.p159a.AbstractC2108a
    /* renamed from: a */
    protected Context mo11083a(C2117j c2117j) {
        if (c2117j.f6840e != null) {
            return c2117j.f6840e;
        }
        if (c2117j.f6836a != null) {
            return c2117j.f6836a.getContext();
        }
        throw new IllegalStateException("WebView cannot be null!");
    }

    @Override // com.bytedance.sdk.component.p159a.AbstractC2108a
    /* renamed from: a */
    protected String mo11084a() {
        return this.f6910i.getUrl();
    }

    @Override // com.bytedance.sdk.component.p159a.AbstractC2108a
    /* renamed from: b */
    protected void mo11090b(C2117j c2117j) {
        this.f6910i = c2117j.f6836a;
        this.f6909h = c2117j.f6838c;
        if (c2117j.f6849n) {
            return;
        }
        mo11203c();
    }

    /* renamed from: c */
    protected void mo11203c() {
        if (!f6908j && this.f6910i == null) {
            throw new AssertionError();
        }
        this.f6910i.addJavascriptInterface(this, this.f6909h);
    }

    @Override // com.bytedance.sdk.component.p159a.AbstractC2108a
    @JavascriptInterface
    public void invokeMethod(String str) {
        super.invokeMethod(str);
    }

    @Override // com.bytedance.sdk.component.p159a.AbstractC2108a
    /* renamed from: b */
    protected void mo11089b() {
        super.mo11089b();
        mo11204d();
    }

    /* renamed from: d */
    protected void mo11204d() {
        this.f6910i.removeJavascriptInterface(this.f6909h);
    }

    @Override // com.bytedance.sdk.component.p159a.AbstractC2108a
    /* renamed from: a */
    protected void mo11088a(String str, C2124q c2124q) {
        if (c2124q != null && !TextUtils.isEmpty(c2124q.f6860h)) {
            String str2 = c2124q.f6860h;
            m11202a(str, String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", Base64.encodeToString(String.format("iframe[src=\"%s\"", str2).getBytes(), 2), str, Base64.encodeToString(str2.getBytes(), 2)));
            return;
        }
        super.mo11088a(str, c2124q);
    }

    @Override // com.bytedance.sdk.component.p159a.AbstractC2108a
    /* renamed from: a */
    protected void mo11087a(String str) {
        m11202a(str, "javascript:" + this.f6909h + "._handleMessageFromToutiao(" + str + ")");
    }

    /* renamed from: a */
    private void m11202a(String str, final String str2) {
        if (this.f6803f || TextUtils.isEmpty(str2)) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.a.z.1
            @Override // java.lang.Runnable
            public void run() {
                if (C2133z.this.f6803f) {
                    return;
                }
                try {
                    C2116i.m11124a("Invoking Jsb using evaluateJavascript: " + str2);
                    C2133z.this.f6910i.evaluateJavascript(str2, null);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        };
        if (Looper.myLooper() != Looper.getMainLooper()) {
            C2116i.m11124a("Received call on sub-thread, posting to main thread: " + str2);
            this.f6801d.post(runnable);
            return;
        }
        runnable.run();
    }
}
