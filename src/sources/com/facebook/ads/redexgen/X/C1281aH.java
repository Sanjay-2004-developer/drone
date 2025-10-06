package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* renamed from: com.facebook.ads.redexgen.X.aH, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1281aH implements InterfaceC04151n {
    public final /* synthetic */ C04071f A00;

    public C1281aH(C04071f c04071f) {
        this.A00 = c04071f;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04151n
    public final void ACM(AdError adError) {
        InterfaceC04061e interfaceC04061e;
        interfaceC04061e = this.A00.A04;
        interfaceC04061e.AAP(AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04151n
    public final void ACN() {
        InterfaceC04061e interfaceC04061e;
        interfaceC04061e = this.A00.A04;
        interfaceC04061e.AAQ();
    }
}
