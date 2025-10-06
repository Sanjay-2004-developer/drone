package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.SN */
/* loaded from: assets/audience_network.dex */
public class C5016SN implements InterfaceC4545Km {
    public final /* synthetic */ C5015SM A00;

    public C5016SN(C5015SM c5015sm) {
        this.A00 = c5015sm;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4545Km
    public final void AAv() {
        InterfaceC4807P0 interfaceC4807P0;
        int i2;
        InterfaceC4807P0 interfaceC4807P02;
        interfaceC4807P0 = this.A00.A0F;
        i2 = this.A00.A0A;
        interfaceC4807P0.AB2(i2);
        interfaceC4807P02 = this.A00.A0F;
        interfaceC4807P02.AAf();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4545Km
    public final void ACZ(float f2) {
        int i2;
        boolean z;
        C4964RX c4964rx;
        int duration;
        boolean z2;
        int i3;
        InterfaceC4807P0 interfaceC4807P0;
        i2 = this.A00.A0A;
        float f3 = i2 - f2;
        z = this.A00.A0V;
        if (z) {
            duration = 0;
        } else {
            c4964rx = this.A00.A0I;
            duration = c4964rx.getDuration();
        }
        float totalForce = f3 + duration;
        z2 = this.A00.A0V;
        if (z2) {
            i3 = this.A00.A0A;
        } else {
            i3 = this.A00.A09;
        }
        float seenTime = i3;
        float totalForce2 = totalForce / seenTime;
        interfaceC4807P0 = this.A00.A0F;
        interfaceC4807P0.AG6(totalForce2);
    }
}
