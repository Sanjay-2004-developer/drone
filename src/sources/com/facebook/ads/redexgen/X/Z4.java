package com.facebook.ads.redexgen.X;

import android.view.View;

/* loaded from: assets/audience_network.dex */
public class Z4 implements InterfaceC05004x {
    public final /* synthetic */ AbstractC04804c A00;

    public Z4(AbstractC04804c abstractC04804c) {
        this.A00 = abstractC04804c;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05004x
    public final View A6H(int i2) {
        return this.A00.A0t(i2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05004x
    public final int A6J(View view) {
        return this.A00.A0n(view) + ((C04814d) view.getLayoutParams()).rightMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05004x
    public final int A6K(View view) {
        return this.A00.A0k(view) - ((C04814d) view.getLayoutParams()).leftMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05004x
    public final int A7S() {
        return this.A00.A0h() - this.A00.A0f();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05004x
    public final int A7T() {
        return this.A00.A0e();
    }
}
