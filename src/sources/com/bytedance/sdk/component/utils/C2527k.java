package com.bytedance.sdk.component.utils;

import android.webkit.WebView;

/* compiled from: LoadUrlUtils.java */
/* renamed from: com.bytedance.sdk.component.utils.k */
/* loaded from: classes2.dex */
public class C2527k {

    /* renamed from: a */
    private static final a f8716a = new b();

    /* compiled from: LoadUrlUtils.java */
    /* renamed from: com.bytedance.sdk.component.utils.k$a */
    private static class a {
        private a() {
        }

        /* renamed from: a */
        public void mo13466a(WebView webView, String str) {
            if (webView == null) {
                return;
            }
            try {
                webView.loadUrl(str);
            } catch (Throwable unused) {
            }
        }
    }

    /* compiled from: LoadUrlUtils.java */
    /* renamed from: com.bytedance.sdk.component.utils.k$b */
    private static class b extends a {
        private b() {
            super();
        }

        @Override // com.bytedance.sdk.component.utils.C2527k.a
        /* renamed from: a */
        public void mo13466a(WebView webView, String str) {
            if (webView == null) {
                return;
            }
            boolean z = false;
            if (str != null && str.startsWith("javascript:")) {
                try {
                    webView.evaluateJavascript(str, null);
                    z = true;
                } catch (Throwable th) {
                    boolean z2 = th instanceof IllegalStateException;
                }
            }
            if (z) {
                return;
            }
            try {
                webView.loadUrl(str);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m13465a(WebView webView, String str) {
        f8716a.mo13466a(webView, str);
    }
}
