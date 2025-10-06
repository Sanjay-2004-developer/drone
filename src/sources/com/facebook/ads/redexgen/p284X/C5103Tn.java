package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Tn */
/* loaded from: assets/audience_network.dex */
public class C5103Tn implements InterfaceC4688N5 {
    public final /* synthetic */ InterfaceC4614Lt A00;
    public final /* synthetic */ C5101Tl A01;

    public C5103Tn(C5101Tl c5101Tl, InterfaceC4614Lt interfaceC4614Lt) {
        this.A01 = c5101Tl;
        this.A00 = interfaceC4614Lt;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4688N5
    public final void ACG(String str) {
        C4680Mx c4680Mx;
        c4680Mx = this.A01.A0A;
        c4680Mx.setProgress(100);
        this.A01.A05 = false;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4688N5
    public final void ACI(String str) {
        C4679Mw c4679Mw;
        this.A01.A05 = true;
        c4679Mw = this.A01.A09;
        c4679Mw.setUrl(str);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4688N5
    public final void ACa(int i2) {
        boolean z;
        C4680Mx c4680Mx;
        z = this.A01.A05;
        if (z) {
            c4680Mx = this.A01.A0A;
            c4680Mx.setProgress(i2);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4688N5
    public final void ACf(String str) {
        C4679Mw c4679Mw;
        c4679Mw = this.A01.A09;
        c4679Mw.setTitle(str);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4688N5
    public final void ACh() {
        this.A00.AAl(14);
    }
}
