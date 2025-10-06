package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Tn, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1100Tn implements N5 {
    public final /* synthetic */ InterfaceC0899Lt A00;
    public final /* synthetic */ C1098Tl A01;

    public C1100Tn(C1098Tl c1098Tl, InterfaceC0899Lt interfaceC0899Lt) {
        this.A01 = c1098Tl;
        this.A00 = interfaceC0899Lt;
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACG(String str) {
        C0929Mx c0929Mx;
        c0929Mx = this.A01.A0A;
        c0929Mx.setProgress(100);
        this.A01.A05 = false;
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACI(String str) {
        C0928Mw c0928Mw;
        this.A01.A05 = true;
        c0928Mw = this.A01.A09;
        c0928Mw.setUrl(str);
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACa(int i2) {
        boolean z;
        C0929Mx c0929Mx;
        z = this.A01.A05;
        if (z) {
            c0929Mx = this.A01.A0A;
            c0929Mx.setProgress(i2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACf(String str) {
        C0928Mw c0928Mw;
        c0928Mw = this.A01.A09;
        c0928Mw.setTitle(str);
    }

    @Override // com.facebook.ads.redexgen.X.N5
    public final void ACh() {
        this.A00.AAl(14);
    }
}
