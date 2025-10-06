package com.facebook.ads.redexgen.p284X;

import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Od */
/* loaded from: assets/audience_network.dex */
public class C4784Od extends WebViewClient {
    public static byte[] A01;
    public static String[] A02 = {"hfMJ0frXuRQdVVGg5HhbkedMp84qvG2m", "353suYezQm1X4xGGmKd", "JSegO1TQToLz4SD5sG2", "wzs2neDsiDlXGMSMfb3", "O6PuLNBrYuNMqKQgURK12L6N", "9iUPqfJGnhoj94eJuJeS1Wm6njk1Rmvr", "BdwoSzPq3MvWa04biSMwYNzp8DFOBLqT", "enVVpEgx3aC4K8YdK2hdvlOQVko"};
    public final /* synthetic */ C4788Oh A00;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 124);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{3, 4, 18, 2, 17, 8, 15, 19, 8, 14, 13, -11, -6, -11, -44, 3, -14, 4, -7, 13, 26, 26, 23, 26, -21, 23, 12, 13, 48, 43, 64, 51, 45, 57, 56, -8, 51, 45, 57, 39, 51, 51, 47, 30, 36, 49, 49, 46, 49, 71, 73, 64, 70, 73, 64, 75, 80, -4, -7, -13};
    }

    static {
        A01();
    }

    public C4784Od(C4788Oh c4788Oh) {
        this.A00 = c4788Oh;
    }

    private void A02(int i2, String str, String str2, boolean z) {
        C4427In c4427In;
        C5371YA c5371ya;
        C4775OU c4775ou;
        if (z) {
            this.A00.A0S();
        }
        c4427In = this.A00.A0D;
        c4427In.A04(EnumC4426Im.A0Q, null);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(A00(19, 9, 44), i2);
            jSONObject.put(A00(0, 11, 35), str);
            jSONObject.put(A00(57, 3, 11), str2);
        } catch (JSONException unused) {
        }
        String jSONObject2 = jSONObject.toString();
        c5371ya = this.A00.A0B;
        c5371ya.A0E().A5K(jSONObject2);
        c4775ou = this.A00.A0E;
        c4775ou.A04(C37847x.A16, jSONObject2);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        C4427In c4427In;
        C5371YA c5371ya;
        long j2;
        InterfaceC4786Of interfaceC4786Of;
        InterfaceC4786Of interfaceC4786Of2;
        c4427In = this.A00.A0D;
        c4427In.A04(EnumC4426Im.A0R, null);
        c5371ya = this.A00.A0B;
        InterfaceC33370S A0E = c5371ya.A0E();
        j2 = this.A00.A00;
        A0E.A5L(C4581LM.A01(j2));
        this.A00.A0S();
        this.A00.A06 = true;
        this.A00.A0E();
        interfaceC4786Of = this.A00.A03;
        if (interfaceC4786Of == null) {
            return;
        }
        interfaceC4786Of2 = this.A00.A03;
        interfaceC4786Of2.ADa();
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i2, String str, String str2) {
        super.onReceivedError(webView, i2, str, str2);
        if (Build.VERSION.SDK_INT < 23) {
            A02(i2, str, str2, true);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        int errorCode = webResourceError.getErrorCode();
        StringBuilder sb = new StringBuilder();
        String A00 = A00(0, 0, 48);
        A02(errorCode, sb.append(A00).append((Object) webResourceError.getDescription()).toString(), A00 + webResourceRequest.getUrl(), true);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        int i2;
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (webResourceRequest.getUrl().toString().toLowerCase(Locale.US).contains(A00(28, 11, 78))) {
            return;
        }
        if (webResourceResponse != null) {
            i2 = webResourceResponse.getStatusCode();
        } else {
            i2 = -1;
        }
        A02(i2, A00(39, 10, 67), A00(0, 0, 48) + webResourceRequest.getUrl(), false);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        C5371YA c5371ya;
        AbstractC5510aS abstractC5510aS;
        InterfaceC4787Og interfaceC4787Og;
        InterfaceC4787Og interfaceC4787Og2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(A00(11, 8, 21), renderProcessGoneDetail.didCrash());
            jSONObject.put(A00(49, 8, 91), renderProcessGoneDetail.rendererPriorityAtExit());
        } catch (JSONException unused) {
        }
        String message = jSONObject.toString();
        c5371ya = this.A00.A0B;
        c5371ya.A0E().A5G(message);
        abstractC5510aS = this.A00.A09;
        C4789Oi.A04(abstractC5510aS.A0R());
        interfaceC4787Og = this.A00.A04;
        if (interfaceC4787Og == null) {
            return true;
        }
        interfaceC4787Og2 = this.A00.A04;
        String[] strArr = A02;
        String message2 = strArr[1];
        if (message2.length() != strArr[2].length()) {
            throw new RuntimeException();
        }
        A02[0] = "kv0KfCNN1XAdbICEJBZwu3dTiw7XNBbg";
        interfaceC4787Og2.ACY();
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        C5371YA c5371ya;
        C37026Q c37026q;
        C4800Ot c4800Ot;
        AbstractC5510aS abstractC5510aS;
        c5371ya = this.A00.A0B;
        c37026q = this.A00.A0A;
        c4800Ot = this.A00.A0H;
        abstractC5510aS = this.A00.A09;
        return C4802Ov.A00(c5371ya, c37026q, webResourceRequest, c4800Ot, abstractC5510aS.A0d());
    }
}
