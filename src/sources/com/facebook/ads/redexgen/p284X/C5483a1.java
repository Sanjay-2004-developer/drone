package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.protocol.AdErrorType;

/* renamed from: com.facebook.ads.redexgen.X.a1 */
/* loaded from: assets/audience_network.dex */
public class C5483a1 extends AbstractRunnableC4507K8 {
    public final /* synthetic */ C4206FA A00;
    public final /* synthetic */ C34241s A01;
    public final /* synthetic */ C4167EV A02;

    public C5483a1(C4167EV c4167ev, C34241s c34241s, C4206FA c4206fa) {
        this.A02 = c4167ev;
        this.A01 = c34241s;
        this.A00 = c4206fa;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        this.A02.A0P(this.A01);
        this.A02.A0M(this.A00);
        this.A02.A00 = null;
        AdErrorType adErrorType = AdErrorType.RV_AD_TIMEOUT;
        this.A02.A0B.A0E().A4p(adErrorType.getErrorCode(), adErrorType.getDefaultErrorMessage());
        this.A02.A06.A0G(new C4455JG(adErrorType, ""));
    }
}
