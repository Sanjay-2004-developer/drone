package com.facebook.ads.redexgen.X;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Rz, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1061Rz extends C4Q<C1053Rr> {
    public int A00;
    public int A01;
    public int A02;
    public AbstractC0898Ls A03;
    public InterfaceC0899Lt A04;
    public String A05;
    public List<PC> A06;
    public final SparseBooleanArray A07 = new SparseBooleanArray();
    public final AbstractC1292aS A08;
    public final C6Q A09;
    public final YA A0A;
    public final InterfaceC0812If A0B;
    public final LN A0C;
    public final S0 A0D;
    public final C0834Jb A0E;
    public final C1011Qb A0F;

    public C1061Rz(YA ya, List<PC> list, AbstractC1292aS abstractC1292aS, InterfaceC0812If interfaceC0812If, C6Q c6q, C1011Qb c1011Qb, LN ln, InterfaceC0899Lt interfaceC0899Lt, String str, S0 s0, C0834Jb c0834Jb, AbstractC0898Ls abstractC0898Ls) {
        this.A0A = ya;
        this.A0B = interfaceC0812If;
        this.A09 = c6q;
        this.A0F = c1011Qb;
        this.A0C = ln;
        this.A04 = interfaceC0899Lt;
        this.A08 = abstractC1292aS;
        this.A06 = list;
        this.A05 = str;
        this.A0D = s0;
        this.A0E = c0834Jb;
        this.A03 = abstractC0898Ls;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4Q
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C1053Rr A0C(ViewGroup viewGroup, int i2) {
        InterfaceC0899Lt interfaceC0899Lt = this.A04;
        if (interfaceC0899Lt == null || this.A00 == 0) {
            return null;
        }
        return new C1053Rr(NX.A01(new C0956Ny(this.A0A, this.A0B, interfaceC0899Lt, this.A08, null, this.A0F, this.A0C).A0I(this.A0E).A0H(this.A03).A0K(), this.A05, this.A0D), this.A07, this.A0F, this.A06.size(), this.A0A, this.A08.A0x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4Q
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A0E(C1053Rr c1053Rr, int i2) {
        c1053Rr.A0l(this.A06.get(i2), this.A0B, this.A09, this.A0C, this.A05, this.A00, this.A02, this.A01);
    }

    @Override // com.facebook.ads.redexgen.X.C4Q
    public final int A0D() {
        return this.A06.size();
    }

    public final void A0F(int i2, int i3, int i4) {
        this.A00 = i2;
        this.A02 = i3;
        this.A01 = i4;
    }
}
