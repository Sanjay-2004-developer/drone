package com.facebook.ads.redexgen.p284X;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.TH */
/* loaded from: assets/audience_network.dex */
public final class C5072TH extends AbstractC35794Q<C4984Rr> {
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC4614Lt A03;
    public C4906Qb A04;
    public String A05;
    public List<C4819PC> A06;
    public final SparseBooleanArray A07 = new SparseBooleanArray();
    public final AbstractC5510aS A08;
    public final C37026Q A09;
    public final C5371YA A0A;
    public final InterfaceC4419If A0B;
    public final C5135UJ A0C;
    public final C4582LN A0D;
    public final C38929j A0E;
    public final C4475Jb A0F;

    public C5072TH(C5371YA c5371ya, List<C4819PC> list, AbstractC5510aS abstractC5510aS, InterfaceC4419If interfaceC4419If, C5135UJ c5135uj, InterfaceC4614Lt interfaceC4614Lt, String str, C38929j c38929j, C4475Jb c4475Jb) {
        this.A0A = c5371ya;
        this.A0B = interfaceC4419If;
        this.A0C = c5135uj;
        this.A09 = c5135uj.A10();
        this.A04 = c5135uj.A1A();
        this.A0D = c5135uj.A19();
        this.A03 = interfaceC4614Lt;
        this.A08 = abstractC5510aS;
        this.A06 = list;
        this.A05 = str;
        this.A0E = c38929j;
        this.A0F = c4475Jb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC35794Q
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C4984Rr A0C(ViewGroup viewGroup, int i2) {
        return new C4984Rr(C4716NX.A00(new C4743Ny(this.A0A, this.A0B, this.A03, this.A08, null, this.A04, this.A0D).A0I(this.A0F).A0G(this.A0C).A0K(), this.A0C, this.A05, this.A0E), this.A07, this.A04, this.A06.size(), this.A0A, this.A08.A0x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC35794Q
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A0E(C4984Rr c4984Rr, int i2) {
        C4819PC c4819pc = this.A06.get(i2);
        c4984Rr.A0m(this.A04);
        c4984Rr.A0l(c4819pc, this.A0B, this.A09, this.A0D, this.A05, this.A00, this.A02, this.A01);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35794Q
    public final int A0D() {
        return this.A06.size();
    }

    public final void A0F(int i2, int i3, int i4) {
        boolean needsUpdate = i2 != this.A00;
        this.A00 = i2;
        this.A02 = i3;
        this.A01 = i4;
        if (needsUpdate) {
            A06();
        }
    }

    public final void A0G(C4906Qb c4906Qb) {
        this.A04 = c4906Qb;
    }
}
