package com.facebook.ads.redexgen.p284X;

import android.view.ViewGroup;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.F8 */
/* loaded from: assets/audience_network.dex */
public final class C4204F8 extends AbstractC5511aT {
    public final C5371YA A00;

    public C4204F8(C33670x c33670x, List<C5135UJ> list, C5371YA c5371ya) {
        super(c33670x, list, c5371ya);
        this.A00 = c5371ya;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC35794Q
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C5099Tj A0C(ViewGroup viewGroup, int i2) {
        return new C5099Tj(new C4621M0(this.A00));
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5511aT, com.facebook.ads.redexgen.p284X.AbstractC35794Q
    /* renamed from: A0H */
    public final void A0E(C5099Tj c5099Tj, int i2) {
        super.A0E(c5099Tj, i2);
        C4621M0 c4621m0 = (C4621M0) c5099Tj.A0l();
        C4633MC imageView = (C4633MC) c4621m0.getImageCardView();
        imageView.setImageDrawable(null);
        A0F(imageView, i2);
        C5135UJ childAd = ((AbstractC5511aT) this).A01.get(i2);
        childAd.A11().A0G(this.A00);
        childAd.A1N(c4621m0, c4621m0);
    }
}
