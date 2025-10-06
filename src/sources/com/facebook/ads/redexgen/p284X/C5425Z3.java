package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Z3 */
/* loaded from: assets/audience_network.dex */
public class C5425Z3 implements InterfaceC36124x {
    public final /* synthetic */ AbstractC35914c A00;

    public C5425Z3(AbstractC35914c abstractC35914c) {
        this.A00 = abstractC35914c;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36124x
    public final View A6H(int i2) {
        return this.A00.A0t(i2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36124x
    public final int A6J(View view) {
        return this.A00.A0j(view) + ((C35924d) view.getLayoutParams()).bottomMargin;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36124x
    public final int A6K(View view) {
        return this.A00.A0o(view) - ((C35924d) view.getLayoutParams()).topMargin;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36124x
    public final int A7S() {
        return this.A00.A0X() - this.A00.A0d();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36124x
    public final int A7T() {
        return this.A00.A0g();
    }
}
