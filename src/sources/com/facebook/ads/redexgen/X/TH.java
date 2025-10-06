package com.facebook.ads.redexgen.X;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public final class TH extends C4Q<C1053Rr> {
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC0899Lt A03;
    public C1011Qb A04;
    public String A05;
    public List<PC> A06;
    public final SparseBooleanArray A07 = new SparseBooleanArray();
    public final AbstractC1292aS A08;
    public final C6Q A09;
    public final YA A0A;
    public final InterfaceC0812If A0B;
    public final UJ A0C;
    public final LN A0D;
    public final C06049j A0E;
    public final C0834Jb A0F;

    public TH(YA ya, List<PC> list, AbstractC1292aS abstractC1292aS, InterfaceC0812If interfaceC0812If, UJ uj, InterfaceC0899Lt interfaceC0899Lt, String str, C06049j c06049j, C0834Jb c0834Jb) {
        this.A0A = ya;
        this.A0B = interfaceC0812If;
        this.A0C = uj;
        this.A09 = uj.A10();
        this.A04 = uj.A1A();
        this.A0D = uj.A19();
        this.A03 = interfaceC0899Lt;
        this.A08 = abstractC1292aS;
        this.A06 = list;
        this.A05 = str;
        this.A0E = c06049j;
        this.A0F = c0834Jb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4Q
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C1053Rr A0C(ViewGroup viewGroup, int i2) {
        return new C1053Rr(NX.A00(new C0956Ny(this.A0A, this.A0B, this.A03, this.A08, null, this.A04, this.A0D).A0I(this.A0F).A0G(this.A0C).A0K(), this.A0C, this.A05, this.A0E), this.A07, this.A04, this.A06.size(), this.A0A, this.A08.A0x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4Q
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A0E(C1053Rr c1053Rr, int i2) {
        PC pc = this.A06.get(i2);
        c1053Rr.A0m(this.A04);
        c1053Rr.A0l(pc, this.A0B, this.A09, this.A0D, this.A05, this.A00, this.A02, this.A01);
    }

    @Override // com.facebook.ads.redexgen.X.C4Q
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

    public final void A0G(C1011Qb c1011Qb) {
        this.A04 = c1011Qb;
    }
}
