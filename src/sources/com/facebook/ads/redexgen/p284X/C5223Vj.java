package com.facebook.ads.redexgen.p284X;

import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.Vj */
/* loaded from: assets/audience_network.dex */
public final class C5223Vj implements InterfaceC4191Et {
    public final int A00;
    public final /* synthetic */ C3998BT A01;

    public C5223Vj(C3998BT c3998bt, int i2) {
        this.A01 = c3998bt;
        this.A00 = i2;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4191Et
    public final boolean A90() {
        return this.A01.A0S(this.A00);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4191Et
    public final void AA2() throws IOException {
        this.A01.A0Q();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4191Et
    public final int AEC(C38809X c38809x, C5313XE c5313xe, boolean z) {
        return this.A01.A0P(this.A00, c38809x, c5313xe, z);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4191Et
    public final int AFd(long j2) {
        return this.A01.A0O(this.A00, j2);
    }
}
