package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.EOFException;
import java.io.IOException;

/* loaded from: assets/audience_network.dex */
public final class X2 implements InterfaceC0656Bm {
    @Override // com.facebook.ads.redexgen.X.InterfaceC0656Bm
    public final void A5j(Format format) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0656Bm
    public final int AEq(InterfaceC0647Bb interfaceC0647Bb, int i2, boolean z) throws IOException, InterruptedException {
        int AFb = interfaceC0647Bb.AFb(i2);
        if (AFb == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return AFb;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0656Bm
    public final void AEr(C0788Hh c0788Hh, int i2) {
        c0788Hh.A0Z(i2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0656Bm
    public final void AEs(long j2, int i2, int i3, int i4, C0655Bl c0655Bl) {
    }
}
