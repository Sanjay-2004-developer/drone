package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdError;

/* renamed from: com.facebook.ads.redexgen.X.aH */
/* loaded from: assets/audience_network.dex */
public class C5499aH implements InterfaceC34191n {
    public final /* synthetic */ C34111f A00;

    public C5499aH(C34111f c34111f) {
        this.A00 = c34111f;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34191n
    public final void ACM(AdError adError) {
        InterfaceC34101e interfaceC34101e;
        interfaceC34101e = this.A00.A04;
        interfaceC34101e.AAP(AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34191n
    public final void ACN() {
        InterfaceC34101e interfaceC34101e;
        interfaceC34101e = this.A00.A04;
        interfaceC34101e.AAQ();
    }
}
