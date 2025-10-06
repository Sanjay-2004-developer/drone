package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* renamed from: com.facebook.ads.redexgen.X.Rj */
/* loaded from: assets/audience_network.dex */
public final class C4976Rj extends AbstractC36094u implements InterfaceC4617Lw {
    public static String[] A0B = {"av2tITPhYKbVn20ukUfJR25ELbcgjHbj", "MLeLe181lhP7dC21QqjxU1VDKV9lNkzJ", "XUmY4VBJ2tlJWKlPJ7YkBdCsKtcC", "bK6oHsXedskfaWsjnVeS6YyvP0sRA20b", "BhCeFQN4dHt9z3MLE3p7bnIzhrf86Cw8", "mLW9T0fP2Q5Hob07hRXsv0QUH1fN4", "pNzPXZ5fcby2PvmlRsfUzns43oHDF5Mi", "3YktW7BrcDIc4Xw2f2zdWv5xFETbHIAE"};
    public C33971R A00;
    public AbstractC4905Qa A01;
    public C4906Qb A02;
    public C4906Qb A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final SparseBooleanArray A08;
    public final C5371YA A09;
    public final AbstractC385597 A0A;

    public C4976Rj(AbstractC385597 abstractC385597, SparseBooleanArray sparseBooleanArray, C4906Qb c4906Qb, int i2, int i3, int i4, int i5, C5371YA c5371ya, C33971R c33971r) {
        super(abstractC385597);
        this.A09 = c5371ya;
        this.A0A = abstractC385597;
        this.A08 = sparseBooleanArray;
        this.A02 = c4906Qb;
        this.A04 = i2;
        this.A05 = i3;
        this.A06 = i4;
        this.A07 = i5;
        this.A00 = c33971r;
    }

    private void A0A(InterfaceC4419If interfaceC4419If, C4582LN c4582ln, String str, C4819PC c4819pc) {
        if (this.A08.get(c4819pc.A02())) {
            return;
        }
        C4906Qb c4906Qb = this.A03;
        if (c4906Qb != null) {
            c4906Qb.A0V();
            if (A0B[4].charAt(16) != 'E') {
                throw new RuntimeException();
            }
            A0B[4] = "iteeE4SnfkkyQnEAEqI0za4snrHpWaXy";
            this.A03 = null;
        }
        this.A01 = new C4978Rl(this, str, c4819pc, interfaceC4419If, c4819pc.A04(), c4582ln);
        C4906Qb c4906Qb2 = new C4906Qb(this.A0A, 10, new WeakReference(this.A01), this.A09);
        this.A03 = c4906Qb2;
        c4906Qb2.A0Y(false);
        this.A03.A0W(100);
        this.A03.A0X(100);
        this.A0A.setOnAssetsLoadedListener(new C4977Rk(this, c4819pc));
    }

    public final void A0l(C4819PC c4819pc, InterfaceC4419If interfaceC4419If, C37026Q c37026q, C4582LN c4582ln, String str) {
        int A02 = c4819pc.A02();
        this.A0A.setTag(-1593835536, Integer.valueOf(A02));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(this.A04, -2);
        int rightMargin = A02 == 0 ? this.A05 : this.A06;
        int position = this.A07;
        marginLayoutParams.setMargins(rightMargin, 0, A02 >= position + (-1) ? this.A05 : this.A06, 0);
        String imageUrl = c4819pc.A03().A0D().A07();
        String A08 = c4819pc.A03().A0D().A08();
        this.A0A.setIsVideo(!TextUtils.isEmpty(A08));
        if (this.A0A.A17()) {
            this.A0A.setVideoPlaceholderUrl(imageUrl);
            this.A0A.setVideoUrl(c37026q.A0S(A08));
        } else {
            this.A0A.setImageUrl(imageUrl);
        }
        this.A0A.setLayoutParams(marginLayoutParams);
        this.A0A.setAdTitleAndDescription(c4819pc.A03().A0E().A06(), c4819pc.A03().A0E().A01());
        this.A0A.setCTAInfo(c4819pc.A03().A0F(), c4819pc.A04());
        this.A0A.A19(c4819pc.A04());
        A0A(interfaceC4419If, c4582ln, str, c4819pc);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4617Lw
    public final void AF5(AbstractC4710NR abstractC4710NR) {
        this.A0A.setAdDetailsClickListener(abstractC4710NR);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4617Lw
    public final void AF7() {
        this.A0A.A12();
    }
}
