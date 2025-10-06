package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* renamed from: com.facebook.ads.redexgen.X.Rj, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1045Rj extends AbstractC04974u implements InterfaceC0902Lw {
    public static String[] A0B = {"av2tITPhYKbVn20ukUfJR25ELbcgjHbj", "MLeLe181lhP7dC21QqjxU1VDKV9lNkzJ", "XUmY4VBJ2tlJWKlPJ7YkBdCsKtcC", "bK6oHsXedskfaWsjnVeS6YyvP0sRA20b", "BhCeFQN4dHt9z3MLE3p7bnIzhrf86Cw8", "mLW9T0fP2Q5Hob07hRXsv0QUH1fN4", "pNzPXZ5fcby2PvmlRsfUzns43oHDF5Mi", "3YktW7BrcDIc4Xw2f2zdWv5xFETbHIAE"};
    public C1R A00;
    public AbstractC1010Qa A01;
    public C1011Qb A02;
    public C1011Qb A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final SparseBooleanArray A08;
    public final YA A09;
    public final AnonymousClass97 A0A;

    public C1045Rj(AnonymousClass97 anonymousClass97, SparseBooleanArray sparseBooleanArray, C1011Qb c1011Qb, int i2, int i3, int i4, int i5, YA ya, C1R c1r) {
        super(anonymousClass97);
        this.A09 = ya;
        this.A0A = anonymousClass97;
        this.A08 = sparseBooleanArray;
        this.A02 = c1011Qb;
        this.A04 = i2;
        this.A05 = i3;
        this.A06 = i4;
        this.A07 = i5;
        this.A00 = c1r;
    }

    private void A0A(InterfaceC0812If interfaceC0812If, LN ln, String str, PC pc) {
        if (this.A08.get(pc.A02())) {
            return;
        }
        C1011Qb c1011Qb = this.A03;
        if (c1011Qb != null) {
            c1011Qb.A0V();
            if (A0B[4].charAt(16) != 'E') {
                throw new RuntimeException();
            }
            A0B[4] = "iteeE4SnfkkyQnEAEqI0za4snrHpWaXy";
            this.A03 = null;
        }
        this.A01 = new C1047Rl(this, str, pc, interfaceC0812If, pc.A04(), ln);
        C1011Qb c1011Qb2 = new C1011Qb(this.A0A, 10, new WeakReference(this.A01), this.A09);
        this.A03 = c1011Qb2;
        c1011Qb2.A0Y(false);
        this.A03.A0W(100);
        this.A03.A0X(100);
        this.A0A.setOnAssetsLoadedListener(new C1046Rk(this, pc));
    }

    public final void A0l(PC pc, InterfaceC0812If interfaceC0812If, C6Q c6q, LN ln, String str) {
        int A02 = pc.A02();
        this.A0A.setTag(-1593835536, Integer.valueOf(A02));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(this.A04, -2);
        int rightMargin = A02 == 0 ? this.A05 : this.A06;
        int position = this.A07;
        marginLayoutParams.setMargins(rightMargin, 0, A02 >= position + (-1) ? this.A05 : this.A06, 0);
        String imageUrl = pc.A03().A0D().A07();
        String A08 = pc.A03().A0D().A08();
        this.A0A.setIsVideo(!TextUtils.isEmpty(A08));
        if (this.A0A.A17()) {
            this.A0A.setVideoPlaceholderUrl(imageUrl);
            this.A0A.setVideoUrl(c6q.A0S(A08));
        } else {
            this.A0A.setImageUrl(imageUrl);
        }
        this.A0A.setLayoutParams(marginLayoutParams);
        this.A0A.setAdTitleAndDescription(pc.A03().A0E().A06(), pc.A03().A0E().A01());
        this.A0A.setCTAInfo(pc.A03().A0F(), pc.A04());
        this.A0A.A19(pc.A04());
        A0A(interfaceC0812If, ln, str, pc);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0902Lw
    public final void AF5(NR nr) {
        this.A0A.setAdDetailsClickListener(nr);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0902Lw
    public final void AF7() {
        this.A0A.A12();
    }
}
