package com.facebook.ads.redexgen.p284X;

import java.util.Collections;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.VV */
/* loaded from: assets/audience_network.dex */
public final class C5209VV implements InterfaceC4228FW {
    public final long[] A00;
    public final C4227FV[] A01;

    public C5209VV(C4227FV[] c4227fvArr, long[] jArr) {
        this.A01 = c4227fvArr;
        this.A00 = jArr;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final List<C4227FV> A6T(long j2) {
        C4227FV c4227fv;
        int A0B = C4377Hx.A0B(this.A00, j2, true, false);
        if (A0B == -1 || (c4227fv = this.A01[A0B]) == null) {
            return Collections.emptyList();
        }
        return Collections.singletonList(c4227fv);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final long A6t(int i2) {
        boolean z = true;
        C4336HI.A03(i2 >= 0);
        if (i2 >= this.A00.length) {
            z = false;
        }
        C4336HI.A03(z);
        return this.A00[i2];
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final int A6u() {
        return this.A00.length;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final int A7L(long j2) {
        int A0A = C4377Hx.A0A(this.A00, j2, false, false);
        int index = this.A00.length;
        if (A0A < index) {
            return A0A;
        }
        return -1;
    }
}
