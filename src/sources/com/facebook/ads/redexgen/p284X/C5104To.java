package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.To */
/* loaded from: assets/audience_network.dex */
public class C5104To implements InterfaceC36325H {
    public final /* synthetic */ C5101Tl A00;

    public C5104To(C5101Tl c5101Tl) {
        this.A00 = c5101Tl;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36325H
    public final boolean A8k() {
        C5074TJ c5074tj;
        C5074TJ c5074tj2;
        c5074tj = this.A00.A0B;
        if (c5074tj.canGoBack()) {
            c5074tj2 = this.A00.A0B;
            c5074tj2.goBack();
            return true;
        }
        return false;
    }
}
