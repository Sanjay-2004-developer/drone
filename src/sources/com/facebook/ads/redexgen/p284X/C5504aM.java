package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdError;
import java.util.EnumSet;

/* renamed from: com.facebook.ads.redexgen.X.aM */
/* loaded from: assets/audience_network.dex */
public class C5504aM implements InterfaceC34101e {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC5510aS A01;
    public final /* synthetic */ C5508aQ A02;
    public final /* synthetic */ InterfaceC34101e A03;
    public final /* synthetic */ C34111f A04;
    public final /* synthetic */ C5371YA A05;
    public final /* synthetic */ EnumSet A06;

    public C5504aM(C34111f c34111f, C5371YA c5371ya, AbstractC5510aS abstractC5510aS, C5508aQ c5508aQ, int i2, InterfaceC34101e interfaceC34101e, EnumSet enumSet) {
        this.A04 = c34111f;
        this.A05 = c5371ya;
        this.A01 = abstractC5510aS;
        this.A02 = c5508aQ;
        this.A00 = i2;
        this.A03 = interfaceC34101e;
        this.A06 = enumSet;
    }

    private final void A00() {
        if (this.A00 + 1 >= this.A02.A0q()) {
            return;
        }
        C34111f c34111f = this.A04;
        C5371YA c5371ya = this.A05;
        EnumSet enumSet = this.A06;
        C5508aQ c5508aQ = this.A02;
        c34111f.A0A(c5371ya, enumSet, c5508aQ, c5508aQ.A0t(this.A00 + 1), this.A00 + 1, this.A03);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34101e
    public final void AAP(AdError adError) {
        if (this.A00 == 0) {
            this.A03.AAP(adError);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34101e
    public final void AAQ() {
        this.A05.A00().AF6(this.A01.A11(), this.A02.A0u());
        if (this.A00 == 0) {
            this.A03.AAQ();
        }
        A00();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34101e
    public final void AEL() {
        if (this.A00 == 0) {
            this.A03.AEL();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34101e
    public final void AG1() {
        if (this.A00 == 0) {
            this.A03.AG1();
        }
    }
}
