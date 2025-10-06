package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Ry, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1060Ry extends AbstractC1010Qa {
    public final /* synthetic */ C7I A00;

    public C1060Ry(C7I c7i) {
        this.A00 = c7i;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1010Qa
    public final void A03() {
        LN ln;
        LN ln2;
        String str;
        C1011Qb c1011Qb;
        LN ln3;
        AbstractC1292aS abstractC1292aS;
        InterfaceC0812If interfaceC0812If;
        String str2;
        AbstractC1292aS abstractC1292aS2;
        YA ya;
        YA ya2;
        F0 f0;
        ln = this.A00.A0H;
        if (!ln.A07()) {
            C7I c7i = this.A00;
            ln2 = c7i.A0H;
            c7i.setImpressionRecordingFlag(ln2);
            str = this.A00.A0C;
            if (!TextUtils.isEmpty(str)) {
                NL nl = new NL();
                c1011Qb = this.A00.A0B;
                NL A03 = nl.A03(c1011Qb);
                ln3 = this.A00.A0H;
                NL A02 = A03.A02(ln3);
                abstractC1292aS = ((AbstractC1091Td) ((AbstractC1091Td) this.A00)).A0A;
                Map<String, String> A05 = A02.A04(abstractC1292aS.A0N()).A05();
                interfaceC0812If = ((AbstractC1091Td) ((AbstractC1091Td) this.A00)).A0C;
                str2 = this.A00.A0C;
                interfaceC0812If.A9S(str2, A05);
                abstractC1292aS2 = ((AbstractC1091Td) ((AbstractC1091Td) this.A00)).A0A;
                C1R A0x = abstractC1292aS2.A0x();
                ya = this.A00.A0G;
                C1R.A07(A0x, ya);
                ya2 = this.A00.A0G;
                ya2.A0E().A2g();
                f0 = this.A00.A04;
                C2C.A00(f0.A0M());
            }
        }
    }
}
