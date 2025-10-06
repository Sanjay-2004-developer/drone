package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Ri, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1044Ri extends C4Q<C1042Rg> {
    public final int A00;
    public final YA A01;
    public final T3 A02;
    public final List<String> A03;

    public C1044Ri(YA ya, List<String> screenshotUrls, int i2, T3 t3) {
        this.A03 = screenshotUrls;
        this.A00 = i2;
        this.A01 = ya;
        this.A02 = t3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4Q
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final C1042Rg A0C(ViewGroup viewGroup, int i2) {
        C1043Rh c1043Rh = new C1043Rh(this.A01);
        if (IP.A13(this.A01)) {
            c1043Rh.setOnClickListener(new PT(this));
        }
        return new C1042Rg(c1043Rh);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4Q
    /* renamed from: A03, reason: merged with bridge method [inline-methods] */
    public final void A0E(C1042Rg c1042Rg, int i2) {
        String str = this.A03.get(i2);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -1);
        int leftMargin = this.A00;
        int i3 = leftMargin * 4;
        if (i2 == 0) {
            leftMargin = i3;
        }
        marginLayoutParams.setMargins(leftMargin, 0, i2 >= A0D() + (-1) ? this.A00 * 4 : this.A00, 0);
        c1042Rg.A0l().setLayoutParams(marginLayoutParams);
        c1042Rg.A0l().A00(str);
    }

    @Override // com.facebook.ads.redexgen.X.C4Q
    public final int A0D() {
        return this.A03.size();
    }
}
