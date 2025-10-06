package com.facebook.ads.redexgen.p284X;

import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.F9 */
/* loaded from: assets/audience_network.dex */
public final class C4205F9 extends AbstractC5511aT {
    public final C5371YA A00;
    public final C4446J6 A01;

    public C4205F9(C5371YA c5371ya, C33670x c33670x, List<C5135UJ> list, C4446J6 c4446j6) {
        super(c33670x, list, c5371ya);
        this.A00 = c5371ya;
        this.A01 = c4446j6 == null ? new C4446J6() : c4446j6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC35794Q
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C5099Tj A0C(ViewGroup viewGroup, int i2) {
        return new C5099Tj(new C4616Lv(this.A00, this.A01));
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5511aT, com.facebook.ads.redexgen.p284X.AbstractC35794Q
    /* renamed from: A0H */
    public final void A0E(C5099Tj c5099Tj, int i2) {
        super.A0E(c5099Tj, i2);
        C4616Lv c4616Lv = (C4616Lv) c5099Tj.A0l();
        A0F(c4616Lv.getImageCardView(), i2);
        if (((AbstractC5511aT) this).A01.get(i2) != null) {
            c4616Lv.setTitle(((AbstractC5511aT) this).A01.get(i2).getAdHeadline());
            c4616Lv.setSubtitle(((AbstractC5511aT) this).A01.get(i2).getAdLinkDescription());
            c4616Lv.setButtonText(((AbstractC5511aT) this).A01.get(i2).getAdCallToAction());
        }
        C5135UJ c5135uj = ((AbstractC5511aT) this).A01.get(i2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(c4616Lv);
        c5135uj.A1O(c4616Lv, c4616Lv, arrayList);
    }
}
