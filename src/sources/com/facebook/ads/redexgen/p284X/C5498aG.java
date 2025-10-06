package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdError;

/* renamed from: com.facebook.ads.redexgen.X.aG */
/* loaded from: assets/audience_network.dex */
public class C5498aG implements InterfaceC36665p {
    public final /* synthetic */ C34111f A00;

    public C5498aG(C34111f c34111f) {
        this.A00 = c34111f;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36665p
    public final void AAW() {
        InterfaceC34101e interfaceC34101e;
        interfaceC34101e = this.A00.A04;
        interfaceC34101e.AAQ();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36665p
    public final void AAX() {
        InterfaceC34101e interfaceC34101e;
        interfaceC34101e = this.A00.A04;
        interfaceC34101e.AAP(AdError.CACHE_ERROR);
    }
}
