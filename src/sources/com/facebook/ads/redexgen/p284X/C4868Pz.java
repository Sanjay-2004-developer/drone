package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Pz */
/* loaded from: assets/audience_network.dex */
public class C4868Pz extends AbstractC38228a<C373575> {
    public final /* synthetic */ C373676 A00;

    public C4868Pz(C373676 c373676) {
        this.A00 = c373676;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C373575 c373575) {
        int A00 = c373575.A00();
        int duration = c373575.A01();
        int currentPosition = this.A00.A00;
        if (currentPosition > 0 && A00 == duration) {
            int currentPosition2 = this.A00.A00;
            if (duration > currentPosition2) {
                return;
            }
        }
        int currentPosition3 = A00 + 500;
        if (duration < currentPosition3) {
            if (duration == 0) {
                C373676 c373676 = this.A00;
                int currentPosition4 = c373676.A00;
                c373676.A0d(currentPosition4);
                return;
            }
            this.A00.A0d(duration);
            return;
        }
        this.A00.A0d(A00);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
    public final Class<C373575> A01() {
        return C373575.class;
    }
}
