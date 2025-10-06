package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.protocol.AdErrorType;

/* renamed from: com.facebook.ads.redexgen.X.a7 */
/* loaded from: assets/audience_network.dex */
public class C5489a7 extends AbstractRunnableC4507K8 {
    public final /* synthetic */ C5527aj A00;
    public final /* synthetic */ C34241s A01;
    public final /* synthetic */ C4194Ew A02;

    public C5489a7(C4194Ew c4194Ew, C34241s c34241s, C5527aj c5527aj) {
        this.A02 = c4194Ew;
        this.A01 = c34241s;
        this.A00 = c5527aj;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        this.A02.A0P(this.A01);
        this.A02.A0M(this.A00);
        this.A02.A00 = null;
        C4455JG A00 = C4455JG.A00(AdErrorType.INTERSTITIAL_AD_TIMEOUT);
        this.A02.A0B.A0E().A4p(A00.A03().getErrorCode(), A00.A04());
        this.A02.A06.A0G(A00);
    }
}
