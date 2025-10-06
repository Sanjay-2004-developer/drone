package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.aY */
/* loaded from: assets/audience_network.dex */
public final class C5516aY extends AbstractC33600q {
    public static String[] A05 = {"RwkPFHsv9wotgH8PCqYhpIij5lIi", "drIC7gYxypHASOm9CvVJaHIQeep0", "f0dvIXyq27iv5zRXvkJTu2cqkG", "fzusVvXWPget8SSdASQ7tAMFHi8p37he", "Ar6p", "jDkSEm6Ik6fEWWn08WKTicIvFe3Dtksc", "J7vaKr0jTjoObEFZmlhET1S0K8S4ujA7", "2rimL2d5m8eNJCurq2ysJBza56R6EvG7"};
    public static final String A06 = C5516aY.class.getSimpleName();
    public C5518aa A00;
    public boolean A01;
    public final C5371YA A02;
    public final InterfaceC4419If A03;
    public final AbstractC4694NB A04;

    public C5516aY(C5371YA c5371ya, InterfaceC4419If interfaceC4419If, AbstractC4694NB abstractC4694NB, C4906Qb c4906Qb, AbstractC33610r abstractC33610r) {
        super(c5371ya, abstractC33610r, c4906Qb);
        this.A03 = interfaceC4419If;
        this.A04 = abstractC4694NB;
        this.A02 = c5371ya;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33600q
    public final void A06(Map<String, String> map) {
        C5518aa c5518aa = this.A00;
        if (c5518aa != null && !TextUtils.isEmpty(c5518aa.A6N())) {
            this.A02.A0E().A2g();
            C34442C.A00(this.A00.A05());
            InterfaceC4419If interfaceC4419If = this.A03;
            String A6N = this.A00.A6N();
            String[] strArr = A05;
            if (strArr[7].charAt(31) != strArr[6].charAt(31)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[0] = "Tkg0tGhzpCvpbpNuTPjRHtf4b45H";
            strArr2[1] = "dBPpzaB1YNfwJk5banXGE19c57tB";
            interfaceC4419If.A9S(A6N, map);
        }
    }

    public final synchronized void A07() {
        C5518aa c5518aa;
        if (!this.A01 && (c5518aa = this.A00) != null) {
            this.A01 = true;
            if (!TextUtils.isEmpty(c5518aa.A03())) {
                ExecutorC4584LP.A00(new C5517aZ(this));
            }
        }
    }

    public final void A08(C5518aa c5518aa) {
        this.A00 = c5518aa;
    }
}
