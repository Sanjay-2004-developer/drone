package com.facebook.ads.redexgen.p284X;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Rz */
/* loaded from: assets/audience_network.dex */
public final class C4992Rz extends AbstractC35794Q<C4984Rr> {
    public int A00;
    public int A01;
    public int A02;
    public AbstractC4613Ls A03;
    public InterfaceC4614Lt A04;
    public String A05;
    public List<C4819PC> A06;
    public final SparseBooleanArray A07 = new SparseBooleanArray();
    public final AbstractC5510aS A08;
    public final C37026Q A09;
    public final C5371YA A0A;
    public final InterfaceC4419If A0B;
    public final C4582LN A0C;
    public final C4993S0 A0D;
    public final C4475Jb A0E;
    public final C4906Qb A0F;

    public C4992Rz(C5371YA c5371ya, List<C4819PC> list, AbstractC5510aS abstractC5510aS, InterfaceC4419If interfaceC4419If, C37026Q c37026q, C4906Qb c4906Qb, C4582LN c4582ln, InterfaceC4614Lt interfaceC4614Lt, String str, C4993S0 c4993s0, C4475Jb c4475Jb, AbstractC4613Ls abstractC4613Ls) {
        this.A0A = c5371ya;
        this.A0B = interfaceC4419If;
        this.A09 = c37026q;
        this.A0F = c4906Qb;
        this.A0C = c4582ln;
        this.A04 = interfaceC4614Lt;
        this.A08 = abstractC5510aS;
        this.A06 = list;
        this.A05 = str;
        this.A0D = c4993s0;
        this.A0E = c4475Jb;
        this.A03 = abstractC4613Ls;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC35794Q
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C4984Rr A0C(ViewGroup viewGroup, int i2) {
        InterfaceC4614Lt interfaceC4614Lt = this.A04;
        if (interfaceC4614Lt == null || this.A00 == 0) {
            return null;
        }
        return new C4984Rr(C4716NX.A01(new C4743Ny(this.A0A, this.A0B, interfaceC4614Lt, this.A08, null, this.A0F, this.A0C).A0I(this.A0E).A0H(this.A03).A0K(), this.A05, this.A0D), this.A07, this.A0F, this.A06.size(), this.A0A, this.A08.A0x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC35794Q
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A0E(C4984Rr c4984Rr, int i2) {
        c4984Rr.A0l(this.A06.get(i2), this.A0B, this.A09, this.A0C, this.A05, this.A00, this.A02, this.A01);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35794Q
    public final int A0D() {
        return this.A06.size();
    }

    public final void A0F(int i2, int i3, int i4) {
        this.A00 = i2;
        this.A02 = i3;
        this.A01 = i4;
    }
}
