package com.facebook.ads.redexgen.p284X;

import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Qp */
/* loaded from: assets/audience_network.dex */
public final class C4920Qp {
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC4910Qf A03;
    public Map<String, String> A04;
    public final int A05;
    public final int A06;

    public C4920Qp(int i2, int i3, int i4, int i5, int i6, Map<String, String> requestHeaders, InterfaceC4910Qf interfaceC4910Qf) {
        this.A06 = i2;
        this.A00 = i3;
        this.A02 = i4;
        this.A05 = i5;
        this.A01 = i6;
        this.A04 = requestHeaders;
        this.A03 = interfaceC4910Qf;
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01;
    }

    public final int A02() {
        return this.A02;
    }

    public final int A03() {
        return this.A05;
    }

    public final int A04() {
        return this.A06;
    }

    public final InterfaceC4910Qf A05() {
        return this.A03;
    }

    public final Map<String, String> A06() {
        return this.A04;
    }
}
