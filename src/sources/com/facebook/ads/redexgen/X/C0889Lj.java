package com.facebook.ads.redexgen.X;

import java.util.concurrent.Executor;

/* renamed from: com.facebook.ads.redexgen.X.Lj, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0889Lj {
    public static C0889Lj A02;
    public final C1102Tp A00;
    public final C0891Ll A01;

    public C0889Lj(YA ya, Executor executor, C8F c8f) {
        this.A01 = new C0891Ll(ya);
        this.A00 = new C1102Tp(executor, c8f, ya);
    }

    private void A00() {
        this.A01.A03(this.A00);
    }

    public static void A01(YA ya, Executor executor, C8F c8f) {
        if (!IP.A1D(ya)) {
            return;
        }
        C0889Lj c0889Lj = A02;
        if (c0889Lj == null) {
            C0889Lj c0889Lj2 = new C0889Lj(ya, executor, c8f);
            A02 = c0889Lj2;
            c0889Lj2.A00();
            return;
        }
        c0889Lj.A02(c8f);
    }

    private void A02(C8F c8f) {
        this.A00.A07(c8f);
    }
}
