package com.facebook.ads.redexgen.p284X;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Canvas;
import android.os.Build;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.facebook.ads.redexgen.X.TJ */
/* loaded from: assets/audience_network.dex */
public final class C5074TJ extends AbstractC4694NB {
    public static ValueCallback A08;
    public static boolean A09;
    public static boolean A0A;
    public static byte[] A0B;
    public static final String A0C;
    public static final Set<String> A0D;
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public C5371YA A04;
    public C4684N1 A05;
    public InterfaceC4688N5 A06;
    public C4691N8 A07;

    public static String A05(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0B, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 93);
        }
        return new String(copyOfRange);
    }

    public static void A08() {
        A0B = new byte[]{83, 79, 79, 75, 49, 45, 45, 41, 42};
    }

    static {
        A08();
        A0C = C5074TJ.class.getSimpleName();
        HashSet hashSet = new HashSet(2);
        A0D = hashSet;
        A09 = false;
        A0A = false;
        hashSet.add(A05(0, 4, 102));
        hashSet.add(A05(4, 5, 4));
    }

    public C5074TJ(C5371YA c5371ya, Activity activity, InterfaceC4688N5 interfaceC4688N5) {
        super(activity, c5371ya);
        this.A02 = -1L;
        this.A00 = -1L;
        this.A03 = -1L;
        this.A01 = -1L;
        A0A(c5371ya, interfaceC4688N5);
    }

    public C5074TJ(C5371YA c5371ya, InterfaceC4688N5 interfaceC4688N5) {
        super(c5371ya);
        this.A02 = -1L;
        this.A00 = -1L;
        this.A03 = -1L;
        this.A01 = -1L;
        A0A(c5371ya, interfaceC4688N5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC4694NB
    /* renamed from: A04, reason: merged with bridge method [inline-methods] */
    public final C4691N8 A0E() {
        return new C4691N8(new WeakReference(this.A04), new WeakReference(this.A06), new WeakReference(this.A05));
    }

    private void A07() {
        if (this.A02 > -1 && this.A00 > -1 && this.A01 > -1) {
            this.A05.A05(false);
        }
    }

    public static void A09(int i2, int i3, Intent intent) {
        if (A08 != null && i2 == 1001) {
            if (Build.VERSION.SDK_INT >= 21) {
                A08.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(i3, intent));
            } else {
                A08.onReceiveValue(intent.getData());
            }
            A08 = null;
        }
    }

    private void A0A(C5371YA c5371ya, InterfaceC4688N5 interfaceC4688N5) {
        this.A04 = c5371ya;
        this.A06 = interfaceC4688N5;
        this.A05 = new C4684N1(this);
        A09 = C4404IQ.A03(this.A04);
        A0A = C4404IQ.A04(this.A04);
        WebSettings settings = getSettings();
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setAllowFileAccess(false);
        setWebChromeClient(A0D());
        C4691N8 A0E = A0E();
        this.A07 = A0E;
        setWebViewClient(A0E);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4694NB
    public final WebChromeClient A0D() {
        return new C4690N7(new WeakReference(this.A04), new WeakReference(this.A06), new WeakReference(this.A05));
    }

    public final void A0F(long j2) {
        if (this.A00 < 0) {
            this.A00 = j2;
        }
        A07();
    }

    public final void A0G(long j2) {
        if (this.A01 < 0) {
            this.A01 = j2;
        }
        A07();
    }

    public final void A0H(long j2) {
        if (this.A02 < 0) {
            this.A02 = j2;
        }
        A07();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4694NB, android.webkit.WebView
    public final void destroy() {
        this.A06 = null;
        C4700NH.A03(this);
        super.destroy();
    }

    public long getDomContentLoadedMs() {
        return this.A00;
    }

    public String getFirstUrl() {
        WebBackForwardList copyBackForwardList = copyBackForwardList();
        if (copyBackForwardList.getSize() > 0) {
            return copyBackForwardList.getItemAtIndex(0).getUrl();
        }
        return getUrl();
    }

    public long getLoadFinishMs() {
        return this.A01;
    }

    public long getResponseEndMs() {
        return this.A02;
    }

    public long getScrollReadyMs() {
        return this.A03;
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.A03 < 0 && computeVerticalScrollRange() > getHeight()) {
            this.A03 = System.currentTimeMillis();
        }
    }

    public void setBrowserNavigationListener(InterfaceC4689N6 interfaceC4689N6) {
        this.A07.A06(new WeakReference<>(interfaceC4689N6));
    }

    public void setInterceptRedirectRequest(InterfaceC4687N4 interfaceC4687N4) {
        this.A07.A05(interfaceC4687N4);
    }
}
