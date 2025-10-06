package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* renamed from: com.facebook.ads.redexgen.X.Rr */
/* loaded from: assets/audience_network.dex */
public final class C4984Rr extends AbstractC36094u implements InterfaceC4617Lw {
    public C33971R A00;
    public AbstractC4905Qa A01;
    public C4906Qb A02;
    public C4906Qb A03;
    public final int A04;
    public final SparseBooleanArray A05;
    public final C5371YA A06;
    public final C38649G A07;

    public C4984Rr(C38649G c38649g, SparseBooleanArray sparseBooleanArray, C4906Qb c4906Qb, int i2, C5371YA c5371ya, C33971R c33971r) {
        super(c38649g);
        this.A06 = c5371ya;
        this.A07 = c38649g;
        this.A05 = sparseBooleanArray;
        this.A02 = c4906Qb;
        this.A04 = i2;
        this.A00 = c33971r;
    }

    private void A0A(InterfaceC4419If interfaceC4419If, C4582LN c4582ln, String str, C4819PC c4819pc) {
        if (this.A05.get(c4819pc.A02())) {
            return;
        }
        C4906Qb c4906Qb = this.A03;
        if (c4906Qb != null) {
            c4906Qb.A0V();
            this.A03 = null;
        }
        this.A01 = new C4986Rt(this, str, c4819pc, interfaceC4419If, c4819pc.A04(), c4582ln);
        C4906Qb c4906Qb2 = new C4906Qb(this.A07, 10, new WeakReference(this.A01), this.A06);
        this.A03 = c4906Qb2;
        c4906Qb2.A0Y(false);
        this.A03.A0W(100);
        this.A03.A0X(100);
        this.A07.setOnAssetsLoadedListener(new C4985Rs(this, c4819pc));
    }

    public final void A0l(C4819PC c4819pc, InterfaceC4419If interfaceC4419If, C37026Q c37026q, C4582LN c4582ln, String str, int i2, int i3, int i4) {
        int leftMargin = c4819pc.A02();
        this.A07.setTag(-1593835536, Integer.valueOf(leftMargin));
        this.A07.setupNativeCtaExtension(c4819pc);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i2, -2);
        int i5 = leftMargin == 0 ? i4 : i3;
        if (leftMargin < this.A04 - 1) {
            i4 = i3;
        }
        marginLayoutParams.setMargins(i5, 0, i4, 0);
        String A07 = c4819pc.A03().A0D().A07();
        String A08 = c4819pc.A03().A0D().A08();
        this.A07.setIsVideo(!TextUtils.isEmpty(A08));
        if (this.A07.A17()) {
            this.A07.setVideoPlaceholderUrl(A07);
            this.A07.setVideoUrl(c37026q.A0S(A08));
        } else {
            this.A07.setImageUrl(A07);
        }
        this.A07.setLayoutParams(marginLayoutParams);
        this.A07.setCTAInfo(c4819pc.A03().A0F(), c4819pc.A04());
        this.A07.A18(c4819pc.A04());
        A0A(interfaceC4419If, c4582ln, str, c4819pc);
    }

    public final void A0m(C4906Qb c4906Qb) {
        this.A02 = c4906Qb;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4617Lw
    public final void AF5(AbstractC4710NR abstractC4710NR) {
        this.A07.setAdDetailsClickListener(abstractC4710NR);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4617Lw
    public final void AF7() {
        this.A07.A12();
    }
}
