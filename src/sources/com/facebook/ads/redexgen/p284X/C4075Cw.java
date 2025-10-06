package com.facebook.ads.redexgen.p284X;

import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.Cw */
/* loaded from: assets/audience_network.dex */
public final class C4075Cw {
    public final int A00;
    public final long A01;

    public C4075Cw(int i2, long j2) {
        this.A00 = i2;
        this.A01 = j2;
    }

    public static C4075Cw A00(InterfaceC4004Bb interfaceC4004Bb, C4361Hh c4361Hh) throws IOException, InterruptedException {
        interfaceC4004Bb.ADl(c4361Hh.A00, 0, 8);
        c4361Hh.A0Y(0);
        int A08 = c4361Hh.A08();
        long size = c4361Hh.A0K();
        return new C4075Cw(A08, size);
    }
}
