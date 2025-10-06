package com.facebook.ads.redexgen.p284X;

import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* renamed from: com.facebook.ads.redexgen.X.PX */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC4840PX extends RelativeLayout implements InterfaceC4853Pk {
    public C4964RX A00;

    public AbstractC4840PX(C5371YA c5371ya) {
        super(c5371ya);
    }

    public AbstractC4840PX(C5371YA c5371ya, AttributeSet attributeSet, int i2) {
        super(c5371ya, attributeSet, i2);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        setLayoutParams(params);
    }

    public void A07() {
    }

    public void A08() {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4853Pk
    public final void A9D(C4964RX c4964rx) {
        this.A00 = c4964rx;
        A07();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4853Pk
    public final void AG0(C4964RX c4964rx) {
        A08();
        this.A00 = null;
    }

    public C4964RX getVideoView() {
        return this.A00;
    }
}
