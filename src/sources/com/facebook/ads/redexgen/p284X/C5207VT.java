package com.facebook.ads.redexgen.p284X;

import java.util.Collections;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.VT */
/* loaded from: assets/audience_network.dex */
public final class C5207VT implements InterfaceC4228FW {
    public static final C5207VT A01 = new C5207VT();
    public final List<C4227FV> A00;

    public C5207VT() {
        this.A00 = Collections.emptyList();
    }

    public C5207VT(C4227FV c4227fv) {
        this.A00 = Collections.singletonList(c4227fv);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final List<C4227FV> A6T(long j2) {
        return j2 >= 0 ? this.A00 : Collections.emptyList();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final long A6t(int i2) {
        C4336HI.A03(i2 == 0);
        return 0L;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final int A6u() {
        return 1;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final int A7L(long j2) {
        return j2 < 0 ? 0 : -1;
    }
}
