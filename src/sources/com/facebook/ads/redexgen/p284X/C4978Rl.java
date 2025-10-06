package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Rl */
/* loaded from: assets/audience_network.dex */
public class C4978Rl extends AbstractC4905Qa {
    public final /* synthetic */ InterfaceC4419If A00;
    public final /* synthetic */ C4582LN A01;
    public final /* synthetic */ C4819PC A02;
    public final /* synthetic */ C4976Rj A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Map A05;

    public C4978Rl(C4976Rj c4976Rj, String str, C4819PC c4819pc, InterfaceC4419If interfaceC4419If, Map map, C4582LN c4582ln) {
        this.A03 = c4976Rj;
        this.A04 = str;
        this.A02 = c4819pc;
        this.A00 = interfaceC4419If;
        this.A05 = map;
        this.A01 = c4582ln;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC4905Qa
    public final void A03() {
        C4906Qb c4906Qb;
        SparseBooleanArray sparseBooleanArray;
        C4906Qb c4906Qb2;
        C33971R c33971r;
        C5371YA c5371ya;
        SparseBooleanArray sparseBooleanArray2;
        c4906Qb = this.A03.A02;
        if (!c4906Qb.A0Z() && !TextUtils.isEmpty(this.A04)) {
            sparseBooleanArray = this.A03.A08;
            if (!sparseBooleanArray.get(this.A02.A02())) {
                InterfaceC4419If interfaceC4419If = this.A00;
                String str = this.A04;
                C4704NL c4704nl = new C4704NL(this.A05);
                c4906Qb2 = this.A03.A03;
                interfaceC4419If.A9S(str, c4704nl.A03(c4906Qb2).A02(this.A01).A05());
                c33971r = this.A03.A00;
                c5371ya = this.A03.A09;
                C33971R.A07(c33971r, c5371ya);
                sparseBooleanArray2 = this.A03.A08;
                sparseBooleanArray2.put(this.A02.A02(), true);
            }
        }
    }
}
