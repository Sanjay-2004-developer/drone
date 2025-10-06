package com.facebook.ads.redexgen.p284X;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.N8 */
/* loaded from: assets/audience_network.dex */
public class C4691N8 extends WebViewClient {
    public static byte[] A05;
    public InterfaceC4687N4 A00 = new InterfaceC4687N4() { // from class: com.facebook.ads.redexgen.X.TK
        @Override // com.facebook.ads.redexgen.p284X.InterfaceC4687N4
        public final boolean A91(String str) {
            return C4691N8.A04(str);
        }
    };
    public WeakReference<InterfaceC4689N6> A01 = new WeakReference<>(null);
    public final WeakReference<C5371YA> A02;
    public final WeakReference<InterfaceC4688N5> A03;
    public final WeakReference<C4684N1> A04;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 97);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{54, 55, 68, 74, 73, 15, 55, 65, 54, 67, 64, 39, 52, 37, 39, 41, 58, 47, 60, 47, 58, Utf8.REPLACEMENT_BYTE, 51, 64, 54, 68, 65, 59, 54, 0, 59, 64, 70, 55, 64, 70, 0, 51, 53, 70, 59, 65, 64, 0, 40, 27, 23, 41, 9, 22, 12, 26, 23, 17, 12, -42, 17, 22, 28, 13, 22, 28, -42, 11, 9, 28, 13, 15, 23, 26, 33, -42, -22, -6, -9, -1, -5, -23, -22, -12, -19, 7, 23, 20, 28, 24, 10, 23, 4, 11, 6, 17, 17, 7, 6, 8, 16, 4, 26, 23, 17, -54, -57, -38, -57, 49, 54, 60, 45, 54, 60, -36, -39, -45, -95, -121, -30, -48, -51, -54, -31, -44, -48, -30};
    }

    public C4691N8(WeakReference<C5371YA> weakReference, WeakReference<InterfaceC4688N5> weakReference2, WeakReference<C4684N1> weakReference3) {
        this.A02 = weakReference;
        this.A03 = weakReference2;
        this.A04 = weakReference3;
    }

    private void A02(String str, C5371YA c5371ya) {
        c5371ya.A07().A9M(A00(11, 11, 101), C37847x.A09, new C37857y(A00(111, 5, 6) + str));
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x015d, code lost:
    
        if (r0.contains(r1) == false) goto L64;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean A03(android.webkit.WebView r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C4691N8.A03(android.webkit.WebView, java.lang.String):boolean");
    }

    public static /* synthetic */ boolean A04(String str) {
        return true;
    }

    public final void A05(InterfaceC4687N4 interfaceC4687N4) {
        this.A00 = interfaceC4687N4;
    }

    public final void A06(WeakReference<InterfaceC4689N6> weakReference) {
        this.A01 = weakReference;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        C4684N1 timingLogger = this.A04.get();
        if (timingLogger != null) {
            timingLogger.A03();
        }
        InterfaceC4688N5 interfaceC4688N5 = this.A03.get();
        if (interfaceC4688N5 != null) {
            interfaceC4688N5.ACG(str);
        }
        InterfaceC4689N6 interfaceC4689N6 = this.A01.get();
        if (interfaceC4689N6 != null) {
            interfaceC4689N6.AAg(webView.canGoBack());
            interfaceC4689N6.ABP(webView.canGoForward());
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        InterfaceC4688N5 listener = this.A03.get();
        if (listener != null) {
            listener.ACI(str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i2, String str, String str2) {
        super.onReceivedError(webView, i2, str, str2);
        C5371YA c5371ya = this.A02.get();
        if (c5371ya != null) {
            StringBuilder sb = new StringBuilder();
            String A00 = A00(0, 0, 27);
            String errorMessage = C4557Ky.A01(i2, sb.append(A00).append(str).toString(), A00 + str2);
            c5371ya.A0E().A8X(errorMessage);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        C5371YA c5371ya = this.A02.get();
        if (c5371ya != null) {
            int errorCode = webResourceError.getErrorCode();
            StringBuilder sb = new StringBuilder();
            String A00 = A00(0, 0, 27);
            String errorMessage = C4557Ky.A01(errorCode, sb.append(A00).append((Object) webResourceError.getDescription()).toString(), A00 + webResourceRequest.getUrl());
            c5371ya.A0E().A8X(errorMessage);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        C5371YA context = this.A02.get();
        if (context != null) {
            context.A0E().A8Y();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        C5371YA context = this.A02.get();
        if (context != null) {
            context.A0E().A8Z();
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AbstractC4694NB.A02(C37847x.A2b);
        InterfaceC4688N5 listener = this.A03.get();
        if (listener != null) {
            listener.ACh();
            return true;
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return A03(webView, webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return A03(webView, str);
    }
}
