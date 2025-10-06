package com.bytedance.sdk.openadsdk.core.widget.p256a;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.core.C3046x;
import com.bytedance.sdk.openadsdk.p221b.C2732j;
import com.bytedance.sdk.openadsdk.utils.C3177l;

/* compiled from: TTWebChromeClient.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.widget.a.d */
/* loaded from: classes2.dex */
public class C3040d extends WebChromeClient {

    /* renamed from: a */
    private static final String f12348a = "WebChromeClient";

    /* renamed from: b */
    private final C3046x f12349b;

    /* renamed from: c */
    private C2732j f12350c;

    public C3040d(C3046x c3046x, C2732j c2732j) {
        this.f12349b = c3046x;
        this.f12350c = c2732j;
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String str, int i2, String str2) {
        if (!TextUtils.isEmpty(str)) {
            m17454a(str);
        }
        super.onConsoleMessage(str, i2, str2);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (consoleMessage == null || TextUtils.isEmpty(consoleMessage.message()) || !m17454a(consoleMessage.message())) {
            return super.onConsoleMessage(consoleMessage);
        }
        return true;
    }

    /* renamed from: a */
    private boolean m17454a(String str) {
        try {
            Uri parse = Uri.parse(str);
            if (!"bytedance".equals(parse.getScheme().toLowerCase())) {
                return false;
            }
            C3177l.m18434a(parse, this.f12349b);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i2) {
        super.onProgressChanged(webView, i2);
        C2732j c2732j = this.f12350c;
        if (c2732j != null) {
            c2732j.m14400a(webView, i2);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, customViewCallback);
    }
}
