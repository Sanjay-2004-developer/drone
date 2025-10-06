package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;

/* renamed from: com.facebook.ads.redexgen.X.ap, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1315ap implements InterfaceC05185p {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1310ak A01;
    public final /* synthetic */ C1310ak A02;
    public final /* synthetic */ C8G A03;

    public C1315ap(C1310ak c1310ak, int i2, C8G c8g, C1310ak c1310ak2) {
        this.A01 = c1310ak;
        this.A00 = i2;
        this.A03 = c8g;
        this.A02 = c1310ak2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05185p
    public final void AAW() {
        this.A01.A0B(this.A00, this.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC05185p
    public final void AAX() {
        InterfaceC03980w interfaceC03980w;
        interfaceC03980w = this.A01.A00;
        interfaceC03980w.ABm(this.A02, JG.A00(AdErrorType.NO_FILL));
    }
}
