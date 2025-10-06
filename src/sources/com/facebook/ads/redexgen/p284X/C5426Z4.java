package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Z4 */
/* loaded from: assets/audience_network.dex */
public class C5426Z4 implements InterfaceC36124x {
    public final /* synthetic */ AbstractC35914c A00;

    public C5426Z4(AbstractC35914c abstractC35914c) {
        this.A00 = abstractC35914c;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36124x
    public final View A6H(int i2) {
        return this.A00.A0t(i2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36124x
    public final int A6J(View view) {
        return this.A00.A0n(view) + ((C35924d) view.getLayoutParams()).rightMargin;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36124x
    public final int A6K(View view) {
        return this.A00.A0k(view) - ((C35924d) view.getLayoutParams()).leftMargin;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36124x
    public final int A7S() {
        return this.A00.A0h() - this.A00.A0f();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36124x
    public final int A7T() {
        return this.A00.A0e();
    }
}
