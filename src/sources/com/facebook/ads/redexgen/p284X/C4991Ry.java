package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Ry */
/* loaded from: assets/audience_network.dex */
public class C4991Ry extends AbstractC4905Qa {
    public final /* synthetic */ C37457I A00;

    public C4991Ry(C37457I c37457i) {
        this.A00 = c37457i;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4905Qa
    public final void A03() {
        C4582LN c4582ln;
        C4582LN c4582ln2;
        String str;
        C4906Qb c4906Qb;
        C4582LN c4582ln3;
        AbstractC5510aS abstractC5510aS;
        InterfaceC4419If interfaceC4419If;
        String str2;
        AbstractC5510aS abstractC5510aS2;
        C5371YA c5371ya;
        C5371YA c5371ya2;
        C4198F0 c4198f0;
        c4582ln = this.A00.A0H;
        if (!c4582ln.A07()) {
            C37457I c37457i = this.A00;
            c4582ln2 = c37457i.A0H;
            c37457i.setImpressionRecordingFlag(c4582ln2);
            str = this.A00.A0C;
            if (!TextUtils.isEmpty(str)) {
                C4704NL c4704nl = new C4704NL();
                c4906Qb = this.A00.A0B;
                C4704NL A03 = c4704nl.A03(c4906Qb);
                c4582ln3 = this.A00.A0H;
                C4704NL A02 = A03.A02(c4582ln3);
                abstractC5510aS = ((AbstractC5094Td) ((AbstractC5094Td) this.A00)).A0A;
                Map<String, String> A05 = A02.A04(abstractC5510aS.A0N()).A05();
                interfaceC4419If = ((AbstractC5094Td) ((AbstractC5094Td) this.A00)).A0C;
                str2 = this.A00.A0C;
                interfaceC4419If.A9S(str2, A05);
                abstractC5510aS2 = ((AbstractC5094Td) ((AbstractC5094Td) this.A00)).A0A;
                C33971R A0x = abstractC5510aS2.A0x();
                c5371ya = this.A00.A0G;
                C33971R.A07(A0x, c5371ya);
                c5371ya2 = this.A00.A0G;
                c5371ya2.A0E().A2g();
                c4198f0 = this.A00.A04;
                C34442C.A00(c4198f0.A0M());
            }
        }
    }
}
