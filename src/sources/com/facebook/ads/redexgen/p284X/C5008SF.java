package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.view.FullScreenAdToolbar;

/* renamed from: com.facebook.ads.redexgen.X.SF */
/* loaded from: assets/audience_network.dex */
public class C5008SF implements InterfaceC4807P0 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C5006SD A01;

    public C5008SF(C5006SD c5006sd, int i2) {
        this.A01 = c5006sd;
        this.A00 = i2;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4807P0
    public final void AAf() {
        this.A01.A0Q(false, this.A00);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4807P0
    public final void AB2(int i2) {
        C5006SD.A01(this.A01, i2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4807P0
    public final void ABO(float f2) {
        boolean z;
        z = this.A01.A08;
        if (!z) {
            this.A01.A0F(f2);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4807P0
    public final void ACw(boolean z) {
        this.A01.A0P(z);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4807P0
    public final void ADN(String str) {
        C5371YA c5371ya;
        InterfaceC4614Lt interfaceC4614Lt;
        InterfaceC4643MM interfaceC4643MM;
        c5371ya = this.A01.A0D;
        c5371ya.A0E().A2v(str);
        interfaceC4614Lt = this.A01.A0H;
        interfaceC4643MM = this.A01.A0J;
        interfaceC4614Lt.A3z(interfaceC4643MM.A6r());
        this.A01.A0G(3);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4807P0
    public final void AG5() {
        FullScreenAdToolbar fullScreenAdToolbar;
        FullScreenAdToolbar fullScreenAdToolbar2;
        this.A01.A09 = false;
        fullScreenAdToolbar = this.A01.A0I;
        fullScreenAdToolbar.setProgressImmediate(0.0f);
        fullScreenAdToolbar2 = this.A01.A0I;
        fullScreenAdToolbar2.setToolbarActionMode(2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4807P0
    public final void AG6(float f2) {
        FullScreenAdToolbar fullScreenAdToolbar;
        fullScreenAdToolbar = this.A01.A0I;
        fullScreenAdToolbar.setProgress(100.0f * f2);
    }
}
