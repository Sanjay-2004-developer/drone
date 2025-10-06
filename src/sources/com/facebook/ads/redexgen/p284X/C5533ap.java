package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.protocol.AdErrorType;

/* renamed from: com.facebook.ads.redexgen.X.ap */
/* loaded from: assets/audience_network.dex */
public class C5533ap implements InterfaceC36665p {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C5528ak A01;
    public final /* synthetic */ C5528ak A02;
    public final /* synthetic */ C38038G A03;

    public C5533ap(C5528ak c5528ak, int i2, C38038G c38038g, C5528ak c5528ak2) {
        this.A01 = c5528ak;
        this.A00 = i2;
        this.A03 = c38038g;
        this.A02 = c5528ak2;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36665p
    public final void AAW() {
        this.A01.A0B(this.A00, this.A03);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36665p
    public final void AAX() {
        InterfaceC33660w interfaceC33660w;
        interfaceC33660w = this.A01.A00;
        interfaceC33660w.ABm(this.A02, C4455JG.A00(AdErrorType.NO_FILL));
    }
}
