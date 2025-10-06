package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.EOFException;
import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.X2 */
/* loaded from: assets/audience_network.dex */
public final class C5301X2 implements InterfaceC4015Bm {
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4015Bm
    public final void A5j(Format format) {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4015Bm
    public final int AEq(InterfaceC4004Bb interfaceC4004Bb, int i2, boolean z) throws IOException, InterruptedException {
        int AFb = interfaceC4004Bb.AFb(i2);
        if (AFb == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return AFb;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4015Bm
    public final void AEr(C4361Hh c4361Hh, int i2) {
        c4361Hh.A0Z(i2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4015Bm
    public final void AEs(long j2, int i2, int i3, int i4, C4014Bl c4014Bl) {
    }
}
