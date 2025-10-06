package com.facebook.ads.redexgen.p284X;

import android.os.Handler;

/* renamed from: com.facebook.ads.redexgen.X.6l */
/* loaded from: assets/audience_network.dex */
public class C37196l extends AbstractC4560L1 {
    public final /* synthetic */ C4493Ju A00;

    public C37196l(C4493Ju c4493Ju) {
        this.A00 = c4493Ju;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C4561L2 c4561l2) {
        C4964RX c4964rx;
        Handler handler;
        c4964rx = this.A00.A01;
        if (c4964rx == null || c4561l2.A00().getAction() != 0) {
            return;
        }
        handler = this.A00.A04;
        handler.removeCallbacksAndMessages(null);
        this.A00.A07(new C4863Pu(this));
    }
}
