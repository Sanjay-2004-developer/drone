package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Tk */
/* loaded from: assets/audience_network.dex */
public class C5100Tk extends AbstractC35964h {
    public static String[] A01 = {"8Yn2PgyedH1iX", "R67HljoZMbsPm0e6EtybvG", "", "R8Pp2uuVTku92bGxcvFWCvwfHASfPd1y", "2y5E80sPhAjkTDK", "Itturke", "abRBLy2wdT4xlnoMDCf2vtSzdY3x1mV2", "QG421Xj1ReSIzqeVHucrcoJTP843GzsJ"};
    public final /* synthetic */ C34562O A00;

    public C5100Tk(C34562O c34562o) {
        this.A00 = c34562o;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35964h
    public final void A0L(C4149ED c4149ed, int i2) {
        int scrollPosition;
        super.A0L(c4149ed, i2);
        C5434ZC linearLayoutManager = this.A00.getLayoutManager();
        if (linearLayoutManager == null || (scrollPosition = linearLayoutManager.A27()) < 0 || this.A00.getAdapter() == null || scrollPosition >= this.A00.getAdapter().A0D()) {
            return;
        }
        InterfaceC4617Lw interfaceC4617Lw = (InterfaceC4617Lw) c4149ed.A1F(scrollPosition);
        if (A01[1].length() == 0) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[5] = "EBOsosi";
        strArr[2] = "";
        if (interfaceC4617Lw == null) {
            return;
        }
        interfaceC4617Lw.AF7();
    }
}
