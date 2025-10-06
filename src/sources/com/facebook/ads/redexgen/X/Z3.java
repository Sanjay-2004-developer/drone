package com.facebook.ads.redexgen.X;

import android.view.View;

/* loaded from: assets/audience_network.dex */
public class Z3 implements InterfaceC05004x {
    public final /* synthetic */ AbstractC04804c A00;

    public Z3(AbstractC04804c abstractC04804c) {
        this.A00 = abstractC04804c;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05004x
    public final View A6H(int i2) {
        return this.A00.A0t(i2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05004x
    public final int A6J(View view) {
        return this.A00.A0j(view) + ((C04814d) view.getLayoutParams()).bottomMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05004x
    public final int A6K(View view) {
        return this.A00.A0o(view) - ((C04814d) view.getLayoutParams()).topMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05004x
    public final int A7S() {
        return this.A00.A0X() - this.A00.A0d();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05004x
    public final int A7T() {
        return this.A00.A0g();
    }
}
