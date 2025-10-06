package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.NativeAd;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.YY */
/* loaded from: assets/audience_network.dex */
public class C5395YY implements InterfaceC36946I {
    public final List<C5525ah> A00;
    public final /* synthetic */ C5394YX A01;

    public C5395YY(C5394YX c5394yx, List<C5525ah> list) {
        this.A01 = c5394yx;
        this.A00 = list;
    }

    private void A00() {
        C36515a c36515a;
        C36515a c36515a2;
        C36515a c36515a3;
        C5371YA c5371ya;
        C36515a c36515a4;
        C36515a c36515a5;
        C5371YA c5371ya2;
        c36515a = this.A01.A00;
        c36515a.A05(true);
        c36515a2 = this.A01.A00;
        c36515a2.A02();
        c36515a3 = this.A01.A00;
        c36515a3.A03(0);
        for (C5525ah c5525ah : this.A00) {
            c5371ya = this.A01.A01;
            C5138UM A0K = C5135UJ.A0K();
            c36515a4 = this.A01.A00;
            C5135UJ c5135uj = new C5135UJ(c5371ya, c5525ah, null, A0K, c36515a4.A01());
            if (c5135uj.A0y() != null && c5135uj.A0y().A0F() != null) {
                ((AbstractC5485a3) c5135uj.A0y().A0F()).A00(c5135uj);
            }
            c36515a5 = this.A01.A00;
            c5371ya2 = this.A01.A01;
            c36515a5.A04(new NativeAd(c5371ya2, c5135uj));
        }
        C4498Jz.A00(new C5396YZ(this));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36946I
    public final void AAn() {
        A00();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36946I
    public final void AAw() {
        A00();
    }
}
