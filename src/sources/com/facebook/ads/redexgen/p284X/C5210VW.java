package com.facebook.ads.redexgen.p284X;

import java.util.Collections;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.VW */
/* loaded from: assets/audience_network.dex */
public final class C5210VW implements InterfaceC4228FW {
    public static String[] A02 = {"rC2J7AwmmaBlZB1ox11LDA9ZAB6fxVsC", "FZKyzMmy9TivpD2nKj9z4jyUnxaUeLwM", "SgCjuagBwk99AmsF9yO8OoMMvubs4clZ", "SMyqq5yIGtEsHah", "ZWugu9oJugVg9n7ZMlc8zaFASnxpD2Hj", "S8p9iTCEp8NZOaZR39SQR", "XhPs2dbFqyZTAL6Xfbqo6", "a7gb9qnnbjI1KAE"};
    public final long[] A00;
    public final C4227FV[] A01;

    public C5210VW(C4227FV[] c4227fvArr, long[] jArr) {
        this.A01 = c4227fvArr;
        this.A00 = jArr;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final List<C4227FV> A6T(long j2) {
        int A0B = C4377Hx.A0B(this.A00, j2, true, false);
        if (A0B != -1) {
            C4227FV[] c4227fvArr = this.A01;
            if (A02[0].charAt(18) != '1') {
                throw new RuntimeException();
            }
            A02[1] = "utRrKVvY3UrlqyIa0tu41Z4MJfpwxdGA";
            C4227FV c4227fv = c4227fvArr[A0B];
            if (c4227fv != null) {
                return Collections.singletonList(c4227fv);
            }
        }
        return Collections.emptyList();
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
