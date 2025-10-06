package com.facebook.ads.redexgen.p284X;

import android.view.ViewGroup;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Ri */
/* loaded from: assets/audience_network.dex */
public final class C4975Ri extends AbstractC35794Q<C4973Rg> {
    public final int A00;
    public final C5371YA A01;
    public final ViewOnClickListenerC5058T3 A02;
    public final List<String> A03;

    public C4975Ri(C5371YA c5371ya, List<String> screenshotUrls, int i2, ViewOnClickListenerC5058T3 viewOnClickListenerC5058T3) {
        this.A03 = screenshotUrls;
        this.A00 = i2;
        this.A01 = c5371ya;
        this.A02 = viewOnClickListenerC5058T3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC35794Q
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final C4973Rg A0C(ViewGroup viewGroup, int i2) {
        C4974Rh c4974Rh = new C4974Rh(this.A01);
        if (C4403IP.A13(this.A01)) {
            c4974Rh.setOnClickListener(new ViewOnClickListenerC4836PT(this));
        }
        return new C4973Rg(c4974Rh);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC35794Q
    /* renamed from: A03, reason: merged with bridge method [inline-methods] */
    public final void A0E(C4973Rg c4973Rg, int i2) {
        String str = this.A03.get(i2);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -1);
        int leftMargin = this.A00;
        int i3 = leftMargin * 4;
        if (i2 == 0) {
            leftMargin = i3;
        }
        marginLayoutParams.setMargins(leftMargin, 0, i2 >= A0D() + (-1) ? this.A00 * 4 : this.A00, 0);
        c4973Rg.A0l().setLayoutParams(marginLayoutParams);
        c4973Rg.A0l().A00(str);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35794Q
    public final int A0D() {
        return this.A03.size();
    }
}
