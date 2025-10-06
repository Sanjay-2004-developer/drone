package com.facebook.ads.redexgen.p284X;

import java.util.concurrent.Executor;

/* renamed from: com.facebook.ads.redexgen.X.Lj */
/* loaded from: assets/audience_network.dex */
public final class C4604Lj {
    public static C4604Lj A02;
    public final C5105Tp A00;
    public final C4606Ll A01;

    public C4604Lj(C5371YA c5371ya, Executor executor, C38028F c38028f) {
        this.A01 = new C4606Ll(c5371ya);
        this.A00 = new C5105Tp(executor, c38028f, c5371ya);
    }

    private void A00() {
        this.A01.A03(this.A00);
    }

    public static void A01(C5371YA c5371ya, Executor executor, C38028F c38028f) {
        if (!C4403IP.A1D(c5371ya)) {
            return;
        }
        C4604Lj c4604Lj = A02;
        if (c4604Lj == null) {
            C4604Lj c4604Lj2 = new C4604Lj(c5371ya, executor, c38028f);
            A02 = c4604Lj2;
            c4604Lj2.A00();
            return;
        }
        c4604Lj.A02(c38028f);
    }

    private void A02(C38028F c38028f) {
        this.A00.A07(c38028f);
    }
}
