package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* renamed from: com.facebook.ads.redexgen.X.Rr, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1053Rr extends AbstractC04974u implements InterfaceC0902Lw {
    public C1R A00;
    public AbstractC1010Qa A01;
    public C1011Qb A02;
    public C1011Qb A03;
    public final int A04;
    public final SparseBooleanArray A05;
    public final YA A06;
    public final C9G A07;

    public C1053Rr(C9G c9g, SparseBooleanArray sparseBooleanArray, C1011Qb c1011Qb, int i2, YA ya, C1R c1r) {
        super(c9g);
        this.A06 = ya;
        this.A07 = c9g;
        this.A05 = sparseBooleanArray;
        this.A02 = c1011Qb;
        this.A04 = i2;
        this.A00 = c1r;
    }

    private void A0A(InterfaceC0812If interfaceC0812If, LN ln, String str, PC pc) {
        if (this.A05.get(pc.A02())) {
            return;
        }
        C1011Qb c1011Qb = this.A03;
        if (c1011Qb != null) {
            c1011Qb.A0V();
            this.A03 = null;
        }
        this.A01 = new C1055Rt(this, str, pc, interfaceC0812If, pc.A04(), ln);
        C1011Qb c1011Qb2 = new C1011Qb(this.A07, 10, new WeakReference(this.A01), this.A06);
        this.A03 = c1011Qb2;
        c1011Qb2.A0Y(false);
        this.A03.A0W(100);
        this.A03.A0X(100);
        this.A07.setOnAssetsLoadedListener(new C1054Rs(this, pc));
    }

    public final void A0l(PC pc, InterfaceC0812If interfaceC0812If, C6Q c6q, LN ln, String str, int i2, int i3, int i4) {
        int leftMargin = pc.A02();
        this.A07.setTag(-1593835536, Integer.valueOf(leftMargin));
        this.A07.setupNativeCtaExtension(pc);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i2, -2);
        int i5 = leftMargin == 0 ? i4 : i3;
        if (leftMargin < this.A04 - 1) {
            i4 = i3;
        }
        marginLayoutParams.setMargins(i5, 0, i4, 0);
        String A07 = pc.A03().A0D().A07();
        String A08 = pc.A03().A0D().A08();
        this.A07.setIsVideo(!TextUtils.isEmpty(A08));
        if (this.A07.A17()) {
            this.A07.setVideoPlaceholderUrl(A07);
            this.A07.setVideoUrl(c6q.A0S(A08));
        } else {
            this.A07.setImageUrl(A07);
        }
        this.A07.setLayoutParams(marginLayoutParams);
        this.A07.setCTAInfo(pc.A03().A0F(), pc.A04());
        this.A07.A18(pc.A04());
        A0A(interfaceC0812If, ln, str, pc);
    }

    public final void A0m(C1011Qb c1011Qb) {
        this.A02 = c1011Qb;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0902Lw
    public final void AF5(NR nr) {
        this.A07.setAdDetailsClickListener(nr);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0902Lw
    public final void AF7() {
        this.A07.A12();
    }
}
