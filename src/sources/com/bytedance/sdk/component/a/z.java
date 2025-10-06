package com.bytedance.sdk.component.a;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;

/* compiled from: WebViewBridge.java */
/* loaded from: classes2.dex */
public class z extends a {

    /* renamed from: j, reason: collision with root package name */
    static final /* synthetic */ boolean f2374j = true;

    /* renamed from: h, reason: collision with root package name */
    protected String f2375h;

    /* renamed from: i, reason: collision with root package name */
    protected WebView f2376i;

    @Override // com.bytedance.sdk.component.a.a
    protected Context a(j jVar) {
        if (jVar.f2306e != null) {
            return jVar.f2306e;
        }
        if (jVar.f2302a != null) {
            return jVar.f2302a.getContext();
        }
        throw new IllegalStateException("WebView cannot be null!");
    }

    @Override // com.bytedance.sdk.component.a.a
    protected String a() {
        return this.f2376i.getUrl();
    }

    @Override // com.bytedance.sdk.component.a.a
    protected void b(j jVar) {
        this.f2376i = jVar.f2302a;
        this.f2375h = jVar.f2304c;
        if (jVar.f2315n) {
            return;
        }
        c();
    }

    protected void c() {
        if (!f2374j && this.f2376i == null) {
            throw new AssertionError();
        }
        this.f2376i.addJavascriptInterface(this, this.f2375h);
    }

    @Override // com.bytedance.sdk.component.a.a
    @JavascriptInterface
    public void invokeMethod(String str) {
        super.invokeMethod(str);
    }

    @Override // com.bytedance.sdk.component.a.a
    protected void b() {
        super.b();
        d();
    }

    protected void d() {
        this.f2376i.removeJavascriptInterface(this.f2375h);
    }

    @Override // com.bytedance.sdk.component.a.a
    protected void a(String str, q qVar) {
        if (qVar != null && !TextUtils.isEmpty(qVar.f2326h)) {
            String str2 = qVar.f2326h;
            a(str, String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", Base64.encodeToString(String.format("iframe[src=\"%s\"", str2).getBytes(), 2), str, Base64.encodeToString(str2.getBytes(), 2)));
            return;
        }
        super.a(str, qVar);
    }

    @Override // com.bytedance.sdk.component.a.a
    protected void a(String str) {
        a(str, "javascript:" + this.f2375h + "._handleMessageFromToutiao(" + str + ")");
    }

    private void a(String str, final String str2) {
        if (this.f2269f || TextUtils.isEmpty(str2)) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.a.z.1
            @Override // java.lang.Runnable
            public void run() {
                if (z.this.f2269f) {
                    return;
                }
                try {
                    i.a("Invoking Jsb using evaluateJavascript: " + str2);
                    z.this.f2376i.evaluateJavascript(str2, null);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        };
        if (Looper.myLooper() != Looper.getMainLooper()) {
            i.a("Received call on sub-thread, posting to main thread: " + str2);
            this.f2267d.post(runnable);
            return;
        }
        runnable.run();
    }
}
