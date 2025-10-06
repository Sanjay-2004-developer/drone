package com.facebook.ads.redexgen.p284X;

import android.webkit.WebView;
import com.facebook.ads.AdError;

/* renamed from: com.facebook.ads.redexgen.X.aF */
/* loaded from: assets/audience_network.dex */
public class C5497aF implements InterfaceC36946I {
    public final C34051Z A00;
    public final InterfaceC34191n A01;
    public final C37026Q A02;
    public final C5371YA A03;
    public final boolean A04;

    public C5497aF(C5371YA c5371ya, InterfaceC34191n interfaceC34191n, C37026Q c37026q, C34051Z c34051z, boolean z) {
        this.A03 = c5371ya;
        this.A01 = interfaceC34191n;
        this.A02 = c37026q;
        this.A00 = c34051z;
        this.A04 = z;
    }

    private final void A00() {
        WebView webView = new WebView(this.A03);
        webView.getSettings().setCacheMode(1);
        webView.setWebViewClient(new C34201o(this.A00, this.A01, this.A04));
        webView.loadUrl(this.A00.A0E());
    }

    private void A01(boolean z) {
        if (this.A00.A09() == EnumC34061a.A05) {
            A00();
            return;
        }
        String A0E = this.A00.A0E();
        if (z) {
            C37026Q c37026q = this.A02;
            String markupUrlResult = this.A00.A0E();
            A0E = c37026q.A0R(markupUrlResult);
        }
        this.A00.A0H(A0E);
        this.A01.ACN();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36946I
    public final void AAn() {
        if (this.A04) {
            this.A01.ACM(AdError.CACHE_ERROR);
        } else {
            A01(false);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36946I
    public final void AAw() {
        A01(true);
    }
}
