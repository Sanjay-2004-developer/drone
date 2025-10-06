package com.facebook.ads.redexgen.p284X;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Rq */
/* loaded from: assets/audience_network.dex */
public final class C4983Rq extends AbstractC35794Q<C4976Rj> {
    public static String[] A0H = {"U2dBX20JaeRgS8KUkn4U", "4wbYdEjd6EY1wYpAHERmBQ5UbLFk3rIE", "poCzv8x7tLJqIV5ZIWq", "9iyDRDGf0xWQ70I4mtfqA0IQycZfZ47C", "v2glKkwlOEfR0MfsI3TqmdNecXONmhZ3", "6XdF3RdtkhprEZiVEVCq65KOMzsBziM7", "2OiOSmaAlP7OTnmHwLOjTjXlL7jeDPuL", "nkMLdycTxYcJ5galJfvG8bjM9rVBse8i"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public AbstractC4613Ls A04;
    public InterfaceC4614Lt A05;
    public String A06;
    public List<C4819PC> A07;
    public boolean A08;
    public final SparseBooleanArray A09 = new SparseBooleanArray();
    public final AbstractC5510aS A0A;
    public final C37026Q A0B;
    public final C5371YA A0C;
    public final InterfaceC4419If A0D;
    public final C4582LN A0E;
    public final C4993S0 A0F;
    public final C4906Qb A0G;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public C4983Rq(C5371YA c5371ya, List<C4819PC> list, AbstractC5510aS abstractC5510aS, InterfaceC4419If interfaceC4419If, C37026Q c37026q, C4906Qb c4906Qb, C4582LN c4582ln, InterfaceC4614Lt interfaceC4614Lt, String str, int i2, int i3, int i4, int i5, C4993S0 c4993s0, AbstractC4613Ls abstractC4613Ls) {
        this.A0C = c5371ya;
        this.A0D = interfaceC4419If;
        this.A0B = c37026q;
        this.A0G = c4906Qb;
        this.A0E = c4582ln;
        this.A05 = interfaceC4614Lt;
        this.A0A = abstractC5510aS;
        this.A07 = list;
        this.A00 = i2;
        this.A03 = i5;
        this.A06 = str;
        this.A01 = i4;
        this.A02 = i3;
        this.A0F = c4993s0;
        this.A04 = abstractC4613Ls;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC35794Q
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final C4976Rj A0C(ViewGroup viewGroup, int i2) {
        return new C4976Rj(C4774OT.A00(new C4743Ny(this.A0C, this.A0D, this.A05, this.A0A, null, this.A0G, this.A0E).A0H(this.A04).A0K(), this.A03, this.A06, this.A0F), this.A09, this.A0G, this.A00, this.A01, this.A02, this.A07.size(), this.A0C, this.A0A.A0x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC35794Q
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A0E(C4976Rj c4976Rj, int i2) {
        c4976Rj.A0l(this.A07.get(i2), this.A0D, this.A0B, this.A0E, this.A06);
        if (!this.A08 && i2 == 0) {
            c4976Rj.AF7();
            String[] strArr = A0H;
            if (strArr[3].charAt(29) == strArr[6].charAt(29)) {
                throw new RuntimeException();
            }
            A0H[1] = "f5MkbcX2dFxcVTBDK6f4VKhLC7wzzoeI";
            this.A08 = true;
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35794Q
    public final int A0D() {
        return this.A07.size();
    }
}
