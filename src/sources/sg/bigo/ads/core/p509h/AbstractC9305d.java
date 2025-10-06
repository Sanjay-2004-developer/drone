package sg.bigo.ads.core.p509h;

import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* renamed from: sg.bigo.ads.core.h.d */
/* loaded from: classes4.dex */
public abstract class AbstractC9305d extends WebViewClient {
    /* renamed from: a */
    public abstract void mo29866a(RenderProcessGoneDetail renderProcessGoneDetail);

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (webView instanceof C9303b) {
            C9303b c9303b = (C9303b) webView;
            if (c9303b.f27574b) {
                return;
            }
            c9303b.f27574b = true;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (!(webView instanceof C9303b) || Build.VERSION.SDK_INT < 23) {
            return;
        }
        ((C9303b) webView).m31347a(2, webResourceRequest, webResourceError == null ? -1 : webResourceError.getErrorCode(), webResourceError == null ? null : webResourceError.getDescription());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (webView instanceof C9303b) {
            ((C9303b) webView).m31347a(1, webResourceRequest, webResourceResponse == null ? -1 : webResourceResponse.getStatusCode(), webResourceResponse == null ? null : webResourceResponse.getReasonPhrase());
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        mo29866a(renderProcessGoneDetail);
        return true;
    }
}
