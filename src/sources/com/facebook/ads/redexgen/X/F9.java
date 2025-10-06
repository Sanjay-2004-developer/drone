package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public final class F9 extends AbstractC1293aT {
    public final YA A00;
    public final J6 A01;

    public F9(YA ya, C03990x c03990x, List<UJ> list, J6 j6) {
        super(c03990x, list, ya);
        this.A00 = ya;
        this.A01 = j6 == null ? new J6() : j6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4Q
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C1096Tj A0C(ViewGroup viewGroup, int i2) {
        return new C1096Tj(new C0901Lv(this.A00, this.A01));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1293aT, com.facebook.ads.redexgen.X.C4Q
    /* renamed from: A0H */
    public final void A0E(C1096Tj c1096Tj, int i2) {
        super.A0E(c1096Tj, i2);
        C0901Lv c0901Lv = (C0901Lv) c1096Tj.A0l();
        A0F(c0901Lv.getImageCardView(), i2);
        if (((AbstractC1293aT) this).A01.get(i2) != null) {
            c0901Lv.setTitle(((AbstractC1293aT) this).A01.get(i2).getAdHeadline());
            c0901Lv.setSubtitle(((AbstractC1293aT) this).A01.get(i2).getAdLinkDescription());
            c0901Lv.setButtonText(((AbstractC1293aT) this).A01.get(i2).getAdCallToAction());
        }
        UJ uj = ((AbstractC1293aT) this).A01.get(i2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(c0901Lv);
        uj.A1O(c0901Lv, c0901Lv, arrayList);
    }
}
