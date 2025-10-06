package com.facebook.ads.redexgen.p284X;

import java.util.Set;

/* renamed from: com.facebook.ads.redexgen.X.Ql */
/* loaded from: assets/audience_network.dex */
public class C4916Ql {
    public C4920Qp A00;
    public Set<String> A01;
    public Set<String> A02;
    public boolean A03;
    public boolean A04 = true;

    public final C4916Ql A00(C4920Qp c4920Qp) {
        this.A00 = c4920Qp;
        return this;
    }

    public final C4916Ql A01(Set<String> pinnedCertificates) {
        this.A01 = pinnedCertificates;
        return this;
    }

    public final C4916Ql A02(Set<String> pinnedPublicKeys) {
        this.A02 = pinnedPublicKeys;
        return this;
    }

    public final C4916Ql A03(boolean z) {
        this.A04 = z;
        return this;
    }

    public final C4916Ql A04(boolean z) {
        this.A03 = z;
        return this;
    }

    public final C4917Qm A05() {
        return new C4917Qm(this.A00, this.A04, this.A02, this.A01, this.A03);
    }
}
