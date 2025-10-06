package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.Cw, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0680Cw {
    public final int A00;
    public final long A01;

    public C0680Cw(int i2, long j2) {
        this.A00 = i2;
        this.A01 = j2;
    }

    public static C0680Cw A00(InterfaceC0647Bb interfaceC0647Bb, C0788Hh c0788Hh) throws IOException, InterruptedException {
        interfaceC0647Bb.ADl(c0788Hh.A00, 0, 8);
        c0788Hh.A0Y(0);
        int A08 = c0788Hh.A08();
        long size = c0788Hh.A0K();
        return new C0680Cw(A08, size);
    }
}
