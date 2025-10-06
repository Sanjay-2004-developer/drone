package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Ro */
/* loaded from: assets/audience_network.dex */
public class C4981Ro extends AbstractC4905Qa {
    public final /* synthetic */ C37447H A00;

    public C4981Ro(C37447H c37447h) {
        this.A00 = c37447h;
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
        AbstractC5510aS abstractC5510aS3;
        c4582ln = this.A00.A0E;
        if (!c4582ln.A07()) {
            C37447H c37447h = this.A00;
            c4582ln2 = c37447h.A0E;
            c37447h.setImpressionRecordingFlag(c4582ln2);
            str = this.A00.A0A;
            if (!TextUtils.isEmpty(str)) {
                C4704NL c4704nl = new C4704NL();
                c4906Qb = this.A00.A09;
                C4704NL A03 = c4704nl.A03(c4906Qb);
                c4582ln3 = this.A00.A0E;
                C4704NL A02 = A03.A02(c4582ln3);
                abstractC5510aS = ((AbstractC5094Td) ((AbstractC5094Td) this.A00)).A0A;
                Map<String, String> A05 = A02.A04(abstractC5510aS.A0N()).A05();
                interfaceC4419If = ((AbstractC5094Td) ((AbstractC5094Td) this.A00)).A0C;
                str2 = this.A00.A0A;
                interfaceC4419If.A9S(str2, A05);
                abstractC5510aS2 = ((AbstractC5094Td) ((AbstractC5094Td) this.A00)).A0A;
                C33971R A0x = abstractC5510aS2.A0x();
                c5371ya = this.A00.A0D;
                C33971R.A07(A0x, c5371ya);
                c5371ya2 = this.A00.A0D;
                c5371ya2.A0E().A2g();
                abstractC5510aS3 = this.A00.A03;
                C34442C.A00(abstractC5510aS3.A0M());
            }
        }
    }
}
