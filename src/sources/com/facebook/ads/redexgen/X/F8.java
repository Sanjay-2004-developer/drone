package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public final class F8 extends AbstractC1293aT {
    public final YA A00;

    public F8(C03990x c03990x, List<UJ> list, YA ya) {
        super(c03990x, list, ya);
        this.A00 = ya;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4Q
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C1096Tj A0C(ViewGroup viewGroup, int i2) {
        return new C1096Tj(new M0(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1293aT, com.facebook.ads.redexgen.X.C4Q
    /* renamed from: A0H */
    public final void A0E(C1096Tj c1096Tj, int i2) {
        super.A0E(c1096Tj, i2);
        M0 m0 = (M0) c1096Tj.A0l();
        MC imageView = (MC) m0.getImageCardView();
        imageView.setImageDrawable(null);
        A0F(imageView, i2);
        UJ childAd = ((AbstractC1293aT) this).A01.get(i2);
        childAd.A11().A0G(this.A00);
        childAd.A1N(m0, m0);
    }
}
