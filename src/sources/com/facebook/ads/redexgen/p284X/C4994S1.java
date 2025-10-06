package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.S1 */
/* loaded from: assets/audience_network.dex */
public class C4994S1 implements InterfaceC4770OP {
    public final /* synthetic */ C4993S0 A00;

    public C4994S1(C4993S0 c4993s0) {
        this.A00 = c4993s0;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4770OP
    public final void ADR(View view) {
        if (this.A00.A09) {
            this.A00.A07 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4770OP
    public final void ADT(View view) {
        AbstractC5039Sk abstractC5039Sk = (AbstractC5039Sk) view;
        abstractC5039Sk.A15();
        if (this.A00.A09) {
            this.A00.A07 = true;
        }
        if (this.A00.A04.A0Z() && ((Integer) abstractC5039Sk.getTag(-1593835536)).intValue() == 0) {
            this.A00.A04.A0U();
        }
    }
}
