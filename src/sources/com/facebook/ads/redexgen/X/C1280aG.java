package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* renamed from: com.facebook.ads.redexgen.X.aG, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1280aG implements InterfaceC05185p {
    public final /* synthetic */ C04071f A00;

    public C1280aG(C04071f c04071f) {
        this.A00 = c04071f;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05185p
    public final void AAW() {
        InterfaceC04061e interfaceC04061e;
        interfaceC04061e = this.A00.A04;
        interfaceC04061e.AAQ();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05185p
    public final void AAX() {
        InterfaceC04061e interfaceC04061e;
        interfaceC04061e = this.A00.A04;
        interfaceC04061e.AAP(AdError.CACHE_ERROR);
    }
}
