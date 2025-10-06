package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.aD */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC5495aD implements InterfaceC36946I {
    public final boolean A00;

    public abstract void A00();

    public abstract void A01(boolean z);

    public AbstractC5495aD(boolean z) {
        this.A00 = z;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36946I
    public final void AAn() {
        if (this.A00) {
            A00();
        } else {
            A01(false);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36946I
    public final void AAw() {
        A01(true);
    }
}
