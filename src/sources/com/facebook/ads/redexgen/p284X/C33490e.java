package com.facebook.ads.redexgen.p284X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.0e */
/* loaded from: assets/audience_network.dex */
public final class C33490e extends C34562O implements InterfaceC4442J2 {
    public C38929j A00;
    public List<C4819PC> A01;

    public C33490e(C5371YA c5371ya) {
        super(c5371ya);
        this.A00 = new C38929j(this, 1, null, null, null);
    }

    public final void A23(C4906Qb c4906Qb) {
        C38929j c38929j = this.A00;
        if (c38929j != null) {
            c38929j.A0d(c4906Qb);
        }
    }

    public C38929j getCarouselCardBehaviorHelper() {
        return this.A00;
    }

    public void setCardsInfo(ArrayList arrayList) {
        this.A01 = arrayList;
        this.A00.A0e(arrayList);
    }
}
