package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.XN */
/* loaded from: assets/audience_network.dex */
public class C5322XN implements InterfaceC3950Af {
    public final C5316XH A00;
    public final C5315XG A01;
    public final InterfaceC3928AJ[] A02;

    public C5322XN(InterfaceC3928AJ... interfaceC3928AJArr) {
        InterfaceC3928AJ[] interfaceC3928AJArr2 = (InterfaceC3928AJ[]) Arrays.copyOf(interfaceC3928AJArr, interfaceC3928AJArr.length + 2);
        this.A02 = interfaceC3928AJArr2;
        C5316XH c5316xh = new C5316XH();
        this.A00 = c5316xh;
        C5315XG c5315xg = new C5315XG();
        this.A01 = c5315xg;
        interfaceC3928AJArr2[interfaceC3928AJArr.length] = c5316xh;
        interfaceC3928AJArr2[interfaceC3928AJArr.length + 1] = c5315xg;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3950Af
    public final C38889f A3X(C38889f c38889f) {
        this.A00.A0B(c38889f.A02);
        return new C38889f(this.A01.A01(c38889f.A01), this.A01.A00(c38889f.A00), c38889f.A02);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3950Af
    public final InterfaceC3928AJ[] A5z() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3950Af
    public final long A7H(long j2) {
        return this.A01.A02(j2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC3950Af
    public final long A7s() {
        return this.A00.A0A();
    }
}
