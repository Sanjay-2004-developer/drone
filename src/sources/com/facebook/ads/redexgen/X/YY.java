package com.facebook.ads.redexgen.X;

import com.facebook.ads.NativeAd;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public class YY implements C6I {
    public final List<C1307ah> A00;
    public final /* synthetic */ YX A01;

    public YY(YX yx, List<C1307ah> list) {
        this.A01 = yx;
        this.A00 = list;
    }

    private void A00() {
        C05035a c05035a;
        C05035a c05035a2;
        C05035a c05035a3;
        YA ya;
        C05035a c05035a4;
        C05035a c05035a5;
        YA ya2;
        c05035a = this.A01.A00;
        c05035a.A05(true);
        c05035a2 = this.A01.A00;
        c05035a2.A02();
        c05035a3 = this.A01.A00;
        c05035a3.A03(0);
        for (C1307ah c1307ah : this.A00) {
            ya = this.A01.A01;
            UM A0K = UJ.A0K();
            c05035a4 = this.A01.A00;
            UJ uj = new UJ(ya, c1307ah, null, A0K, c05035a4.A01());
            if (uj.A0y() != null && uj.A0y().A0F() != null) {
                ((AbstractC1267a3) uj.A0y().A0F()).A00(uj);
            }
            c05035a5 = this.A01.A00;
            ya2 = this.A01.A01;
            c05035a5.A04(new NativeAd(ya2, uj));
        }
        C0855Jz.A00(new YZ(this));
    }

    @Override // com.facebook.ads.redexgen.X.C6I
    public final void AAn() {
        A00();
    }

    @Override // com.facebook.ads.redexgen.X.C6I
    public final void AAw() {
        A00();
    }
}
