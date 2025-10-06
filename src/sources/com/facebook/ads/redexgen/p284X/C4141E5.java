package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.MediaViewVideoRenderer;
import com.facebook.ads.VideoStartReason;

/* renamed from: com.facebook.ads.redexgen.X.E5 */
/* loaded from: assets/audience_network.dex */
public class C4141E5 extends AbstractC4782Ob {
    public final /* synthetic */ C36465V A00;

    public C4141E5(C36465V c36465v) {
        this.A00 = c36465v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C373575 c373575) {
        MediaViewVideoRenderer mediaViewVideoRenderer;
        MediaViewVideoRenderer mediaViewVideoRenderer2;
        MediaViewVideoRenderer mediaViewVideoRenderer3;
        mediaViewVideoRenderer = this.A00.A00;
        mediaViewVideoRenderer.onCompleted();
        mediaViewVideoRenderer2 = this.A00.A00;
        if (C4403IP.A1J(mediaViewVideoRenderer2.getContext())) {
            mediaViewVideoRenderer3 = this.A00.A00;
            mediaViewVideoRenderer3.play(VideoStartReason.AUTO_STARTED);
        }
    }
}
