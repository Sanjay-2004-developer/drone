package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Uz */
/* loaded from: assets/audience_network.dex */
public final class C5177Uz implements InterfaceC4293Gb {
    public final int A00;
    public final InterfaceC4291GZ A01;
    public final InterfaceC4293Gb A02;
    public final InterfaceC4293Gb A03;
    public final InterfaceC4320H2 A04;
    public final InterfaceC4322H4 A05;

    public C5177Uz(InterfaceC4320H2 interfaceC4320H2, InterfaceC4293Gb interfaceC4293Gb, InterfaceC4293Gb interfaceC4293Gb2, InterfaceC4291GZ interfaceC4291GZ, int i2, InterfaceC4322H4 interfaceC4322H4) {
        this.A04 = interfaceC4320H2;
        this.A03 = interfaceC4293Gb;
        this.A02 = interfaceC4293Gb2;
        this.A01 = interfaceC4291GZ;
        this.A00 = i2;
        this.A05 = interfaceC4322H4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4293Gb
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C5178V0 A4U() {
        InterfaceC4320H2 interfaceC4320H2 = this.A04;
        InterfaceC4294Gc A4U = this.A03.A4U();
        InterfaceC4294Gc A4U2 = this.A02.A4U();
        InterfaceC4291GZ interfaceC4291GZ = this.A01;
        return new C5178V0(interfaceC4320H2, A4U, A4U2, interfaceC4291GZ != null ? interfaceC4291GZ.createDataSink() : null, this.A00, this.A05);
    }
}
