package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Q0 */
/* loaded from: assets/audience_network.dex */
public class C4869Q0 extends AbstractC38228a<C373271> {
    public final /* synthetic */ C373676 A00;

    public C4869Q0(C373676 c373676) {
        this.A00 = c373676;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C373271 c373271) {
        C4964RX c4964rx;
        C4964RX c4964rx2;
        int A00 = c373271.A00();
        int currentPositionMS = this.A00.A00;
        if (currentPositionMS > 0) {
            c4964rx = this.A00.A0B;
            int currentPositionMS2 = c4964rx.getDuration();
            if (A00 == currentPositionMS2) {
                c4964rx2 = this.A00.A0B;
                int duration = c4964rx2.getDuration();
                int currentPositionMS3 = this.A00.A00;
                if (duration > currentPositionMS3) {
                    return;
                }
            }
        }
        this.A00.A0e(A00);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
    public final Class<C373271> A01() {
        return C373271.class;
    }
}
