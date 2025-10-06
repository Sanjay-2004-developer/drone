package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.MediaViewVideoRenderer;

/* renamed from: com.facebook.ads.redexgen.X.E8 */
/* loaded from: assets/audience_network.dex */
public class C4144E8 extends AbstractC4639MI {
    public final /* synthetic */ C36465V A00;

    public C4144E8(C36465V c36465v) {
        this.A00 = c36465v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C4640MJ c4640mj) {
        MediaViewVideoRenderer mediaViewVideoRenderer;
        if (this.A00.A08 != null) {
            C5135UJ.A0L(this.A00.A08.getInternalNativeAd()).A1c(true, true);
        }
        mediaViewVideoRenderer = this.A00.A00;
        mediaViewVideoRenderer.onPlayed();
    }
}
