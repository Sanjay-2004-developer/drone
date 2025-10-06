package com.facebook.ads.redexgen.X;

import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.am, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1312am extends AbstractC1010Qa {
    public final /* synthetic */ C1310ak A00;

    public C1312am(C1310ak c1310ak) {
        this.A00 = c1310ak;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1010Qa
    public final void A03() {
        LN ln;
        LN ln2;
        C0704Dz c0704Dz;
        C1298aY c1298aY;
        C0704Dz c0704Dz2;
        F6 f6;
        C1011Qb c1011Qb;
        LN ln3;
        F6 f62;
        InterfaceC0812If interfaceC0812If;
        F6 f63;
        F6 f64;
        F6 f65;
        C1R A0x;
        C0704Dz c0704Dz3;
        C1011Qb c1011Qb2;
        ln = this.A00.A05;
        if (!ln.A07()) {
            ln2 = this.A00.A05;
            ln2.A05();
            c0704Dz = this.A00.A03;
            InterfaceC1329b3 A0E = c0704Dz.A0E();
            c1298aY = this.A00.A01;
            A0E.A3g(c1298aY != null);
            c0704Dz2 = this.A00.A03;
            c0704Dz2.A0E().A2g();
            f6 = this.A00.A02;
            C2C.A00(f6.A0M());
            NL nl = new NL();
            c1011Qb = this.A00.A0A;
            NL A03 = nl.A03(c1011Qb);
            ln3 = this.A00.A05;
            NL A02 = A03.A02(ln3);
            f62 = this.A00.A02;
            Map<String, String> A05 = A02.A04(f62.A0N()).A05();
            interfaceC0812If = this.A00.A04;
            f63 = this.A00.A02;
            interfaceC0812If.A9S(f63.A11(), A05);
            f64 = this.A00.A02;
            if (f64 == null) {
                A0x = null;
            } else {
                f65 = this.A00.A02;
                A0x = f65.A0x();
            }
            c0704Dz3 = this.A00.A03;
            C1R.A07(A0x, c0704Dz3);
            c1011Qb2 = this.A00.A0A;
            c1011Qb2.A0V();
        }
    }
}
